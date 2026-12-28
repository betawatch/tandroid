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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class pe {
    public static void A(Notification.Action.Builder builder) {
        builder.setContextual(false);
    }

    public static void B(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(emb.j(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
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
            aw1.n();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                z = true;
                if (i4 >= supportedPerformancePoints.size()) {
                    i3 = 1;
                    break;
                }
                if (ji6.e(supportedPerformancePoints.get(i4)).covers(performancePoint)) {
                    i3 = 2;
                    break;
                }
                i4++;
            }
            if (i3 == 1 && xrh.a == null) {
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 37) {
                    int e = e(true);
                    if (i5 < 35) {
                        xrh.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    } else {
                        xrh.a = Boolean.valueOf(z);
                        if (!z) {
                        }
                    }
                }
                z = false;
                xrh.a = Boolean.valueOf(z);
                if (!z) {
                }
            }
            return i3;
        }
        return 0;
    }

    public static int b(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new dx7(context).a() ? 0 : -1;
        }
        i1g.h("permission must be non-null");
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
    public static MediaFormat d(dt4 dt4Var) {
        int i;
        MediaFormat mediaFormat = new MediaFormat();
        s(mediaFormat, "bitrate", dt4Var.k);
        s(mediaFormat, "max-bitrate", dt4Var.j);
        int i2 = dt4Var.N;
        s(mediaFormat, "channel-count", i2);
        int i3 = dt4Var.O;
        if (i3 == -1) {
            i3 = t7f.v(i2);
        }
        if (i3 != 0) {
            mediaFormat.setInteger("channel-mask", i3);
        }
        r(mediaFormat, dt4Var.L);
        String str = dt4Var.t;
        if (str != null) {
            mediaFormat.setString("mime", str);
        }
        String str2 = dt4Var.l;
        if (str2 != null) {
            mediaFormat.setString("codecs-string", str2);
        }
        float f = dt4Var.F;
        if (f != -1.0f) {
            mediaFormat.setFloat("frame-rate", f);
        }
        s(mediaFormat, "width", dt4Var.A);
        s(mediaFormat, "height", dt4Var.B);
        B(mediaFormat, dt4Var.w);
        int i4 = dt4Var.Q;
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
        String str3 = dt4Var.d;
        if (str3 != null) {
            mediaFormat.setString("language", str3);
        }
        s(mediaFormat, "max-input-size", dt4Var.u);
        s(mediaFormat, "sample-rate", dt4Var.P);
        s(mediaFormat, "caption-service-number", dt4Var.T);
        mediaFormat.setInteger("rotation-degrees", dt4Var.G);
        int i5 = dt4Var.e;
        int i6 = 1;
        mediaFormat.setInteger("is-autoselect", (i5 & 4) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-default", (i5 & 1) != 0 ? 1 : 0);
        mediaFormat.setInteger("is-forced-subtitle", (i5 & 2) != 0 ? 1 : 0);
        mediaFormat.setInteger("encoder-delay", dt4Var.R);
        mediaFormat.setInteger("encoder-padding", dt4Var.S);
        float f2 = dt4Var.I;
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
        String str4 = dt4Var.a;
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
            ct4 ct4Var = new ct4();
            ct4Var.s = sm7.n("video/avc");
            dt4 dt4Var = new dt4(ct4Var);
            if (dt4Var.t != null) {
                oh9 g = rt6.g(dt4Var, z, false);
                for (int i = 0; i < g.d; i++) {
                    if (((it6) g.get(i)).d != null && (videoCapabilities = ((it6) g.get(i)).d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                        aw1.n();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(1280, 720, 60);
                        for (int i2 = 0; i2 < supportedPerformancePoints.size(); i2++) {
                            if (ji6.e(supportedPerformancePoints.get(i2)).covers(performancePoint)) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (ot6 unused) {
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
        xl9 xl9Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        yl9 yl9Var = new yl9(resources, theme);
        synchronized (zl9.c) {
            SparseArray sparseArray = (SparseArray) zl9.b.get(yl9Var);
            colorStateList = null;
            if (sparseArray != null && sparseArray.size() > 0 && (xl9Var = (xl9) sparseArray.get(i)) != null) {
                if (xl9Var.b.equals(resources.getConfiguration())) {
                    int i2 = xl9Var.c;
                    if (theme == null) {
                        if (i2 != 0) {
                        }
                        colorStateList2 = xl9Var.a;
                    }
                }
                sparseArray.remove(i);
            }
            colorStateList2 = null;
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = zl9.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateList = qo2.a(resources, resources.getXml(i), theme);
            } catch (Exception e) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            }
        }
        if (colorStateList == null) {
            return resources.getColorStateList(i, theme);
        }
        zl9.a(yl9Var, i, colorStateList, theme);
        return colorStateList;
    }

    public static oh9 h(n10 n10Var) {
        bv5 p = dv5.p();
        b5f it = q10.h.keySet().iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int intValue = num.intValue();
            if (Build.VERSION.SDK_INT >= t7f.u(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), n10Var.b())) {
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
        return Build.VERSION.SDK_INT >= 28 ? sp.i(context) : new xk0(new Handler(context.getMainLooper()), (byte) 2);
    }

    public static int l(int i, int i2, n10 n10Var) {
        for (int i3 = 10; i3 > 0; i3--) {
            int v = t7f.v(i3);
            if (v != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(v).build(), n10Var.b())) {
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
        if (pvh.a(context).getBoolean("proxy_notification_initialized", false)) {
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
                    SharedPreferences.Editor edit = pvh.a(context).edit();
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

    public static void r(MediaFormat mediaFormat, wn2 wn2Var) {
        if (wn2Var != null) {
            s(mediaFormat, "color-transfer", wn2Var.c);
            s(mediaFormat, "color-standard", wn2Var.a);
            s(mediaFormat, "color-range", wn2Var.b);
            byte[] bArr = wn2Var.d;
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
        if (muh.b(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (muh.b(context, str) == 0) {
                return str;
            }
        }
        fn4.g(ss6.o("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
        return null;
    }

    public static Insets u(int i, int i2, int i3, int i4) {
        return Insets.of(i, i2, i3, i4);
    }

    public static void v(View view, og2 og2Var) {
        view.getViewTreeObserver().registerFrameCommitCallback(og2Var);
    }

    public static void w(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i) {
        if ((i & 2) == 0) {
            if ((i & 4) == 0) {
                ji6.l("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
                return;
            }
        } else if ((i & 4) != 0) {
            ji6.l("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            hx5.g(context, broadcastReceiver, intentFilter, i);
            return;
        }
        if (i2 >= 26) {
            k20.h(context, broadcastReceiver, intentFilter, i);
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
