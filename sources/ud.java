// default package

import android.app.Notification;
import android.app.NotificationManager;
import android.app.RemoteInput;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.LocusId;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Insets;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ud {
    public static void A(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void B(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(le9.l(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }

    public static void C(RemoteInput.Builder builder) {
        builder.setEditChoicesBeforeSending(0);
    }

    public static void D(AudioAttributes.Builder builder, boolean z) {
        builder.setHapticChannelsMuted(z);
    }

    public static void E(Notification.Builder builder, Object obj) {
        builder.setLocusId((LocusId) obj);
    }

    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        boolean z;
        int i3;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
            bx1.n();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 >= supportedPerformancePoints.size()) {
                    i3 = 1;
                    break;
                }
                if (nn6.d(supportedPerformancePoints.get(i4)).covers(performancePoint)) {
                    i3 = 2;
                    break;
                }
                i4++;
            }
            if (i3 == 1 && eff.a == null) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 37) {
                    int e = e(true);
                    if (i5 < 35) {
                        eff.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    } else {
                        eff.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    }
                }
                z = false;
                eff.a = Boolean.valueOf(z);
                if (!z) {
                }
            }
            return i3;
        }
        return 0;
    }

    public static int b(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new a38(context).a() ? 0 : -1;
        }
        ild.c("permission must be non-null");
        return 0;
    }

    public static LocusId c(String str) {
        return new LocusId(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (r1 != 22) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaFormat d(ew4 ew4Var) {
        int i;
        MediaFormat mediaFormat = new MediaFormat();
        s(mediaFormat, "bitrate", ew4Var.k);
        s(mediaFormat, "max-bitrate", ew4Var.j);
        int i2 = ew4Var.N;
        s(mediaFormat, "channel-count", i2);
        int i3 = ew4Var.O;
        if (i3 == -1) {
            i3 = ovc.v(i2);
        }
        if (i3 != 0) {
            mediaFormat.setInteger("channel-mask", i3);
        }
        r(mediaFormat, ew4Var.L);
        String str = ew4Var.t;
        if (str != null) {
            mediaFormat.setString("mime", str);
        }
        String str2 = ew4Var.l;
        if (str2 != null) {
            mediaFormat.setString("codecs-string", str2);
        }
        float f = ew4Var.F;
        if (f != -1.0f) {
            mediaFormat.setFloat("frame-rate", f);
        }
        s(mediaFormat, "width", ew4Var.A);
        s(mediaFormat, "height", ew4Var.B);
        B(mediaFormat, ew4Var.w);
        int i4 = ew4Var.Q;
        if (i4 != -1) {
            s(mediaFormat, "exo-pcm-encoding-int", i4);
            if (i4 == 0) {
                i = 0;
            } else if (i4 != 2) {
                i = 3;
                if (i4 != 3) {
                    i = 4;
                    if (i4 != 4) {
                        i = 21;
                        if (i4 != 21) {
                            i = 22;
                        }
                    }
                }
            } else {
                i = 2;
            }
            mediaFormat.setInteger("pcm-encoding", i);
        }
        String str3 = ew4Var.d;
        if (str3 != null) {
            mediaFormat.setString("language", str3);
        }
        s(mediaFormat, "max-input-size", ew4Var.u);
        s(mediaFormat, "sample-rate", ew4Var.P);
        s(mediaFormat, "caption-service-number", ew4Var.T);
        mediaFormat.setInteger("rotation-degrees", ew4Var.G);
        int i5 = ew4Var.e;
        int i6 = 1;
        mediaFormat.setInteger("is-autoselect", (i5 & 4) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-default", (i5 & 1) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-forced-subtitle", (i5 & 2) != 0 ? 1 : 0);
        mediaFormat.setInteger("encoder-delay", ew4Var.R);
        mediaFormat.setInteger("encoder-padding", ew4Var.S);
        float f2 = ew4Var.I;
        mediaFormat.setFloat("exo-pixel-width-height-ratio-float", f2);
        int i7 = TLObject.FLAG_30;
        if (f2 < 1.0f) {
            i6 = (int) (f2 * 1.0737418E9f);
        } else if (f2 > 1.0f) {
            i7 = (int) (1.0737418E9f / f2);
            i6 = 1073741824;
        } else {
            i7 = 1;
        }
        mediaFormat.setInteger("sar-width", i6);
        mediaFormat.setInteger("sar-height", i7);
        String str4 = ew4Var.a;
        if (str4 != null) {
            try {
                mediaFormat.setInteger("track-id", Integer.parseInt(str4));
            } catch (NumberFormatException unused) {
            }
        }
        return mediaFormat;
    }

    public static int e(boolean z) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints;
        try {
            dw4 dw4Var = new dw4();
            dw4Var.s = ns7.n("video/avc");
            ew4 ew4Var = new ew4(dw4Var);
            if (ew4Var.t != null) {
                hp9 g = mz6.g(ew4Var, z, false);
                for (int i = 0; i < g.d; i++) {
                    if (((dz6) g.get(i)).d != null && (videoCapabilities = ((dz6) g.get(i)).d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        bx1.n();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (nn6.d(supportedPerformancePoints.get(i2)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (jz6 unused) {
        }
        return 0;
    }

    public static String f(MediaCodec mediaCodec) {
        return mediaCodec.getCanonicalName();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0040, code lost:
    
        if (r6 == r8.hashCode()) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList g(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        rt9 rt9Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        st9 st9Var = new st9(resources, theme);
        synchronized (tt9.c) {
            SparseArray sparseArray = (SparseArray) tt9.b.get(st9Var);
            colorStateList = null;
            if (sparseArray != null && sparseArray.size() > 0 && (rt9Var = (rt9) sparseArray.get(i)) != null) {
                if (rt9Var.b.equals(resources.getConfiguration())) {
                    int i2 = rt9Var.c;
                    if (theme == null) {
                        if (i2 != 0) {
                        }
                        colorStateList2 = rt9Var.a;
                    }
                }
                sparseArray.remove(i);
            }
            colorStateList2 = null;
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = tt9.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateList = kq2.a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateList == null) {
            return resources.getColorStateList(i, theme);
        }
        tt9.a(st9Var, i, colorStateList, theme);
        return colorStateList;
    }

    public static hp9 h(e10 e10Var) {
        sz5 p = uz5.p();
        xsc it = h10.h.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (Build.VERSION.SDK_INT >= ovc.u(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), e10Var.b())) {
                p.c(num);
            }
        }
        p.c(2);
        return p.g();
    }

    public static float i(MediaFormat mediaFormat) {
        int integer;
        if (!mediaFormat.containsKey("frame-rate")) {
            return -1.0f;
        }
        if (Build.VERSION.SDK_INT < 29) {
            try {
                return mediaFormat.getFloat("frame-rate");
            } catch (ClassCastException unused) {
                integer = mediaFormat.getInteger("frame-rate");
            }
        } else {
            if (mediaFormat.getValueTypeForKey("frame-rate") == 3) {
                return mediaFormat.getFloat("frame-rate");
            }
            integer = mediaFormat.getInteger("frame-rate");
        }
        return integer;
    }

    public static int j(MediaFormat mediaFormat, String str, int i) {
        return Build.VERSION.SDK_INT >= 29 ? mediaFormat.getInteger(str, i) : mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i;
    }

    public static Executor k(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? hp.i(context) : new uk0(new Handler(context.getMainLooper()), (byte) 2);
    }

    public static int l(int i, int i2, e10 e10Var) {
        for (int i3 = 10; i3 > 0; i3--) {
            int v = ovc.v(i3);
            if (v != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(v).build(), e10Var.b())) {
                return i3;
            }
        }
        return 0;
    }

    public static String m(Context context) {
        return context.getOpPackageName();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(Context context) {
        boolean z;
        Context applicationContext;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (djf.a(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            applicationContext = context.getApplicationContext();
            packageManager = applicationContext.getPackageManager();
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_notification_delegation_enabled")) {
            z = applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
            if (Build.VERSION.SDK_INT >= 29) {
                Tasks.forResult(null);
                return;
            }
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            try {
                if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                    SharedPreferences.Editor edit = djf.a(context).edit();
                    edit.putBoolean("proxy_notification_initialized", true);
                    edit.apply();
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                    if (z) {
                        notificationManager.setNotificationDelegate("com.google.android.gms");
                    } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                        notificationManager.setNotificationDelegate(null);
                    }
                } else {
                    Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                }
                taskCompletionSource.trySetResult(null);
                taskCompletionSource.getTask();
                return;
            } catch (Throwable th) {
                taskCompletionSource.trySetResult(null);
                throw th;
            }
        }
        z = true;
        if (Build.VERSION.SDK_INT >= 29) {
        }
    }

    public static boolean o(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    public static boolean p(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            if (Binder.getCallingUid() != context.getApplicationInfo().uid) {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            }
            if ("com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
                if (!Log.isLoggable("FirebaseMessaging", 3)) {
                    return true;
                }
                Log.d("FirebaseMessaging", "GMS core is set for proxying");
                return true;
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
        }
        return false;
    }

    public static boolean q(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    public static void r(MediaFormat mediaFormat, rp2 rp2Var) {
        if (rp2Var != null) {
            s(mediaFormat, "color-transfer", rp2Var.c);
            s(mediaFormat, "color-standard", rp2Var.a);
            s(mediaFormat, "color-range", rp2Var.b);
            byte[] bArr = rp2Var.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
    }

    public static void s(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static String t(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (thf.b(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (thf.b(context, str) == 0) {
                return str;
            }
        }
        cq4.i(ny6.m("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
        return null;
    }

    public static Insets u(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    public static void v(View view, fi2 fi2Var) {
        view.getViewTreeObserver().registerFrameCommitCallback(fi2Var);
    }

    public static void w(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        if ((i & 2) == 0) {
            if ((i & 4) == 0) {
                nn6.k("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
                return;
            }
        } else if ((i & 4) != 0) {
            nn6.k("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            y16.g(context, broadcastReceiver, intentFilter, i);
            return;
        }
        if (i2 >= 26) {
            a20.h(context, broadcastReceiver, intentFilter, i);
        } else if ((i & 4) != 0) {
            context.registerReceiver(broadcastReceiver, intentFilter, t(context), null);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null);
        }
    }

    public static void x(Notification.Builder builder, boolean z) {
        builder.setAllowSystemGeneratedContextualActions(z);
    }

    public static void y(AudioAttributes.Builder builder, int i) {
        builder.setAllowedCapturePolicy(i);
    }

    public static void z(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        builder.setBubbleMetadata(bubbleMetadata);
    }
}
