// default package

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.AutoMessageHeardReceiver;
import org.telegram.messenger.CopyCodeReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.NotificationCallbackReceiver;
import org.telegram.messenger.NotificationDismissReceiver;
import org.telegram.messenger.NotificationImageProvider;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.OpenChatReceiver;
import org.telegram.messenger.PopupReplyReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class is7 extends ih0 implements fq7 {
    public static String n0;
    public static or7 p0;
    public static NotificationManager q0;
    public static AudioManager s0;
    public static volatile is7[] t0;
    public static final Object[] u0;
    public static final xj6 v0;
    public final ArrayList H;
    public final xj6 I;
    public long J;
    public long K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public int P;
    public boolean Q;
    public int R;
    public long S;
    public Boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public final wr7 Y;
    public final PowerManager.WakeLock Z;
    public final ArrayList a;
    public long a0;
    public final ArrayList b;
    public SoundPool b0;
    public final xj6 c;
    public int c0;
    public final xj6 d;
    public int d0;
    public final xj6 e;
    public boolean e0;
    public final xj6 f;
    public boolean f0;
    public final AlarmManager g0;
    public final xj6 h;
    public final int h0;
    public final String i0;
    public final wna j0;
    public final c50 k0;
    public final char[] l0;
    public final wr7 m0;
    public final xj6 n;
    public final xj6 r;
    public final HashSet s;
    public final ArrayList w;
    public ArrayList x;
    public final HashSet y;
    public static final kp3 o0 = new kp3("notificationsQueue");
    public static final long r0 = pth.E(1);

    static {
        p0 = null;
        q0 = null;
        if (Build.VERSION.SDK_INT >= 26 && a.b != null) {
            p0 = new or7(a.b);
            q0 = (NotificationManager) a.b.getSystemService("notification");
            c();
        }
        s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        t0 = new is7[4];
        u0 = new Object[4];
        for (int i = 0; i < 4; i++) {
            u0[i] = new Object();
        }
        v0 = new xj6();
    }

    public is7(int i) {
        super(i);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new xj6();
        this.d = new xj6();
        this.e = new xj6();
        this.f = new xj6();
        this.h = new xj6();
        this.n = new xj6();
        this.r = new xj6();
        this.s = new HashSet();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new HashSet();
        this.H = new ArrayList();
        this.I = new xj6();
        this.J = 0L;
        this.K = 0L;
        this.L = 5000;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = 0;
        this.R = -1;
        this.j0 = new wna();
        this.l0 = new char[]{10252, 10338, 10385, 10280, 10277, 10286, 10321};
        this.m0 = new wr7(this, (byte) 11);
        this.h0 = this.currentAccount + 1;
        StringBuilder sb = new StringBuilder("messages");
        int i2 = this.currentAccount;
        sb.append(i2 == 0 ? "" : Integer.valueOf(i2));
        this.i0 = sb.toString();
        SharedPreferences d = getAccountInstance().d();
        this.Q = d.getBoolean("EnableInChatSound", true);
        this.V = d.getBoolean("badgeNumber", true);
        this.W = d.getBoolean("badgeNumberMuted", false);
        this.X = d.getBoolean("badgeNumberMessages", true);
        p0 = new or7(a.b);
        q0 = (NotificationManager) a.b.getSystemService("notification");
        try {
            s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            this.g0 = (AlarmManager) a.b.getSystemService("alarm");
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) a.b.getSystemService("power")).newWakeLock(1, "telegram:notification_delay_lock");
            this.Z = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        } catch (Exception e3) {
            xc4.g(e3, true);
        }
        this.Y = new wr7(this, (byte) 12);
        this.k0 = new c50(this.currentAccount);
        pm.h3(new wr7(this, (byte) 13));
    }

    public static boolean B(n57 n57Var) {
        b9c b9cVar;
        a9c a9cVar = n57Var.k;
        ylc ylcVar = a9cVar.peer_id;
        return (ylcVar != null && ylcVar.chat_id == 0 && ylcVar.channel_id == 0 && ((b9cVar = a9cVar.action) == null || (b9cVar instanceof eac))) || n57Var.J;
    }

    public static Bitmap I(ArrayList arrayList) {
        int i;
        Bitmap bitmap;
        Paint paint;
        boolean z;
        float f;
        float size;
        float size2;
        float f2;
        float f3;
        float f4;
        float f5;
        Object obj;
        ArrayList arrayList2 = arrayList;
        if (Build.VERSION.SDK_INT < 28 || arrayList2.size() == 0) {
            return null;
        }
        int M = pm.M(64.0f);
        Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Matrix matrix = new Matrix();
        Paint paint2 = new Paint(3);
        boolean z2 = true;
        Paint paint3 = new Paint(1);
        Rect rect = new Rect();
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        float f6 = arrayList2.size() == 1 ? 1.0f : arrayList2.size() == 2 ? 0.65f : 0.5f;
        int i2 = 0;
        TextPaint textPaint = null;
        while (i2 < arrayList2.size()) {
            float f7 = M;
            float f8 = (1.0f - f6) * f7;
            try {
                size = (f8 / arrayList2.size()) * ((arrayList2.size() - 1) - i2);
                size2 = i2 * (f8 / arrayList2.size());
                f2 = f7 * f6;
                f3 = f2 / 2.0f;
                i = M;
                f4 = size + f3;
                bitmap = createBitmap;
                f5 = size2 + f3;
                f = f6;
                try {
                    canvas.drawCircle(f4, f5, pm.M(2.0f) + f3, paint3);
                    obj = arrayList2.get(i2);
                    paint = paint3;
                } catch (Throwable unused) {
                    paint = paint3;
                }
            } catch (Throwable unused2) {
                i = M;
                bitmap = createBitmap;
                paint = paint3;
                z = z2;
                f = f6;
            }
            if (obj instanceof File) {
                String absolutePath = ((File) arrayList2.get(i2)).getAbsolutePath();
                BitmapFactory.Options options = new BitmapFactory.Options();
                z = true;
                try {
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(absolutePath, options);
                    int i3 = (int) f2;
                    options.inSampleSize = s5b.d(options, i3, i3);
                    options.inJustDecodeBounds = false;
                    options.inDither = true;
                    Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(decodeFile, tileMode, tileMode);
                    matrix.reset();
                    matrix.postScale(f2 / decodeFile.getWidth(), f2 / decodeFile.getHeight());
                    matrix.postTranslate(size, size2);
                    bitmapShader.setLocalMatrix(matrix);
                    paint2.setShader(bitmapShader);
                    canvas.drawCircle(f4, f5, f3, paint2);
                    decodeFile.recycle();
                    z = true;
                } catch (Throwable unused3) {
                }
                i2++;
                z2 = z;
                M = i;
                createBitmap = bitmap;
                f6 = f;
                paint3 = paint;
                arrayList2 = arrayList;
            } else {
                if (obj instanceof w8d) {
                    w8d w8dVar = (w8d) obj;
                    paint2.setShader(new LinearGradient(size, size2, size, size2 + f2, new int[]{eve.v0(null, eve.j8[md0.d(w8dVar.id)], false), eve.v0(null, eve.k8[md0.d(w8dVar.id)], false)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                    canvas.drawCircle(f4, f5, f3, paint2);
                    if (textPaint == null) {
                        z = true;
                        TextPaint textPaint2 = new TextPaint(1);
                        try {
                            textPaint2.setTypeface(pm.o());
                            textPaint2.setTextSize(f7 * 0.25f);
                            textPaint2.setColor(-1);
                            textPaint = textPaint2;
                        } catch (Throwable unused4) {
                            textPaint = textPaint2;
                        }
                    } else {
                        z = true;
                    }
                    StringBuilder sb = new StringBuilder();
                    md0.a(w8dVar.first_name, w8dVar.last_name, null, sb);
                    String sb2 = sb.toString();
                    textPaint.getTextBounds(sb2, 0, sb2.length(), rect);
                    canvas.drawText(sb2, (f4 - (rect.width() / 2.0f)) - rect.left, (f5 - (rect.height() / 2.0f)) - rect.top, textPaint);
                    i2++;
                    z2 = z;
                    M = i;
                    createBitmap = bitmap;
                    f6 = f;
                    paint3 = paint;
                    arrayList2 = arrayList;
                }
                z = true;
                i2++;
                z2 = z;
                M = i;
                createBitmap = bitmap;
                f6 = f;
                paint3 = paint;
                arrayList2 = arrayList;
            }
        }
        return createBitmap;
    }

    public static void J(TLObject tLObject, cu3 cu3Var) {
        if (tLObject == null || Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            int M = pm.M(64.0f);
            Bitmap createBitmap = Bitmap.createBitmap(M, M, Bitmap.Config.ARGB_8888);
            md0 md0Var = new md0((ave) null);
            md0Var.q(tLObject);
            md0Var.setBounds(0, 0, M, M);
            md0Var.draw(new Canvas(createBitmap));
            cu3Var.c = IconCompat.c(createBitmap);
        } catch (Throwable unused) {
        }
    }

    public static void K(long j, File file, cu3 cu3Var) {
        if (j == 489001) {
            cu3Var.c = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
        } else {
            if (file == null || Build.VERSION.SDK_INT < 28) {
                return;
            }
            try {
                cu3Var.c = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), new as7()));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r0 == 2) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(ArrayList arrayList, n57 n57Var, long j, boolean z, SharedPreferences sharedPreferences) {
        int i;
        if (n57Var.J) {
            return 0;
        }
        if (!pth.B(j)) {
            if (tm6.z("custom_", j, sharedPreferences, false)) {
                i = sharedPreferences.getInt("popup_" + j, 0);
            } else {
                i = 0;
            }
            if (i == 0) {
                if (z) {
                    i = sharedPreferences.getInt("popupChannel", 0);
                } else {
                    i = sharedPreferences.getInt(pth.y(j) ? "popupGroup" : "popupAll", 0);
                }
            } else if (i == 1) {
                i = 3;
            }
            if (i != 0 && n57Var.k.peer_id.channel_id != 0 && !n57Var.N4()) {
                i = 0;
            }
            if (i != 0) {
                arrayList.add(0, n57Var);
            }
            return i;
        }
        i = 0;
        if (i != 0) {
            i = 0;
        }
        if (i != 0) {
        }
        return i;
    }

    public static void b0(Notification notification, wq7 wq7Var, boolean z) {
        if (z) {
            wq7Var.y = n0;
        } else {
            wq7Var.y = notification.getChannelId();
        }
    }

    public static void c() {
        String str;
        SharedPreferences sharedPreferences;
        if (Build.VERSION.SDK_INT >= 26) {
            String str2 = n0;
            if (str2 == null) {
                sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                str = sharedPreferences.getString("OtherKey", "Other3");
                n0 = str;
            } else {
                str = str2;
                sharedPreferences = null;
            }
            NotificationChannel notificationChannel = q0.getNotificationChannel(str);
            if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                try {
                    q0.deleteNotificationChannel(n0);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                n0 = null;
                notificationChannel = null;
            }
            if (n0 == null) {
                if (sharedPreferences == null) {
                    sharedPreferences = a.b.getSharedPreferences("Notifications", 0);
                }
                n0 = "Other" + Utilities.b.nextLong();
                sharedPreferences.edit().putString("OtherKey", n0).commit();
            }
            String M0 = md6.M0(2131748831, null);
            if (notificationChannel != null && !TextUtils.equals(notificationChannel.getName(), M0)) {
                notificationChannel.setName(M0);
                try {
                    q0.createNotificationChannel(notificationChannel);
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            }
            if (notificationChannel == null) {
                ol.g();
                NotificationChannel notificationChannel2 = new NotificationChannel(n0, M0, 3);
                notificationChannel2.enableLights(false);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setSound(null, null);
                try {
                    q0.createNotificationChannel(notificationChannel2);
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
            }
        }
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(32);
        if (indexOf >= 0) {
            return str.substring(0, indexOf).concat(str.endsWith("…") ? "…" : "");
        }
        return str;
    }

    public static boolean g0() {
        return Build.VERSION.SDK_INT < 29 || !yda.l0;
    }

    public static HashMap k() {
        HashMap hashMap = new HashMap();
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                for (StatusBarNotification statusBarNotification : q0.getActiveNotifications()) {
                    if ((statusBarNotification.getNotification().flags & TLObject.FLAG_12) != 0) {
                        hashMap.put(Integer.valueOf(statusBarNotification.getId()), statusBarNotification.getNotification().getShortcutId());
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return hashMap;
            }
        }
        return hashMap;
    }

    public static String l(int i) {
        return i == 0 ? "EnableGroup2" : i == 1 ? "EnableAll2" : "EnableChannel2";
    }

    public static String m(n57 n57Var, String str) {
        a9c a9cVar = n57Var.k;
        rac racVar = (rac) a9cVar.action;
        boolean C = hif.C(n57.E0(a9cVar));
        if (C && !TextUtils.isEmpty(racVar.onramp_provider_name)) {
            return md6.a0(null, null, 2131747569, c.y(racVar.amount, false), y33.d(racVar.onramp_provider_name, Locale.getDefault()));
        }
        boolean z = (racVar.comment_encrypted || TextUtils.isEmpty(racVar.comment)) ? false : true;
        return md6.a0(null, null, C ? z ? 2131747567 : 2131747568 : z ? 2131747570 : 2131747571, str, c.y(racVar.amount, false), racVar.comment);
    }

    public static xhc n(SharedPreferences sharedPreferences, String str, String str2, String str3) {
        long j = sharedPreferences.getLong(str2, 0L);
        String string = sharedPreferences.getString(str3, "NoSound");
        if (j != 0) {
            bic bicVar = new bic();
            bicVar.id = j;
            return bicVar;
        }
        if (string == null) {
            return new yhc();
        }
        if (string.equalsIgnoreCase("NoSound")) {
            return new aic();
        }
        zhc zhcVar = new zhc();
        zhcVar.title = sharedPreferences.getString(str, null);
        zhcVar.data = string;
        return zhcVar;
    }

    public static is7 o(int i) {
        is7 is7Var;
        is7 is7Var2 = t0[i];
        if (is7Var2 != null) {
            return is7Var2;
        }
        synchronized (u0[i]) {
            is7Var = t0[i];
            if (is7Var == null) {
                is7[] is7VarArr = t0;
                is7 is7Var3 = new is7(i);
                is7VarArr[i] = is7Var3;
                is7Var = is7Var3;
            }
        }
        return is7Var;
    }

    public static HashMap q() {
        HashMap hashMap = new HashMap();
        try {
            List l = fia.l(a.b, 10);
            for (int i = 0; i < l.size(); i++) {
                aia aiaVar = (aia) l.get(i);
                PersistableBundle persistableBundle = aiaVar.n;
                if (persistableBundle != null && persistableBundle.containsKey("contentHash")) {
                    hashMap.put(aiaVar.b, Integer.valueOf(persistableBundle.getInt("contentHash")));
                }
            }
            return hashMap;
        } catch (Exception e) {
            xc4.g(e, true);
            return hashMap;
        }
    }

    public static String r(long j, long j2, boolean z) {
        String valueOf;
        if (z) {
            if (j2 == 0) {
                return String.valueOf(j);
            }
            Locale locale = Locale.US;
            return j + "_" + j2;
        }
        long j3 = (j2 << 12) + j;
        xj6 xj6Var = v0;
        int h = xj6Var.h(j3);
        if (h >= 0) {
            return (String) xj6Var.n(h);
        }
        if (j2 != 0) {
            Locale locale2 = Locale.US;
            valueOf = j + "_" + j2;
        } else {
            valueOf = String.valueOf(j);
        }
        xj6Var.k(j3, valueOf);
        return valueOf;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0016, code lost:
    
        if (r3.booleanValue() != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (r1.megagroup == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(long j, Boolean bool, boolean z, boolean z2) {
        int i;
        if (z) {
            i = 4;
        } else if (z2) {
            i = 5;
        } else if (!pth.y(j)) {
            i = 1;
        } else if (bool == null) {
            jlb O0 = getMessagesController().O0(Long.valueOf(-j));
            if (lc2.T(O0)) {
            }
            i = 0;
        }
        return y(i);
    }

    public final void C() {
        PowerManager.WakeLock wakeLock = this.Z;
        p0.b(this.currentAccount, "wallet_tonconnect");
        this.J = 0L;
        this.K = 0L;
        this.M = 0;
        this.N = 0;
        this.a.clear();
        this.c.b();
        this.d.b();
        this.f.b();
        this.h.b();
        this.n.b();
        this.y.clear();
        this.b.clear();
        this.O = false;
        this.R = 0;
        try {
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        j();
        X(v());
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        edit.clear();
        edit.commit();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                q0.deleteNotificationChannelGroup("channels" + this.currentAccount);
                q0.deleteNotificationChannelGroup("groups" + this.currentAccount);
                q0.deleteNotificationChannelGroup("private" + this.currentAccount);
                q0.deleteNotificationChannelGroup("stories" + this.currentAccount);
                q0.deleteNotificationChannelGroup("other" + this.currentAccount);
                String str = this.currentAccount + "channel";
                List<NotificationChannel> notificationChannels = q0.getNotificationChannels();
                int size = notificationChannels.size();
                for (int i = 0; i < size; i++) {
                    String id = ig7.e(notificationChannels.get(i)).getId();
                    if (id.startsWith(str)) {
                        try {
                            q0.deleteNotificationChannel(id);
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                        if (i21.a) {
                            xc4.b("delete channel cleanup " + id);
                        }
                    }
                }
            } catch (Throwable th) {
                xc4.g(th, true);
            }
        }
    }

    public final void D() {
        try {
            SharedPreferences d = getAccountInstance().d();
            Map<String, ?> all = d.getAll();
            SharedPreferences.Editor edit = d.edit();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                if (key.startsWith("org.telegram.key")) {
                    if (!key.endsWith("_s")) {
                        String str = (String) entry.getValue();
                        q0.deleteNotificationChannel(str);
                        if (i21.a) {
                            xc4.b("delete all channel " + str);
                        }
                    }
                    edit.remove(key);
                }
            }
            edit.commit();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void F(ArrayList arrayList, xj6 xj6Var, ArrayList arrayList2, Collection collection) {
        long j;
        boolean z;
        long j2;
        boolean A;
        cec cecVar;
        long j3;
        a9c a9cVar;
        long j4;
        a9c a9cVar2;
        SparseArray sparseArray;
        n57 n57Var;
        long j5;
        boolean z2;
        SparseArray sparseArray2;
        this.f.b();
        this.a.clear();
        this.c.b();
        this.H.clear();
        this.I.b();
        this.M = 0;
        this.N = 0;
        getAccountInstance().d();
        xj6 xj6Var2 = new xj6();
        for (int i = 0; i < arrayList.size(); i++) {
            a9c a9cVar3 = (a9c) arrayList.get(i);
            if (a9cVar3 != null && ((cecVar = a9cVar3.fwd_from) == null || !cecVar.imported)) {
                b9c b9cVar = a9cVar3.action;
                if (!(b9cVar instanceof zbc) && (!a9cVar3.silent || (!(b9cVar instanceof cac) && !(b9cVar instanceof TLRPC.TL_messageActionUserJoined)))) {
                    long j6 = a9cVar3.peer_id.channel_id;
                    long j7 = j6 != 0 ? -j6 : 0L;
                    SparseArray sparseArray3 = (SparseArray) this.c.f(j7);
                    if (sparseArray3 == null || sparseArray3.indexOfKey(a9cVar3.id) < 0) {
                        n57 n57Var2 = new n57(this.currentAccount, a9cVar3, false, false);
                        if (B(n57Var2)) {
                            this.N++;
                        }
                        long E0 = n57.E0(n57Var2.k);
                        long j22 = n57.j2(this.currentAccount, n57Var2.k, getMessagesController().A2(n57Var2), false);
                        if (n57Var2.k.mentioned) {
                            a9cVar = a9cVar3;
                            j4 = n57Var2.d1();
                            j3 = j7;
                        } else {
                            j3 = j7;
                            a9cVar = a9cVar3;
                            j4 = E0;
                        }
                        int h = xj6Var2.h(j4);
                        if (h < 0 || j22 != 0) {
                            int p = p(j4, j22);
                            if (p == -1) {
                                a9cVar2 = a9cVar;
                                sparseArray = sparseArray3;
                                j5 = j3;
                                z2 = A(j4, null, n57Var2.I, n57Var2.J);
                                n57Var = n57Var2;
                            } else {
                                a9cVar2 = a9cVar;
                                sparseArray = sparseArray3;
                                n57Var = n57Var2;
                                j5 = j3;
                                z2 = p != 2;
                            }
                            xj6Var2.k(j4, Boolean.valueOf(z2));
                        } else {
                            z2 = ((Boolean) xj6Var2.n(h)).booleanValue();
                            a9cVar2 = a9cVar;
                            sparseArray = sparseArray3;
                            n57Var = n57Var2;
                            j5 = j3;
                        }
                        if (z2 && (j4 != this.J || !a.w)) {
                            if (sparseArray == null) {
                                sparseArray2 = new SparseArray();
                                this.c.k(j5, sparseArray2);
                            } else {
                                sparseArray2 = sparseArray;
                            }
                            sparseArray2.put(a9cVar2.id, n57Var);
                            b(n57Var);
                            if (E0 != j4) {
                                Integer num = (Integer) this.r.f(E0);
                                this.r.k(E0, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                            }
                        }
                    }
                }
            }
        }
        long j8 = 0;
        int i2 = 0;
        while (i2 < xj6Var.m()) {
            long j9 = xj6Var.j(i2);
            int h2 = xj6Var2.h(j9);
            if (h2 >= 0) {
                A = ((Boolean) xj6Var2.n(h2)).booleanValue();
            } else {
                int p2 = p(j9, j8);
                A = p2 == -1 ? A(j9, null, false, false) : p2 != 2;
                xj6Var2.k(j9, Boolean.valueOf(A));
            }
            if (A) {
                Integer num2 = (Integer) xj6Var.n(i2);
                int intValue = num2.intValue();
                this.f.k(j9, num2);
                if (!getMessagesController().r2(j9)) {
                    boolean z22 = getMessagesController().z2(j9);
                    int i3 = this.M;
                    if (z22) {
                        this.M = i3 + (intValue > 0 ? 1 : 0);
                    } else {
                        this.M = i3 + intValue;
                    }
                }
            }
            i2++;
            j8 = 0;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            n57 n57Var3 = (n57) arrayList2.get(i4);
            int j1 = n57Var3.j1();
            if (this.c.h(j1) < 0) {
                if (B(n57Var3)) {
                    this.N++;
                }
                long E02 = n57.E0(n57Var3.k);
                long j23 = n57.j2(this.currentAccount, n57Var3.k, getMessagesController().A2(n57Var3), false);
                a9c a9cVar4 = n57Var3.k;
                long j10 = a9cVar4.random_id;
                long d1 = a9cVar4.mentioned ? n57Var3.d1() : E02;
                int h3 = xj6Var2.h(d1);
                if (h3 < 0 || j23 != 0) {
                    int p3 = p(d1, j23);
                    if (p3 == -1) {
                        j = d1;
                        z = A(j, null, n57Var3.I, n57Var3.J);
                    } else {
                        j = d1;
                        z = p3 != 2;
                    }
                    xj6Var2.k(j, Boolean.valueOf(z));
                } else {
                    long j11 = d1;
                    z = ((Boolean) xj6Var2.n(h3)).booleanValue();
                    j = j11;
                }
                if (z && (j != this.J || !a.w)) {
                    if (j1 != 0) {
                        boolean z3 = n57Var3.J;
                        a9c a9cVar5 = n57Var3.k;
                        if (z3) {
                            j2 = n57.E0(a9cVar5);
                        } else {
                            long j12 = a9cVar5.peer_id.channel_id;
                            j2 = j12 != 0 ? -j12 : 0L;
                        }
                        SparseArray sparseArray4 = (SparseArray) this.c.f(j2);
                        if (sparseArray4 == null) {
                            sparseArray4 = new SparseArray();
                            this.c.k(j2, sparseArray4);
                        }
                        sparseArray4.put(j1, n57Var3);
                    } else if (j10 != 0) {
                        this.d.k(j10, n57Var3);
                    }
                    b(n57Var3);
                    if (E02 != j) {
                        Integer num3 = (Integer) this.r.f(E02);
                        this.r.k(E02, Integer.valueOf(num3 == null ? 1 : num3.intValue() + 1));
                    }
                    Integer num4 = (Integer) this.f.f(j);
                    int intValue2 = num4 != null ? num4.intValue() + 1 : 1;
                    if (!getMessagesController().r2(j)) {
                        if (getMessagesController().z2(j)) {
                            if (num4 != null) {
                                this.M -= num4.intValue() > 0 ? 1 : 0;
                            }
                            this.M += intValue2 > 0 ? 1 : 0;
                        } else {
                            if (num4 != null) {
                                this.M -= num4.intValue();
                            }
                            this.M += intValue2;
                        }
                    }
                    this.f.k(j, Integer.valueOf(intValue2));
                }
            }
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                hs7 hs7Var = (hs7) it.next();
                long j13 = hs7Var.a;
                hs7 hs7Var2 = (hs7) this.I.f(j13);
                if (hs7Var2 != null) {
                    hs7Var2.c.putAll(hs7Var.c);
                } else {
                    this.H.add(hs7Var);
                    this.I.k(j13, hs7Var);
                }
            }
            Collections.sort(this.H, Comparator$-CC.comparingLong(new pf((byte) 3)));
        }
        pm.h3(new cs7(this, this.f.m(), (byte) 4));
        e0(SystemClock.elapsedRealtime() / 1000 < 60);
        if (this.V) {
            X(v());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02cc, code lost:
    
        if (is7.s0.getRingerMode() == 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_messageActionUserJoined) == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0266  */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        int i;
        Integer num;
        long j;
        long j2;
        SharedPreferences sharedPreferences;
        boolean z4;
        long j3;
        long j4;
        n57 n57Var;
        int i2;
        boolean z5;
        long j5;
        n57 n57Var2;
        SharedPreferences sharedPreferences2;
        long j6;
        long j7;
        long j8;
        long j9;
        String str;
        SharedPreferences sharedPreferences3;
        SparseArray sparseArray;
        long j10;
        boolean z6;
        is7 is7Var;
        int i3;
        SparseArray sparseArray2;
        long j11;
        n57 n57Var3;
        is7 is7Var2 = this;
        ArrayList arrayList3 = arrayList;
        xj6 xj6Var = new xj6();
        SharedPreferences d = is7Var2.getAccountInstance().d();
        boolean z7 = d.getBoolean("PinnedMessages", true);
        int i4 = 0;
        boolean z8 = false;
        int i5 = 0;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            byte b = 2;
            if (i4 >= arrayList3.size()) {
                break;
            }
            n57 n57Var4 = (n57) arrayList3.get(i4);
            if (n57Var4.k != null) {
                if (!n57Var4.M3()) {
                    a9c a9cVar = n57Var4.k;
                    b9c b9cVar = a9cVar.action;
                    if (!(b9cVar instanceof zbc)) {
                        if (a9cVar.silent) {
                            if (!(b9cVar instanceof cac)) {
                            }
                        }
                    }
                }
                if (i21.a) {
                    xc4.b("skipped message because 1");
                }
                i2 = i4;
                z5 = z8;
                sharedPreferences2 = d;
                is7Var = is7Var2;
                sharedPreferences3 = sharedPreferences2;
                z8 = z5;
                i4 = i2 + 1;
                is7Var2 = is7Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (!n57.R4(n57Var4)) {
                if (n57Var4.K) {
                    long currentTimeMillis = n57Var4.k == null ? System.currentTimeMillis() : r5.date * 1000;
                    long E0 = n57.E0(n57Var4.k);
                    int j1 = n57Var4.j1();
                    hs7 hs7Var = (hs7) is7Var2.I.f(E0);
                    byte b2 = 15;
                    if (hs7Var != null) {
                        hs7Var.c.put(Integer.valueOf(j1), new Pair(Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis + 86400000)));
                        boolean z12 = hs7Var.d;
                        boolean z13 = n57Var4.M;
                        if (z12 != z13) {
                            hs7Var.d = z13;
                            z11 = true;
                        }
                        hs7Var.e = hs7Var.a();
                        hg7 messagesStorage = is7Var2.getMessagesStorage();
                        messagesStorage.a.b(new kd7(messagesStorage, hs7Var, b2));
                        z9 = true;
                    } else {
                        hs7 hs7Var2 = new hs7(n57Var4.b, E0, j1, currentTimeMillis, currentTimeMillis + 86400000);
                        hs7Var2.d = n57Var4.M;
                        is7Var2.H.add(hs7Var2);
                        is7Var2.I.k(E0, hs7Var2);
                        hg7 messagesStorage2 = is7Var2.getMessagesStorage();
                        messagesStorage2.a.b(new kd7(messagesStorage2, hs7Var2, b2));
                        z8 = true;
                        z11 = true;
                    }
                    Collections.sort(is7Var2.H, Comparator$-CC.comparingLong(new pf(b)));
                    is7Var = is7Var2;
                    i2 = i4;
                    sharedPreferences3 = d;
                } else {
                    if (n57Var4.O) {
                        a9c a9cVar2 = n57Var4.k;
                        if (a9cVar2 != null) {
                            int i6 = a9cVar2.id;
                            long j12 = a9cVar2.date + 60;
                            long currentTime = ConnectionsManager.getInstance(is7Var2.currentAccount).getCurrentTime();
                            if (currentTime <= j12) {
                                pm.i3(new cs7(is7Var2, i6, (byte) 6), (j12 - currentTime) * 1000);
                            }
                        }
                        i2 = i4;
                        z5 = z8;
                        sharedPreferences2 = d;
                        is7Var = is7Var2;
                        sharedPreferences3 = sharedPreferences2;
                        z8 = z5;
                    }
                    int j13 = n57Var4.j1();
                    if (n57Var4.w3()) {
                        j = 0;
                        j2 = n57Var4.k.random_id;
                    } else {
                        j = 0;
                        j2 = 0;
                    }
                    long E02 = n57.E0(n57Var4.k);
                    if (n57Var4.w3()) {
                        z4 = n57Var4.f;
                        sharedPreferences = d;
                    } else if (pth.y(E02)) {
                        sharedPreferences = d;
                        jlb O0 = is7Var2.getMessagesController().O0(Long.valueOf(-E02));
                        z4 = lc2.T(O0) && !O0.megagroup;
                    } else {
                        sharedPreferences = d;
                        z4 = false;
                    }
                    boolean z14 = n57Var4.J;
                    a9c a9cVar3 = n57Var4.k;
                    if (z14) {
                        j3 = j2;
                        j4 = n57.E0(a9cVar3);
                    } else {
                        j3 = j2;
                        long j14 = a9cVar3.peer_id.channel_id;
                        j4 = j14 != j ? -j14 : j;
                    }
                    SparseArray sparseArray3 = (SparseArray) is7Var2.c.f(j4);
                    n57 n57Var5 = sparseArray3 != null ? (n57) sparseArray3.get(j13) : null;
                    if (n57Var5 == null) {
                        n57Var = n57Var5;
                        i2 = i4;
                        long j15 = n57Var4.k.random_id;
                        if (j15 != j) {
                            n57Var2 = (n57) is7Var2.d.f(j15);
                            if (n57Var2 != null) {
                                z5 = z8;
                                j5 = E02;
                                is7Var2.d.l(n57Var4.k.random_id);
                            } else {
                                z5 = z8;
                                j5 = E02;
                            }
                            byte b3 = 10;
                            if (n57Var2 == null) {
                                if (n57Var2.w3()) {
                                    if (sparseArray3 == null) {
                                        sparseArray3 = new SparseArray();
                                        is7Var2.c.k(j4, sparseArray3);
                                    }
                                    sparseArray3.put(j13, n57Var4);
                                    int indexOf = is7Var2.a.indexOf(n57Var2);
                                    if (indexOf >= 0) {
                                        is7Var2.a.set(indexOf, n57Var4);
                                        j11 = j4;
                                        n57Var3 = n57Var4;
                                        i5 = a(arrayList2, n57Var3, j5, z4, sharedPreferences);
                                    } else {
                                        j11 = j4;
                                        n57Var3 = n57Var4;
                                    }
                                    if (z) {
                                        boolean z15 = n57Var3.i;
                                        if (z15) {
                                            hg7 messagesStorage3 = is7Var2.getMessagesStorage();
                                            messagesStorage3.a.b(new he2(messagesStorage3, n57Var3, b3));
                                        }
                                        z9 = z15;
                                    }
                                } else {
                                    j11 = j4;
                                }
                                if (i21.a) {
                                    xc4.b("skipped message because old message with same dialog and message ids exist: did=" + j11 + ", mid=" + j13);
                                }
                                is7Var = is7Var2;
                                sharedPreferences3 = sharedPreferences;
                                z8 = z5;
                            } else {
                                long j16 = j4;
                                if (!z9) {
                                    if (z && !n57Var4.O) {
                                        hg7 messagesStorage4 = is7Var2.getMessagesStorage();
                                        messagesStorage4.a.b(new he2(messagesStorage4, n57Var4, b3));
                                    }
                                    long j22 = n57.j2(is7Var2.currentAccount, n57Var4.k, is7Var2.getMessagesController().A2(n57Var4), false);
                                    if (j5 != is7Var2.J || !a.w || n57Var4.J || n57Var4.O) {
                                        sharedPreferences2 = sharedPreferences;
                                        long j17 = j5;
                                        a9c a9cVar4 = n57Var4.k;
                                        if (!a9cVar4.mentioned) {
                                            j6 = j16;
                                            j7 = j17;
                                        } else if (z7 || !(a9cVar4.action instanceof mbc)) {
                                            j6 = j16;
                                            j7 = n57Var4.d1();
                                        } else {
                                            if (i21.a) {
                                                xc4.b("skipped message because message is mention of pinned");
                                            }
                                            is7Var = is7Var2;
                                            sharedPreferences3 = sharedPreferences2;
                                            z8 = z5;
                                        }
                                        if (B(n57Var4)) {
                                            is7Var2.N++;
                                        }
                                        int h = xj6Var.h(j7);
                                        if (h < 0 || j22 != j) {
                                            int p = is7Var2.p(j7, j22);
                                            if (p == -1) {
                                                j8 = j22;
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                j9 = j7;
                                                boolean A = A(j9, Boolean.valueOf(z4), n57Var4.I, n57Var4.J);
                                                if (i21.a) {
                                                    xc4.b("NotificationsController: process new messages, isGlobalNotificationsEnabled(" + j9 + ", " + z4 + ", " + n57Var4.I + ", " + n57Var4.J + ") = " + A);
                                                }
                                                str = ", ";
                                                z6 = A;
                                            } else {
                                                j8 = j22;
                                                j9 = j7;
                                                str = ", ";
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                z6 = p != 2;
                                            }
                                            xj6Var.k(j9, Boolean.valueOf(z6));
                                        } else {
                                            z6 = ((Boolean) xj6Var.n(h)).booleanValue();
                                            j8 = j22;
                                            j9 = j7;
                                            str = ", ";
                                            sharedPreferences3 = sharedPreferences2;
                                            sparseArray = sparseArray3;
                                            j10 = j6;
                                        }
                                        if (i21.a) {
                                            xc4.b("NotificationsController: process new messages, value is " + z6 + " (" + j9 + str + z4 + str + n57Var4.I + str + n57Var4.J + ")");
                                        }
                                        is7Var = this;
                                        if (z6) {
                                            if (!z) {
                                                long j18 = j9;
                                                i5 = a(arrayList2, n57Var4, j18, z4, sharedPreferences3);
                                                j9 = j18;
                                            }
                                            if (!z10) {
                                                z10 = n57Var4.k.from_scheduled;
                                            }
                                            is7Var.b.add(n57Var4);
                                            is7Var.b(n57Var4);
                                            if (j13 != 0) {
                                                if (sparseArray == null) {
                                                    SparseArray sparseArray4 = new SparseArray();
                                                    is7Var.c.k(j10, sparseArray4);
                                                    sparseArray2 = sparseArray4;
                                                } else {
                                                    sparseArray2 = sparseArray;
                                                }
                                                i3 = j13;
                                                sparseArray2.put(i3, n57Var4);
                                            } else {
                                                i3 = j13;
                                                if (j3 != j) {
                                                    is7Var.d.k(j3, n57Var4);
                                                }
                                            }
                                            if (j17 != j9) {
                                                Integer num2 = (Integer) is7Var.r.f(j17);
                                                is7Var.r.k(j17, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                                            }
                                        } else {
                                            i3 = j13;
                                        }
                                        if (n57Var4.I) {
                                            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                                            sparseBooleanArray.put(i3, true);
                                            is7Var.getMessagesController().N(j9, j8, sparseBooleanArray, true);
                                        }
                                        z8 = true;
                                    } else {
                                        if (!z && is7Var2.Q) {
                                            MediaController x = MediaController.x();
                                            p40 p40Var = x.z1;
                                            if (x.A1 == null && (p40Var == null || !p40Var.g)) {
                                                try {
                                                } catch (Exception e) {
                                                    xc4.g(e, true);
                                                }
                                            }
                                        }
                                        if (i21.a) {
                                            xc4.b("skipped message because chat is already opened (openedDialogId = " + is7Var2.J + ")");
                                        }
                                    }
                                } else if (i21.a) {
                                    xc4.b("skipped message because edited");
                                }
                                sharedPreferences2 = sharedPreferences;
                                is7Var = is7Var2;
                                sharedPreferences3 = sharedPreferences2;
                                z8 = z5;
                            }
                        }
                    } else {
                        n57Var = n57Var5;
                        i2 = i4;
                    }
                    z5 = z8;
                    j5 = E02;
                    n57Var2 = n57Var;
                    byte b32 = 10;
                    if (n57Var2 == null) {
                    }
                }
                i4 = i2 + 1;
                is7Var2 = is7Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (i21.a) {
            }
            i2 = i4;
            z5 = z8;
            sharedPreferences2 = d;
            is7Var = is7Var2;
            sharedPreferences3 = sharedPreferences2;
            z8 = z5;
            i4 = i2 + 1;
            is7Var2 = is7Var;
            d = sharedPreferences3;
            arrayList3 = arrayList;
        }
        is7 is7Var3 = is7Var2;
        boolean z16 = z8;
        byte b4 = 0;
        if (z16) {
            is7Var3.O = z2;
        }
        if (!arrayList2.isEmpty() && !pm.r2(false) && !yda.A) {
            pm.h3(new x65((Object) is7Var3, (Object) arrayList2, i5, (byte) 20));
        }
        if (z || z10) {
            if (z9) {
                if (i21.a) {
                    xc4.b("NotificationsController processNewMessages: edited branch, showOrUpdateNotification " + is7Var3.O);
                }
                is7Var3.b.clear();
                is7Var3.e0(is7Var3.O);
            } else if (z16) {
                if (i21.a) {
                    xc4.b("NotificationsController processNewMessages: added branch");
                }
                n57 n57Var6 = (n57) arrayList.get(0);
                long E03 = n57.E0(n57Var6.k);
                long j23 = n57.j2(is7Var3.currentAccount, n57Var6.k, is7Var3.getMessagesController().z2(E03), false);
                Boolean valueOf = n57Var6.w3() ? Boolean.valueOf(n57Var6.f) : null;
                int i7 = is7Var3.M;
                int p2 = is7Var3.p(E03, j23);
                boolean A2 = p2 == -1 ? is7Var3.A(E03, valueOf, n57Var6.I, n57Var6.J) : p2 != 2;
                Integer num3 = (Integer) is7Var3.f.f(E03);
                if (num3 != null) {
                    z3 = true;
                    i = num3.intValue() + 1;
                } else {
                    z3 = true;
                    i = 1;
                }
                if (is7Var3.O && !A2 && (num = (Integer) is7Var3.r.f(E03)) != null && num.intValue() != 0) {
                    i = num.intValue();
                    A2 = z3;
                }
                if (A2 && !n57Var6.K) {
                    if (!is7Var3.getMessagesController().r2(E03)) {
                        if (is7Var3.getMessagesController().z2(E03)) {
                            int i8 = is7Var3.M - ((num3 == null || num3.intValue() <= 0) ? 0 : z3);
                            is7Var3.M = i8;
                            is7Var3.M = i8 + (i > 0 ? z3 : 0);
                        } else {
                            if (num3 != null) {
                                is7Var3.M -= num3.intValue();
                            }
                            is7Var3.M += i;
                        }
                    }
                    is7Var3.f.k(E03, Integer.valueOf(i));
                }
                boolean z17 = (is7Var3.getMessagesController().z2(E03) && is7Var3.w(E03)) ? z3 : false;
                if (i7 != is7Var3.M || z11 || z17) {
                    is7Var3.b.clear();
                    if (i21.a) {
                        xc4.b("NotificationsController processNewMessages: added branch: " + is7Var3.O);
                    }
                    is7Var3.e0(is7Var3.O);
                    pm.h3(new cs7(is7Var3, is7Var3.f.m(), b4));
                }
                is7Var3.O = false;
                if (is7Var3.V) {
                    is7Var3.X(is7Var3.v());
                }
            }
        }
        if (z11) {
            is7Var3.j0();
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
            return;
        }
        return;
        try {
            is7Var2.getAccountInstance().d();
            if (is7Var2.p(is7Var2.J, is7Var2.K) != 2) {
                o0.b(new wr7(is7Var2, (byte) 5));
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        if (i21.a) {
        }
        sharedPreferences2 = sharedPreferences;
        is7Var = is7Var2;
        sharedPreferences3 = sharedPreferences2;
        z8 = z5;
        i4 = i2 + 1;
        is7Var2 = is7Var;
        d = sharedPreferences3;
        arrayList3 = arrayList;
    }

    public final void H(long j, String str) {
        if (getUserConfig().o()) {
            if (yda.M0 || this.currentAccount == yhf.w0) {
                try {
                    String str2 = "wallet_tonconnect_" + this.currentAccount;
                    if (Build.VERSION.SDK_INT >= 26) {
                        NotificationManager notificationManager = q0;
                        ol.g();
                        notificationManager.createNotificationChannel(new NotificationChannel(str2, "TON Connect", 3));
                    }
                    String M0 = (TextUtils.isEmpty(str) || (pm.r2(false) || yda.A || !getAccountInstance().d().getBoolean("EnablePreviewAll", true))) ? md6.M0(2131747458, null) : md6.a0(null, null, 2131747457, str);
                    Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse("tg://resolve?domain=sendgrams"));
                    intent.putExtra("currentAccount", this.currentAccount);
                    intent.addFlags(67108864);
                    PendingIntent activity = PendingIntent.getActivity(a.b, this.currentAccount, intent, 201326592);
                    wq7 wq7Var = new wq7(a.b, str2);
                    wq7Var.F.icon = R.drawable.notification;
                    wq7Var.e = wq7.c(md6.M0(R.string.AppName, null));
                    wq7Var.f = wq7.c(M0);
                    rq7 rq7Var = new rq7((byte) 0);
                    rq7Var.f = wq7.c(M0);
                    wq7Var.i(rq7Var);
                    wq7Var.u = "event";
                    wq7Var.x = 0;
                    wq7Var.F.when = j;
                    wq7Var.f(16, true);
                    wq7Var.g = activity;
                    p0.e("wallet_tonconnect", this.currentAccount, wq7Var.b());
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
    }

    public final void L(long j, long j2, boolean z) {
        int i = this.currentAccount;
        if (z) {
            o(i).M(j, ConnectionsManager.DEFAULT_DATACENTER_ID, j2);
            return;
        }
        boolean A = o(i).A(j, null, false, false);
        boolean z2 = j2 != 0;
        SharedPreferences.Editor edit = rd7.w1(this.currentAccount).c4.edit();
        if (!A || z2) {
            edit.putInt("notify2_" + r(j, j2, false), 0);
        } else {
            edit.remove("notify2_" + r(j, j2, false));
        }
        if (j2 == 0) {
            getMessagesStorage().L1(j, 0L);
            krb krbVar = (krb) getMessagesController().W.f(j);
            if (krbVar != null) {
                krbVar.notify_settings = new imc();
            }
        }
        edit.apply();
        i0(j, j2, true);
    }

    public final void M(long j, int i, long j2) {
        long j3 = 0;
        if (j != 0) {
            SharedPreferences.Editor edit = rd7.w1(this.currentAccount).c4.edit();
            boolean z = j2 != 0;
            boolean A = o(this.currentAccount).A(j, null, false, false);
            String r = r(j, j2, false);
            if (i != Integer.MAX_VALUE) {
                edit.putInt("notify2_" + r, 3);
                edit.putInt("notifyuntil_" + r, getConnectionsManager().getCurrentTime() + i);
                j3 = (((long) i) << 32) | 1;
            } else if (A || z) {
                edit.putInt("notify2_" + r, 2);
                j3 = 1L;
            } else {
                edit.remove("notify2_" + r);
            }
            edit.apply();
            if (j2 == 0) {
                o(this.currentAccount).S(j);
                hg7.c0(this.currentAccount).L1(j, j3);
                krb krbVar = (krb) rd7.w1(this.currentAccount).W.f(j);
                if (krbVar != null) {
                    imc imcVar = new imc();
                    krbVar.notify_settings = imcVar;
                    if (i != Integer.MAX_VALUE || A) {
                        imcVar.mute_until = i;
                    }
                }
            }
            o(this.currentAccount).i0(j, j2, true);
        }
    }

    public final Pair N(ArrayList arrayList, ArrayList arrayList2) {
        int i;
        String str;
        TLRPC.FileLocation fileLocation;
        ArrayList arrayList3 = this.H;
        int min = Math.min(3, arrayList3.size());
        boolean z = false;
        int i2 = 0;
        for (0; i < min; i + 1) {
            hs7 hs7Var = (hs7) arrayList3.get(i);
            HashMap hashMap = hs7Var.c;
            long j = hs7Var.a;
            i2 += hashMap.size();
            z |= hs7Var.d;
            w8d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 == null && (b2 = getMessagesStorage().l0(j)) != null) {
                getMessagesController().n4(b2, true, false);
            }
            File file = null;
            if (b2 != null) {
                str = hif.r(b2);
                u9d u9dVar = b2.photo;
                if (u9dVar != null && (fileLocation = u9dVar.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                    sc4 fileLoader = getFileLoader();
                    TLRPC.FileLocation fileLocation2 = b2.photo.photo_small;
                    fileLoader.getClass();
                    File M = sc4.M(fileLocation2, null, true, true);
                    if (!M.exists()) {
                        if (b2.photo.photo_big != null) {
                            sc4 fileLoader2 = getFileLoader();
                            TLRPC.FileLocation fileLocation3 = b2.photo.photo_big;
                            fileLoader2.getClass();
                            M = sc4.M(fileLocation3, null, true, true);
                        } else {
                            M = null;
                        }
                        if (M != null && !M.exists()) {
                            M = null;
                        }
                    }
                    if (M != null) {
                        file = M;
                    }
                }
            } else {
                str = hs7Var.b;
                i = str == null ? i + 1 : 0;
            }
            if (str.length() > 50) {
                str = str.substring(0, 25).concat("…");
            }
            arrayList.add(str);
            if (file != null) {
                arrayList2.add(file);
            } else if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (z) {
            arrayList2.clear();
        }
        return new Pair(Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public final void O(LongSparseIntArray longSparseIntArray) {
        o0.b(new bs7(this, longSparseIntArray, new ArrayList(), (byte) 0));
    }

    public final void P(ArrayList arrayList, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        boolean z4;
        if (i21.a) {
            StringBuilder sb = new StringBuilder("NotificationsController: processNewMessages msgs.size()=");
            sb.append(Integer.valueOf(arrayList.size()));
            sb.append(" isLast=");
            z3 = z;
            sb.append(z3);
            sb.append(" isFcm=");
            z4 = z2;
            sb.append(z4);
            sb.append(")");
            xc4.b(sb.toString());
        } else {
            z3 = z;
            z4 = z2;
        }
        int i = 0;
        while (i < arrayList.size()) {
            n57 n57Var = (n57) arrayList.get(i);
            if (n57Var != null && n57Var.k != null && !n57Var.c4()) {
                b9c b9cVar = n57Var.k.action;
                if (b9cVar instanceof bac) {
                    bac bacVar = (bac) b9cVar;
                    if (bacVar.active || bacVar.missed || getConnectionsManager().getCurrentTime() - n57Var.k.date >= getMessagesController().f3 / 1000) {
                        VoIPGroupNotification.hide(a.b, this.currentAccount, n57Var.j1());
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(n57.E0(n57Var.k)));
                        ArrayList<ylc> arrayList2 = bacVar.other_participants;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            ylc ylcVar = arrayList2.get(i2);
                            i2++;
                            hashSet.add(Long.valueOf(pth.n(ylcVar)));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            long longValue = ((Long) it.next()).longValue();
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(pth.r(this.currentAccount, longValue));
                        }
                        VoIPGroupNotification.request(a.b, this.currentAccount, n57.E0(n57Var.k), sb2.toString(), bacVar.call_id, n57Var.j1(), bacVar.video);
                        arrayList.remove(i);
                        i--;
                    }
                }
            }
            i++;
        }
        if (!arrayList.isEmpty()) {
            o0.b(new sb7(this, arrayList, new ArrayList(0), z4, z3, countDownLatch, (byte) 2));
        } else if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final void Q(LongSparseIntArray longSparseIntArray, long j, int i, int i2, boolean z) {
        o0.b(new dr6(this, longSparseIntArray, new ArrayList(0), j, i2, i, z));
    }

    public final void R(xj6 xj6Var, boolean z) {
        o0.b(new uc7((Object) this, (Object) xj6Var, z, (Object) new ArrayList(0), (byte) 5));
    }

    public final void S(long j) {
        Q(null, j, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        longSparseIntArray.put(j, 0);
        O(longSparseIntArray);
    }

    public final String T(n57 n57Var) {
        String str;
        a9c a9cVar = n57Var.k;
        if (a9cVar == null || (str = a9cVar.message) == null || a9cVar.entities == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        if (n57Var.L2) {
            return sb.toString();
        }
        for (int i = 0; i < n57Var.k.entities.size(); i++) {
            if (n57Var.k.entities.get(i) instanceof sdc) {
                sdc sdcVar = (sdc) n57Var.k.entities.get(i);
                for (int i2 = 0; i2 < sdcVar.length; i2++) {
                    int i3 = sdcVar.offset + i2;
                    char[] cArr = this.l0;
                    sb.setCharAt(i3, cArr[i2 % cArr.length]);
                }
            }
        }
        return sb.toString();
    }

    public final void U(wq7 wq7Var, long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        xc4.b("resetNotificationSound");
        Uri uri2 = Settings.System.DEFAULT_RINGTONE_URI;
        if (uri2 == null || uri == null || TextUtils.equals(uri2.toString(), uri.toString())) {
            return;
        }
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        String uri3 = uri2.toString();
        String M0 = md6.M0(2131751522, null);
        if (z) {
            if (i3 == 2) {
                edit.putString("ChannelSound", M0);
            } else if (i3 == 0) {
                edit.putString("GroupSound", M0);
            } else if (i3 == 1) {
                edit.putString("GlobalSound", M0);
            } else if (i3 == 3) {
                edit.putString("StoriesSound", M0);
            } else if (i3 == 4 || i3 == 5) {
                edit.putString("ReactionSound", M0);
            }
            if (i3 == 2) {
                edit.putString("ChannelSoundPath", uri3);
            } else if (i3 == 0) {
                edit.putString("GroupSoundPath", uri3);
            } else if (i3 == 1) {
                edit.putString("GlobalSoundPath", uri3);
            } else if (i3 == 3) {
                edit.putString("StoriesSoundPath", uri3);
            } else if (i3 == 4 || i3 == 5) {
                edit.putString("ReactionSound", uri3);
            }
            getNotificationsController().h(i3);
        } else {
            edit.putString("sound_" + r(j, j2, false), M0);
            edit.putString("sound_path_" + r(j, j2, false), uri3);
            i(j, j2);
        }
        edit.commit();
        wq7Var.y = k0(j, j2, str, jArr, i, uri2, i2, z, z2, z3, i3);
        p0.e(null, this.h0, wq7Var.b());
    }

    public final void V(boolean z) {
        wr7 wr7Var = this.Y;
        try {
            if (i21.a) {
                xc4.b("delay notification start, onlineReason = " + z);
            }
            this.Z.acquire(10000L);
            kp3 kp3Var = o0;
            kp3Var.a(wr7Var);
            kp3Var.c(wr7Var, z ? 3000 : 1000);
        } catch (Exception e) {
            xc4.g(e, true);
            e0(this.O);
        }
    }

    public final void W() {
        try {
            Intent intent = new Intent(a.b, (Class<?>) NotificationRepeat.class);
            intent.putExtra("currentAccount", this.currentAccount);
            PendingIntent service = PendingIntent.getService(a.b, 0, intent, 33554432);
            if (getAccountInstance().d().getInt("repeat_messages", 60) <= 0 || this.N <= 0) {
                this.g0.cancel(service);
            } else {
                this.g0.set(2, SystemClock.elapsedRealtime() + (r1 * 60000), service);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void X(int i) {
        if (this.R != i) {
            xc4.b("setBadge " + i);
            this.R = i;
            try {
                if (zp7.c == null && !zp7.b) {
                    zp7.b();
                    zp7.b = true;
                }
                wp7 wp7Var = zp7.c;
                if (wp7Var != null) {
                    wp7Var.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void Y(long j, int i, long j2) {
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        krb krbVar = (krb) rd7.w1(yhf.w0).W.f(j);
        if (i == 4) {
            if (A(j, null, false, false)) {
                edit.remove("notify2_" + r(j, j2, false));
            } else {
                edit.putInt("notify2_" + r(j, j2, false), 0);
            }
            getMessagesStorage().L1(j, 0L);
            if (krbVar != null) {
                krbVar.notify_settings = new imc();
            }
        } else {
            int currentTime = ConnectionsManager.getInstance(yhf.w0).getCurrentTime();
            if (i == 0) {
                currentTime += 3600;
            } else if (i == 1) {
                currentTime += 28800;
            } else if (i == 2) {
                currentTime += 172800;
            } else if (i == 3) {
                currentTime = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            long j3 = 1;
            if (i == 3) {
                edit.putInt("notify2_" + r(j, j2, false), 2);
            } else {
                edit.putInt("notify2_" + r(j, j2, false), 3);
                edit.putInt("notifyuntil_" + r(j, j2, false), currentTime);
                j3 = 1 | (((long) currentTime) << 32);
            }
            o(yhf.w0).S(j);
            hg7.c0(yhf.w0).L1(j, j3);
            if (krbVar != null) {
                imc imcVar = new imc();
                krbVar.notify_settings = imcVar;
                imcVar.mute_until = currentTime;
            }
        }
        edit.commit();
        i0(j, j2, true);
    }

    public final void Z(int i, int i2) {
        getAccountInstance().d().edit().putInt(l(i), i2).commit();
        h0(i);
        hg7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new de7(messagesStorage, (byte) 14));
        g(i);
    }

    public final void a0(int i) {
        o0.b(new cs7(this, i, (byte) 7));
    }

    public final void b(n57 n57Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                arrayList.add(0, n57Var);
                return;
            } else if (((n57) arrayList.get(i)).j1() == n57Var.j1() && n57.E0(((n57) arrayList.get(i)).k) == n57.E0(n57Var.k) && ((n57) arrayList.get(i)).K == n57Var.K) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(84:112|(1:114)(3:757|758|(3:760|(1:762)(1:764)|763)(1:765))|115|(4:117|(1:123)|(1:126)|127)(1:756)|128|(2:720|(79:722|(5:724|(4:727|(2:738|739)(2:735|736)|737|725)|740|741|(4:743|(1:745)|746|747)(1:753))(1:754)|748|(1:750)(1:752)|751|134|(1:136)|137|(1:139)(1:712)|140|(1:711)(1:144)|145|146|(1:710)(4:149|(1:151)|(3:674|675|(4:679|680|681|(66:685|(1:687)(2:(2:699|700)|703)|688|689|690|691|(1:673)(1:158)|(1:672)(1:161)|162|163|(1:671)|170|(1:670)(1:177)|178|(11:180|(1:182)(2:385|(4:387|388|389|57)(2:390|(1:(1:393)(1:394))(2:395|(1:397)(2:398|(1:403)(1:402)))))|183|(2:186|184)|187|188|(1:384)(1:191)|192|(1:194)|(1:196)(1:383)|197)(4:404|(6:406|(1:408)(3:413|(1:415)(2:655|(2:660|(1:662)(2:663|(1:667)))(1:659))|(3:417|(1:419)|420)(17:421|(1:423)|424|(2:651|(1:653)(1:654))(1:430)|431|432|(3:643|(1:(1:646)(2:647|(1:649)))|650)(1:436)|437|(2:(2:440|(1:(2:443|(1:445))(1:637))(2:638|(1:640)))(1:641)|636)(1:642)|(4:564|(1:635)(6:570|(1:634)(4:573|(1:577)|(1:633)(2:583|(1:587))|632)|(2:592|(2:594|(4:600|(2:604|605)|606|(3:610|(1:612)(1:614)|613)))(4:620|(2:630|605)|606|(3:610|(0)(0)|613)))|631|606|(0))|615|(1:619))(1:449)|450|(8:452|(1:560)(8:465|(1:559)(3:469|(12:535|536|537|538|539|540|541|542|543|544|545|546)(1:471)|472)|473|(1:475)(1:534)|476|477|(2:529|530)(3:479|(3:525|(1:527)|528)|481)|(7:483|(1:485)|486|(2:488|(1:490))|491|492|(2:497|(2:499|(3:501|(2:506|507)(1:503)|(1:505))(2:510|(2:512|(1:514)))))))|521|522|(3:524|492|(3:495|497|(0)))|491|492|(0))(2:561|(1:563))|515|(2:517|(3:519|520|412))|410|411|412))|409|410|411|412)|668|669)|198|199|(50:201|(1:203)(2:357|(1:359)(2:360|(49:362|(1:364)(1:(1:367))|365|205|206|(1:208)|209|(1:211)|212|(2:214|(1:216)(1:352))(2:353|(1:355)(1:356))|(1:218)|219|(4:221|(2:224|222)|225|226)(1:351)|227|(1:229)(1:350)|230|(1:349)(1:236)|237|238|239|240|241|242|243|(1:245)|(1:249)|250|(1:252)|(2:256|(21:258|(4:261|(2:262|(2:264|(2:267|268)(1:266))(1:340))|(1:270)(1:271)|259)|341|(1:273)|274|(2:(1:279)|(1:286))|287|(1:293)|294|(1:296)|(1:298)|299|(3:304|(4:306|(3:308|(4:310|(1:312)|313|314)(2:316|317)|315)|318|319)|320)|(1:339)(2:323|(2:327|(1:329)))|330|(1:332)|333|(1:335)(1:338)|336|337|57))|342|(0)|274|(3:276|(0)|(2:281|286))|287|(3:289|291|293)|294|(0)|(0)|299|(4:301|304|(0)|320)|(0)|339|330|(0)|333|(0)(0)|336|337|57)))|204|205|206|(0)|209|(0)|212|(0)(0)|(0)|219|(0)(0)|227|(0)(0)|230|(1:232)|349|237|238|239|240|241|242|243|(0)|(2:247|249)|250|(0)|(3:254|256|(0))|342|(0)|274|(0)|287|(0)|294|(0)|(0)|299|(0)|(0)|339|330|(0)|333|(0)(0)|336|337|57)|368|(4:370|(2:373|371)|374|375)(2:376|(1:378)(2:379|(1:381)(1:382)))|206|(0)|209|(0)|212|(0)(0)|(0)|219|(0)(0)|227|(0)(0)|230|(0)|349|237|238|239|240|241|242|243|(0)|(0)|250|(0)|(0)|342|(0)|274|(0)|287|(0)|294|(0)|(0)|299|(0)|(0)|339|330|(0)|333|(0)(0)|336|337|57)))|153)|154|(1:156)|673|(0)|672|162|163|(1:165)|671|170|(1:173)|670|178|(0)(0)|198|199|(0)|368|(0)(0)|206|(0)|209|(0)|212|(0)(0)|(0)|219|(0)(0)|227|(0)(0)|230|(0)|349|237|238|239|240|241|242|243|(0)|(0)|250|(0)|(0)|342|(0)|274|(0)|287|(0)|294|(0)|(0)|299|(0)|(0)|339|330|(0)|333|(0)(0)|336|337|57)(1:755))(1:131)|132|133|134|(0)|137|(0)(0)|140|(1:142)|711|145|146|(0)|710|154|(0)|673|(0)|672|162|163|(0)|671|170|(0)|670|178|(0)(0)|198|199|(0)|368|(0)(0)|206|(0)|209|(0)|212|(0)(0)|(0)|219|(0)(0)|227|(0)(0)|230|(0)|349|237|238|239|240|241|242|243|(0)|(0)|250|(0)|(0)|342|(0)|274|(0)|287|(0)|294|(0)|(0)|299|(0)|(0)|339|330|(0)|333|(0)(0)|336|337|57) */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x13a3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x13a8, code lost:
    
        xc4.f(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x13a5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x13a6, code lost:
    
        r11 = r71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:813:0x050c, code lost:
    
        if (r0.local_id != 0) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:814:0x0531, code lost:
    
        r15 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:826:0x052f, code lost:
    
        if (r0.local_id != 0) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:849:0x03e9, code lost:
    
        if (r0.local_id != 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:871:0x04a2, code lost:
    
        if (r15.local_id != 0) goto L177;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x08e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x090e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x112a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x11c8  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x11ea  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x1249  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x12a2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x12c8  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x131d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x134b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x1380 A[Catch: Exception -> 0x13a3, TryCatch #13 {Exception -> 0x13a3, blocks: (B:243:0x1379, B:245:0x1380, B:247:0x1388, B:249:0x138c, B:250:0x1392), top: B:242:0x1379 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x1388 A[Catch: Exception -> 0x13a3, TryCatch #13 {Exception -> 0x13a3, blocks: (B:243:0x1379, B:245:0x1380, B:247:0x1388, B:249:0x138c, B:250:0x1392), top: B:242:0x1379 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x13ad  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x13b6  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x13c0  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x1408  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x144a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x1450  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x146d  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x1482  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x1487  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x1494  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x14a1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x150c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x1542  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x1560  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x158e  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x1324  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x12e9  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x127e  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x1172  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x1199  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0ae7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0efe  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0f2a  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0f85  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x1004 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x1014  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x10ae  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0ffa  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0f0b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0f02  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0dbf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0dc9  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0dcb  */
    /* JADX WARN: Removed duplicated region for block: B:712:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:756:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x04d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:817:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x15e2  */
    /* JADX WARN: Removed duplicated region for block: B:923:0x1653  */
    /* JADX WARN: Removed duplicated region for block: B:935:0x16b2  */
    /* JADX WARN: Removed duplicated region for block: B:938:0x16be  */
    /* JADX WARN: Removed duplicated region for block: B:941:0x16ca  */
    /* JADX WARN: Removed duplicated region for block: B:944:0x16dd  */
    /* JADX WARN: Removed duplicated region for block: B:968:0x16cc  */
    /* JADX WARN: Removed duplicated region for block: B:971:0x16c0  */
    /* JADX WARN: Removed duplicated region for block: B:972:0x16b4  */
    /* JADX WARN: Removed duplicated region for block: B:979:0x1629  */
    /* JADX WARN: Removed duplicated region for block: B:985:0x01b7 A[EDGE_INSN: B:985:0x01b7->B:908:0x01b7 BREAK  A[LOOP:2: B:48:0x01a9->B:57:0x15c6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:986:0x0174  */
    /* JADX WARN: Type inference failed for: r12v87 */
    /* JADX WARN: Type inference failed for: r12v88, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v89 */
    /* JADX WARN: Type inference failed for: r2v128 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r4v87, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0(wq7 wq7Var, String str, long j, long j2, String str2, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        boolean z4;
        xj6 xj6Var;
        boolean z5;
        long e;
        boolean z6;
        xj6 xj6Var2;
        int size;
        ArrayList arrayList;
        boolean z7;
        Notification notification;
        xj6 xj6Var3;
        ArrayList arrayList2;
        String str3;
        int i4;
        int size2;
        int i5;
        xj6 xj6Var4;
        Notification notification2;
        ArrayList arrayList3;
        boolean z8;
        int i6;
        boolean z9;
        Notification notification3;
        int i7;
        long j3;
        xj6 xj6Var5;
        long j4;
        long j5;
        int j1;
        n57 n57Var;
        ArrayList arrayList4;
        xj6 xj6Var6;
        int i8;
        Integer num;
        xj6 xj6Var7;
        Notification notification4;
        xj6 xj6Var8;
        Integer num2;
        int i9;
        String str4;
        long j6;
        gs7 gs7Var;
        w8d w8dVar;
        w8d w8dVar2;
        String L0;
        jlb jlbVar;
        TLRPC.FileLocation fileLocation;
        boolean z10;
        boolean z11;
        boolean z12;
        SharedPreferences sharedPreferences;
        xj6 xj6Var9;
        ArrayList arrayList5;
        long j7;
        jlb O0;
        String u;
        ArrayList arrayList6;
        w8d w8dVar3;
        int i10;
        jlb jlbVar2;
        w8d w8dVar4;
        int i11;
        TLRPC.FileLocation fileLocation2;
        String r;
        TLRPC.FileLocation fileLocation3;
        String L02;
        Notification notification5;
        int i12;
        ArrayList arrayList7;
        File file;
        Bitmap bitmap;
        Bitmap bitmap2;
        File file2;
        String str5;
        is7 is7Var;
        String str6;
        String str7;
        w8d w8dVar5;
        jlb jlbVar3;
        String str8;
        ArrayList arrayList8;
        int i13;
        ?? r9;
        boolean z13;
        String Z;
        lq7 b;
        int i14;
        Integer num3;
        gs7 gs7Var2;
        t98 t98Var;
        int i15;
        ArrayList arrayList9;
        lq7 lq7Var;
        t98 t98Var2;
        t98 t98Var3;
        er7 er7Var;
        int i16;
        String str9;
        long j8;
        er7 er7Var2;
        n57 n57Var2;
        long j9;
        ArrayList arrayList10;
        StringBuilder sb;
        String str10;
        Bitmap bitmap3;
        ArrayList<w7c> arrayList11;
        int i17;
        gs7 gs7Var3;
        ArrayList arrayList12;
        long j10;
        String str11;
        int i18;
        int i19;
        long j11;
        long j12;
        StringBuilder sb2;
        String[] strArr;
        boolean[] zArr;
        er7 er7Var3;
        String str12;
        n57 n57Var3;
        n57 n57Var4;
        jlb jlbVar4;
        int i20;
        File file3;
        cob cobVar;
        TLRPC.FileLocation fileLocation4;
        File N;
        u9d u9dVar;
        TLRPC.FileLocation fileLocation5;
        u9d u9dVar2;
        TLRPC.FileLocation fileLocation6;
        n57 n57Var5;
        xj6 xj6Var10;
        er7 er7Var4;
        ArrayList<w7c> arrayList13;
        ArrayList arrayList14;
        char c;
        ArrayList arrayList15;
        Uri uri2;
        File file4;
        File file5;
        Uri c2;
        File file6;
        Bitmap decodeFile;
        Bitmap D;
        Bitmap createScaledBitmap;
        Canvas canvas;
        n57 n57Var6;
        int i21;
        gs7 gs7Var4;
        long j13;
        Bitmap bitmap4;
        String str13;
        String str14;
        ArrayList arrayList16;
        long j14;
        v7c v7cVar;
        exb exbVar;
        long j15;
        w8d w8dVar6;
        String str15;
        long[] jArr2;
        int i22;
        Uri uri3;
        int i23;
        boolean z14;
        boolean z15;
        int i24;
        w8d w8dVar7;
        wq7 wq7Var2;
        long j16;
        ArrayList arrayList17;
        String str16;
        Integer num4;
        jlb jlbVar5;
        long j17;
        long j18;
        String str17;
        boolean z16;
        int size3;
        int i25;
        int i26;
        a9c a9cVar;
        rqc rqcVar;
        Intent intent;
        ArrayList arrayList18;
        boolean z17;
        ?? r12;
        String G;
        u9d u9dVar3;
        TLRPC.FileLocation fileLocation7;
        IconCompat iconCompat;
        Bitmap bitmap5;
        String G2;
        u9d u9dVar4;
        TLRPC.FileLocation fileLocation8;
        is7 is7Var2 = this;
        xc4.b("showExtraNotifications pushMessages.size()=" + is7Var2.a.size());
        if (Build.VERSION.SDK_INT >= 26) {
            z4 = z3;
            wq7Var.y = is7Var2.k0(j, j2, str2, jArr, i, uri, i2, z, z2, z4, i3);
        } else {
            z4 = z3;
        }
        wq7Var.f(8, z4);
        Notification b2 = wq7Var.b();
        SharedPreferences d = is7Var2.getAccountInstance().d();
        ArrayList arrayList19 = new ArrayList();
        if (!is7Var2.H.isEmpty()) {
            arrayList19.add(new gs7(0L, 0L, true));
        }
        xj6 xj6Var11 = new xj6();
        int i27 = 0;
        for (int i28 = 0; i28 < is7Var2.a.size(); i28++) {
            n57 n57Var7 = (n57) is7Var2.a.get(i28);
            long D0 = n57Var7.D0();
            long i29 = n57.i2(is7Var2.currentAccount, n57Var7.k, is7Var2.getMessagesController().A2(n57Var7));
            int i30 = d.getInt("dismissDate" + D0, 0);
            if (n57Var7.K || n57Var7.k.date > i30) {
                ArrayList arrayList20 = (ArrayList) xj6Var11.f(D0);
                if (arrayList20 == null) {
                    arrayList20 = tm6.t(xj6Var11, D0);
                    xc4.b("showExtraNotifications: sortedDialogs += " + D0);
                    arrayList19.add(new gs7(D0, i29, false));
                }
                arrayList20.add(n57Var7);
            } else {
                StringBuilder o = qm8.o(D0, "showExtraNotifications: dialog ", " is skipped, message date (");
                o.append(n57Var7.k.date);
                o.append(" <= ");
                o.append(i30);
                o.append(")");
                xc4.b(o.toString());
            }
        }
        xj6 xj6Var12 = new xj6();
        int i31 = 0;
        while (true) {
            int m = is7Var2.h.m();
            xj6Var = is7Var2.h;
            if (i31 >= m) {
                break;
            }
            xj6Var12.k(xj6Var.j(i31), (Integer) is7Var2.h.n(i31));
            i31++;
        }
        xj6Var.b();
        ArrayList arrayList21 = new ArrayList();
        int i32 = Build.VERSION.SDK_INT;
        if (i32 > 27) {
            if (arrayList19.size() <= (is7Var2.H.isEmpty() ? 1 : 2)) {
                z5 = false;
                if (z5 && i32 >= 26) {
                    c();
                }
                e = is7Var2.getUserConfig().e();
                z6 = !pm.q2() || yda.A;
                xc4.b("showExtraNotifications: passcode=" + (yda.q.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
                xj6Var2 = new xj6();
                size = arrayList19.size();
                arrayList = arrayList21;
                while (true) {
                    if (i27 >= size) {
                        break;
                    }
                    if (arrayList.size() >= 7) {
                        xc4.b("showExtraNotifications: break from holders, count over 7");
                        break;
                    }
                    gs7 gs7Var5 = (gs7) arrayList19.get(i27);
                    arrayList3 = arrayList19;
                    String str18 = "showExtraNotifications: [";
                    if (gs7Var5.c) {
                        ArrayList arrayList22 = new ArrayList();
                        if (is7Var2.H.isEmpty()) {
                            StringBuilder sb3 = new StringBuilder("showExtraNotifications: [");
                            z8 = z6;
                            sb3.append(gs7Var5.a);
                            sb3.append("] continue; story but storyPushMessages is empty");
                            xc4.b(sb3.toString());
                            z9 = z5;
                            notification5 = b2;
                            sharedPreferences = d;
                            xj6Var8 = xj6Var11;
                            i7 = i27;
                            xj6Var7 = xj6Var12;
                            xj6Var9 = xj6Var2;
                            i6 = size;
                            j7 = e;
                            arrayList5 = arrayList;
                            i27 = i7 + 1;
                            arrayList = arrayList5;
                            arrayList19 = arrayList3;
                            z5 = z9;
                            z6 = z8;
                            size = i6;
                            xj6Var12 = xj6Var7;
                            xj6Var11 = xj6Var8;
                            d = sharedPreferences;
                            e = j7;
                            b2 = notification5;
                            xj6Var2 = xj6Var9;
                        } else {
                            z8 = z6;
                            i6 = size;
                            long j19 = ((hs7) is7Var2.H.get(0)).a;
                            int i33 = 0;
                            for (Iterator it = ((hs7) is7Var2.H.get(0)).c.keySet().iterator(); it.hasNext(); it = it) {
                                i33 = Math.max(i33, ((Integer) it.next()).intValue());
                            }
                            z9 = z5;
                            arrayList4 = arrayList22;
                            i7 = i27;
                            j5 = j19;
                            j3 = e;
                            xj6Var5 = xj6Var11;
                            j1 = i33;
                            j4 = 0;
                            notification3 = b2;
                            n57Var = null;
                        }
                    } else {
                        z8 = z6;
                        i6 = size;
                        long j20 = gs7Var5.a;
                        z9 = z5;
                        notification3 = b2;
                        long j21 = gs7Var5.b;
                        ArrayList arrayList23 = (ArrayList) xj6Var11.f(j20);
                        i7 = i27;
                        j3 = e;
                        xj6Var5 = xj6Var11;
                        j4 = j21;
                        j5 = j20;
                        j1 = ((n57) arrayList23.get(0)).j1();
                        n57Var = (n57) arrayList23.get(0);
                        arrayList4 = arrayList23;
                    }
                    Integer num5 = (Integer) xj6Var12.f(gs7Var5.a);
                    if (gs7Var5.c) {
                        num = 2147483646;
                        xj6Var6 = xj6Var5;
                        i8 = 32;
                    } else {
                        xj6Var6 = xj6Var5;
                        i8 = 32;
                        long j22 = gs7Var5.a;
                        if (num5 == null) {
                            num5 = Integer.valueOf(((int) j22) + ((int) (j22 >> 32)));
                        } else {
                            xj6Var12.l(j22);
                        }
                        num = num5;
                    }
                    xj6Var7 = xj6Var12;
                    int i34 = 0;
                    for (int i35 = 0; i35 < arrayList4.size(); i35++) {
                        if (i34 < ((n57) arrayList4.get(i35)).k.date) {
                            i34 = ((n57) arrayList4.get(i35)).k.date;
                        }
                    }
                    if (gs7Var5.c) {
                        notification4 = notification3;
                        w8d b22 = is7Var2.getMessagesController().b2(Long.valueOf(j5));
                        xj6Var8 = xj6Var6;
                        if (is7Var2.H.size() == 1) {
                            G2 = b22 != null ? hif.j(b22) : ((hs7) is7Var2.H.get(0)).b;
                            num2 = num;
                        } else {
                            num2 = num;
                            G2 = md6.G(is7Var2.H.size(), "Stories", new Object[0]);
                        }
                        if (b22 == null || (u9dVar4 = b22.photo) == null || (fileLocation8 = u9dVar4.photo_small) == null) {
                            i9 = i34;
                        } else {
                            i9 = i34;
                            if (fileLocation8.volume_id != 0 && fileLocation8.local_id != 0) {
                                str4 = "Stories";
                                fileLocation = fileLocation8;
                                j6 = j5;
                                z10 = false;
                                z11 = false;
                                z12 = false;
                                gs7Var = gs7Var5;
                                w8dVar2 = b22;
                                L0 = G2;
                                jlbVar = null;
                            }
                        }
                        str4 = "Stories";
                        j6 = j5;
                        fileLocation = null;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        gs7Var = gs7Var5;
                        w8dVar2 = b22;
                        L0 = G2;
                        jlbVar = null;
                    } else {
                        notification4 = notification3;
                        xj6Var8 = xj6Var6;
                        num2 = num;
                        i9 = i34;
                        if (pth.B(j5)) {
                            str4 = "Stories";
                            j6 = j5;
                            gs7Var = gs7Var5;
                            ArrayList arrayList24 = arrayList4;
                            if (j6 != r0) {
                                int h = pth.h(j6);
                                eub c1 = getMessagesController().c1(Integer.valueOf(h));
                                if (c1 != null) {
                                    arrayList4 = arrayList24;
                                    w8dVar = getMessagesController().b2(Long.valueOf(c1.user_id));
                                    if (w8dVar == null) {
                                        if (i21.a) {
                                            xc4.l("not found secret chat user to show dialog notification " + c1.user_id);
                                        }
                                    }
                                } else if (i21.a) {
                                    xc4.l("not found secret chat to show dialog notification " + h);
                                }
                                is7Var2 = this;
                                sharedPreferences = d;
                                xj6Var9 = xj6Var2;
                                arrayList5 = arrayList;
                                j7 = j3;
                                notification5 = notification4;
                            } else {
                                arrayList4 = arrayList24;
                                w8dVar = null;
                            }
                            w8dVar2 = w8dVar;
                            L0 = md6.L0(2131745222);
                            jlbVar = null;
                            fileLocation = null;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                        } else {
                            boolean z18 = (n57Var == null || n57Var.I || n57Var.J || j5 == 777000) ? false : true;
                            if (pth.D(j5)) {
                                w8d b23 = is7Var2.getMessagesController().b2(Long.valueOf(j5));
                                if (b23 != null) {
                                    j6 = j5;
                                    r = hif.r(b23);
                                    z10 = z18;
                                    u9d u9dVar5 = b23.photo;
                                    if (u9dVar5 == null || (fileLocation3 = u9dVar5.photo_small) == null) {
                                        str4 = "Stories";
                                    } else {
                                        str4 = "Stories";
                                        gs7Var = gs7Var5;
                                        if (fileLocation3.volume_id != 0) {
                                        }
                                        fileLocation3 = null;
                                        if (j6 != 489001) {
                                            L02 = md6.L0(2131753076);
                                        } else if (j6 == 489000) {
                                            L02 = md6.L0(2131742967);
                                        } else if (hif.A(j6)) {
                                            L02 = md6.L0(2131745795);
                                        } else if (j6 == j3) {
                                            L02 = md6.L0(2131748133);
                                        } else {
                                            arrayList6 = arrayList4;
                                            w8dVar3 = b23;
                                            u = r;
                                            z11 = false;
                                            z12 = false;
                                            fileLocation = fileLocation3;
                                            O0 = null;
                                            i10 = (j6 > 489000L ? 1 : (j6 == 489000L ? 0 : -1));
                                            if (i10 == 0 || n57Var == null || n57Var.a1() == null) {
                                                jlbVar2 = O0;
                                                w8dVar4 = w8dVar3;
                                            } else {
                                                Long a1 = n57Var.a1();
                                                jlbVar2 = O0;
                                                w8dVar4 = w8dVar3;
                                                long longValue = a1.longValue();
                                                if (pth.D(longValue)) {
                                                    u9d u9dVar6 = getMessagesController().b2(a1).photo;
                                                    if (u9dVar6 != null && (fileLocation2 = u9dVar6.photo_small) != null) {
                                                        i11 = i10;
                                                        if (fileLocation2.volume_id != 0) {
                                                        }
                                                        arrayList4 = arrayList6;
                                                        L0 = u;
                                                        jlbVar = jlbVar2;
                                                        w8dVar2 = w8dVar4;
                                                        if (i11 == 0) {
                                                            z10 = false;
                                                        }
                                                    }
                                                } else {
                                                    i11 = i10;
                                                    cob cobVar2 = getMessagesController().O0(Long.valueOf(-longValue)).photo;
                                                    if (cobVar2 != null) {
                                                        fileLocation2 = cobVar2.photo_small;
                                                        if (fileLocation2 != null) {
                                                            if (fileLocation2.volume_id != 0) {
                                                            }
                                                        }
                                                    }
                                                    arrayList4 = arrayList6;
                                                    L0 = u;
                                                    jlbVar = jlbVar2;
                                                    w8dVar2 = w8dVar4;
                                                    if (i11 == 0) {
                                                    }
                                                }
                                            }
                                            i11 = i10;
                                            arrayList4 = arrayList6;
                                            L0 = u;
                                            jlbVar = jlbVar2;
                                            w8dVar2 = w8dVar4;
                                            if (i11 == 0) {
                                            }
                                        }
                                        fileLocation = fileLocation3;
                                        arrayList6 = arrayList4;
                                        w8dVar3 = b23;
                                        O0 = null;
                                        z11 = false;
                                        z12 = false;
                                        u = L02;
                                        i10 = (j6 > 489000L ? 1 : (j6 == 489000L ? 0 : -1));
                                        if (i10 == 0) {
                                        }
                                        jlbVar2 = O0;
                                        w8dVar4 = w8dVar3;
                                        i11 = i10;
                                        arrayList4 = arrayList6;
                                        L0 = u;
                                        jlbVar = jlbVar2;
                                        w8dVar2 = w8dVar4;
                                        if (i11 == 0) {
                                        }
                                    }
                                } else if (n57Var.w3()) {
                                    str4 = "Stories";
                                    r = n57Var.b;
                                    j6 = j5;
                                    z10 = z18;
                                } else {
                                    if (i21.a) {
                                        xc4.l("not found user to show dialog notification " + j5);
                                    }
                                    sharedPreferences = d;
                                    xj6Var9 = xj6Var2;
                                    arrayList5 = arrayList;
                                    j7 = j3;
                                    notification5 = notification4;
                                }
                                gs7Var = gs7Var5;
                                fileLocation3 = null;
                                if (j6 != 489001) {
                                }
                                fileLocation = fileLocation3;
                                arrayList6 = arrayList4;
                                w8dVar3 = b23;
                                O0 = null;
                                z11 = false;
                                z12 = false;
                                u = L02;
                                i10 = (j6 > 489000L ? 1 : (j6 == 489000L ? 0 : -1));
                                if (i10 == 0) {
                                }
                                jlbVar2 = O0;
                                w8dVar4 = w8dVar3;
                                i11 = i10;
                                arrayList4 = arrayList6;
                                L0 = u;
                                jlbVar = jlbVar2;
                                w8dVar2 = w8dVar4;
                                if (i11 == 0) {
                                }
                            } else {
                                str4 = "Stories";
                                j6 = j5;
                                z10 = z18;
                                gs7Var = gs7Var5;
                                O0 = is7Var2.getMessagesController().O0(Long.valueOf(-j6));
                                if (O0 != null) {
                                    boolean z19 = O0.megagroup;
                                    boolean z20 = lc2.T(O0) && !O0.megagroup;
                                    u = is7Var2.u(O0);
                                    cob cobVar3 = O0.photo;
                                    if (cobVar3 == null || (fileLocation = cobVar3.photo_small) == null) {
                                        z11 = z19;
                                        z12 = z20;
                                    } else {
                                        z11 = z19;
                                        z12 = z20;
                                        if (fileLocation.volume_id != 0) {
                                        }
                                    }
                                    fileLocation = null;
                                    if (j4 != 0) {
                                        arrayList6 = arrayList4;
                                        xvb g = is7Var2.getMessagesController().m4.g(O0.id, j4);
                                        if (g != null) {
                                            u = tm6.r(g.title, " in ", u, new StringBuilder());
                                        }
                                    } else {
                                        arrayList6 = arrayList4;
                                    }
                                    if (z10) {
                                        z10 = lc2.q(O0);
                                    }
                                    w8dVar3 = null;
                                } else if (n57Var.w3()) {
                                    boolean N4 = n57Var.N4();
                                    String str19 = n57Var.b;
                                    z11 = N4;
                                    z12 = n57Var.f;
                                    w8dVar3 = null;
                                    fileLocation = null;
                                    z10 = false;
                                    u = str19;
                                    arrayList6 = arrayList4;
                                } else {
                                    if (i21.a) {
                                        xc4.l("not found chat to show dialog notification " + j6);
                                    }
                                    sharedPreferences = d;
                                    xj6Var9 = xj6Var2;
                                    arrayList5 = arrayList;
                                    j7 = j3;
                                    notification5 = notification4;
                                }
                                i10 = (j6 > 489000L ? 1 : (j6 == 489000L ? 0 : -1));
                                if (i10 == 0) {
                                }
                                jlbVar2 = O0;
                                w8dVar4 = w8dVar3;
                                i11 = i10;
                                arrayList4 = arrayList6;
                                L0 = u;
                                jlbVar = jlbVar2;
                                w8dVar2 = w8dVar4;
                                if (i11 == 0) {
                                }
                            }
                        }
                        i27 = i7 + 1;
                        arrayList = arrayList5;
                        arrayList19 = arrayList3;
                        z5 = z9;
                        z6 = z8;
                        size = i6;
                        xj6Var12 = xj6Var7;
                        xj6Var11 = xj6Var8;
                        d = sharedPreferences;
                        e = j7;
                        b2 = notification5;
                        xj6Var2 = xj6Var9;
                    }
                    if (n57Var == null || !n57Var.J) {
                        i12 = 2131747553;
                    } else {
                        i12 = 2131747553;
                        if (!d.getBoolean("EnableReactionsPreview", true)) {
                            L0 = md6.L0(2131747553);
                            fileLocation = null;
                            z10 = false;
                        }
                    }
                    if (z8) {
                        L0 = pth.y(j6) ? md6.L0(i12) : md6.L0(2131747550);
                        fileLocation = null;
                        z10 = false;
                    }
                    String str20 = L0;
                    if (fileLocation != null) {
                        getFileLoader().getClass();
                        File N2 = sc4.N(fileLocation, true);
                        arrayList7 = arrayList4;
                        if (Build.VERSION.SDK_INT < 28) {
                            BitmapDrawable y = uo5.z().y(fileLocation);
                            if (y != null) {
                                bitmap5 = y.getBitmap();
                            } else {
                                try {
                                    if (N2.exists()) {
                                        float M = 160.0f / pm.M(50.0f);
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inSampleSize = M < 1.0f ? 1 : (int) M;
                                        bitmap5 = BitmapFactory.decodeFile(N2.getAbsolutePath(), options);
                                    } else {
                                        bitmap5 = null;
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                            bitmap = bitmap5;
                            file = N2;
                            if (jlbVar == null) {
                                bitmap2 = bitmap;
                                cu3 cu3Var = new cu3((byte) 28, false);
                                cu3Var.b = str20;
                                if (file != null && file.exists() && Build.VERSION.SDK_INT >= 28) {
                                    K(j6, file, cu3Var);
                                }
                                if (file == null && !z8) {
                                    J(jlbVar, cu3Var);
                                }
                                file2 = file;
                                xj6Var2.k(-jlbVar.id, cu3Var.c());
                            } else {
                                bitmap2 = bitmap;
                                file2 = file;
                            }
                            File file7 = file2;
                            sharedPreferences = d;
                            String str21 = "currentAccount";
                            if (!(z12 || z11) || !z10 || yda.A || j3 == j6 || hif.A(j6)) {
                                str6 = "topic_id";
                                str7 = "dialog_id";
                                str5 = str20;
                                w8dVar5 = w8dVar2;
                                jlbVar3 = jlbVar;
                                str8 = "max_id";
                                arrayList8 = arrayList7;
                                is7Var = this;
                            } else {
                                str5 = str20;
                                is7Var = this;
                                if (rd7.w1(is7Var.currentAccount).Q1(j6) > 0) {
                                    w8dVar5 = w8dVar2;
                                    jlbVar3 = jlbVar;
                                    Intent intent2 = new Intent(a.b, (Class<?>) WearReplyReceiver.class);
                                    intent2.putExtra("dialog_id", j6);
                                    intent2.putExtra("max_id", j1);
                                    intent2.putExtra("topic_id", j4);
                                    intent2.putExtra("currentAccount", is7Var.currentAccount);
                                    if (arrayList7.isEmpty()) {
                                        str6 = "topic_id";
                                        str8 = "max_id";
                                        arrayList8 = arrayList7;
                                        i13 = j1;
                                    } else {
                                        ArrayList arrayList25 = new ArrayList();
                                        str6 = "topic_id";
                                        int i36 = 0;
                                        while (i36 < arrayList7.size()) {
                                            ArrayList arrayList26 = arrayList7;
                                            n57 n57Var8 = (n57) arrayList26.get(i36);
                                            if (n57Var8 == null || !n57Var8.d5() || !n57Var8.f3() || n57Var8.b4()) {
                                                i14 = i36;
                                            } else {
                                                i14 = i36;
                                                arrayList25.add(Integer.valueOf(n57Var8.j1()));
                                            }
                                            i36 = i14 + 1;
                                            arrayList7 = arrayList26;
                                        }
                                        arrayList8 = arrayList7;
                                        if (arrayList25.isEmpty()) {
                                            i13 = j1;
                                            str8 = "max_id";
                                        } else {
                                            int size4 = arrayList25.size();
                                            i13 = j1;
                                            int[] iArr = new int[size4];
                                            str8 = "max_id";
                                            for (int i37 = 0; i37 < size4; i37++) {
                                                iArr[i37] = ((Integer) arrayList25.get(i37)).intValue();
                                            }
                                            intent2.putExtra("voice_msg_ids", iArr);
                                        }
                                    }
                                    PendingIntent broadcast = PendingIntent.getBroadcast(a.b, num2.intValue(), intent2, 167772160);
                                    na9 na9Var = new na9(md6.L0(2131745792), new Bundle(), new HashSet());
                                    if (pth.y(j6)) {
                                        r9 = 1;
                                        z13 = false;
                                        Z = md6.Z(2131745780, str5);
                                    } else {
                                        r9 = 1;
                                        z13 = false;
                                        Z = md6.Z(2131745773, str5);
                                    }
                                    str7 = "dialog_id";
                                    kq7 kq7Var = new kq7(R.drawable.ic_reply_icon, broadcast, Z);
                                    kq7Var.d = r9;
                                    kq7Var.g = r9;
                                    kq7Var.a(na9Var);
                                    kq7Var.h = z13;
                                    b = kq7Var.b();
                                    num3 = (Integer) is7Var.f.f(j6);
                                    if (num3 == null) {
                                        num3 = 0;
                                    }
                                    gs7Var2 = gs7Var;
                                    int size5 = !gs7Var2.c ? is7Var.H.size() : Math.max(num3.intValue(), arrayList8.size());
                                    String format = (size5 > 1 || Build.VERSION.SDK_INT >= 28) ? str5 : String.format("%1$s (%2$d)", str5, Integer.valueOf(size5));
                                    long j23 = j3;
                                    long j24 = j4;
                                    t98Var = (t98) xj6Var2.f(j23);
                                    i15 = Build.VERSION.SDK_INT;
                                    if (i15 >= 28 || t98Var != null) {
                                        arrayList9 = arrayList8;
                                        lq7Var = b;
                                        t98Var2 = t98Var;
                                    } else {
                                        t98Var2 = t98Var;
                                        w8d b24 = is7Var.getMessagesController().b2(Long.valueOf(j23));
                                        if (b24 == null) {
                                            b24 = is7Var.getUserConfig().f();
                                        }
                                        if (b24 != null) {
                                            try {
                                                u9dVar3 = b24.photo;
                                            } catch (Throwable th) {
                                                th = th;
                                                arrayList9 = arrayList8;
                                                lq7Var = b;
                                            }
                                            if (u9dVar3 != null && (fileLocation7 = u9dVar3.photo_small) != null) {
                                                arrayList9 = arrayList8;
                                                lq7Var = b;
                                                try {
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    t98Var3 = t98Var2;
                                                    xc4.f(th);
                                                    er7Var = (t98Var3 == null && (n57Var != null || !(n57Var.k.action instanceof x9c))) ? new er7(t98Var3) : new er7();
                                                    i16 = Build.VERSION.SDK_INT;
                                                    if (i16 >= 28) {
                                                    }
                                                    er7Var.h = format;
                                                    er7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && pth.y(j6)) || hif.A(j6));
                                                    StringBuilder sb4 = new StringBuilder();
                                                    String[] strArr2 = new String[1];
                                                    boolean[] zArr2 = new boolean[1];
                                                    if (gs7Var2.c) {
                                                    }
                                                    gs7 gs7Var6 = gs7Var2;
                                                    xj6 xj6Var13 = xj6Var2;
                                                    Intent intent3 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                                    intent3.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    intent3.setFlags(67108864);
                                                    intent3.addCategory("android.intent.category.LAUNCHER");
                                                    n57Var6 = n57Var2;
                                                    if (n57Var2 != null) {
                                                    }
                                                    i21 = i17;
                                                    gs7Var4 = gs7Var6;
                                                    if (gs7Var4.c) {
                                                    }
                                                    j13 = j9;
                                                    qm8.r(j13, qm8.o(j6, "show extra notifications chatId ", " topicId "));
                                                    if (j13 != 0) {
                                                    }
                                                    String str22 = str9;
                                                    intent3.putExtra(str22, is7Var.currentAccount);
                                                    int i38 = i21;
                                                    PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent3, 1140850688);
                                                    m7g m7gVar = new m7g((byte) 13);
                                                    lq7 lq7Var2 = lq7Var;
                                                    if (lq7Var != null) {
                                                    }
                                                    ArrayList<w7c> arrayList27 = arrayList11;
                                                    bitmap4 = bitmap3;
                                                    Intent intent4 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                    intent4.addFlags(i8);
                                                    intent4.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                    intent4.putExtra(str7, j6);
                                                    int i39 = i13;
                                                    intent4.putExtra(str8, i39);
                                                    intent4.putExtra(str6, j13);
                                                    intent4.putExtra(str22, is7Var.currentAccount);
                                                    kq7 kq7Var2 = new kq7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent4, 167772160), md6.L0(2131748287));
                                                    kq7Var2.g = (byte) 2;
                                                    kq7Var2.h = false;
                                                    lq7 b3 = kq7Var2.b();
                                                    if (pth.B(j6)) {
                                                    }
                                                    if (str14 != null) {
                                                    }
                                                    long j25 = j8;
                                                    m7gVar.e = tm6.o(j25, "tgaccount");
                                                    j7 = j25;
                                                    if (gs7Var4.c) {
                                                    }
                                                    wq7 wq7Var3 = new wq7(a.b);
                                                    wq7Var3.e(str10);
                                                    String str23 = str10;
                                                    wq7Var3.F.icon = R.drawable.notification;
                                                    wq7Var3.d(sb.toString());
                                                    wq7Var3.f(16, true);
                                                    wq7Var3.i = gs7Var4.c ? is7Var.H.size() : arrayList16.size();
                                                    wq7Var3.w = -15618822;
                                                    wq7Var3.r = false;
                                                    wq7Var3.F.when = j14;
                                                    wq7Var3.k = true;
                                                    wq7Var3.i(er7Var2);
                                                    wq7Var3.g = activity;
                                                    m7gVar.A(wq7Var3);
                                                    wq7Var3.s = String.valueOf(Long.MAX_VALUE - j14);
                                                    wq7Var3.f(8, (z3 && j6 == j && j13 == j2) ? false : true);
                                                    wq7Var3.u = "msg";
                                                    intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                    intent.putExtra("messageDate", i9);
                                                    intent.putExtra("dialogId", j6);
                                                    String str24 = str13;
                                                    intent.putExtra(str24, is7Var.currentAccount);
                                                    if (gs7Var4.c) {
                                                    }
                                                    if (n57Var6 != null) {
                                                    }
                                                    wq7Var3.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                    if (z9) {
                                                    }
                                                    if (n57Var6 != null) {
                                                    }
                                                    v7cVar = null;
                                                    exbVar = null;
                                                    if (v7cVar != null) {
                                                    }
                                                    j15 = gs7Var4.a;
                                                    if (j15 != 489000) {
                                                    }
                                                    if (arrayList3.size() == 1) {
                                                    }
                                                    if (pth.B(j6)) {
                                                    }
                                                    if (bitmap4 != null) {
                                                    }
                                                    if (!pm.r2(false)) {
                                                    }
                                                    if (jlbVar3 == null) {
                                                    }
                                                    w8dVar6 = w8dVar5;
                                                    boolean z21 = z9;
                                                    Notification notification6 = notification4;
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                    }
                                                    xc4.b("showExtraNotifications: holders.add " + j6);
                                                    int intValue = num2.intValue();
                                                    boolean z22 = gs7Var4.c;
                                                    if (file7 != null) {
                                                    }
                                                    fs7 fs7Var = new fs7(is7Var2, intValue, j16, z22, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                                                    arrayList5 = arrayList17;
                                                    arrayList5.add(fs7Var);
                                                    is7Var2.h.k(j16, num4);
                                                    i27 = i7 + 1;
                                                    arrayList = arrayList5;
                                                    arrayList19 = arrayList3;
                                                    z5 = z9;
                                                    z6 = z8;
                                                    size = i6;
                                                    xj6Var12 = xj6Var7;
                                                    xj6Var11 = xj6Var8;
                                                    d = sharedPreferences;
                                                    e = j7;
                                                    b2 = notification5;
                                                    xj6Var2 = xj6Var9;
                                                }
                                                if (fileLocation7.volume_id != 0 && fileLocation7.local_id != 0) {
                                                    String L03 = md6.L0(2131750383);
                                                    sc4 fileLoader = is7Var.getFileLoader();
                                                    TLRPC.FileLocation fileLocation9 = b24.photo.photo_small;
                                                    fileLoader.getClass();
                                                    File N3 = sc4.N(fileLocation9, true);
                                                    if (is7Var.getUserConfig().e() == 489001) {
                                                        iconCompat = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                                    } else {
                                                        if (N3 != null && i15 >= 28) {
                                                            try {
                                                                iconCompat = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(N3), new as7()));
                                                            } catch (Throwable unused2) {
                                                            }
                                                        }
                                                        iconCompat = null;
                                                    }
                                                    t98 t98Var4 = new t98();
                                                    t98Var4.a = L03;
                                                    t98Var4.b = iconCompat;
                                                    t98Var4.c = null;
                                                    t98Var4.d = null;
                                                    t98Var4.e = false;
                                                    t98Var4.f = false;
                                                    try {
                                                        xj6Var2.k(j23, t98Var4);
                                                        t98Var3 = t98Var4;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        t98Var3 = t98Var4;
                                                        xc4.f(th);
                                                        er7Var = (t98Var3 == null && (n57Var != null || !(n57Var.k.action instanceof x9c))) ? new er7(t98Var3) : new er7();
                                                        i16 = Build.VERSION.SDK_INT;
                                                        if (i16 >= 28) {
                                                        }
                                                        er7Var.h = format;
                                                        er7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && pth.y(j6)) || hif.A(j6));
                                                        StringBuilder sb42 = new StringBuilder();
                                                        String[] strArr22 = new String[1];
                                                        boolean[] zArr22 = new boolean[1];
                                                        if (gs7Var2.c) {
                                                        }
                                                        gs7 gs7Var62 = gs7Var2;
                                                        xj6 xj6Var132 = xj6Var2;
                                                        Intent intent32 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                                        intent32.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                        intent32.setFlags(67108864);
                                                        intent32.addCategory("android.intent.category.LAUNCHER");
                                                        n57Var6 = n57Var2;
                                                        if (n57Var2 != null) {
                                                        }
                                                        i21 = i17;
                                                        gs7Var4 = gs7Var62;
                                                        if (gs7Var4.c) {
                                                        }
                                                        j13 = j9;
                                                        qm8.r(j13, qm8.o(j6, "show extra notifications chatId ", " topicId "));
                                                        if (j13 != 0) {
                                                        }
                                                        String str222 = str9;
                                                        intent32.putExtra(str222, is7Var.currentAccount);
                                                        int i382 = i21;
                                                        PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent32, 1140850688);
                                                        m7g m7gVar2 = new m7g((byte) 13);
                                                        lq7 lq7Var22 = lq7Var;
                                                        if (lq7Var != null) {
                                                        }
                                                        ArrayList<w7c> arrayList272 = arrayList11;
                                                        bitmap4 = bitmap3;
                                                        Intent intent42 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                        intent42.addFlags(i8);
                                                        intent42.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                        intent42.putExtra(str7, j6);
                                                        int i392 = i13;
                                                        intent42.putExtra(str8, i392);
                                                        intent42.putExtra(str6, j13);
                                                        intent42.putExtra(str222, is7Var.currentAccount);
                                                        kq7 kq7Var22 = new kq7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent42, 167772160), md6.L0(2131748287));
                                                        kq7Var22.g = (byte) 2;
                                                        kq7Var22.h = false;
                                                        lq7 b32 = kq7Var22.b();
                                                        if (pth.B(j6)) {
                                                        }
                                                        if (str14 != null) {
                                                        }
                                                        long j252 = j8;
                                                        m7gVar2.e = tm6.o(j252, "tgaccount");
                                                        j7 = j252;
                                                        if (gs7Var4.c) {
                                                        }
                                                        wq7 wq7Var32 = new wq7(a.b);
                                                        wq7Var32.e(str10);
                                                        String str232 = str10;
                                                        wq7Var32.F.icon = R.drawable.notification;
                                                        wq7Var32.d(sb.toString());
                                                        wq7Var32.f(16, true);
                                                        wq7Var32.i = gs7Var4.c ? is7Var.H.size() : arrayList16.size();
                                                        wq7Var32.w = -15618822;
                                                        wq7Var32.r = false;
                                                        wq7Var32.F.when = j14;
                                                        wq7Var32.k = true;
                                                        wq7Var32.i(er7Var2);
                                                        wq7Var32.g = activity2;
                                                        m7gVar2.A(wq7Var32);
                                                        wq7Var32.s = String.valueOf(Long.MAX_VALUE - j14);
                                                        wq7Var32.f(8, (z3 && j6 == j && j13 == j2) ? false : true);
                                                        wq7Var32.u = "msg";
                                                        intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                        intent.putExtra("messageDate", i9);
                                                        intent.putExtra("dialogId", j6);
                                                        String str242 = str13;
                                                        intent.putExtra(str242, is7Var.currentAccount);
                                                        if (gs7Var4.c) {
                                                        }
                                                        if (n57Var6 != null) {
                                                        }
                                                        wq7Var32.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                        if (z9) {
                                                        }
                                                        if (n57Var6 != null) {
                                                        }
                                                        v7cVar = null;
                                                        exbVar = null;
                                                        if (v7cVar != null) {
                                                        }
                                                        j15 = gs7Var4.a;
                                                        if (j15 != 489000) {
                                                        }
                                                        if (arrayList3.size() == 1) {
                                                        }
                                                        if (pth.B(j6)) {
                                                        }
                                                        if (bitmap4 != null) {
                                                        }
                                                        if (!pm.r2(false)) {
                                                        }
                                                        if (jlbVar3 == null) {
                                                        }
                                                        w8dVar6 = w8dVar5;
                                                        boolean z212 = z9;
                                                        Notification notification62 = notification4;
                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                        }
                                                        xc4.b("showExtraNotifications: holders.add " + j6);
                                                        int intValue2 = num2.intValue();
                                                        boolean z222 = gs7Var4.c;
                                                        if (file7 != null) {
                                                        }
                                                        fs7 fs7Var2 = new fs7(is7Var2, intValue2, j16, z222, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                                                        arrayList5 = arrayList17;
                                                        arrayList5.add(fs7Var2);
                                                        is7Var2.h.k(j16, num4);
                                                        i27 = i7 + 1;
                                                        arrayList = arrayList5;
                                                        arrayList19 = arrayList3;
                                                        z5 = z9;
                                                        z6 = z8;
                                                        size = i6;
                                                        xj6Var12 = xj6Var7;
                                                        xj6Var11 = xj6Var8;
                                                        d = sharedPreferences;
                                                        e = j7;
                                                        b2 = notification5;
                                                        xj6Var2 = xj6Var9;
                                                    }
                                                    er7Var = (t98Var3 == null && (n57Var != null || !(n57Var.k.action instanceof x9c))) ? new er7(t98Var3) : new er7();
                                                    i16 = Build.VERSION.SDK_INT;
                                                    if (i16 >= 28 || ((pth.y(j6) && !z12) || hif.A(j6))) {
                                                        er7Var.h = format;
                                                    }
                                                    er7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && pth.y(j6)) || hif.A(j6));
                                                    StringBuilder sb422 = new StringBuilder();
                                                    String[] strArr222 = new String[1];
                                                    boolean[] zArr222 = new boolean[1];
                                                    if (gs7Var2.c) {
                                                        ArrayList arrayList28 = new ArrayList();
                                                        ArrayList arrayList29 = new ArrayList();
                                                        Pair N5 = is7Var.N(arrayList28, arrayList29);
                                                        int intValue3 = ((Integer) N5.first).intValue();
                                                        boolean booleanValue = ((Boolean) N5.second).booleanValue();
                                                        if (booleanValue) {
                                                            arrayList18 = arrayList29;
                                                            z17 = booleanValue;
                                                            sb422.append(md6.G(intValue3, "StoryNotificationHidden", new Object[0]));
                                                        } else {
                                                            arrayList18 = arrayList29;
                                                            z17 = booleanValue;
                                                            if (arrayList28.isEmpty()) {
                                                                xc4.b("showExtraNotifications: [" + j6 + "] continue; story but names is empty");
                                                                j7 = j23;
                                                                is7Var2 = is7Var;
                                                                xj6Var9 = xj6Var2;
                                                                arrayList5 = arrayList;
                                                                notification5 = notification4;
                                                                i27 = i7 + 1;
                                                                arrayList = arrayList5;
                                                                arrayList19 = arrayList3;
                                                                z5 = z9;
                                                                z6 = z8;
                                                                size = i6;
                                                                xj6Var12 = xj6Var7;
                                                                xj6Var11 = xj6Var8;
                                                                d = sharedPreferences;
                                                                e = j7;
                                                                b2 = notification5;
                                                                xj6Var2 = xj6Var9;
                                                            } else if (arrayList28.size() == 1) {
                                                                if (intValue3 == 1) {
                                                                    sb422.append(md6.N0("StoryNotificationSingle"));
                                                                } else {
                                                                    sb422.append(md6.G(intValue3, "StoryNotification1", arrayList28.get(0)));
                                                                }
                                                            } else if (arrayList28.size() == 2) {
                                                                sb422.append(md6.Z(2131743981, arrayList28.get(0), arrayList28.get(1)));
                                                            } else if (arrayList28.size() == 3 && is7Var.H.size() == 3) {
                                                                sb422.append(md6.Z(2131743980, e((String) arrayList28.get(0)), e((String) arrayList28.get(1)), e((String) arrayList28.get(2))));
                                                            } else {
                                                                sb422.append(md6.G(is7Var.H.size() - 2, "StoryNotification4", e((String) arrayList28.get(0)), e((String) arrayList28.get(1))));
                                                            }
                                                        }
                                                        j8 = j23;
                                                        long j26 = Long.MAX_VALUE;
                                                        int i40 = 0;
                                                        while (i40 < is7Var.H.size()) {
                                                            j26 = Math.min(((hs7) is7Var.H.get(i40)).e, j26);
                                                            i40++;
                                                            str21 = str21;
                                                        }
                                                        str9 = str21;
                                                        er7Var.i = Boolean.FALSE;
                                                        if (arrayList28.size() != 1 || z17) {
                                                            r12 = 0;
                                                            G = md6.G(intValue3, str4, new Object[0]);
                                                        } else {
                                                            r12 = 0;
                                                            G = (String) arrayList28.get(0);
                                                        }
                                                        t98 t98Var5 = new t98();
                                                        t98Var5.a = G;
                                                        t98Var5.b = null;
                                                        t98Var5.c = null;
                                                        t98Var5.d = null;
                                                        t98Var5.e = r12;
                                                        t98Var5.f = r12;
                                                        dr7 dr7Var = new dr7(sb422, j26, t98Var5);
                                                        ?? r4 = er7Var.e;
                                                        r4.add(dr7Var);
                                                        if (r4.size() > 25) {
                                                            r4.remove(r12);
                                                        }
                                                        er7Var2 = er7Var;
                                                        arrayList11 = null;
                                                        n57Var2 = n57Var;
                                                        j9 = j24;
                                                        arrayList10 = arrayList9;
                                                        str10 = G;
                                                        sb = sb422;
                                                        bitmap3 = !z17 ? I(arrayList18) : null;
                                                        i17 = 0;
                                                    } else {
                                                        str9 = "currentAccount";
                                                        j8 = j23;
                                                        int size6 = arrayList9.size() - 1;
                                                        ArrayList<w7c> arrayList30 = null;
                                                        int i41 = 0;
                                                        while (size6 >= 0) {
                                                            ArrayList arrayList31 = arrayList9;
                                                            int i42 = size6;
                                                            n57 n57Var9 = (n57) arrayList31.get(size6);
                                                            ArrayList<w7c> arrayList32 = arrayList30;
                                                            int i43 = i41;
                                                            long i210 = n57.i2(is7Var.currentAccount, n57Var9.k, is7Var.getMessagesController().A2(n57Var9));
                                                            if (j24 != i210) {
                                                                StringBuilder o2 = qm8.o(j6, str18, "] continue; topic id is not equal: topicId=");
                                                                gs7Var3 = gs7Var2;
                                                                arrayList12 = arrayList31;
                                                                j10 = j24;
                                                                o2.append(j10);
                                                                o2.append(" messageTopicId=");
                                                                o2.append(i210);
                                                                o2.append("; selfId=");
                                                                o2.append(is7Var.getUserConfig().e());
                                                                xc4.b(o2.toString());
                                                                sb2 = sb422;
                                                                n57Var5 = n57Var;
                                                                str11 = str18;
                                                            } else {
                                                                gs7Var3 = gs7Var2;
                                                                arrayList12 = arrayList31;
                                                                j10 = j24;
                                                                String s = is7Var.s(n57Var9, strArr222, zArr222);
                                                                int i44 = (j6 > 489001L ? 1 : (j6 == 489001L ? 0 : -1));
                                                                if (i44 == 0) {
                                                                    strArr222[0] = md6.L0(2131753076);
                                                                    str11 = str18;
                                                                    i18 = i44;
                                                                    i19 = 2131747494;
                                                                } else if (j6 != 489000 || n57Var9.a1() == null) {
                                                                    str11 = str18;
                                                                    i18 = i44;
                                                                    i19 = 2131747494;
                                                                    if (j6 == j8) {
                                                                        strArr222[0] = str5;
                                                                    } else if (pth.y(j6) && n57Var9.k.from_scheduled) {
                                                                        strArr222[0] = md6.L0(2131747494);
                                                                    }
                                                                } else {
                                                                    i19 = 2131747494;
                                                                    str11 = str18;
                                                                    i18 = i44;
                                                                    strArr222[0] = is7Var.getMessagesController().D1(n57Var9.a1().longValue());
                                                                }
                                                                if (s == null) {
                                                                    if (i21.a) {
                                                                        xc4.l("message text is null for " + n57Var9.j1() + " did = " + n57Var9.D0());
                                                                    }
                                                                    sb2 = sb422;
                                                                    n57Var5 = n57Var;
                                                                } else {
                                                                    if (sb422.length() > 0) {
                                                                        sb422.append("\n\n");
                                                                    }
                                                                    if (j6 != j8 && n57Var9.k.from_scheduled && pth.D(j6)) {
                                                                        s = String.format("%1$s: %2$s", md6.L0(i19), s);
                                                                        sb422.append(s);
                                                                    } else {
                                                                        String str25 = strArr222[0];
                                                                        if (str25 != null) {
                                                                            sb422.append(String.format("%1$s: %2$s", str25, s));
                                                                        } else {
                                                                            sb422.append(s);
                                                                        }
                                                                    }
                                                                    String str26 = s;
                                                                    int i45 = (j6 > 489000L ? 1 : (j6 == 489000L ? 0 : -1));
                                                                    if (i45 != 0 || n57Var9.a1() == null) {
                                                                        if (!pth.D(j6)) {
                                                                            if (z12) {
                                                                                j11 = -j6;
                                                                            } else if (pth.y(j6)) {
                                                                                j11 = n57Var9.Z1();
                                                                            }
                                                                        }
                                                                        j11 = j6;
                                                                    } else {
                                                                        j11 = n57Var9.a1().longValue();
                                                                    }
                                                                    j12 = j10;
                                                                    t98 t98Var6 = (t98) xj6Var2.f(j11 + (j10 << 16));
                                                                    String str27 = strArr222[0];
                                                                    sb2 = sb422;
                                                                    if (str27 == null) {
                                                                        if (!z8) {
                                                                            strArr = strArr222;
                                                                        } else if (!pth.y(j6)) {
                                                                            strArr = strArr222;
                                                                            if (Build.VERSION.SDK_INT > 27) {
                                                                                str27 = md6.L0(2131747550);
                                                                            }
                                                                        } else if (z12) {
                                                                            strArr = strArr222;
                                                                            if (Build.VERSION.SDK_INT > 27) {
                                                                                str27 = md6.L0(i12);
                                                                            }
                                                                        } else {
                                                                            strArr = strArr222;
                                                                            str27 = md6.L0(2131747552);
                                                                        }
                                                                        str27 = "";
                                                                    } else {
                                                                        strArr = strArr222;
                                                                    }
                                                                    if (t98Var6 == null || !TextUtils.equals(t98Var6.a, str27)) {
                                                                        zArr = zArr222;
                                                                        cu3 cu3Var2 = new cu3((byte) 28, false);
                                                                        cu3Var2.b = str27;
                                                                        if (!zArr[0] || pth.B(j6) || Build.VERSION.SDK_INT < 28) {
                                                                            er7Var3 = er7Var;
                                                                            str12 = "";
                                                                            n57Var3 = n57Var;
                                                                            n57Var4 = n57Var9;
                                                                        } else {
                                                                            if (pth.D(j6) || z12) {
                                                                                i20 = i45;
                                                                                er7Var3 = er7Var;
                                                                                str12 = "";
                                                                                file3 = file7;
                                                                            } else {
                                                                                i20 = i45;
                                                                                long Z1 = n57Var9.Z1();
                                                                                er7Var3 = er7Var;
                                                                                w8d b25 = is7Var.getMessagesController().b2(Long.valueOf(Z1));
                                                                                if (b25 == null && (b25 = is7Var.getMessagesStorage().l0(Z1)) != null) {
                                                                                    is7Var.getMessagesController().n4(b25, true, false);
                                                                                }
                                                                                if (b25 == null || (u9dVar2 = b25.photo) == null || (fileLocation6 = u9dVar2.photo_small) == null) {
                                                                                    str12 = "";
                                                                                } else {
                                                                                    str12 = "";
                                                                                    if (fileLocation6.volume_id != 0 && fileLocation6.local_id != 0) {
                                                                                        sc4 fileLoader2 = is7Var.getFileLoader();
                                                                                        TLRPC.FileLocation fileLocation10 = b25.photo.photo_small;
                                                                                        fileLoader2.getClass();
                                                                                        file3 = sc4.N(fileLocation10, true);
                                                                                    }
                                                                                }
                                                                                file3 = null;
                                                                            }
                                                                            if (file3 == null && i20 == 0 && n57Var9.a1() != null) {
                                                                                if (j11 >= 0) {
                                                                                    w8d b26 = is7Var.getMessagesController().b2(Long.valueOf(j11));
                                                                                    if (b26 != null && (u9dVar = b26.photo) != null && (fileLocation5 = u9dVar.photo_small) != null) {
                                                                                        n57Var3 = n57Var;
                                                                                        n57Var4 = n57Var9;
                                                                                        if (fileLocation5.volume_id != 0 && fileLocation5.local_id != 0) {
                                                                                            sc4 fileLoader3 = is7Var.getFileLoader();
                                                                                            TLRPC.FileLocation fileLocation11 = b26.photo.photo_small;
                                                                                            fileLoader3.getClass();
                                                                                            N = sc4.N(fileLocation11, true);
                                                                                            file3 = N;
                                                                                        }
                                                                                        K(j6, file3, cu3Var2);
                                                                                        if (file3 == null && !z8 && i18 != 0) {
                                                                                            J(is7Var.getMessagesController().f2(!z12 ? j6 : j11), cu3Var2);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    n57Var3 = n57Var;
                                                                                    n57Var4 = n57Var9;
                                                                                    jlb O02 = is7Var.getMessagesController().O0(Long.valueOf(-j11));
                                                                                    if (O02 != null && (cobVar = O02.photo) != null && (fileLocation4 = cobVar.photo_small) != null && fileLocation4.volume_id != 0 && fileLocation4.local_id != 0) {
                                                                                        sc4 fileLoader4 = is7Var.getFileLoader();
                                                                                        TLRPC.FileLocation fileLocation12 = O02.photo.photo_small;
                                                                                        fileLoader4.getClass();
                                                                                        N = sc4.N(fileLocation12, true);
                                                                                        file3 = N;
                                                                                    }
                                                                                    K(j6, file3, cu3Var2);
                                                                                    if (file3 == null) {
                                                                                        J(is7Var.getMessagesController().f2(!z12 ? j6 : j11), cu3Var2);
                                                                                    }
                                                                                }
                                                                            }
                                                                            n57Var3 = n57Var;
                                                                            n57Var4 = n57Var9;
                                                                            K(j6, file3, cu3Var2);
                                                                            if (file3 == null) {
                                                                            }
                                                                        }
                                                                        t98Var6 = cu3Var2.c();
                                                                        jlbVar4 = jlbVar3;
                                                                        if (jlbVar3 == null || j11 != (-jlbVar4.id)) {
                                                                            xj6Var2.k(j11, t98Var6);
                                                                        }
                                                                    } else {
                                                                        er7Var3 = er7Var;
                                                                        n57Var3 = n57Var;
                                                                        n57Var4 = n57Var9;
                                                                        zArr = zArr222;
                                                                        jlbVar4 = jlbVar3;
                                                                        str12 = "";
                                                                    }
                                                                    if (pth.B(j6)) {
                                                                        jlbVar3 = jlbVar4;
                                                                        n57Var5 = n57Var3;
                                                                        xj6Var10 = xj6Var2;
                                                                        er7Var4 = er7Var3;
                                                                        dr7 dr7Var2 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                        ArrayList arrayList33 = er7Var4.e;
                                                                        arrayList33.add(dr7Var2);
                                                                        if (arrayList33.size() > 25) {
                                                                            arrayList33.remove(0);
                                                                        }
                                                                    } else {
                                                                        if (!zArr[0] || Build.VERSION.SDK_INT < 28 || ((ActivityManager) a.b.getSystemService("activity")).isLowRamDevice() || z8 || n57Var4.y4() || !(n57Var4.D == 1 || n57Var4.G4())) {
                                                                            jlbVar3 = jlbVar4;
                                                                            n57Var5 = n57Var3;
                                                                            xj6Var10 = xj6Var2;
                                                                        } else {
                                                                            sc4 fileLoader5 = is7Var.getFileLoader();
                                                                            a9c a9cVar2 = n57Var4.k;
                                                                            fileLoader5.getClass();
                                                                            File O = sc4.O(a9cVar2);
                                                                            if (O.exists() && n57Var4.E2()) {
                                                                                File parentFile = O.getParentFile();
                                                                                StringBuilder sb5 = new StringBuilder();
                                                                                jlbVar3 = jlbVar4;
                                                                                sb5.append(O.getName());
                                                                                sb5.append(".blur.jpg");
                                                                                File file8 = new File(parentFile, sb5.toString());
                                                                                if (file8.exists()) {
                                                                                    file6 = O;
                                                                                    n57Var5 = n57Var3;
                                                                                    xj6Var10 = xj6Var2;
                                                                                } else {
                                                                                    try {
                                                                                        decodeFile = BitmapFactory.decodeFile(O.getAbsolutePath());
                                                                                        D = Utilities.D(decodeFile);
                                                                                        decodeFile.recycle();
                                                                                        file6 = O;
                                                                                    } catch (Exception e2) {
                                                                                        e = e2;
                                                                                        file6 = O;
                                                                                    }
                                                                                    try {
                                                                                        createScaledBitmap = Bitmap.createScaledBitmap(D, decodeFile.getWidth(), decodeFile.getHeight(), true);
                                                                                        Utilities.stackBlurBitmap(createScaledBitmap, 5);
                                                                                        D.recycle();
                                                                                        canvas = new Canvas(createScaledBitmap);
                                                                                        n57Var5 = n57Var3;
                                                                                    } catch (Exception e3) {
                                                                                        e = e3;
                                                                                        n57Var5 = n57Var3;
                                                                                        xj6Var10 = xj6Var2;
                                                                                        xc4.f(e);
                                                                                        file5 = file8;
                                                                                        file4 = file6;
                                                                                        dr7 dr7Var3 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                                        String str28 = !n57Var4.G4() ? "image/webp" : "image/jpeg";
                                                                                        if (file4.exists()) {
                                                                                        }
                                                                                        if (c2 != null) {
                                                                                        }
                                                                                        er7Var4 = er7Var3;
                                                                                        dr7 dr7Var4 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                                        arrayList14 = er7Var4.e;
                                                                                        arrayList14.add(dr7Var4);
                                                                                        if (arrayList14.size() > 25) {
                                                                                        }
                                                                                        c = 0;
                                                                                        if (zArr[c]) {
                                                                                        }
                                                                                        if (j6 == 777000) {
                                                                                        }
                                                                                        arrayList13 = arrayList32;
                                                                                        i41 = i43;
                                                                                        arrayList30 = arrayList13;
                                                                                        size6 = i42 - 1;
                                                                                        er7Var = er7Var4;
                                                                                        sb422 = sb2;
                                                                                        strArr222 = strArr;
                                                                                        gs7Var2 = gs7Var3;
                                                                                        arrayList9 = arrayList12;
                                                                                        str18 = str11;
                                                                                        j24 = j12;
                                                                                        zArr222 = zArr;
                                                                                        n57Var = n57Var5;
                                                                                        xj6Var2 = xj6Var10;
                                                                                    }
                                                                                    try {
                                                                                        is7Var.j0.h(im2.p(-1, 82));
                                                                                        xj6Var10 = xj6Var2;
                                                                                    } catch (Exception e4) {
                                                                                        e = e4;
                                                                                        xj6Var10 = xj6Var2;
                                                                                        xc4.f(e);
                                                                                        file5 = file8;
                                                                                        file4 = file6;
                                                                                        dr7 dr7Var32 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                                        String str282 = !n57Var4.G4() ? "image/webp" : "image/jpeg";
                                                                                        if (file4.exists()) {
                                                                                        }
                                                                                        if (c2 != null) {
                                                                                        }
                                                                                        er7Var4 = er7Var3;
                                                                                        dr7 dr7Var42 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                                        arrayList14 = er7Var4.e;
                                                                                        arrayList14.add(dr7Var42);
                                                                                        if (arrayList14.size() > 25) {
                                                                                        }
                                                                                        c = 0;
                                                                                        if (zArr[c]) {
                                                                                        }
                                                                                        if (j6 == 777000) {
                                                                                        }
                                                                                        arrayList13 = arrayList32;
                                                                                        i41 = i43;
                                                                                        arrayList30 = arrayList13;
                                                                                        size6 = i42 - 1;
                                                                                        er7Var = er7Var4;
                                                                                        sb422 = sb2;
                                                                                        strArr222 = strArr;
                                                                                        gs7Var2 = gs7Var3;
                                                                                        arrayList9 = arrayList12;
                                                                                        str18 = str11;
                                                                                        j24 = j12;
                                                                                        zArr222 = zArr;
                                                                                        n57Var = n57Var5;
                                                                                        xj6Var2 = xj6Var10;
                                                                                    }
                                                                                    try {
                                                                                        is7Var.j0.setBounds(0, 0, createScaledBitmap.getWidth(), createScaledBitmap.getHeight());
                                                                                        is7Var.j0.draw(canvas);
                                                                                        FileOutputStream fileOutputStream = new FileOutputStream(file8);
                                                                                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                                                                        fileOutputStream.close();
                                                                                        createScaledBitmap.recycle();
                                                                                        file5 = file8;
                                                                                        file4 = file5;
                                                                                    } catch (Exception e5) {
                                                                                        e = e5;
                                                                                        xc4.f(e);
                                                                                        file5 = file8;
                                                                                        file4 = file6;
                                                                                        dr7 dr7Var322 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                                        String str2822 = !n57Var4.G4() ? "image/webp" : "image/jpeg";
                                                                                        if (file4.exists()) {
                                                                                        }
                                                                                        if (c2 != null) {
                                                                                        }
                                                                                        er7Var4 = er7Var3;
                                                                                        dr7 dr7Var422 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                                        arrayList14 = er7Var4.e;
                                                                                        arrayList14.add(dr7Var422);
                                                                                        if (arrayList14.size() > 25) {
                                                                                        }
                                                                                        c = 0;
                                                                                        if (zArr[c]) {
                                                                                        }
                                                                                        if (j6 == 777000) {
                                                                                        }
                                                                                        arrayList13 = arrayList32;
                                                                                        i41 = i43;
                                                                                        arrayList30 = arrayList13;
                                                                                        size6 = i42 - 1;
                                                                                        er7Var = er7Var4;
                                                                                        sb422 = sb2;
                                                                                        strArr222 = strArr;
                                                                                        gs7Var2 = gs7Var3;
                                                                                        arrayList9 = arrayList12;
                                                                                        str18 = str11;
                                                                                        j24 = j12;
                                                                                        zArr222 = zArr;
                                                                                        n57Var = n57Var5;
                                                                                        xj6Var2 = xj6Var10;
                                                                                    }
                                                                                }
                                                                                file5 = file8;
                                                                                file4 = file6;
                                                                            } else {
                                                                                jlbVar3 = jlbVar4;
                                                                                n57Var5 = n57Var3;
                                                                                xj6Var10 = xj6Var2;
                                                                                file4 = O;
                                                                                file5 = null;
                                                                            }
                                                                            dr7 dr7Var3222 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                            String str28222 = !n57Var4.G4() ? "image/webp" : "image/jpeg";
                                                                            if (file4.exists()) {
                                                                                if (is7Var.getFileLoader().V(file4.getName())) {
                                                                                    Uri.Builder scheme = new Uri.Builder().scheme("content");
                                                                                    String str29 = NotificationImageProvider.d;
                                                                                    if (str29 == null) {
                                                                                        a.d();
                                                                                        str29 = "org.telegram.messenger.beta.notification_image_provider";
                                                                                        NotificationImageProvider.d = "org.telegram.messenger.beta.notification_image_provider";
                                                                                    }
                                                                                    c2 = scheme.authority(str29).appendPath("msg_media_raw").appendPath(is7Var.currentAccount + str12).appendPath(file4.getName()).appendQueryParameter("final_path", file4.getAbsolutePath()).build();
                                                                                }
                                                                                c2 = null;
                                                                            } else {
                                                                                try {
                                                                                    Context context = a.b;
                                                                                    StringBuilder sb6 = new StringBuilder();
                                                                                    a.d();
                                                                                    sb6.append("org.telegram.messenger.beta");
                                                                                    sb6.append(".provider");
                                                                                    c2 = FileProvider.c(context, sb6.toString(), file4);
                                                                                } catch (Exception e6) {
                                                                                    xc4.f(e6);
                                                                                }
                                                                            }
                                                                            if (c2 != null) {
                                                                                dr7Var3222.e = str28222;
                                                                                dr7Var3222.f = c2;
                                                                                er7Var4 = er7Var3;
                                                                                ArrayList arrayList34 = er7Var4.e;
                                                                                arrayList34.add(dr7Var3222);
                                                                                if (arrayList34.size() > 25) {
                                                                                    arrayList34.remove(0);
                                                                                }
                                                                                a.b.grantUriPermission("com.android.systemui", c2, 1);
                                                                                pm.i3(new qo7(c2, file5, (byte) 7), 20000L);
                                                                                if (!TextUtils.isEmpty(n57Var4.z)) {
                                                                                    dr7 dr7Var5 = new dr7(n57Var4.z, n57Var4.k.date * 1000, t98Var6);
                                                                                    ArrayList arrayList35 = er7Var4.e;
                                                                                    arrayList35.add(dr7Var5);
                                                                                    if (arrayList35.size() > 25) {
                                                                                        arrayList35.remove(0);
                                                                                    }
                                                                                }
                                                                                c = 0;
                                                                                if (zArr[c] && !z8 && n57Var4.d5()) {
                                                                                    arrayList15 = er7Var4.e;
                                                                                    if (!arrayList15.isEmpty()) {
                                                                                        sc4 fileLoader6 = is7Var.getFileLoader();
                                                                                        a9c a9cVar3 = n57Var4.k;
                                                                                        fileLoader6.getClass();
                                                                                        File O2 = sc4.O(a9cVar3);
                                                                                        if (O2.exists()) {
                                                                                            if (Build.VERSION.SDK_INT >= 24) {
                                                                                                try {
                                                                                                    Context context2 = a.b;
                                                                                                    StringBuilder sb7 = new StringBuilder();
                                                                                                    a.d();
                                                                                                    sb7.append("org.telegram.messenger.beta");
                                                                                                    sb7.append(".provider");
                                                                                                    uri2 = FileProvider.c(context2, sb7.toString(), O2);
                                                                                                } catch (Exception unused3) {
                                                                                                    uri2 = null;
                                                                                                }
                                                                                            } else {
                                                                                                uri2 = Uri.fromFile(O2);
                                                                                            }
                                                                                            if (uri2 != null) {
                                                                                                dr7 dr7Var6 = (dr7) b50.g(1, arrayList15);
                                                                                                dr7Var6.e = "audio/ogg";
                                                                                                dr7Var6.f = uri2;
                                                                                            }
                                                                                        } else if (n57Var4.I0() != null) {
                                                                                            String u2 = sc4.u(n57Var4.I0());
                                                                                            if (!is7Var.s.contains(u2)) {
                                                                                                is7Var.s.add(u2);
                                                                                                is7Var.getFileLoader().a0(n57Var4.I0(), n57Var4, 3, 0);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        er7Var4 = er7Var3;
                                                                        dr7 dr7Var4222 = new dr7(str26, n57Var4.k.date * 1000, t98Var6);
                                                                        arrayList14 = er7Var4.e;
                                                                        arrayList14.add(dr7Var4222);
                                                                        if (arrayList14.size() > 25) {
                                                                            c = 0;
                                                                            arrayList14.remove(0);
                                                                            if (zArr[c]) {
                                                                                arrayList15 = er7Var4.e;
                                                                                if (!arrayList15.isEmpty()) {
                                                                                }
                                                                            }
                                                                        }
                                                                        c = 0;
                                                                        if (zArr[c]) {
                                                                        }
                                                                    }
                                                                    if (j6 == 777000) {
                                                                        rqc rqcVar2 = n57Var4.k.reply_markup;
                                                                        if (rqcVar2 instanceof sqc) {
                                                                            arrayList13 = ((sqc) rqcVar2).rows;
                                                                            i41 = n57Var4.j1();
                                                                            arrayList30 = arrayList13;
                                                                            size6 = i42 - 1;
                                                                            er7Var = er7Var4;
                                                                            sb422 = sb2;
                                                                            strArr222 = strArr;
                                                                            gs7Var2 = gs7Var3;
                                                                            arrayList9 = arrayList12;
                                                                            str18 = str11;
                                                                            j24 = j12;
                                                                            zArr222 = zArr;
                                                                            n57Var = n57Var5;
                                                                            xj6Var2 = xj6Var10;
                                                                        }
                                                                    }
                                                                    arrayList13 = arrayList32;
                                                                    i41 = i43;
                                                                    arrayList30 = arrayList13;
                                                                    size6 = i42 - 1;
                                                                    er7Var = er7Var4;
                                                                    sb422 = sb2;
                                                                    strArr222 = strArr;
                                                                    gs7Var2 = gs7Var3;
                                                                    arrayList9 = arrayList12;
                                                                    str18 = str11;
                                                                    j24 = j12;
                                                                    zArr222 = zArr;
                                                                    n57Var = n57Var5;
                                                                    xj6Var2 = xj6Var10;
                                                                }
                                                            }
                                                            j12 = j10;
                                                            xj6Var10 = xj6Var2;
                                                            strArr = strArr222;
                                                            zArr = zArr222;
                                                            er7Var4 = er7Var;
                                                            arrayList13 = arrayList32;
                                                            i41 = i43;
                                                            arrayList30 = arrayList13;
                                                            size6 = i42 - 1;
                                                            er7Var = er7Var4;
                                                            sb422 = sb2;
                                                            strArr222 = strArr;
                                                            gs7Var2 = gs7Var3;
                                                            arrayList9 = arrayList12;
                                                            str18 = str11;
                                                            j24 = j12;
                                                            zArr222 = zArr;
                                                            n57Var = n57Var5;
                                                            xj6Var2 = xj6Var10;
                                                        }
                                                        er7Var2 = er7Var;
                                                        n57Var2 = n57Var;
                                                        j9 = j24;
                                                        arrayList10 = arrayList9;
                                                        sb = sb422;
                                                        str10 = str5;
                                                        bitmap3 = bitmap2;
                                                        arrayList11 = arrayList30;
                                                        i17 = i41;
                                                    }
                                                    gs7 gs7Var622 = gs7Var2;
                                                    xj6 xj6Var1322 = xj6Var2;
                                                    Intent intent322 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                                    intent322.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    intent322.setFlags(67108864);
                                                    intent322.addCategory("android.intent.category.LAUNCHER");
                                                    n57Var6 = n57Var2;
                                                    if (n57Var2 != null) {
                                                        if (n57Var6.O) {
                                                            intent322.putExtra("oauth_url", n57Var6.b);
                                                        } else if (n57Var6.J) {
                                                            intent322.putExtra("storyId", Math.abs(n57Var6.j1()));
                                                        } else if (n57Var6.N) {
                                                            i21 = i17;
                                                            if (j6 < 0) {
                                                                intent322.putExtra("chatId", -j6);
                                                            } else if (j6 > 0) {
                                                                intent322.putExtra("userId", j6);
                                                            }
                                                            intent322.putExtra("storyId", Math.abs(n57Var6.j1()));
                                                            gs7Var4 = gs7Var622;
                                                            j13 = j9;
                                                            qm8.r(j13, qm8.o(j6, "show extra notifications chatId ", " topicId "));
                                                            if (j13 != 0) {
                                                                intent322.putExtra("topicId", j13);
                                                            }
                                                            String str2222 = str9;
                                                            intent322.putExtra(str2222, is7Var.currentAccount);
                                                            int i3822 = i21;
                                                            PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent322, 1140850688);
                                                            m7g m7gVar22 = new m7g((byte) 13);
                                                            lq7 lq7Var222 = lq7Var;
                                                            if (lq7Var != null) {
                                                                m7gVar22.l(lq7Var222);
                                                            }
                                                            ArrayList<w7c> arrayList2722 = arrayList11;
                                                            bitmap4 = bitmap3;
                                                            Intent intent422 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                            intent422.addFlags(i8);
                                                            intent422.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                            intent422.putExtra(str7, j6);
                                                            int i3922 = i13;
                                                            intent422.putExtra(str8, i3922);
                                                            intent422.putExtra(str6, j13);
                                                            intent422.putExtra(str2222, is7Var.currentAccount);
                                                            kq7 kq7Var222 = new kq7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent422, 167772160), md6.L0(2131748287));
                                                            kq7Var222.g = (byte) 2;
                                                            kq7Var222.h = false;
                                                            lq7 b322 = kq7Var222.b();
                                                            if (pth.B(j6)) {
                                                                str13 = str2222;
                                                                str14 = j6 != r0 ? "tgenc" + pth.h(j6) + "_" + i3922 : null;
                                                            } else if (pth.D(j6)) {
                                                                str14 = "tguser" + j6 + "_" + i3922;
                                                                str13 = str2222;
                                                            } else {
                                                                StringBuilder sb8 = new StringBuilder("tgchat");
                                                                str13 = str2222;
                                                                sb8.append(-j6);
                                                                sb8.append("_");
                                                                sb8.append(i3922);
                                                                str14 = sb8.toString();
                                                            }
                                                            if (str14 != null) {
                                                                m7gVar22.d = str14;
                                                                m7g m7gVar3 = new m7g((byte) 13);
                                                                m7gVar3.d = "summary_".concat(str14);
                                                                m7gVar3.A(wq7Var);
                                                            }
                                                            long j2522 = j8;
                                                            m7gVar22.e = tm6.o(j2522, "tgaccount");
                                                            j7 = j2522;
                                                            if (gs7Var4.c) {
                                                                j14 = Long.MAX_VALUE;
                                                                for (int i46 = 0; i46 < is7Var.H.size(); i46++) {
                                                                    j14 = Math.min(((hs7) is7Var.H.get(i46)).e, j14);
                                                                }
                                                                arrayList16 = arrayList10;
                                                            } else {
                                                                arrayList16 = arrayList10;
                                                                j14 = ((n57) arrayList16.get(0)).k.date * 1000;
                                                            }
                                                            wq7 wq7Var322 = new wq7(a.b);
                                                            wq7Var322.e(str10);
                                                            String str2322 = str10;
                                                            wq7Var322.F.icon = R.drawable.notification;
                                                            wq7Var322.d(sb.toString());
                                                            wq7Var322.f(16, true);
                                                            wq7Var322.i = gs7Var4.c ? is7Var.H.size() : arrayList16.size();
                                                            wq7Var322.w = -15618822;
                                                            wq7Var322.r = false;
                                                            wq7Var322.F.when = j14;
                                                            wq7Var322.k = true;
                                                            wq7Var322.i(er7Var2);
                                                            wq7Var322.g = activity22;
                                                            m7gVar22.A(wq7Var322);
                                                            wq7Var322.s = String.valueOf(Long.MAX_VALUE - j14);
                                                            wq7Var322.f(8, (z3 && j6 == j && j13 == j2) ? false : true);
                                                            wq7Var322.u = "msg";
                                                            intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                            intent.putExtra("messageDate", i9);
                                                            intent.putExtra("dialogId", j6);
                                                            String str2422 = str13;
                                                            intent.putExtra(str2422, is7Var.currentAccount);
                                                            if (gs7Var4.c) {
                                                                intent.putExtra("story", true);
                                                            }
                                                            if (n57Var6 != null && n57Var6.J) {
                                                                intent.putExtra("storyReaction", true);
                                                            }
                                                            wq7Var322.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                            if (z9) {
                                                                wq7Var322.q = is7Var.i0;
                                                                wq7Var322.C = true;
                                                            }
                                                            if (n57Var6 != null && (a9cVar = n57Var6.k) != null) {
                                                                rqcVar = a9cVar.reply_markup;
                                                                if (rqcVar instanceof sqc) {
                                                                    sqc sqcVar = (sqc) rqcVar;
                                                                    v7cVar = null;
                                                                    exbVar = null;
                                                                    for (int i47 = 0; i47 < sqcVar.rows.size(); i47++) {
                                                                        int i48 = 0;
                                                                        while (true) {
                                                                            if (i48 >= sqcVar.rows.get(i47).buttons.size()) {
                                                                                break;
                                                                            }
                                                                            v7c v7cVar2 = sqcVar.rows.get(i47).buttons.get(i48);
                                                                            exb exbVar2 = (exb) ovd.b(v7cVar2, exb.class);
                                                                            if (exbVar2 != null) {
                                                                                v7cVar = v7cVar2;
                                                                                exbVar = exbVar2;
                                                                                break;
                                                                            } else {
                                                                                i48++;
                                                                                exbVar = exbVar2;
                                                                            }
                                                                        }
                                                                        if (v7cVar != null) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (v7cVar != null) {
                                                                        Intent intent5 = new Intent(a.b, (Class<?>) CopyCodeReceiver.class);
                                                                        intent5.addFlags(32);
                                                                        intent5.setAction("org.telegram.messenger.ACTION_COPY_CODE");
                                                                        intent5.putExtra("text", exbVar.copy_text);
                                                                        kq7 kq7Var3 = new kq7(R.drawable.msg_copy, PendingIntent.getBroadcast(a.b, num2.intValue(), intent5, 167772160), v7cVar.text);
                                                                        kq7Var3.h = false;
                                                                        wq7Var322.b.add(kq7Var3.b());
                                                                    }
                                                                    j15 = gs7Var4.a;
                                                                    if (j15 != 489000 && j15 != 489001) {
                                                                        if (lq7Var222 != null) {
                                                                            wq7Var322.b.add(lq7Var222);
                                                                        }
                                                                        if (!z8 && !gs7Var4.c && (n57Var6 == null || !n57Var6.J)) {
                                                                            wq7Var322.b.add(b322);
                                                                        }
                                                                    }
                                                                    if (arrayList3.size() == 1 && !TextUtils.isEmpty(str) && !gs7Var4.c) {
                                                                        wq7Var322.j(str);
                                                                    }
                                                                    if (pth.B(j6)) {
                                                                        wq7Var322.t = true;
                                                                    }
                                                                    if (bitmap4 != null) {
                                                                        wq7Var322.g(bitmap4);
                                                                    }
                                                                    if (!pm.r2(false) && !yda.A && arrayList2722 != null) {
                                                                        size3 = arrayList2722.size();
                                                                        i25 = 0;
                                                                        while (i25 < size3) {
                                                                            ArrayList<w7c> arrayList36 = arrayList2722;
                                                                            w7c w7cVar = arrayList36.get(i25);
                                                                            int size7 = w7cVar.buttons.size();
                                                                            int i49 = 0;
                                                                            while (i49 < size7) {
                                                                                v7c v7cVar3 = w7cVar.buttons.get(i49);
                                                                                dxb dxbVar = (dxb) ovd.b(v7cVar3, dxb.class);
                                                                                if (dxbVar != null) {
                                                                                    i26 = size3;
                                                                                    Intent intent6 = new Intent(a.b, (Class<?>) NotificationCallbackReceiver.class);
                                                                                    intent6.putExtra(str2422, is7Var.currentAccount);
                                                                                    intent6.putExtra("did", j6);
                                                                                    byte[] bArr = dxbVar.data;
                                                                                    if (bArr != null) {
                                                                                        intent6.putExtra("data", bArr);
                                                                                    }
                                                                                    intent6.putExtra("mid", i3822);
                                                                                    String str30 = v7cVar3.text;
                                                                                    Context context3 = a.b;
                                                                                    int i50 = is7Var.L;
                                                                                    is7Var.L = i50 + 1;
                                                                                    wq7Var322.a(0, PendingIntent.getBroadcast(context3, i50, intent6, 167772160), str30);
                                                                                } else {
                                                                                    i26 = size3;
                                                                                }
                                                                                i49++;
                                                                                size3 = i26;
                                                                            }
                                                                            i25++;
                                                                            arrayList2722 = arrayList36;
                                                                        }
                                                                    }
                                                                    if (jlbVar3 == null || w8dVar5 == null) {
                                                                        w8dVar6 = w8dVar5;
                                                                    } else {
                                                                        w8dVar6 = w8dVar5;
                                                                        String str31 = w8dVar6.phone;
                                                                        if (str31 != null && str31.length() > 0) {
                                                                            String str32 = "tel:+" + w8dVar6.phone;
                                                                            if (!str32.isEmpty()) {
                                                                                wq7Var322.G.add(str32);
                                                                            }
                                                                        }
                                                                    }
                                                                    boolean z2122 = z9;
                                                                    Notification notification622 = notification4;
                                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                                        b0(notification622, wq7Var322, z2122);
                                                                    }
                                                                    xc4.b("showExtraNotifications: holders.add " + j6);
                                                                    int intValue22 = num2.intValue();
                                                                    boolean z2222 = gs7Var4.c;
                                                                    if (file7 != null) {
                                                                        str15 = file7.getName();
                                                                        jArr2 = jArr;
                                                                        i22 = i;
                                                                        uri3 = uri;
                                                                        i23 = i2;
                                                                        z14 = z;
                                                                        z15 = z3;
                                                                        i24 = i3;
                                                                        wq7Var2 = wq7Var322;
                                                                        z9 = z2122;
                                                                        notification5 = notification622;
                                                                        j16 = j6;
                                                                        arrayList17 = arrayList;
                                                                        num4 = num2;
                                                                        jlbVar5 = jlbVar3;
                                                                        j17 = j13;
                                                                        xj6Var9 = xj6Var1322;
                                                                        j18 = j2;
                                                                        str17 = str2;
                                                                        z16 = z2;
                                                                        w8dVar7 = w8dVar6;
                                                                        is7Var2 = is7Var;
                                                                        str16 = str2322;
                                                                    } else {
                                                                        str15 = null;
                                                                        jArr2 = jArr;
                                                                        i22 = i;
                                                                        uri3 = uri;
                                                                        i23 = i2;
                                                                        z14 = z;
                                                                        z15 = z3;
                                                                        i24 = i3;
                                                                        w8dVar7 = w8dVar6;
                                                                        wq7Var2 = wq7Var322;
                                                                        z9 = z2122;
                                                                        is7Var2 = is7Var;
                                                                        notification5 = notification622;
                                                                        j16 = j6;
                                                                        arrayList17 = arrayList;
                                                                        str16 = str2322;
                                                                        num4 = num2;
                                                                        jlbVar5 = jlbVar3;
                                                                        j17 = j13;
                                                                        xj6Var9 = xj6Var1322;
                                                                        j18 = j2;
                                                                        str17 = str2;
                                                                        z16 = z2;
                                                                    }
                                                                    fs7 fs7Var22 = new fs7(is7Var2, intValue22, j16, z2222, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                                                                    arrayList5 = arrayList17;
                                                                    arrayList5.add(fs7Var22);
                                                                    is7Var2.h.k(j16, num4);
                                                                    i27 = i7 + 1;
                                                                    arrayList = arrayList5;
                                                                    arrayList19 = arrayList3;
                                                                    z5 = z9;
                                                                    z6 = z8;
                                                                    size = i6;
                                                                    xj6Var12 = xj6Var7;
                                                                    xj6Var11 = xj6Var8;
                                                                    d = sharedPreferences;
                                                                    e = j7;
                                                                    b2 = notification5;
                                                                    xj6Var2 = xj6Var9;
                                                                }
                                                            }
                                                            v7cVar = null;
                                                            exbVar = null;
                                                            if (v7cVar != null) {
                                                            }
                                                            j15 = gs7Var4.a;
                                                            if (j15 != 489000) {
                                                                if (lq7Var222 != null) {
                                                                }
                                                                if (!z8) {
                                                                    wq7Var322.b.add(b322);
                                                                }
                                                            }
                                                            if (arrayList3.size() == 1) {
                                                                wq7Var322.j(str);
                                                            }
                                                            if (pth.B(j6)) {
                                                            }
                                                            if (bitmap4 != null) {
                                                            }
                                                            if (!pm.r2(false)) {
                                                                size3 = arrayList2722.size();
                                                                i25 = 0;
                                                                while (i25 < size3) {
                                                                }
                                                            }
                                                            if (jlbVar3 == null) {
                                                            }
                                                            w8dVar6 = w8dVar5;
                                                            boolean z21222 = z9;
                                                            Notification notification6222 = notification4;
                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                            }
                                                            xc4.b("showExtraNotifications: holders.add " + j6);
                                                            int intValue222 = num2.intValue();
                                                            boolean z22222 = gs7Var4.c;
                                                            if (file7 != null) {
                                                            }
                                                            fs7 fs7Var222 = new fs7(is7Var2, intValue222, j16, z22222, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                                                            arrayList5 = arrayList17;
                                                            arrayList5.add(fs7Var222);
                                                            is7Var2.h.k(j16, num4);
                                                            i27 = i7 + 1;
                                                            arrayList = arrayList5;
                                                            arrayList19 = arrayList3;
                                                            z5 = z9;
                                                            z6 = z8;
                                                            size = i6;
                                                            xj6Var12 = xj6Var7;
                                                            xj6Var11 = xj6Var8;
                                                            d = sharedPreferences;
                                                            e = j7;
                                                            b2 = notification5;
                                                            xj6Var2 = xj6Var9;
                                                        }
                                                        i21 = i17;
                                                        gs7Var4 = gs7Var622;
                                                        j13 = j9;
                                                        qm8.r(j13, qm8.o(j6, "show extra notifications chatId ", " topicId "));
                                                        if (j13 != 0) {
                                                        }
                                                        String str22222 = str9;
                                                        intent322.putExtra(str22222, is7Var.currentAccount);
                                                        int i38222 = i21;
                                                        PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent322, 1140850688);
                                                        m7g m7gVar222 = new m7g((byte) 13);
                                                        lq7 lq7Var2222 = lq7Var;
                                                        if (lq7Var != null) {
                                                        }
                                                        ArrayList<w7c> arrayList27222 = arrayList11;
                                                        bitmap4 = bitmap3;
                                                        Intent intent4222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                        intent4222.addFlags(i8);
                                                        intent4222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                        intent4222.putExtra(str7, j6);
                                                        int i39222 = i13;
                                                        intent4222.putExtra(str8, i39222);
                                                        intent4222.putExtra(str6, j13);
                                                        intent4222.putExtra(str22222, is7Var.currentAccount);
                                                        kq7 kq7Var2222 = new kq7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent4222, 167772160), md6.L0(2131748287));
                                                        kq7Var2222.g = (byte) 2;
                                                        kq7Var2222.h = false;
                                                        lq7 b3222 = kq7Var2222.b();
                                                        if (pth.B(j6)) {
                                                        }
                                                        if (str14 != null) {
                                                        }
                                                        long j25222 = j8;
                                                        m7gVar222.e = tm6.o(j25222, "tgaccount");
                                                        j7 = j25222;
                                                        if (gs7Var4.c) {
                                                        }
                                                        wq7 wq7Var3222 = new wq7(a.b);
                                                        wq7Var3222.e(str10);
                                                        String str23222 = str10;
                                                        wq7Var3222.F.icon = R.drawable.notification;
                                                        wq7Var3222.d(sb.toString());
                                                        wq7Var3222.f(16, true);
                                                        wq7Var3222.i = gs7Var4.c ? is7Var.H.size() : arrayList16.size();
                                                        wq7Var3222.w = -15618822;
                                                        wq7Var3222.r = false;
                                                        wq7Var3222.F.when = j14;
                                                        wq7Var3222.k = true;
                                                        wq7Var3222.i(er7Var2);
                                                        wq7Var3222.g = activity222;
                                                        m7gVar222.A(wq7Var3222);
                                                        wq7Var3222.s = String.valueOf(Long.MAX_VALUE - j14);
                                                        wq7Var3222.f(8, (z3 && j6 == j && j13 == j2) ? false : true);
                                                        wq7Var3222.u = "msg";
                                                        intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                        intent.putExtra("messageDate", i9);
                                                        intent.putExtra("dialogId", j6);
                                                        String str24222 = str13;
                                                        intent.putExtra(str24222, is7Var.currentAccount);
                                                        if (gs7Var4.c) {
                                                        }
                                                        if (n57Var6 != null) {
                                                            intent.putExtra("storyReaction", true);
                                                        }
                                                        wq7Var3222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                        if (z9) {
                                                        }
                                                        if (n57Var6 != null) {
                                                            rqcVar = a9cVar.reply_markup;
                                                            if (rqcVar instanceof sqc) {
                                                            }
                                                        }
                                                        v7cVar = null;
                                                        exbVar = null;
                                                        if (v7cVar != null) {
                                                        }
                                                        j15 = gs7Var4.a;
                                                        if (j15 != 489000) {
                                                        }
                                                        if (arrayList3.size() == 1) {
                                                        }
                                                        if (pth.B(j6)) {
                                                        }
                                                        if (bitmap4 != null) {
                                                        }
                                                        if (!pm.r2(false)) {
                                                        }
                                                        if (jlbVar3 == null) {
                                                        }
                                                        w8dVar6 = w8dVar5;
                                                        boolean z212222 = z9;
                                                        Notification notification62222 = notification4;
                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                        }
                                                        xc4.b("showExtraNotifications: holders.add " + j6);
                                                        int intValue2222 = num2.intValue();
                                                        boolean z222222 = gs7Var4.c;
                                                        if (file7 != null) {
                                                        }
                                                        fs7 fs7Var2222 = new fs7(is7Var2, intValue2222, j16, z222222, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                                                        arrayList5 = arrayList17;
                                                        arrayList5.add(fs7Var2222);
                                                        is7Var2.h.k(j16, num4);
                                                        i27 = i7 + 1;
                                                        arrayList = arrayList5;
                                                        arrayList19 = arrayList3;
                                                        z5 = z9;
                                                        z6 = z8;
                                                        size = i6;
                                                        xj6Var12 = xj6Var7;
                                                        xj6Var11 = xj6Var8;
                                                        d = sharedPreferences;
                                                        e = j7;
                                                        b2 = notification5;
                                                        xj6Var2 = xj6Var9;
                                                    }
                                                    i21 = i17;
                                                    gs7Var4 = gs7Var622;
                                                    if (gs7Var4.c) {
                                                        long[] jArr3 = new long[is7Var.H.size()];
                                                        int i51 = 0;
                                                        while (i51 < is7Var.H.size()) {
                                                            int i52 = i51;
                                                            jArr3[i52] = ((hs7) is7Var.H.get(i51)).a;
                                                            i51 = i52 + 1;
                                                        }
                                                        intent322.putExtra("storyDialogIds", jArr3);
                                                    } else if (pth.B(j6)) {
                                                        intent322.putExtra("encId", pth.h(j6));
                                                    } else if (pth.D(j6)) {
                                                        intent322.putExtra("userId", j6);
                                                    } else {
                                                        intent322.putExtra("chatId", -j6);
                                                    }
                                                    j13 = j9;
                                                    qm8.r(j13, qm8.o(j6, "show extra notifications chatId ", " topicId "));
                                                    if (j13 != 0) {
                                                    }
                                                    String str222222 = str9;
                                                    intent322.putExtra(str222222, is7Var.currentAccount);
                                                    int i382222 = i21;
                                                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent322, 1140850688);
                                                    m7g m7gVar2222 = new m7g((byte) 13);
                                                    lq7 lq7Var22222 = lq7Var;
                                                    if (lq7Var != null) {
                                                    }
                                                    ArrayList<w7c> arrayList272222 = arrayList11;
                                                    bitmap4 = bitmap3;
                                                    Intent intent42222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                                    intent42222.addFlags(i8);
                                                    intent42222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                                    intent42222.putExtra(str7, j6);
                                                    int i392222 = i13;
                                                    intent42222.putExtra(str8, i392222);
                                                    intent42222.putExtra(str6, j13);
                                                    intent42222.putExtra(str222222, is7Var.currentAccount);
                                                    kq7 kq7Var22222 = new kq7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent42222, 167772160), md6.L0(2131748287));
                                                    kq7Var22222.g = (byte) 2;
                                                    kq7Var22222.h = false;
                                                    lq7 b32222 = kq7Var22222.b();
                                                    if (pth.B(j6)) {
                                                    }
                                                    if (str14 != null) {
                                                    }
                                                    long j252222 = j8;
                                                    m7gVar2222.e = tm6.o(j252222, "tgaccount");
                                                    j7 = j252222;
                                                    if (gs7Var4.c) {
                                                    }
                                                    wq7 wq7Var32222 = new wq7(a.b);
                                                    wq7Var32222.e(str10);
                                                    String str232222 = str10;
                                                    wq7Var32222.F.icon = R.drawable.notification;
                                                    wq7Var32222.d(sb.toString());
                                                    wq7Var32222.f(16, true);
                                                    wq7Var32222.i = gs7Var4.c ? is7Var.H.size() : arrayList16.size();
                                                    wq7Var32222.w = -15618822;
                                                    wq7Var32222.r = false;
                                                    wq7Var32222.F.when = j14;
                                                    wq7Var32222.k = true;
                                                    wq7Var32222.i(er7Var2);
                                                    wq7Var32222.g = activity2222;
                                                    m7gVar2222.A(wq7Var32222);
                                                    wq7Var32222.s = String.valueOf(Long.MAX_VALUE - j14);
                                                    wq7Var32222.f(8, (z3 && j6 == j && j13 == j2) ? false : true);
                                                    wq7Var32222.u = "msg";
                                                    intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                    intent.putExtra("messageDate", i9);
                                                    intent.putExtra("dialogId", j6);
                                                    String str242222 = str13;
                                                    intent.putExtra(str242222, is7Var.currentAccount);
                                                    if (gs7Var4.c) {
                                                    }
                                                    if (n57Var6 != null) {
                                                    }
                                                    wq7Var32222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                                    if (z9) {
                                                    }
                                                    if (n57Var6 != null) {
                                                    }
                                                    v7cVar = null;
                                                    exbVar = null;
                                                    if (v7cVar != null) {
                                                    }
                                                    j15 = gs7Var4.a;
                                                    if (j15 != 489000) {
                                                    }
                                                    if (arrayList3.size() == 1) {
                                                    }
                                                    if (pth.B(j6)) {
                                                    }
                                                    if (bitmap4 != null) {
                                                    }
                                                    if (!pm.r2(false)) {
                                                    }
                                                    if (jlbVar3 == null) {
                                                    }
                                                    w8dVar6 = w8dVar5;
                                                    boolean z2122222 = z9;
                                                    Notification notification622222 = notification4;
                                                    if (Build.VERSION.SDK_INT >= 26) {
                                                    }
                                                    xc4.b("showExtraNotifications: holders.add " + j6);
                                                    int intValue22222 = num2.intValue();
                                                    boolean z2222222 = gs7Var4.c;
                                                    if (file7 != null) {
                                                    }
                                                    fs7 fs7Var22222 = new fs7(is7Var2, intValue22222, j16, z2222222, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                                                    arrayList5 = arrayList17;
                                                    arrayList5.add(fs7Var22222);
                                                    is7Var2.h.k(j16, num4);
                                                    i27 = i7 + 1;
                                                    arrayList = arrayList5;
                                                    arrayList19 = arrayList3;
                                                    z5 = z9;
                                                    z6 = z8;
                                                    size = i6;
                                                    xj6Var12 = xj6Var7;
                                                    xj6Var11 = xj6Var8;
                                                    d = sharedPreferences;
                                                    e = j7;
                                                    b2 = notification5;
                                                    xj6Var2 = xj6Var9;
                                                }
                                            }
                                        }
                                        arrayList9 = arrayList8;
                                        lq7Var = b;
                                    }
                                    t98Var3 = t98Var2;
                                    er7Var = (t98Var3 == null && (n57Var != null || !(n57Var.k.action instanceof x9c))) ? new er7(t98Var3) : new er7();
                                    i16 = Build.VERSION.SDK_INT;
                                    if (i16 >= 28) {
                                    }
                                    er7Var.h = format;
                                    er7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && pth.y(j6)) || hif.A(j6));
                                    StringBuilder sb4222 = new StringBuilder();
                                    String[] strArr2222 = new String[1];
                                    boolean[] zArr2222 = new boolean[1];
                                    if (gs7Var2.c) {
                                    }
                                    gs7 gs7Var6222 = gs7Var2;
                                    xj6 xj6Var13222 = xj6Var2;
                                    Intent intent3222 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                    intent3222.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                    intent3222.setFlags(67108864);
                                    intent3222.addCategory("android.intent.category.LAUNCHER");
                                    n57Var6 = n57Var2;
                                    if (n57Var2 != null) {
                                    }
                                    i21 = i17;
                                    gs7Var4 = gs7Var6222;
                                    if (gs7Var4.c) {
                                    }
                                    j13 = j9;
                                    qm8.r(j13, qm8.o(j6, "show extra notifications chatId ", " topicId "));
                                    if (j13 != 0) {
                                    }
                                    String str2222222 = str9;
                                    intent3222.putExtra(str2222222, is7Var.currentAccount);
                                    int i3822222 = i21;
                                    PendingIntent activity22222 = PendingIntent.getActivity(a.b, 0, intent3222, 1140850688);
                                    m7g m7gVar22222 = new m7g((byte) 13);
                                    lq7 lq7Var222222 = lq7Var;
                                    if (lq7Var != null) {
                                    }
                                    ArrayList<w7c> arrayList2722222 = arrayList11;
                                    bitmap4 = bitmap3;
                                    Intent intent422222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                    intent422222.addFlags(i8);
                                    intent422222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                    intent422222.putExtra(str7, j6);
                                    int i3922222 = i13;
                                    intent422222.putExtra(str8, i3922222);
                                    intent422222.putExtra(str6, j13);
                                    intent422222.putExtra(str2222222, is7Var.currentAccount);
                                    kq7 kq7Var222222 = new kq7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent422222, 167772160), md6.L0(2131748287));
                                    kq7Var222222.g = (byte) 2;
                                    kq7Var222222.h = false;
                                    lq7 b322222 = kq7Var222222.b();
                                    if (pth.B(j6)) {
                                    }
                                    if (str14 != null) {
                                    }
                                    long j2522222 = j8;
                                    m7gVar22222.e = tm6.o(j2522222, "tgaccount");
                                    j7 = j2522222;
                                    if (gs7Var4.c) {
                                    }
                                    wq7 wq7Var322222 = new wq7(a.b);
                                    wq7Var322222.e(str10);
                                    String str2322222 = str10;
                                    wq7Var322222.F.icon = R.drawable.notification;
                                    wq7Var322222.d(sb.toString());
                                    wq7Var322222.f(16, true);
                                    wq7Var322222.i = gs7Var4.c ? is7Var.H.size() : arrayList16.size();
                                    wq7Var322222.w = -15618822;
                                    wq7Var322222.r = false;
                                    wq7Var322222.F.when = j14;
                                    wq7Var322222.k = true;
                                    wq7Var322222.i(er7Var2);
                                    wq7Var322222.g = activity22222;
                                    m7gVar22222.A(wq7Var322222);
                                    wq7Var322222.s = String.valueOf(Long.MAX_VALUE - j14);
                                    wq7Var322222.f(8, (z3 && j6 == j && j13 == j2) ? false : true);
                                    wq7Var322222.u = "msg";
                                    intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent.putExtra("messageDate", i9);
                                    intent.putExtra("dialogId", j6);
                                    String str2422222 = str13;
                                    intent.putExtra(str2422222, is7Var.currentAccount);
                                    if (gs7Var4.c) {
                                    }
                                    if (n57Var6 != null) {
                                    }
                                    wq7Var322222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                                    if (z9) {
                                    }
                                    if (n57Var6 != null) {
                                    }
                                    v7cVar = null;
                                    exbVar = null;
                                    if (v7cVar != null) {
                                    }
                                    j15 = gs7Var4.a;
                                    if (j15 != 489000) {
                                    }
                                    if (arrayList3.size() == 1) {
                                    }
                                    if (pth.B(j6)) {
                                    }
                                    if (bitmap4 != null) {
                                    }
                                    if (!pm.r2(false)) {
                                    }
                                    if (jlbVar3 == null) {
                                    }
                                    w8dVar6 = w8dVar5;
                                    boolean z21222222 = z9;
                                    Notification notification6222222 = notification4;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                    }
                                    xc4.b("showExtraNotifications: holders.add " + j6);
                                    int intValue222222 = num2.intValue();
                                    boolean z22222222 = gs7Var4.c;
                                    if (file7 != null) {
                                    }
                                    fs7 fs7Var222222 = new fs7(is7Var2, intValue222222, j16, z22222222, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                                    arrayList5 = arrayList17;
                                    arrayList5.add(fs7Var222222);
                                    is7Var2.h.k(j16, num4);
                                    i27 = i7 + 1;
                                    arrayList = arrayList5;
                                    arrayList19 = arrayList3;
                                    z5 = z9;
                                    z6 = z8;
                                    size = i6;
                                    xj6Var12 = xj6Var7;
                                    xj6Var11 = xj6Var8;
                                    d = sharedPreferences;
                                    e = j7;
                                    b2 = notification5;
                                    xj6Var2 = xj6Var9;
                                } else {
                                    str6 = "topic_id";
                                    str7 = "dialog_id";
                                    w8dVar5 = w8dVar2;
                                    jlbVar3 = jlbVar;
                                    str8 = "max_id";
                                    arrayList8 = arrayList7;
                                }
                            }
                            i13 = j1;
                            b = null;
                            num3 = (Integer) is7Var.f.f(j6);
                            if (num3 == null) {
                            }
                            gs7Var2 = gs7Var;
                            if (!gs7Var2.c) {
                            }
                            if (size5 > 1) {
                            }
                            long j232 = j3;
                            long j242 = j4;
                            t98Var = (t98) xj6Var2.f(j232);
                            i15 = Build.VERSION.SDK_INT;
                            if (i15 >= 28) {
                            }
                            arrayList9 = arrayList8;
                            lq7Var = b;
                            t98Var2 = t98Var;
                            t98Var3 = t98Var2;
                            er7Var = (t98Var3 == null && (n57Var != null || !(n57Var.k.action instanceof x9c))) ? new er7(t98Var3) : new er7();
                            i16 = Build.VERSION.SDK_INT;
                            if (i16 >= 28) {
                            }
                            er7Var.h = format;
                            er7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && pth.y(j6)) || hif.A(j6));
                            StringBuilder sb42222 = new StringBuilder();
                            String[] strArr22222 = new String[1];
                            boolean[] zArr22222 = new boolean[1];
                            if (gs7Var2.c) {
                            }
                            gs7 gs7Var62222 = gs7Var2;
                            xj6 xj6Var132222 = xj6Var2;
                            Intent intent32222 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                            intent32222.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                            intent32222.setFlags(67108864);
                            intent32222.addCategory("android.intent.category.LAUNCHER");
                            n57Var6 = n57Var2;
                            if (n57Var2 != null) {
                            }
                            i21 = i17;
                            gs7Var4 = gs7Var62222;
                            if (gs7Var4.c) {
                            }
                            j13 = j9;
                            qm8.r(j13, qm8.o(j6, "show extra notifications chatId ", " topicId "));
                            if (j13 != 0) {
                            }
                            String str22222222 = str9;
                            intent32222.putExtra(str22222222, is7Var.currentAccount);
                            int i38222222 = i21;
                            PendingIntent activity222222 = PendingIntent.getActivity(a.b, 0, intent32222, 1140850688);
                            m7g m7gVar222222 = new m7g((byte) 13);
                            lq7 lq7Var2222222 = lq7Var;
                            if (lq7Var != null) {
                            }
                            ArrayList<w7c> arrayList27222222 = arrayList11;
                            bitmap4 = bitmap3;
                            Intent intent4222222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                            intent4222222.addFlags(i8);
                            intent4222222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                            intent4222222.putExtra(str7, j6);
                            int i39222222 = i13;
                            intent4222222.putExtra(str8, i39222222);
                            intent4222222.putExtra(str6, j13);
                            intent4222222.putExtra(str22222222, is7Var.currentAccount);
                            kq7 kq7Var2222222 = new kq7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent4222222, 167772160), md6.L0(2131748287));
                            kq7Var2222222.g = (byte) 2;
                            kq7Var2222222.h = false;
                            lq7 b3222222 = kq7Var2222222.b();
                            if (pth.B(j6)) {
                            }
                            if (str14 != null) {
                            }
                            long j25222222 = j8;
                            m7gVar222222.e = tm6.o(j25222222, "tgaccount");
                            j7 = j25222222;
                            if (gs7Var4.c) {
                            }
                            wq7 wq7Var3222222 = new wq7(a.b);
                            wq7Var3222222.e(str10);
                            String str23222222 = str10;
                            wq7Var3222222.F.icon = R.drawable.notification;
                            wq7Var3222222.d(sb.toString());
                            wq7Var3222222.f(16, true);
                            wq7Var3222222.i = gs7Var4.c ? is7Var.H.size() : arrayList16.size();
                            wq7Var3222222.w = -15618822;
                            wq7Var3222222.r = false;
                            wq7Var3222222.F.when = j14;
                            wq7Var3222222.k = true;
                            wq7Var3222222.i(er7Var2);
                            wq7Var3222222.g = activity222222;
                            m7gVar222222.A(wq7Var3222222);
                            wq7Var3222222.s = String.valueOf(Long.MAX_VALUE - j14);
                            wq7Var3222222.f(8, (z3 && j6 == j && j13 == j2) ? false : true);
                            wq7Var3222222.u = "msg";
                            intent = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                            intent.putExtra("messageDate", i9);
                            intent.putExtra("dialogId", j6);
                            String str24222222 = str13;
                            intent.putExtra(str24222222, is7Var.currentAccount);
                            if (gs7Var4.c) {
                            }
                            if (n57Var6 != null) {
                            }
                            wq7Var3222222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                            if (z9) {
                            }
                            if (n57Var6 != null) {
                            }
                            v7cVar = null;
                            exbVar = null;
                            if (v7cVar != null) {
                            }
                            j15 = gs7Var4.a;
                            if (j15 != 489000) {
                            }
                            if (arrayList3.size() == 1) {
                            }
                            if (pth.B(j6)) {
                            }
                            if (bitmap4 != null) {
                            }
                            if (!pm.r2(false)) {
                            }
                            if (jlbVar3 == null) {
                            }
                            w8dVar6 = w8dVar5;
                            boolean z212222222 = z9;
                            Notification notification62222222 = notification4;
                            if (Build.VERSION.SDK_INT >= 26) {
                            }
                            xc4.b("showExtraNotifications: holders.add " + j6);
                            int intValue2222222 = num2.intValue();
                            boolean z222222222 = gs7Var4.c;
                            if (file7 != null) {
                            }
                            fs7 fs7Var2222222 = new fs7(is7Var2, intValue2222222, j16, z222222222, j17, str16, w8dVar7, jlbVar5, wq7Var2, str15, j18, str17, jArr2, i22, uri3, i23, z14, z16, z15, i24);
                            arrayList5 = arrayList17;
                            arrayList5.add(fs7Var2222222);
                            is7Var2.h.k(j16, num4);
                            i27 = i7 + 1;
                            arrayList = arrayList5;
                            arrayList19 = arrayList3;
                            z5 = z9;
                            z6 = z8;
                            size = i6;
                            xj6Var12 = xj6Var7;
                            xj6Var11 = xj6Var8;
                            d = sharedPreferences;
                            e = j7;
                            b2 = notification5;
                            xj6Var2 = xj6Var9;
                        }
                        file = N2;
                    } else {
                        arrayList7 = arrayList4;
                        file = null;
                    }
                    bitmap = null;
                    if (jlbVar == null) {
                    }
                    File file72 = file2;
                    sharedPreferences = d;
                    String str212 = "currentAccount";
                    if (z12) {
                    }
                    str5 = str20;
                    is7Var = this;
                    if (rd7.w1(is7Var.currentAccount).Q1(j6) > 0) {
                    }
                }
                z7 = z5;
                notification = b2;
                xj6Var3 = xj6Var12;
                xj6 xj6Var14 = xj6Var2;
                ArrayList arrayList37 = arrayList;
                if (z7) {
                    arrayList2 = arrayList37;
                    if (is7Var2.y.isEmpty()) {
                        if (i21.a) {
                            b50.q(is7Var2.h0, new StringBuilder("cancel summary with id "));
                        }
                        str3 = null;
                        p0.b(is7Var2.h0, null);
                        i4 = 0;
                        while (i4 < xj6Var3.m()) {
                            xj6 xj6Var15 = xj6Var3;
                            if (!is7Var2.y.contains(Long.valueOf(xj6Var15.j(i4)))) {
                                Integer num6 = (Integer) xj6Var15.n(i4);
                                if (i21.a) {
                                    xc4.b("cancel notification id " + num6);
                                }
                                p0.b(num6.intValue(), str3);
                            }
                            i4++;
                            xj6Var3 = xj6Var15;
                        }
                        ArrayList arrayList38 = new ArrayList(arrayList2.size());
                        xc4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                        HashMap q = !g0() ? str3 : q();
                        ?? k = !g0() ? str3 : k();
                        String channelId = Build.VERSION.SDK_INT >= 26 ? str3 : z7 ? n0 : notification.getChannelId();
                        size2 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size2) {
                            ArrayList arrayList39 = arrayList2;
                            fs7 fs7Var3 = (fs7) arrayList39.get(i5);
                            arrayList38.clear();
                            if (Build.VERSION.SDK_INT < 29 || pth.B(fs7Var3.b)) {
                                xj6Var4 = xj6Var14;
                            } else {
                                wq7 wq7Var4 = fs7Var3.h;
                                String str33 = k == 0 ? str3 : (String) k.get(Integer.valueOf(fs7Var3.a));
                                long j27 = fs7Var3.b;
                                xj6 xj6Var16 = xj6Var14;
                                xj6Var4 = xj6Var16;
                                String d2 = d(wq7Var4, channelId, q, str33, j27, fs7Var3.c, fs7Var3.d, fs7Var3.e, fs7Var3.f, fs7Var3.g, (t98) xj6Var16.f(j27), fs7Var3.i);
                                if (d2 != null) {
                                    arrayList38.add(d2);
                                }
                            }
                            xc4.b("showExtraNotifications: holders[" + i5 + "].call()");
                            fs7Var3.a();
                            if (!g0() && !arrayList38.isEmpty()) {
                                fia.p(a.b, arrayList38);
                            }
                            i5++;
                            str3 = null;
                            arrayList2 = arrayList39;
                            xj6Var14 = xj6Var4;
                        }
                    }
                } else {
                    if (i21.a) {
                        b50.q(is7Var2.h0, new StringBuilder("show summary with id "));
                    }
                    try {
                        notification2 = notification;
                        try {
                            p0.d(is7Var2.h0, notification2);
                            arrayList2 = arrayList37;
                            notification = notification2;
                        } catch (SecurityException e7) {
                            e = e7;
                            xc4.f(e);
                            arrayList2 = arrayList37;
                            notification = notification2;
                            is7Var2.U(wq7Var, j, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                            str3 = null;
                            i4 = 0;
                            while (i4 < xj6Var3.m()) {
                            }
                            ArrayList arrayList382 = new ArrayList(arrayList2.size());
                            xc4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                            if (!g0()) {
                            }
                            if (!g0()) {
                            }
                            if (Build.VERSION.SDK_INT >= 26) {
                            }
                            size2 = arrayList2.size();
                            i5 = 0;
                            while (i5 < size2) {
                            }
                        }
                    } catch (SecurityException e8) {
                        e = e8;
                        notification2 = notification;
                    }
                }
                str3 = null;
                i4 = 0;
                while (i4 < xj6Var3.m()) {
                }
                ArrayList arrayList3822 = new ArrayList(arrayList2.size());
                xc4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                if (!g0()) {
                }
                if (!g0()) {
                }
                if (Build.VERSION.SDK_INT >= 26) {
                }
                size2 = arrayList2.size();
                i5 = 0;
                while (i5 < size2) {
                }
            }
        }
        z5 = true;
        if (z5) {
            c();
        }
        e = is7Var2.getUserConfig().e();
        if (pm.q2()) {
        }
        if (yda.q.length() <= 0) {
        }
        xc4.b("showExtraNotifications: passcode=" + (yda.q.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
        xj6Var2 = new xj6();
        size = arrayList19.size();
        arrayList = arrayList21;
        while (true) {
            if (i27 >= size) {
            }
            i27 = i7 + 1;
            arrayList = arrayList5;
            arrayList19 = arrayList3;
            z5 = z9;
            z6 = z8;
            size = i6;
            xj6Var12 = xj6Var7;
            xj6Var11 = xj6Var8;
            d = sharedPreferences;
            e = j7;
            b2 = notification5;
            xj6Var2 = xj6Var9;
        }
        z7 = z5;
        notification = b2;
        xj6Var3 = xj6Var12;
        xj6 xj6Var142 = xj6Var2;
        ArrayList arrayList372 = arrayList;
        if (z7) {
        }
        str3 = null;
        i4 = 0;
        while (i4 < xj6Var3.m()) {
        }
        ArrayList arrayList38222 = new ArrayList(arrayList2.size());
        xc4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
        if (!g0()) {
        }
        if (!g0()) {
        }
        if (Build.VERSION.SDK_INT >= 26) {
        }
        size2 = arrayList2.size();
        i5 = 0;
        while (i5 < size2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0198 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02a6 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0102 A[Catch: Exception -> 0x02ae, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01dd A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f1 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021e A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0231 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x025d A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x029c A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0224 A[Catch: Exception -> 0x02ae, TryCatch #0 {Exception -> 0x02ae, blocks: (B:10:0x0028, B:12:0x0038, B:15:0x005f, B:18:0x007f, B:21:0x0094, B:23:0x00c0, B:25:0x00cc, B:28:0x00d8, B:31:0x0102, B:34:0x010a, B:36:0x010d, B:38:0x0117, B:41:0x0121, B:47:0x0142, B:49:0x0156, B:51:0x017b, B:53:0x017f, B:55:0x0182, B:56:0x018a, B:57:0x018f, B:58:0x0190, B:59:0x0195, B:60:0x01d5, B:62:0x01dd, B:64:0x01e1, B:66:0x01e6, B:67:0x01ed, B:69:0x01f1, B:70:0x01f6, B:72:0x021e, B:73:0x0228, B:75:0x0231, B:77:0x025d, B:79:0x0269, B:84:0x0277, B:88:0x0294, B:89:0x029b, B:90:0x029c, B:93:0x023e, B:96:0x024d, B:98:0x0252, B:99:0x0224, B:101:0x0198, B:103:0x019e, B:105:0x01a6, B:107:0x01b0, B:109:0x01b6, B:113:0x01ca, B:116:0x01be, B:119:0x01d0, B:122:0x02a0, B:123:0x02a5, B:124:0x02a6, B:125:0x02ab, B:128:0x008f, B:129:0x0085, B:132:0x0041, B:134:0x0047), top: B:9:0x0028 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String d(wq7 wq7Var, String str, HashMap hashMap, String str2, long j, long j2, boolean z, String str3, w8d w8dVar, jlb jlbVar, t98 t98Var, String str4) {
        String str5;
        Bitmap bitmap;
        Integer num;
        boolean z2;
        IconCompat d;
        if (g0()) {
            return null;
        }
        if (lc2.T(jlbVar) && !jlbVar.megagroup) {
            return null;
        }
        try {
            String str6 = "ndid_" + j;
            if (z) {
                str6 = str6.concat("_story");
            } else if (j2 != 0 && lc2.c0(jlbVar)) {
                str6 = str6 + "_" + j2;
            }
            if (str2 != null) {
                str6 = str2;
            }
            Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
            intent.setAction("com.tmessages.openchat" + j);
            if (j > 0) {
                intent.putExtra("userId", j);
                str5 = "userId";
            } else {
                str5 = "userId";
                intent.putExtra("chatId", -j);
            }
            String k = jlbVar != null ? str3 : hif.k(w8dVar, true);
            Context context = a.b;
            aia aiaVar = new aia();
            aiaVar.a = context;
            aiaVar.b = str6;
            aiaVar.e = k;
            aiaVar.f = str3;
            new Intent("android.intent.action.VIEW");
            aiaVar.c = new Intent[]{intent};
            aiaVar.l = true;
            aiaVar.k = new uf6(str6);
            if (t98Var != null) {
                aiaVar.i = new t98[]{t98Var};
                IconCompat iconCompat = t98Var.b;
                aiaVar.h = iconCompat;
                if (iconCompat != null) {
                    bitmap = iconCompat.f();
                    int hash = Objects.hash(k, str3, bitmap == null ? str4 : null);
                    PersistableBundle persistableBundle = new PersistableBundle();
                    persistableBundle.putInt("contentHash", hash);
                    aiaVar.n = persistableBundle;
                    if (!TextUtils.isEmpty(aiaVar.e)) {
                        throw new IllegalArgumentException("Shortcut must have a non-empty label");
                    }
                    Intent[] intentArr = aiaVar.c;
                    Bitmap bitmap2 = bitmap;
                    if (intentArr == null || intentArr.length == 0) {
                        throw new IllegalArgumentException("Shortcut must have an intent");
                    }
                    Integer num2 = (Integer) hashMap.get(str6);
                    if (num2 != null) {
                        num = num2;
                        if (num.intValue() == hash || (str4 != null && num.intValue() == Objects.hash(k, str3, str4))) {
                            z2 = true;
                            if (z2 && str2 != null && num != null) {
                                int hash2 = Objects.hash(k, str3);
                                if (num.intValue() != hash2) {
                                    persistableBundle.putInt("contentHash", hash2);
                                    Context context2 = a.b;
                                    Context context3 = a.b;
                                    aia aiaVar2 = new aia();
                                    aiaVar2.a = context3;
                                    aiaVar2.b = str6;
                                    aiaVar2.e = k;
                                    aiaVar2.f = str3;
                                    aiaVar2.c = new Intent[]{intent};
                                    aiaVar2.l = true;
                                    aiaVar2.n = persistableBundle;
                                    if (TextUtils.isEmpty(k)) {
                                        throw new IllegalArgumentException("Shortcut must have a non-empty label");
                                    }
                                    Intent[] intentArr2 = aiaVar2.c;
                                    if (intentArr2 == null || intentArr2.length == 0) {
                                        throw new IllegalArgumentException("Shortcut must have an intent");
                                    }
                                    fia.A(context2, Collections.singletonList(aiaVar2));
                                }
                            } else if (!z2) {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    if (!p0.a()) {
                                        return null;
                                    }
                                    NotificationChannel notificationChannel = q0.getNotificationChannel(str, str6);
                                    if (notificationChannel != null) {
                                        if (notificationChannel.getImportance() == 0) {
                                            return null;
                                        }
                                        NotificationChannelGroup notificationChannelGroup = notificationChannel.getGroup() == null ? null : q0.getNotificationChannelGroup(notificationChannel.getGroup());
                                        if (notificationChannelGroup != null && notificationChannelGroup.isBlocked()) {
                                            return null;
                                        }
                                    }
                                }
                                fia.n(a.b, aiaVar);
                            }
                            String str7 = aiaVar.b;
                            wq7Var.z = str7;
                            if (wq7Var.A == null) {
                                uf6 uf6Var = aiaVar.k;
                                if (uf6Var != null) {
                                    wq7Var.A = uf6Var;
                                } else if (str7 != null) {
                                    wq7Var.A = new uf6(str7);
                                }
                            }
                            if (wq7Var.e == null) {
                                wq7Var.e(aiaVar.e);
                            }
                            Intent intent2 = new Intent(a.b, (Class<?>) BubbleActivity.class);
                            intent2.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                            if (pth.D(j)) {
                                intent2.putExtra("chatId", -j);
                            } else {
                                intent2.putExtra(str5, j);
                            }
                            intent2.putExtra("currentAccount", this.currentAccount);
                            if (bitmap2 == null) {
                                d = new IconCompat(5);
                                d.b = bitmap2;
                            } else if (w8dVar != null) {
                                d = IconCompat.d(a.b, w8dVar.bot ? R.drawable.book_bot : R.drawable.book_user);
                            } else {
                                d = IconCompat.d(a.b, R.drawable.book_group);
                            }
                            if (!z) {
                                wq7Var.E = null;
                                return str6;
                            }
                            PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 167772160);
                            if (activity == null) {
                                throw new NullPointerException("Bubble requires non-null pending intent");
                            }
                            int i = (this.J > j ? 1 : (this.J == j ? 0 : -1)) == 0 ? 2 : 0;
                            int max = Math.max(pm.M(640.0f), 0);
                            uq7 uq7Var = new uq7();
                            uq7Var.a = activity;
                            uq7Var.b = d;
                            uq7Var.c = max;
                            uq7Var.d = i & (-2);
                            wq7Var.E = uq7Var;
                            return str6;
                        }
                    } else {
                        num = num2;
                    }
                    z2 = false;
                    if (z2) {
                    }
                    if (!z2) {
                    }
                    String str72 = aiaVar.b;
                    wq7Var.z = str72;
                    if (wq7Var.A == null) {
                    }
                    if (wq7Var.e == null) {
                    }
                    Intent intent22 = new Intent(a.b, (Class<?>) BubbleActivity.class);
                    intent22.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                    if (pth.D(j)) {
                    }
                    intent22.putExtra("currentAccount", this.currentAccount);
                    if (bitmap2 == null) {
                    }
                    if (!z) {
                    }
                }
            }
            bitmap = null;
            int hash3 = Objects.hash(k, str3, bitmap == null ? str4 : null);
            PersistableBundle persistableBundle2 = new PersistableBundle();
            persistableBundle2.putInt("contentHash", hash3);
            aiaVar.n = persistableBundle2;
            if (!TextUtils.isEmpty(aiaVar.e)) {
            }
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public final void d0() {
        o0.b(new wr7(this, (byte) 4));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.a2) {
            o0.b(new qo7(this, (String) objArr[0], (byte) 8));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(57:589|(4:120|(2:122|(1:124)(1:584))(1:585)|125|(1:127)(3:579|580|(1:582)(1:583)))(1:586)|128|129|(3:558|(1:578)(1:562)|(4:(1:(2:572|(1:574)(1:575))(1:567))(1:576)|568|(1:570)|571)(1:577))(4:132|(5:134|(2:136|(7:143|(3:145|(1:151)(1:149)|150)|152|(1:163)(1:(1:156)(2:159|(1:161)(1:162)))|157|158|142))(1:164)|140|141|142)|165|166)|(3:169|(1:556)(1:174)|(50:178|(1:555)(5:183|(1:185)(1:554)|(2:187|(1:189)(2:190|(2:192|193)(2:549|(1:551)(1:552))))|553|193)|(2:195|(42:197|198|(5:200|(1:202)(1:545)|203|(1:205)(1:544)|206)(1:546)|207|208|(5:535|(1:537)(1:543)|538|(1:540)(1:542)|541)(1:(2:(3:214|(1:216)(1:511)|217)(3:512|(1:514)(1:516)|515)|218)(2:517|(6:(1:520)(1:533)|521|(1:523)(2:(1:530)(1:532)|531)|524|(1:526)(1:528)|527)(33:534|(1:221)(1:510)|222|(1:509)(1:226)|227|(1:508)(1:230)|(1:234)|(1:507)(1:239)|(6:241|(1:243)|244|(1:246)(1:505)|247|(1:249)(1:504))(1:506)|(3:253|254|(1:258))|(1:263)|264|(1:266)|267|268|(1:270)(3:442|443|(2:(2:446|447)(2:449|(1:451))|448)(2:452|(4:454|(2:457|455)|458|459)(17:460|(5:462|(1:(1:465)(2:466|(1:468)))|469|(21:(3:478|(1:486)|487)(3:488|(2:490|(1:498))|487)|274|(2:281|(1:283))|284|285|286|(1:288)|289|(1:291)(1:439)|292|(1:294)(1:(2:423|(1:425)(3:426|427|(4:429|(1:431)(1:436)|432|(1:434)))))|295|(2:419|420)(1:(4:300|301|(1:303)|399)(5:400|(2:402|(1:404)(3:405|(2:407|(1:409))(2:410|(2:412|(2:414|415)))|399))|416|(1:418)|399))|304|(1:398)(6:(3:393|(1:395)(1:397)|396)|(3:314|315|(5:317|(1:378)(1:(1:322)(1:377))|(1:324)(1:376)|325|(1:327)(2:365|(1:367)(1:(1:375)(2:371|(1:373)(1:374)))))(2:379|(1:381)(2:(2:383|(2:387|388))|391)))|392|(0)(0)|325|(0)(0))|328|(2:334|(7:336|(4:338|(3:340|(4:342|(1:344)|345|346)(2:348|349)|347)|350|351)|352|353|(1:361)|362|363))|364|(4:355|357|359|361)|362|363)|272)(2:499|(1:503))|273|274|(4:277|279|281|(0))|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(1:297)|419|420)))|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420)))|219|(0)(0)|222|(1:224)|509|227|(0)|508|(2:232|234)|(1:236)|507|(0)(0)|(4:251|253|254|(2:256|258))|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))(1:548)|547|198|(0)(0)|207|208|(1:210)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))|557|(1:180)|555|(0)(0)|547|198|(0)(0)|207|208|(0)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420) */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0baa, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 26) goto L522;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0b10, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0b11, code lost:
    
        xc4.f(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03b4 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0488 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0699 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x06d3 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x074a A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x089d A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x08af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x08b7 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x08d2 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x090d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0942 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x094f A[Catch: Exception -> 0x0e20, TRY_ENTER, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0aac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0ad1 A[Catch: Exception -> 0x0e20, TRY_LEAVE, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0af3 A[Catch: all -> 0x0b10, TryCatch #0 {all -> 0x0b10, blocks: (B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05), top: B:285:0x0ad8, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0afd A[Catch: all -> 0x0b10, TryCatch #0 {all -> 0x0b10, blocks: (B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05), top: B:285:0x0ad8, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0b16 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b70  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0ca5 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0cc3 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0ccd  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0cbe  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0b1c  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0b04  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x096a A[Catch: Exception -> 0x0e20, TRY_LEAVE, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0854 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0860 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0567 A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:564:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:577:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x03ab A[Catch: Exception -> 0x0e20, TryCatch #1 {Exception -> 0x0e20, blocks: (B:12:0x002a, B:13:0x0036, B:15:0x003e, B:19:0x0051, B:23:0x0055, B:25:0x005d, B:27:0x006f, B:29:0x0072, B:34:0x0079, B:37:0x0082, B:38:0x0096, B:40:0x009e, B:42:0x00d0, B:44:0x00f2, B:46:0x00fa, B:48:0x0102, B:50:0x0108, B:53:0x011b, B:55:0x01de, B:56:0x020b, B:58:0x021d, B:60:0x0223, B:63:0x0227, B:65:0x0243, B:66:0x0250, B:68:0x025d, B:69:0x025f, B:73:0x026d, B:75:0x0279, B:76:0x027f, B:78:0x028a, B:80:0x0290, B:82:0x029c, B:83:0x02a8, B:84:0x02b2, B:86:0x02c2, B:88:0x02d2, B:90:0x02d8, B:92:0x02fc, B:94:0x0303, B:97:0x0331, B:99:0x0337, B:100:0x0345, B:102:0x034b, B:105:0x0352, B:108:0x0367, B:113:0x0395, B:115:0x0399, B:120:0x03b4, B:122:0x03bd, B:124:0x03c5, B:125:0x03f2, B:128:0x046e, B:132:0x048a, B:134:0x04ae, B:136:0x04c0, B:138:0x04c6, B:142:0x053f, B:145:0x04d3, B:147:0x04d9, B:152:0x04e3, B:156:0x04f0, B:157:0x0538, B:159:0x0506, B:161:0x050e, B:162:0x0522, B:166:0x0549, B:169:0x05d0, B:172:0x05dc, B:183:0x05f3, B:185:0x060f, B:187:0x063e, B:189:0x0648, B:190:0x065b, B:192:0x066b, B:195:0x0699, B:198:0x06bd, B:200:0x06d3, B:202:0x0703, B:203:0x0718, B:205:0x0728, B:208:0x0744, B:210:0x074a, B:214:0x0752, B:216:0x0763, B:217:0x0776, B:222:0x0897, B:224:0x089d, B:232:0x08b7, B:234:0x08bd, B:241:0x08d2, B:244:0x08dc, B:247:0x08e7, B:261:0x0908, B:264:0x0911, B:266:0x0942, B:267:0x0949, B:270:0x094f, B:274:0x0a65, B:277:0x0aae, B:279:0x0ab2, B:281:0x0ab8, B:283:0x0ad1, B:294:0x0b16, B:301:0x0b78, B:308:0x0bb8, B:312:0x0bf7, B:314:0x0bff, B:317:0x0c09, B:319:0x0c11, B:322:0x0c19, B:324:0x0ca5, B:327:0x0cc3, B:328:0x0d07, B:330:0x0d0d, B:332:0x0d11, B:334:0x0d1c, B:336:0x0d24, B:338:0x0d30, B:340:0x0d41, B:342:0x0d53, B:344:0x0d74, B:345:0x0d79, B:347:0x0da3, B:351:0x0dae, B:355:0x0dca, B:357:0x0dd0, B:359:0x0dd8, B:361:0x0dde, B:362:0x0e02, B:367:0x0cd0, B:373:0x0ce3, B:375:0x0cf0, B:377:0x0c3d, B:378:0x0c42, B:379:0x0c45, B:381:0x0c4b, B:383:0x0c53, B:385:0x0c5b, B:390:0x0c93, B:391:0x0c9b, B:393:0x0bc2, B:395:0x0bca, B:396:0x0bf2, B:398:0x0cf9, B:407:0x0b8b, B:412:0x0b96, B:416:0x0b9e, B:420:0x0ba6, B:423:0x0b1e, B:425:0x0b28, B:441:0x0b11, B:442:0x096a, B:447:0x097b, B:448:0x098d, B:451:0x0988, B:452:0x099d, B:454:0x09ad, B:455:0x09b6, B:457:0x09be, B:459:0x09cd, B:460:0x09d3, B:462:0x09dd, B:465:0x09e8, B:468:0x09f2, B:469:0x09f5, B:471:0x09fb, B:473:0x09ff, B:475:0x0a08, B:478:0x0a10, B:480:0x0a16, B:482:0x0a1a, B:484:0x0a22, B:490:0x0a2e, B:492:0x0a34, B:494:0x0a38, B:496:0x0a40, B:499:0x0a48, B:501:0x0a55, B:503:0x0a5b, B:511:0x076f, B:512:0x079a, B:514:0x07ab, B:515:0x07be, B:516:0x07b7, B:521:0x07f1, B:523:0x07f9, B:524:0x0811, B:531:0x080c, B:535:0x0843, B:537:0x0854, B:538:0x0867, B:543:0x0860, B:545:0x0710, B:549:0x0678, B:551:0x067c, B:558:0x0555, B:560:0x0567, B:567:0x0576, B:568:0x05b9, B:571:0x05bf, B:572:0x058a, B:574:0x0590, B:575:0x05a4, B:579:0x0402, B:582:0x040e, B:583:0x0429, B:584:0x03d2, B:587:0x03a0, B:589:0x03ab, B:592:0x0381, B:594:0x0389, B:595:0x038e, B:600:0x033c, B:601:0x0341, B:608:0x02db, B:610:0x02e1, B:616:0x0127, B:618:0x012d, B:619:0x0133, B:622:0x013b, B:623:0x0145, B:624:0x0157, B:626:0x015d, B:627:0x0175, B:629:0x017b, B:631:0x0183, B:632:0x01b3, B:633:0x010f, B:635:0x01fa, B:286:0x0ad8, B:288:0x0af3, B:289:0x0af9, B:291:0x0afd, B:292:0x0b05, B:254:0x08fa, B:388:0x0c66), top: B:11:0x002a, inners: #0, #3, #4 }] */
    /* JADX WARN: Type inference failed for: r12v76 */
    /* JADX WARN: Type inference failed for: r12v77 */
    /* JADX WARN: Type inference failed for: r12v78 */
    /* JADX WARN: Type inference failed for: r12v79 */
    /* JADX WARN: Type inference failed for: r12v82 */
    /* JADX WARN: Type inference failed for: r12v86 */
    /* JADX WARN: Type inference failed for: r12v87 */
    /* JADX WARN: Type inference failed for: r53v0, types: [ih0, is7] */
    /* JADX WARN: Type inference failed for: r5v82, types: [n57] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(boolean z) {
        long j;
        long j2;
        n57 n57Var;
        Bitmap bitmap;
        String str;
        long j3;
        long j4;
        String str2;
        String str3;
        long j5;
        jlb jlbVar;
        boolean z2;
        long j6;
        long j7;
        long j8;
        long j9;
        jlb jlbVar2;
        boolean z3;
        boolean z4;
        String L0;
        boolean z5;
        String str4;
        String L02;
        boolean z6;
        boolean z7;
        Bitmap bitmap2;
        boolean z8;
        String str5;
        SharedPreferences sharedPreferences;
        long j10;
        String t;
        String str6;
        boolean z9;
        String str7;
        boolean z10;
        boolean z11;
        String str8;
        SharedPreferences sharedPreferences2;
        long j11;
        boolean z12;
        boolean z13;
        String str9;
        String str10;
        boolean z14;
        long j12;
        long j13;
        Integer num;
        int i;
        boolean z15;
        String str11;
        int i2;
        boolean z16;
        long j14;
        String str12;
        long j15;
        String string;
        boolean z17;
        boolean z18;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z19;
        boolean z20;
        boolean z21;
        int i8;
        String str13;
        boolean z22;
        int i9;
        int i10;
        String str14;
        int i11;
        int i12;
        boolean z23;
        boolean z24;
        w8d w8dVar;
        jlb jlbVar3;
        TLRPC.FileLocation fileLocation;
        TLRPC.FileLocation fileLocation2;
        int i13;
        int i14;
        int i15;
        long[] jArr;
        Uri uri;
        Uri uri2;
        int i16;
        int i17;
        boolean z25;
        Uri uri3;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        String str15;
        String str16;
        int ringerMode;
        String string2;
        boolean z26;
        boolean z27;
        int i23;
        boolean z28;
        int i24;
        boolean[] zArr;
        CharSequence charSequence;
        String G;
        String str17;
        if (!getUserConfig().o() || ((this.a.isEmpty() && this.H.isEmpty()) || !(yda.M0 || this.currentAccount == yhf.w0))) {
            j();
            return;
        }
        try {
            getConnectionsManager().resumeNetworkMaybe();
            long j16 = 0;
            hs7 hs7Var = null;
            for (int i25 = 0; i25 < this.a.size(); i25++) {
                ?? r5 = (n57) this.a.get(i25);
                long j17 = r5.k.date;
                if (j16 < j17) {
                    hs7Var = r5;
                    j16 = j17;
                }
            }
            for (int i26 = 0; i26 < this.H.size(); i26++) {
                hs7 hs7Var2 = (hs7) this.H.get(i26);
                long j18 = hs7Var2.e;
                if (j16 < j18 / 1000) {
                    hs7Var = hs7Var2;
                    j16 = j18 / 1000;
                }
            }
            if (hs7Var == null) {
                return;
            }
            if (hs7Var instanceof hs7) {
                hs7 hs7Var3 = hs7Var;
                lgc lgcVar = new lgc();
                lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                boolean z29 = false;
                int i27 = 0;
                j = 1000;
                for (int i28 = 0; i28 < this.H.size(); i28++) {
                    z29 |= ((hs7) this.H.get(i28)).d;
                    lgcVar.date = Math.min(lgcVar.date, (int) (((hs7) this.H.get(i28)).e / 1000));
                    i27 += ((hs7) this.H.get(i28)).c.size();
                }
                j2 = 0;
                umc umcVar = new umc();
                long j19 = hs7Var3.a;
                umcVar.user_id = j19;
                lgcVar.dialog_id = j19;
                lgcVar.peer_id = umcVar;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                N(arrayList, arrayList2);
                Bitmap I = yda.o() >= 1 ? I(arrayList2) : null;
                String G2 = (z29 || this.H.size() >= 2 || arrayList.isEmpty()) ? md6.G(i27, "Stories", new Object[0]) : (String) arrayList.get(0);
                if (z29) {
                    G = md6.G(i27, "StoryNotificationHidden", new Object[0]);
                    lgcVar.message = G;
                } else if (arrayList.isEmpty()) {
                    lgcVar.message = "";
                    str17 = "";
                    n57 n57Var2 = new n57(this.currentAccount, lgcVar, str17, G2, G2, false, false, false, false);
                    n57Var2.K = true;
                    n57Var = n57Var2;
                    bitmap = I;
                } else if (arrayList.size() == 1) {
                    if (i27 == 1) {
                        G = md6.N0("StoryNotificationSingle");
                        lgcVar.message = G;
                    } else {
                        G = md6.G(i27, "StoryNotification1", arrayList.get(0));
                        lgcVar.message = G;
                    }
                } else if (arrayList.size() == 2) {
                    G = md6.Z(2131743981, arrayList.get(0), arrayList.get(1));
                    lgcVar.message = G;
                } else if (arrayList.size() == 3 && this.H.size() == 3) {
                    G = md6.Z(2131743980, e((String) arrayList.get(0)), e((String) arrayList.get(1)), e((String) arrayList.get(2)));
                    lgcVar.message = G;
                } else {
                    G = md6.G(this.H.size() - 2, "StoryNotification4", e((String) arrayList.get(0)), e((String) arrayList.get(1)));
                    lgcVar.message = G;
                }
                str17 = G;
                n57 n57Var22 = new n57(this.currentAccount, lgcVar, str17, G2, G2, false, false, false, false);
                n57Var22.K = true;
                n57Var = n57Var22;
                bitmap = I;
            } else {
                j = 1000;
                j2 = 0;
                n57Var = (n57) this.a.get(0);
                bitmap = null;
            }
            SharedPreferences d = getAccountInstance().d();
            int i29 = d.getInt("dismissDate", 0);
            if (!n57Var.K && n57Var.k.date <= i29) {
                j();
                return;
            }
            long D0 = n57Var.D0();
            long i210 = n57.i2(this.currentAccount, n57Var.k, getMessagesController().A2(n57Var));
            boolean z30 = n57Var.K;
            if (n57Var.k.mentioned) {
                str = "";
                j3 = n57Var.d1();
            } else {
                str = "";
                j3 = D0;
            }
            n57Var.j1();
            ylc ylcVar = n57Var.k.peer_id;
            long j20 = ylcVar.chat_id;
            if (j20 == j2) {
                j20 = ylcVar.channel_id;
            }
            long j21 = j3;
            long j22 = ylcVar.user_id;
            if (n57Var.D3() && (j22 == j2 || j22 == getUserConfig().e())) {
                j22 = n57Var.k.from_id.user_id;
            }
            if (n57Var.D0() == 489000 && n57Var.a1() != null) {
                if (n57Var.a1().longValue() >= j2) {
                    j22 = n57Var.a1().longValue();
                    j20 = j2;
                } else {
                    j20 = n57Var.a1().longValue();
                    j22 = j2;
                }
            }
            w8d b2 = getMessagesController().b2(Long.valueOf(j22));
            if (j20 != j2) {
                j4 = j20;
                jlbVar = getMessagesController().O0(Long.valueOf(j4));
                z2 = (jlbVar == null && n57Var.w3()) ? n57Var.f : lc2.T(jlbVar) && !jlbVar.megagroup;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
            } else {
                j4 = j20;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
                jlbVar = null;
                z2 = false;
            }
            int p = p(j5, i210);
            if (p == -1) {
                Boolean valueOf = Boolean.valueOf(z2);
                boolean z31 = n57Var.I;
                j7 = j5;
                j6 = i210;
                j9 = j4;
                jlbVar2 = jlbVar;
                z3 = A(D0, valueOf, z31, z31);
                j8 = D0;
            } else {
                j6 = i210;
                j7 = j5;
                j8 = D0;
                j9 = j4;
                jlbVar2 = jlbVar;
                z3 = p != 2;
            }
            String u = (((j20 == j2 || jlbVar2 != null) && b2 != null) || !n57Var.w3()) ? jlbVar2 != null ? u(jlbVar2) : hif.r(b2) : n57Var.b;
            boolean z32 = pm.q2() || yda.A;
            String str18 = u;
            boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
            if (pth.B(j8)) {
                z4 = equalsIgnoreCase;
            } else {
                if (equalsIgnoreCase) {
                    z4 = equalsIgnoreCase;
                } else {
                    z4 = equalsIgnoreCase;
                    if (this.f.m() <= 1) {
                    }
                }
                if (!z32) {
                    L0 = str18;
                    z5 = true;
                    if (!n57Var.I || n57Var.J) {
                        str4 = L0;
                        if (!d.getBoolean("EnableReactionsPreview", true)) {
                            L02 = md6.L0(2131747550);
                            if (z4) {
                                z6 = z5;
                                z7 = z3;
                                bitmap2 = bitmap;
                                z8 = z30;
                                str5 = str;
                            } else {
                                z6 = z5;
                                if (yhf.c() <= 1) {
                                    str5 = str;
                                } else if (this.f.m() == 1) {
                                    str5 = hif.j(getUserConfig().f());
                                } else {
                                    str5 = hif.j(getUserConfig().f()) + "・";
                                }
                                z7 = z3;
                                if (this.f.m() == 1) {
                                    bitmap2 = bitmap;
                                    z8 = z30;
                                } else {
                                    z8 = z30;
                                    if (this.f.m() == 1) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(str5);
                                        bitmap2 = bitmap;
                                        sb.append(md6.G(this.M, "NewMessages", new Object[0]));
                                        str5 = sb.toString();
                                    } else {
                                        bitmap2 = bitmap;
                                        str5 = str5 + md6.Z(2131747477, md6.G(this.M, "NewMessages", new Object[0]), md6.G(this.f.m(), "FromChats", new Object[0]));
                                    }
                                }
                            }
                            wq7 wq7Var = new wq7(a.b);
                            jlb jlbVar4 = jlbVar2;
                            if (this.a.size() > 1 || z4) {
                                sharedPreferences = d;
                                j10 = j22;
                                String str19 = str;
                                boolean[] zArr2 = new boolean[1];
                                t = t(n57Var, zArr2);
                                boolean z33 = !n57Var.k.silent || n57Var.I;
                                if (t == null) {
                                    return;
                                }
                                if (!z6) {
                                    str6 = t;
                                } else if (jlbVar4 != null && !z4) {
                                    str6 = t.replace(" @ " + L02, str19);
                                } else if (zArr2[0]) {
                                    str6 = t.replace(L02 + ": ", str19);
                                } else {
                                    str6 = t.replace(L02 + " ", str19);
                                }
                                wq7Var.d(str6);
                                if (z4) {
                                    str5 = str6;
                                }
                                rq7 rq7Var = new rq7((byte) 0);
                                rq7Var.e(str6);
                                wq7Var.i(rq7Var);
                                z9 = z33;
                                str7 = str19;
                            } else {
                                wq7Var.d(str5);
                                rq7 rq7Var2 = new rq7((byte) 1);
                                rq7Var2.f(L02);
                                j10 = j22;
                                int min = Math.min(10, this.a.size());
                                boolean[] zArr3 = new boolean[1];
                                sharedPreferences = d;
                                int i30 = 0;
                                ?? r12 = 2;
                                String str20 = null;
                                String str21 = str;
                                while (i30 < min) {
                                    int i31 = min;
                                    n57 n57Var3 = (n57) this.a.get(i30);
                                    int i32 = i30;
                                    String t2 = t(n57Var3, zArr3);
                                    if (t2 != null) {
                                        zArr = zArr3;
                                        if (n57Var3.K || n57Var3.k.date > i29) {
                                            r12 = r12;
                                            if (r12 == 2) {
                                                r12 = n57Var3.k.silent || n57Var3.I;
                                                str20 = t2;
                                            }
                                            if (this.f.m() != 1 || !z6) {
                                                charSequence = str21;
                                            } else if (jlbVar4 != null) {
                                                charSequence = str21;
                                                t2 = t2.replace(" @ " + L02, charSequence);
                                            } else {
                                                charSequence = str21;
                                                t2 = zArr[0] ? t2.replace(L02 + ": ", charSequence) : t2.replace(L02 + " ", charSequence);
                                            }
                                            rq7Var2.d(t2);
                                            i30 = i32 + 1;
                                            str21 = charSequence;
                                            min = i31;
                                            zArr3 = zArr;
                                            r12 = r12;
                                        }
                                    } else {
                                        zArr = zArr3;
                                    }
                                    charSequence = str21;
                                    i30 = i32 + 1;
                                    str21 = charSequence;
                                    min = i31;
                                    zArr3 = zArr;
                                    r12 = r12;
                                }
                                str7 = str21;
                                rq7Var2.g(str5);
                                wq7Var.i(rq7Var2);
                                t = str20;
                                z9 = r12;
                            }
                            if (z && z7) {
                                MediaController x = MediaController.x();
                                p40 p40Var = x.z1;
                                if (!(x.A1 != null || (p40Var != null && p40Var.g)) && !z9) {
                                    z10 = false;
                                    if (z10 && j8 == j7 && jlbVar4 != null) {
                                        sharedPreferences2 = sharedPreferences;
                                        boolean z34 = sharedPreferences2.getBoolean("custom_" + j8, false);
                                        int i33 = jq7.J2;
                                        if (z34) {
                                            i24 = sharedPreferences2.getInt("smart_max_count_" + j8, 2);
                                            i33 = sharedPreferences2.getInt("smart_delay_" + j8, jq7.J2);
                                        } else {
                                            i24 = 2;
                                        }
                                        if (i24 != 0) {
                                            Point point = (Point) this.e.f(j8);
                                            if (point == null) {
                                                this.e.k(j8, new Point(1, (int) (SystemClock.elapsedRealtime() / j)));
                                            } else {
                                                z11 = z9;
                                                if (point.y + i33 < SystemClock.elapsedRealtime() / j) {
                                                    point.set(1, (int) (SystemClock.elapsedRealtime() / j));
                                                    str8 = str7;
                                                } else {
                                                    int i34 = point.x;
                                                    if (i34 < i24) {
                                                        str8 = str7;
                                                        point.set(i34 + 1, (int) (SystemClock.elapsedRealtime() / j));
                                                    } else {
                                                        str8 = str7;
                                                        z10 = true;
                                                    }
                                                }
                                            }
                                        }
                                        z11 = z9;
                                        str8 = str7;
                                    } else {
                                        z11 = z9;
                                        str8 = str7;
                                        sharedPreferences2 = sharedPreferences;
                                    }
                                    if (z10) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("sound_enabled_");
                                        j11 = j6;
                                        sb2.append(r(j8, j11, false));
                                        if (!sharedPreferences2.getBoolean(sb2.toString(), true)) {
                                            z12 = true;
                                            String path = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                                            z13 = a.x;
                                            boolean z35 = !z13;
                                            r(j8, j11, false);
                                            if (this.k0.g(j8, j11)) {
                                                long j23 = j8;
                                                z14 = z8;
                                                long j24 = j11;
                                                int e = this.k0.e(0, j23, j24, "vibrate_");
                                                int e2 = this.k0.e(3, j23, j24, "priority_");
                                                j13 = j23;
                                                str9 = t;
                                                str10 = str8;
                                                long f = this.k0.f(j13, j24);
                                                if (f != j2) {
                                                    str11 = getMediaDataController().D0.e(f);
                                                    z15 = true;
                                                } else {
                                                    str11 = this.k0.h(j13, j24);
                                                    z15 = false;
                                                }
                                                j12 = j24;
                                                int e3 = this.k0.e(0, j13, j12, "color_");
                                                num = e3 != 0 ? Integer.valueOf(e3) : null;
                                                i2 = e;
                                                i = e2;
                                            } else {
                                                str9 = t;
                                                str10 = str8;
                                                z14 = z8;
                                                j12 = j11;
                                                j13 = j8;
                                                num = null;
                                                i = 3;
                                                z15 = false;
                                                str11 = null;
                                                i2 = 0;
                                            }
                                            String str22 = str5;
                                            if (!n57Var.I || n57Var.J) {
                                                z16 = z12;
                                                j14 = j13;
                                                str12 = L02;
                                                j15 = sharedPreferences2.getLong("ReactionSoundDocId", 0L);
                                                if (j15 != 0) {
                                                    string = getMediaDataController().D0.e(j15);
                                                    z17 = true;
                                                } else {
                                                    string = sharedPreferences2.getString("ReactionSoundPath", path);
                                                    z17 = false;
                                                }
                                                int i35 = sharedPreferences2.getInt("vibrate_react", 0);
                                                int i36 = sharedPreferences2.getInt("priority_react", 1);
                                                int i37 = sharedPreferences2.getInt("ReactionsLed", -16776961);
                                                z18 = z17;
                                                i3 = n57Var.J ? 5 : 4;
                                                i4 = i37;
                                                i5 = i36;
                                                i6 = i35;
                                            } else if (j20 != j2) {
                                                if (z2) {
                                                    z16 = z12;
                                                    j14 = j13;
                                                    long j25 = j2;
                                                    str12 = L02;
                                                    long j26 = sharedPreferences2.getLong("ChannelSoundDocId", j25);
                                                    if (j26 != j25) {
                                                        string = getMediaDataController().D0.e(j26);
                                                        z28 = true;
                                                    } else {
                                                        string = sharedPreferences2.getString("ChannelSoundPath", path);
                                                        z28 = false;
                                                    }
                                                    int i38 = sharedPreferences2.getInt("vibrate_channel", 0);
                                                    int i39 = sharedPreferences2.getInt("priority_channel", 1);
                                                    i23 = sharedPreferences2.getInt("ChannelLed", -16776961);
                                                    z18 = z28;
                                                    i5 = i39;
                                                    i6 = i38;
                                                    i3 = 2;
                                                } else {
                                                    z16 = z12;
                                                    j14 = j13;
                                                    str12 = L02;
                                                    long j27 = sharedPreferences2.getLong("GroupSoundDocId", 0L);
                                                    if (j27 != 0) {
                                                        string = getMediaDataController().D0.e(j27);
                                                        z27 = true;
                                                    } else {
                                                        string = sharedPreferences2.getString("GroupSoundPath", path);
                                                        z27 = false;
                                                    }
                                                    int i40 = sharedPreferences2.getInt("vibrate_group", 0);
                                                    int i41 = sharedPreferences2.getInt("priority_group", 1);
                                                    i23 = sharedPreferences2.getInt("GroupLed", -16776961);
                                                    z18 = z27;
                                                    i5 = i41;
                                                    i6 = i40;
                                                    i3 = 0;
                                                }
                                                i4 = i23;
                                            } else {
                                                z16 = z12;
                                                j14 = j13;
                                                long j28 = j2;
                                                str12 = L02;
                                                if (j10 != j28) {
                                                    long j29 = sharedPreferences2.getLong(z14 ? "StoriesSoundDocId" : "GlobalSoundDocId", j28);
                                                    if (j29 != j28) {
                                                        string2 = getMediaDataController().D0.e(j29);
                                                        z26 = true;
                                                    } else {
                                                        string2 = sharedPreferences2.getString(z14 ? "StoriesSoundPath" : "GlobalSoundPath", path);
                                                        z26 = false;
                                                    }
                                                    i6 = sharedPreferences2.getInt("vibrate_messages", 0);
                                                    String str23 = string2;
                                                    i5 = sharedPreferences2.getInt("priority_messages", 1);
                                                    z18 = z26;
                                                    i4 = sharedPreferences2.getInt("MessagesLed", -16776961);
                                                    i3 = z14 ? 3 : 1;
                                                    string = str23;
                                                } else {
                                                    string = null;
                                                    i7 = 4;
                                                    i4 = -16776961;
                                                    i6 = 0;
                                                    i5 = 0;
                                                    i3 = 1;
                                                    z18 = false;
                                                    if (i6 != i7) {
                                                        z19 = true;
                                                        i6 = 0;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (!TextUtils.isEmpty(str11) || TextUtils.equals(string, str11)) {
                                                        str11 = string;
                                                        z15 = z18;
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    z21 = z19;
                                                    if (i != 3 || i5 == i) {
                                                        i8 = i5;
                                                    } else {
                                                        i8 = i;
                                                        z20 = false;
                                                    }
                                                    if (num != null && num.intValue() != i4) {
                                                        i4 = num.intValue();
                                                        z20 = false;
                                                    }
                                                    if (i2 != 0 || i2 == 4 || i2 == i6) {
                                                        i2 = i6;
                                                        str13 = str12;
                                                        z22 = z20;
                                                    } else {
                                                        str13 = str12;
                                                        z22 = false;
                                                    }
                                                    if (z13) {
                                                        if (!sharedPreferences2.getBoolean("EnableInAppSounds", true)) {
                                                            str11 = null;
                                                        }
                                                        i10 = !sharedPreferences2.getBoolean("EnableInAppVibrate", true) ? 2 : i2;
                                                        i9 = sharedPreferences2.getBoolean("EnableInAppPopup", true) ? 2 : 0;
                                                    } else {
                                                        i9 = i8;
                                                        i10 = i2;
                                                    }
                                                    if (z21 && i10 != 2) {
                                                        try {
                                                            ringerMode = s0.getRingerMode();
                                                            if (ringerMode != 0 && ringerMode != 1) {
                                                                i10 = 2;
                                                            }
                                                        } catch (Exception e4) {
                                                            xc4.f(e4);
                                                        }
                                                    }
                                                    if (z16) {
                                                        i10 = 0;
                                                        i4 = 0;
                                                        i9 = 0;
                                                        str11 = null;
                                                    }
                                                    Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append("com.tmessages.openchat");
                                                    boolean z36 = z22;
                                                    sb3.append(Math.random());
                                                    sb3.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                                                    intent.setAction(sb3.toString());
                                                    intent.setFlags(67108864);
                                                    if (n57Var.O) {
                                                        intent.putExtra("oauth_url", n57Var.b);
                                                    }
                                                    if (n57Var.J) {
                                                        str14 = str13;
                                                        if (n57Var.N) {
                                                            if (j20 != j2) {
                                                                i11 = i10;
                                                                i13 = i4;
                                                                intent.putExtra("chatId", j9);
                                                            } else {
                                                                i11 = i10;
                                                                i13 = i4;
                                                                if (j10 != 0) {
                                                                    intent.putExtra("userId", j10);
                                                                }
                                                            }
                                                            intent.putExtra("storyId", Math.abs(n57Var.j1()));
                                                            z23 = z15;
                                                            i12 = i13;
                                                        } else {
                                                            i11 = i10;
                                                            long j30 = j10;
                                                            long j31 = j9;
                                                            i12 = i4;
                                                            z23 = z15;
                                                            if (n57Var.K) {
                                                                long[] jArr2 = new long[this.H.size()];
                                                                for (int i42 = 0; i42 < this.H.size(); i42++) {
                                                                    jArr2[i42] = ((hs7) this.H.get(i42)).a;
                                                                }
                                                                intent.putExtra("storyDialogIds", jArr2);
                                                            } else {
                                                                boolean B = pth.B(j14);
                                                                xj6 xj6Var = this.f;
                                                                if (B) {
                                                                    z24 = z36;
                                                                    w8dVar = b2;
                                                                    jlbVar3 = jlbVar4;
                                                                    if (xj6Var.m() == 1 && j14 != r0) {
                                                                        intent.putExtra("encId", pth.h(j14));
                                                                    }
                                                                } else {
                                                                    z24 = z36;
                                                                    if (xj6Var.m() == 1) {
                                                                        if (j20 != j2) {
                                                                            intent.putExtra("chatId", j31);
                                                                        } else if (j30 != 0) {
                                                                            intent.putExtra("userId", j30);
                                                                        }
                                                                    }
                                                                    if (!pm.q2() && !yda.A && this.f.m() == 1 && Build.VERSION.SDK_INT < 28) {
                                                                        if (jlbVar4 != null) {
                                                                            jlbVar3 = jlbVar4;
                                                                            cob cobVar = jlbVar3.photo;
                                                                            if (cobVar != null && (fileLocation2 = cobVar.photo_small) != null && fileLocation2.volume_id != 0 && fileLocation2.local_id != 0) {
                                                                                fileLocation = fileLocation2;
                                                                                w8dVar = b2;
                                                                            }
                                                                            w8dVar = b2;
                                                                        } else {
                                                                            jlbVar3 = jlbVar4;
                                                                            if (b2 != null) {
                                                                                w8dVar = b2;
                                                                                u9d u9dVar = w8dVar.photo;
                                                                                if (u9dVar != null && (fileLocation = u9dVar.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                                                                                }
                                                                            }
                                                                            w8dVar = b2;
                                                                        }
                                                                        String str24 = str3;
                                                                        intent.putExtra(str24, this.currentAccount);
                                                                        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                        wq7Var.e(str14);
                                                                        wq7Var.F.icon = R.drawable.notification;
                                                                        wq7Var.f(16, true);
                                                                        wq7Var.i = this.M;
                                                                        wq7Var.g = activity;
                                                                        wq7Var.q = this.i0;
                                                                        wq7Var.r = true;
                                                                        wq7Var.k = true;
                                                                        wq7Var.F.when = n57Var.k.date * j;
                                                                        wq7Var.w = -15618822;
                                                                        wq7Var.u = "msg";
                                                                        if (jlbVar3 == null && w8dVar != null && (str15 = w8dVar.phone) != null && str15.length() > 0) {
                                                                            str16 = "tel:+" + w8dVar.phone;
                                                                            if (!str16.isEmpty()) {
                                                                                wq7Var.G.add(str16);
                                                                            }
                                                                        }
                                                                        Intent intent2 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                        intent2.putExtra("messageDate", n57Var.k.date);
                                                                        intent2.putExtra(str24, this.currentAccount);
                                                                        if (n57Var.K) {
                                                                            intent2.putExtra("story", true);
                                                                        }
                                                                        if (n57Var.J) {
                                                                            i22 = 1;
                                                                        } else {
                                                                            i22 = 1;
                                                                            intent2.putExtra("storyReaction", true);
                                                                        }
                                                                        wq7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2, 167772160);
                                                                        if (bitmap2 == null) {
                                                                            wq7Var.g(bitmap2);
                                                                        } else if (fileLocation != null) {
                                                                            BitmapDrawable y = uo5.z().y(fileLocation);
                                                                            if (y != null) {
                                                                                wq7Var.g(y.getBitmap());
                                                                            } else {
                                                                                try {
                                                                                    getFileLoader().getClass();
                                                                                    File N = sc4.N(fileLocation, true);
                                                                                    if (N.exists()) {
                                                                                        float M = 160.0f / pm.M(50.0f);
                                                                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                                                                        options.inSampleSize = M < 1.0f ? 1 : (int) M;
                                                                                        Bitmap decodeFile = BitmapFactory.decodeFile(N.getAbsolutePath(), options);
                                                                                        if (decodeFile != null) {
                                                                                            wq7Var.g(decodeFile);
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable unused) {
                                                                                }
                                                                            }
                                                                        }
                                                                        boolean z37 = z11;
                                                                        if (z || z37) {
                                                                            wq7Var.j = -1;
                                                                        } else if (i9 == 0) {
                                                                            wq7Var.j = 0;
                                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                                                i14 = 3;
                                                                            }
                                                                            i14 = 0;
                                                                        } else {
                                                                            int i43 = 1;
                                                                            if (i9 != 1) {
                                                                                if (i9 == 2) {
                                                                                    i43 = 1;
                                                                                } else {
                                                                                    if (i9 == 4) {
                                                                                        wq7Var.j = -2;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 1;
                                                                                        }
                                                                                    } else if (i9 == 5) {
                                                                                        wq7Var.j = -1;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 2;
                                                                                        }
                                                                                    }
                                                                                    i14 = 0;
                                                                                }
                                                                            }
                                                                            wq7Var.j = i43;
                                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                                                i14 = 4;
                                                                            }
                                                                            i14 = 0;
                                                                        }
                                                                        if (z37 || z16) {
                                                                            i15 = i12;
                                                                            long[] jArr3 = {0, 0};
                                                                            wq7Var.F.vibrate = jArr3;
                                                                            jArr = jArr3;
                                                                            uri = null;
                                                                        } else {
                                                                            if (z13 || (sharedPreferences2.getBoolean("EnableInAppPreview", true) && str9 != null)) {
                                                                                wq7Var.k(str9.length() > 100 ? str9.substring(0, 100).replace('\n', ' ').trim() + "..." : str9);
                                                                            }
                                                                            if (str11 != null && !str11.equalsIgnoreCase("NoSound")) {
                                                                                int i44 = Build.VERSION.SDK_INT;
                                                                                if (i44 >= 26) {
                                                                                    if (str11.equalsIgnoreCase("Default") || str11.equals(path)) {
                                                                                        uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                                                                                    } else if (z23) {
                                                                                        Context context = a.b;
                                                                                        StringBuilder sb4 = new StringBuilder();
                                                                                        a.d();
                                                                                        sb4.append("org.telegram.messenger.beta");
                                                                                        sb4.append(".provider");
                                                                                        uri = FileProvider.c(context, sb4.toString(), new File(str11));
                                                                                        a.b.grantUriPermission("com.android.systemui", uri, 1);
                                                                                    } else {
                                                                                        uri = Uri.parse(str11);
                                                                                    }
                                                                                    if (i12 == 0) {
                                                                                        Notification notification = wq7Var.F;
                                                                                        i15 = i12;
                                                                                        notification.ledARGB = i15;
                                                                                        notification.ledOnMS = 1000;
                                                                                        notification.ledOffMS = 1000;
                                                                                        notification.flags = (notification.flags & (-2)) | 1;
                                                                                    } else {
                                                                                        i15 = i12;
                                                                                    }
                                                                                    i21 = i11;
                                                                                    if (i21 != 2) {
                                                                                        jArr = new long[]{0, 0};
                                                                                        wq7Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 1) {
                                                                                        jArr = new long[]{0, 100, 0, 100};
                                                                                        wq7Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 0 || i21 == 4) {
                                                                                        wq7Var.F.defaults = 2;
                                                                                        jArr = new long[0];
                                                                                    } else if (i21 == 3) {
                                                                                        jArr = new long[]{0, 1000};
                                                                                        wq7Var.F.vibrate = jArr;
                                                                                    } else {
                                                                                        jArr = null;
                                                                                    }
                                                                                } else if (str11.equals(path)) {
                                                                                    wq7Var.h(Settings.System.DEFAULT_NOTIFICATION_URI);
                                                                                } else {
                                                                                    if (i44 >= 24) {
                                                                                        String str25 = str2;
                                                                                        if (str11.startsWith(str25) && !pm.K1(Uri.parse(str11), 0)) {
                                                                                            try {
                                                                                                Context context2 = a.b;
                                                                                                StringBuilder sb5 = new StringBuilder();
                                                                                                a.d();
                                                                                                sb5.append("org.telegram.messenger.beta");
                                                                                                sb5.append(".provider");
                                                                                                Uri c = FileProvider.c(context2, sb5.toString(), new File(str11.replace(str25, str10)));
                                                                                                a.b.grantUriPermission("com.android.systemui", c, 1);
                                                                                                wq7Var.h(c);
                                                                                            } catch (Exception unused2) {
                                                                                                wq7Var.h(Uri.parse(str11));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    wq7Var.h(Uri.parse(str11));
                                                                                }
                                                                            }
                                                                            uri = null;
                                                                            if (i12 == 0) {
                                                                            }
                                                                            i21 = i11;
                                                                            if (i21 != 2) {
                                                                            }
                                                                        }
                                                                        if (!pm.q2() && !yda.A && n57Var.D0() == 777000) {
                                                                            rqc rqcVar = n57Var.k.reply_markup;
                                                                            if (rqcVar instanceof sqc) {
                                                                                ArrayList<w7c> arrayList3 = ((sqc) rqcVar).rows;
                                                                                int size = arrayList3.size();
                                                                                int i45 = 0;
                                                                                boolean z38 = false;
                                                                                while (i45 < size) {
                                                                                    w7c w7cVar = arrayList3.get(i45);
                                                                                    int size2 = w7cVar.buttons.size();
                                                                                    boolean z39 = z38;
                                                                                    int i46 = 0;
                                                                                    while (i46 < size2) {
                                                                                        v7c v7cVar = w7cVar.buttons.get(i46);
                                                                                        dxb dxbVar = (dxb) ovd.b(v7cVar, dxb.class);
                                                                                        if (dxbVar != null) {
                                                                                            uri3 = uri;
                                                                                            i18 = i14;
                                                                                            i19 = size;
                                                                                            Intent intent3 = new Intent(a.b, (Class<?>) NotificationCallbackReceiver.class);
                                                                                            intent3.putExtra(str24, this.currentAccount);
                                                                                            i20 = i15;
                                                                                            long j32 = j14;
                                                                                            intent3.putExtra("did", j32);
                                                                                            byte[] bArr = dxbVar.data;
                                                                                            if (bArr != null) {
                                                                                                intent3.putExtra("data", bArr);
                                                                                            }
                                                                                            intent3.putExtra("mid", n57Var.j1());
                                                                                            String str26 = v7cVar.text;
                                                                                            Context context3 = a.b;
                                                                                            int i47 = this.L;
                                                                                            j14 = j32;
                                                                                            this.L = i47 + 1;
                                                                                            wq7Var.a(0, PendingIntent.getBroadcast(context3, i47, intent3, 167772160), str26);
                                                                                            z39 = true;
                                                                                        } else {
                                                                                            uri3 = uri;
                                                                                            i18 = i14;
                                                                                            i19 = size;
                                                                                            i20 = i15;
                                                                                        }
                                                                                        i46++;
                                                                                        uri = uri3;
                                                                                        i14 = i18;
                                                                                        size = i19;
                                                                                        i15 = i20;
                                                                                    }
                                                                                    i45++;
                                                                                    z38 = z39;
                                                                                    size = size;
                                                                                }
                                                                                uri2 = uri;
                                                                                i16 = i14;
                                                                                i17 = i15;
                                                                                z25 = z38;
                                                                                if (!z25 && Build.VERSION.SDK_INT < 24 && yda.q.length() == 0 && x()) {
                                                                                    Intent intent4 = new Intent(a.b, (Class<?>) PopupReplyReceiver.class);
                                                                                    intent4.putExtra(str24, this.currentAccount);
                                                                                    wq7Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent4, 167772160), md6.L0(2131745792));
                                                                                }
                                                                                c0(wq7Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
                                                                                W();
                                                                                return;
                                                                            }
                                                                        }
                                                                        uri2 = uri;
                                                                        i16 = i14;
                                                                        i17 = i15;
                                                                        z25 = false;
                                                                        if (!z25) {
                                                                            Intent intent42 = new Intent(a.b, (Class<?>) PopupReplyReceiver.class);
                                                                            intent42.putExtra(str24, this.currentAccount);
                                                                            wq7Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent42, 167772160), md6.L0(2131745792));
                                                                        }
                                                                        c0(wq7Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
                                                                        W();
                                                                        return;
                                                                    }
                                                                    w8dVar = b2;
                                                                    jlbVar3 = jlbVar4;
                                                                }
                                                                fileLocation = null;
                                                                String str242 = str3;
                                                                intent.putExtra(str242, this.currentAccount);
                                                                PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                wq7Var.e(str14);
                                                                wq7Var.F.icon = R.drawable.notification;
                                                                wq7Var.f(16, true);
                                                                wq7Var.i = this.M;
                                                                wq7Var.g = activity2;
                                                                wq7Var.q = this.i0;
                                                                wq7Var.r = true;
                                                                wq7Var.k = true;
                                                                wq7Var.F.when = n57Var.k.date * j;
                                                                wq7Var.w = -15618822;
                                                                wq7Var.u = "msg";
                                                                if (jlbVar3 == null) {
                                                                    str16 = "tel:+" + w8dVar.phone;
                                                                    if (!str16.isEmpty()) {
                                                                    }
                                                                }
                                                                Intent intent22 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                intent22.putExtra("messageDate", n57Var.k.date);
                                                                intent22.putExtra(str242, this.currentAccount);
                                                                if (n57Var.K) {
                                                                }
                                                                if (n57Var.J) {
                                                                }
                                                                wq7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22, 167772160);
                                                                if (bitmap2 == null) {
                                                                }
                                                                boolean z372 = z11;
                                                                if (z) {
                                                                }
                                                                wq7Var.j = -1;
                                                            }
                                                        }
                                                    } else {
                                                        intent.putExtra("storyId", Math.abs(n57Var.j1()));
                                                        i11 = i10;
                                                        i12 = i4;
                                                        str14 = str13;
                                                        z23 = z15;
                                                    }
                                                    z24 = z36;
                                                    w8dVar = b2;
                                                    jlbVar3 = jlbVar4;
                                                    fileLocation = null;
                                                    String str2422 = str3;
                                                    intent.putExtra(str2422, this.currentAccount);
                                                    PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                    wq7Var.e(str14);
                                                    wq7Var.F.icon = R.drawable.notification;
                                                    wq7Var.f(16, true);
                                                    wq7Var.i = this.M;
                                                    wq7Var.g = activity22;
                                                    wq7Var.q = this.i0;
                                                    wq7Var.r = true;
                                                    wq7Var.k = true;
                                                    wq7Var.F.when = n57Var.k.date * j;
                                                    wq7Var.w = -15618822;
                                                    wq7Var.u = "msg";
                                                    if (jlbVar3 == null) {
                                                    }
                                                    Intent intent222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                    intent222.putExtra("messageDate", n57Var.k.date);
                                                    intent222.putExtra(str2422, this.currentAccount);
                                                    if (n57Var.K) {
                                                    }
                                                    if (n57Var.J) {
                                                    }
                                                    wq7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222, 167772160);
                                                    if (bitmap2 == null) {
                                                    }
                                                    boolean z3722 = z11;
                                                    if (z) {
                                                    }
                                                    wq7Var.j = -1;
                                                }
                                            }
                                            i7 = 4;
                                            if (i6 != i7) {
                                            }
                                            if (TextUtils.isEmpty(str11)) {
                                            }
                                            str11 = string;
                                            z15 = z18;
                                            z20 = true;
                                            z21 = z19;
                                            if (i != 3) {
                                            }
                                            i8 = i5;
                                            if (num != null) {
                                                i4 = num.intValue();
                                                z20 = false;
                                            }
                                            if (i2 != 0) {
                                            }
                                            i2 = i6;
                                            str13 = str12;
                                            z22 = z20;
                                            if (z13) {
                                            }
                                            if (z21) {
                                                ringerMode = s0.getRingerMode();
                                                if (ringerMode != 0) {
                                                    i10 = 2;
                                                }
                                            }
                                            if (z16) {
                                            }
                                            Intent intent5 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                            StringBuilder sb32 = new StringBuilder();
                                            sb32.append("com.tmessages.openchat");
                                            boolean z362 = z22;
                                            sb32.append(Math.random());
                                            sb32.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                                            intent5.setAction(sb32.toString());
                                            intent5.setFlags(67108864);
                                            if (n57Var.O) {
                                            }
                                            if (n57Var.J) {
                                            }
                                            z24 = z362;
                                            w8dVar = b2;
                                            jlbVar3 = jlbVar4;
                                            fileLocation = null;
                                            String str24222 = str3;
                                            intent5.putExtra(str24222, this.currentAccount);
                                            PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent5, 1140850688);
                                            wq7Var.e(str14);
                                            wq7Var.F.icon = R.drawable.notification;
                                            wq7Var.f(16, true);
                                            wq7Var.i = this.M;
                                            wq7Var.g = activity222;
                                            wq7Var.q = this.i0;
                                            wq7Var.r = true;
                                            wq7Var.k = true;
                                            wq7Var.F.when = n57Var.k.date * j;
                                            wq7Var.w = -15618822;
                                            wq7Var.u = "msg";
                                            if (jlbVar3 == null) {
                                            }
                                            Intent intent2222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                            intent2222.putExtra("messageDate", n57Var.k.date);
                                            intent2222.putExtra(str24222, this.currentAccount);
                                            if (n57Var.K) {
                                            }
                                            if (n57Var.J) {
                                            }
                                            wq7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2222, 167772160);
                                            if (bitmap2 == null) {
                                            }
                                            boolean z37222 = z11;
                                            if (z) {
                                            }
                                            wq7Var.j = -1;
                                        }
                                    } else {
                                        j11 = j6;
                                    }
                                    z12 = z10;
                                    String path2 = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                                    z13 = a.x;
                                    boolean z352 = !z13;
                                    r(j8, j11, false);
                                    if (this.k0.g(j8, j11)) {
                                    }
                                    String str222 = str5;
                                    if (n57Var.I) {
                                    }
                                    z16 = z12;
                                    j14 = j13;
                                    str12 = L02;
                                    j15 = sharedPreferences2.getLong("ReactionSoundDocId", 0L);
                                    if (j15 != 0) {
                                    }
                                    int i352 = sharedPreferences2.getInt("vibrate_react", 0);
                                    int i362 = sharedPreferences2.getInt("priority_react", 1);
                                    int i372 = sharedPreferences2.getInt("ReactionsLed", -16776961);
                                    z18 = z17;
                                    i3 = n57Var.J ? 5 : 4;
                                    i4 = i372;
                                    i5 = i362;
                                    i6 = i352;
                                    i7 = 4;
                                    if (i6 != i7) {
                                    }
                                    if (TextUtils.isEmpty(str11)) {
                                    }
                                    str11 = string;
                                    z15 = z18;
                                    z20 = true;
                                    z21 = z19;
                                    if (i != 3) {
                                    }
                                    i8 = i5;
                                    if (num != null) {
                                    }
                                    if (i2 != 0) {
                                    }
                                    i2 = i6;
                                    str13 = str12;
                                    z22 = z20;
                                    if (z13) {
                                    }
                                    if (z21) {
                                    }
                                    if (z16) {
                                    }
                                    Intent intent52 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                    StringBuilder sb322 = new StringBuilder();
                                    sb322.append("com.tmessages.openchat");
                                    boolean z3622 = z22;
                                    sb322.append(Math.random());
                                    sb322.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                                    intent52.setAction(sb322.toString());
                                    intent52.setFlags(67108864);
                                    if (n57Var.O) {
                                    }
                                    if (n57Var.J) {
                                    }
                                    z24 = z3622;
                                    w8dVar = b2;
                                    jlbVar3 = jlbVar4;
                                    fileLocation = null;
                                    String str242222 = str3;
                                    intent52.putExtra(str242222, this.currentAccount);
                                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent52, 1140850688);
                                    wq7Var.e(str14);
                                    wq7Var.F.icon = R.drawable.notification;
                                    wq7Var.f(16, true);
                                    wq7Var.i = this.M;
                                    wq7Var.g = activity2222;
                                    wq7Var.q = this.i0;
                                    wq7Var.r = true;
                                    wq7Var.k = true;
                                    wq7Var.F.when = n57Var.k.date * j;
                                    wq7Var.w = -15618822;
                                    wq7Var.u = "msg";
                                    if (jlbVar3 == null) {
                                    }
                                    Intent intent22222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent22222.putExtra("messageDate", n57Var.k.date);
                                    intent22222.putExtra(str242222, this.currentAccount);
                                    if (n57Var.K) {
                                    }
                                    if (n57Var.J) {
                                    }
                                    wq7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22222, 167772160);
                                    if (bitmap2 == null) {
                                    }
                                    boolean z372222 = z11;
                                    if (z) {
                                    }
                                    wq7Var.j = -1;
                                }
                            }
                            z10 = true;
                            if (z10) {
                            }
                            z11 = z9;
                            str8 = str7;
                            sharedPreferences2 = sharedPreferences;
                            if (z10) {
                            }
                            z12 = z10;
                            String path22 = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                            z13 = a.x;
                            boolean z3522 = !z13;
                            r(j8, j11, false);
                            if (this.k0.g(j8, j11)) {
                            }
                            String str2222 = str5;
                            if (n57Var.I) {
                            }
                            z16 = z12;
                            j14 = j13;
                            str12 = L02;
                            j15 = sharedPreferences2.getLong("ReactionSoundDocId", 0L);
                            if (j15 != 0) {
                            }
                            int i3522 = sharedPreferences2.getInt("vibrate_react", 0);
                            int i3622 = sharedPreferences2.getInt("priority_react", 1);
                            int i3722 = sharedPreferences2.getInt("ReactionsLed", -16776961);
                            z18 = z17;
                            i3 = n57Var.J ? 5 : 4;
                            i4 = i3722;
                            i5 = i3622;
                            i6 = i3522;
                            i7 = 4;
                            if (i6 != i7) {
                            }
                            if (TextUtils.isEmpty(str11)) {
                            }
                            str11 = string;
                            z15 = z18;
                            z20 = true;
                            z21 = z19;
                            if (i != 3) {
                            }
                            i8 = i5;
                            if (num != null) {
                            }
                            if (i2 != 0) {
                            }
                            i2 = i6;
                            str13 = str12;
                            z22 = z20;
                            if (z13) {
                            }
                            if (z21) {
                            }
                            if (z16) {
                            }
                            Intent intent522 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                            StringBuilder sb3222 = new StringBuilder();
                            sb3222.append("com.tmessages.openchat");
                            boolean z36222 = z22;
                            sb3222.append(Math.random());
                            sb3222.append(ConnectionsManager.DEFAULT_DATACENTER_ID);
                            intent522.setAction(sb3222.toString());
                            intent522.setFlags(67108864);
                            if (n57Var.O) {
                            }
                            if (n57Var.J) {
                            }
                            z24 = z36222;
                            w8dVar = b2;
                            jlbVar3 = jlbVar4;
                            fileLocation = null;
                            String str2422222 = str3;
                            intent522.putExtra(str2422222, this.currentAccount);
                            PendingIntent activity22222 = PendingIntent.getActivity(a.b, 0, intent522, 1140850688);
                            wq7Var.e(str14);
                            wq7Var.F.icon = R.drawable.notification;
                            wq7Var.f(16, true);
                            wq7Var.i = this.M;
                            wq7Var.g = activity22222;
                            wq7Var.q = this.i0;
                            wq7Var.r = true;
                            wq7Var.k = true;
                            wq7Var.F.when = n57Var.k.date * j;
                            wq7Var.w = -15618822;
                            wq7Var.u = "msg";
                            if (jlbVar3 == null) {
                            }
                            Intent intent222222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                            intent222222.putExtra("messageDate", n57Var.k.date);
                            intent222222.putExtra(str2422222, this.currentAccount);
                            if (n57Var.K) {
                            }
                            if (n57Var.J) {
                            }
                            wq7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222222, 167772160);
                            if (bitmap2 == null) {
                            }
                            boolean z3722222 = z11;
                            if (z) {
                            }
                            wq7Var.j = -1;
                        }
                    } else {
                        str4 = L0;
                    }
                    L02 = str4;
                    if (z4) {
                    }
                    wq7 wq7Var2 = new wq7(a.b);
                    jlb jlbVar42 = jlbVar2;
                    if (this.a.size() > 1) {
                    }
                    sharedPreferences = d;
                    j10 = j22;
                    String str192 = str;
                    boolean[] zArr22 = new boolean[1];
                    t = t(n57Var, zArr22);
                    if (n57Var.k.silent) {
                    }
                    if (t == null) {
                    }
                }
            }
            L0 = z32 ? j20 != j2 ? md6.L0(2131747553) : md6.L0(2131747550) : md6.L0(R.string.AppName);
            z5 = false;
            if (n57Var.I) {
            }
            str4 = L0;
            if (!d.getBoolean("EnableReactionsPreview", true)) {
            }
            L02 = str4;
            if (z4) {
            }
            wq7 wq7Var22 = new wq7(a.b);
            jlb jlbVar422 = jlbVar2;
            if (this.a.size() > 1) {
            }
            sharedPreferences = d;
            j10 = j22;
            String str1922 = str;
            boolean[] zArr222 = new boolean[1];
            t = t(n57Var, zArr222);
            if (n57Var.k.silent) {
            }
            if (t == null) {
            }
        } catch (Exception e5) {
            xc4.f(e5);
        }
    }

    public final void f(long j, long j2) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new xr7(this, j, j2, (byte) 1));
    }

    public final void f0(long j, String str) {
        o0.b(new vd6((Object) this, (Object) str, j, (byte) 24));
    }

    public final void g(int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new cs7(this, i, (byte) 8));
    }

    public final void h(int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                String str = i == 2 ? "channels" : i == 0 ? "groups" : i == 3 ? "stories" : (i == 4 || i == 5) ? "reactions" : "private";
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    if (i21.a) {
                        xc4.b("delete channel global internal ".concat(string));
                    }
                }
                String str2 = i == 2 ? "channels_ia" : i == 0 ? "groups_ia" : i == 3 ? "stories_ia" : (i == 4 || i == 5) ? "reactions_ia" : "private_ia";
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                    if (i21.a) {
                        xc4.b("delete channel global internal ".concat(string2));
                    }
                }
                edit.remove(i == 2 ? "overwrite_channel" : i == 0 ? "overwrite_group" : i == 3 ? "overwrite_stories" : (i == 4 || i == 5) ? "overwrite_reactions" : "overwrite_private");
                edit.commit();
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
        }
    }

    public final void h0(int i) {
        SharedPreferences d = getAccountInstance().d();
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        if (i == 4 || i == 5) {
            tyd tydVar = new tyd();
            tydVar.settings = new hqc();
            boolean z = d.getBoolean("EnableReactionsMessages", true);
            cqc cqcVar = cqc.a;
            cqc cqcVar2 = cqc.b;
            if (z) {
                boolean z2 = d.getBoolean("EnableReactionsMessagesContacts", false);
                hqc hqcVar = tydVar.settings;
                if (z2) {
                    hqcVar.messages_notify_from = cqcVar2;
                } else {
                    hqcVar.messages_notify_from = cqcVar;
                }
            }
            if (d.getBoolean("EnableReactionsStories", true)) {
                boolean z3 = d.getBoolean("EnableReactionsStoriesContacts", false);
                hqc hqcVar2 = tydVar.settings;
                if (z3) {
                    hqcVar2.stories_notify_from = cqcVar2;
                } else {
                    hqcVar2.stories_notify_from = cqcVar;
                }
            }
            tydVar.settings.show_previews = d.getBoolean("EnableReactionsPreview", true);
            tydVar.settings.sound = n(d, "ReactionSound", "ReactionSoundDocId", "ReactionSoundPath");
            getConnectionsManager().sendRequest(tydVar, new gf1(b));
            return;
        }
        jzd jzdVar = new jzd();
        s2c s2cVar = new s2c();
        jzdVar.settings = s2cVar;
        s2cVar.flags = 5;
        if (i == 0) {
            jzdVar.peer = new f2c(b3);
            jzdVar.settings.mute_until = d.getInt("EnableGroup2", 0);
            jzdVar.settings.show_previews = d.getBoolean("EnablePreviewGroup", true);
            jzdVar.settings.sound = n(d, "GroupSound", "GroupSoundDocId", "GroupSoundPath");
        } else if (i == 1 || i == 3) {
            jzdVar.peer = new f2c(b);
            jzdVar.settings.mute_until = d.getInt("EnableAll2", 0);
            jzdVar.settings.show_previews = d.getBoolean("EnablePreviewAll", true);
            s2c s2cVar2 = jzdVar.settings;
            s2cVar2.flags |= 128;
            s2cVar2.stories_hide_sender = d.getBoolean("EnableHideStoriesSenders", false);
            if (d.contains("EnableAllStories")) {
                s2c s2cVar3 = jzdVar.settings;
                s2cVar3.flags |= 64;
                s2cVar3.stories_muted = !d.getBoolean("EnableAllStories", true);
            }
            jzdVar.settings.sound = n(d, "GlobalSound", "GlobalSoundDocId", "GlobalSoundPath");
            jzdVar.settings.stories_sound = n(d, "StoriesSound", "StoriesSoundDocId", "StoriesSoundPath");
        } else {
            jzdVar.peer = new f2c(b2);
            jzdVar.settings.mute_until = d.getInt("EnableChannel2", 0);
            jzdVar.settings.show_previews = d.getBoolean("EnablePreviewChannel", true);
            jzdVar.settings.sound = n(d, "ChannelSound", "ChannelSoundDocId", "ChannelSoundPath");
        }
        getConnectionsManager().sendRequest(jzdVar, new gf1(b));
    }

    public final void i(long j, long j2) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                SharedPreferences d = getAccountInstance().d();
                SharedPreferences.Editor edit = d.edit();
                String str = "org.telegram.key" + j;
                if (j2 != 0) {
                    str = str + ".topic" + j2;
                }
                String string = d.getString(str, null);
                if (string != null) {
                    edit.remove(str).remove(str.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string);
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    if (i21.a) {
                        xc4.b("delete channel internal ".concat(string));
                    }
                }
                String str2 = "org.telegram.keyia" + j;
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                    if (i21.a) {
                        xc4.b("delete channel internal ".concat(string2));
                    }
                }
                edit.commit();
            } catch (Exception e3) {
                xc4.g(e3, true);
            }
        }
    }

    public final void i0(long j, long j2, boolean z) {
        if (z) {
            getNotificationCenter().k(jq7.h0, new Object[0]);
        }
        if (pth.B(j)) {
            return;
        }
        SharedPreferences d = getAccountInstance().d();
        jzd jzdVar = new jzd();
        jzdVar.settings = new s2c();
        String r = r(j, j2, false);
        s2c s2cVar = jzdVar.settings;
        s2cVar.flags |= 1;
        s2cVar.show_previews = d.getBoolean("content_preview_" + r, true);
        s2c s2cVar2 = jzdVar.settings;
        byte b = 2;
        s2cVar2.flags |= 2;
        s2cVar2.silent = d.getBoolean("silent_" + r, false);
        if (d.contains("stories_" + r)) {
            s2c s2cVar3 = jzdVar.settings;
            s2cVar3.flags |= 64;
            s2cVar3.stories_muted = !d.getBoolean("stories_" + r, true);
        }
        int i = d.getInt("notify2_" + r(j, j2, false), -1);
        if (i != -1) {
            s2c s2cVar4 = jzdVar.settings;
            s2cVar4.flags |= 4;
            if (i == 3) {
                s2cVar4.mute_until = d.getInt("notifyuntil_" + r(j, j2, false), 0);
            } else {
                s2cVar4.mute_until = i != 2 ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
        }
        long j3 = d.getLong("sound_document_id_" + r(j, j2, false), 0L);
        String string = d.getString("sound_path_" + r(j, j2, false), null);
        if (j3 != 0) {
            bic bicVar = new bic();
            bicVar.id = j3;
            jzdVar.settings.sound = bicVar;
        } else if (string == null) {
            jzdVar.settings.sound = new yhc();
        } else if (string.equalsIgnoreCase("NoSound")) {
            jzdVar.settings.sound = new aic();
        } else {
            zhc zhcVar = new zhc();
            zhcVar.title = d.getString("sound_" + r(j, j2, false), null);
            zhcVar.data = string;
            jzdVar.settings.sound = zhcVar;
        }
        if (j2 == 0 || j == getUserConfig().e()) {
            int i2 = this.currentAccount;
            if (j >= 0 || !lc2.Y(rd7.w1(i2).O0(Long.valueOf(-j)))) {
                i2c i2cVar = new i2c();
                i2cVar.peer = getMessagesController().n1(j);
                jzdVar.peer = i2cVar;
            } else {
                g2c g2cVar = new g2c();
                g2cVar.community = getMessagesController().j1(-j);
                jzdVar.peer = g2cVar;
            }
        } else {
            h2c h2cVar = new h2c();
            h2cVar.peer = getMessagesController().n1(j);
            h2cVar.top_msg_id = (int) j2;
            jzdVar.peer = h2cVar;
        }
        getConnectionsManager().sendRequest(jzdVar, new gf1(b));
    }

    public final void j() {
        xj6 xj6Var = this.h;
        xc4.b("NotificationsController dismissNotification");
        try {
            p0.b(this.h0, null);
            this.a.clear();
            this.c.b();
            this.n.b();
            for (int i = 0; i < xj6Var.m(); i++) {
                if (!this.y.contains(Long.valueOf(xj6Var.j(i)))) {
                    p0.b(((Integer) xj6Var.n(i)).intValue(), null);
                }
            }
            xj6Var.b();
            pm.h3(new ph6((byte) 10));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void j0() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            Iterator it = ((hs7) arrayList.get(i)).c.values().iterator();
            while (it.hasNext()) {
                j = Math.min(j, ((Long) ((Pair) it.next()).second).longValue());
            }
            i++;
        }
        kp3 kp3Var = o0;
        wr7 wr7Var = this.m0;
        kp3Var.a(wr7Var);
        long currentTimeMillis = j - System.currentTimeMillis();
        if (j != Long.MAX_VALUE) {
            kp3Var.c(wr7Var, Math.max(0L, currentTimeMillis));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0a59  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0a6e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0a63  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0952 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0961 A[LOOP:3: B:138:0x095e->B:140:0x0961, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0972  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0980 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0991 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0858  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x04b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0925 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String k0(long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        String str2;
        String str3;
        boolean z4;
        String str4;
        int i4;
        int i5;
        SharedPreferences.Editor remove;
        StringBuilder sb;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        int i6;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        boolean z5;
        String a;
        String a0;
        String str19;
        String string;
        String str20;
        String str21;
        StringBuilder sb2;
        String str22;
        SharedPreferences sharedPreferences;
        String str23;
        String str24;
        boolean z6;
        boolean z7;
        long j3;
        long j4;
        long[] jArr2;
        int i7;
        String str25;
        String str26;
        String str27;
        String str28;
        boolean z8;
        StringBuilder sb3;
        int i8;
        String str29;
        String str30;
        Uri uri2;
        String str31;
        String str32;
        boolean z9;
        Uri uri3;
        long[] jArr3;
        boolean z10;
        String str33;
        String str34;
        String str35;
        boolean z11;
        boolean z12;
        int i9;
        String str36;
        boolean z13;
        long[] jArr4;
        SharedPreferences.Editor editor;
        boolean z14;
        boolean z15;
        SharedPreferences.Editor editor2;
        long j5;
        int i10;
        SharedPreferences.Editor editor3;
        boolean z16;
        boolean z17;
        String sb4;
        String str37;
        SharedPreferences d = getAccountInstance().d();
        Boolean bool = this.T;
        if (bool == null) {
            bool = Boolean.valueOf(d.getBoolean("groupsCreated5", false));
            this.T = bool;
        }
        String str38 = "vibrate_";
        String str39 = "vibrate_react";
        if (bool.booleanValue()) {
            str2 = "vibrate_react";
            str3 = "vibrate_";
        } else {
            try {
                String str40 = this.currentAccount + "channel";
                List<NotificationChannel> notificationChannels = q0.getNotificationChannels();
                int size = notificationChannels.size();
                int i11 = 0;
                SharedPreferences.Editor editor4 = null;
                while (i11 < size) {
                    NotificationChannel e = ig7.e(notificationChannels.get(i11));
                    List<NotificationChannel> list = notificationChannels;
                    String id = e.getId();
                    if (id.startsWith(str40)) {
                        str4 = str40;
                        int importance = e.getImportance();
                        i4 = size;
                        if (importance != 4 && importance != 5 && !id.contains("_ia_")) {
                            if (id.contains("_channels_")) {
                                SharedPreferences.Editor edit = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                editor4 = edit;
                                edit.remove("priority_channel").remove("vibrate_channel").remove("ChannelSoundPath").remove("ChannelSound");
                            } else if (id.contains("_reactions_")) {
                                SharedPreferences.Editor edit2 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                editor4 = edit2;
                                edit2.remove("priority_react").remove(str39).remove("ReactionSoundPath").remove("ReactionSound");
                            } else if (id.contains("_groups_")) {
                                SharedPreferences.Editor edit3 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                editor4 = edit3;
                                edit3.remove("priority_group").remove("vibrate_group").remove("GroupSoundPath").remove("GroupSound");
                            } else if (id.contains("_private_")) {
                                SharedPreferences.Editor edit4 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                edit4.remove("priority_messages");
                                editor4 = edit4;
                                edit4.remove("priority_group").remove("vibrate_messages").remove("GlobalSoundPath").remove("GlobalSound");
                            } else {
                                i5 = i11;
                                long longValue = Utilities.B(id.substring(9, id.indexOf(95, 9))).longValue();
                                if (longValue != 0) {
                                    SharedPreferences.Editor edit5 = editor4 == null ? getAccountInstance().d().edit() : editor4;
                                    str2 = str39;
                                    try {
                                        editor4 = edit5;
                                        remove = edit5.remove("priority_" + longValue).remove(str38 + longValue);
                                        sb = new StringBuilder();
                                        str3 = str38;
                                    } catch (Exception e2) {
                                        e = e2;
                                        str3 = str38;
                                        z4 = true;
                                        xc4.g(e, true);
                                        d.edit().putBoolean("groupsCreated5", z4).commit();
                                        this.T = Boolean.TRUE;
                                        String str41 = "stories";
                                        if (this.U) {
                                        }
                                        SharedPreferences d2 = getAccountInstance().d();
                                        if (z3) {
                                        }
                                        if (z) {
                                        }
                                        if (z2) {
                                        }
                                        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
                                        if (a != null) {
                                            a = a.substring(0, 5);
                                        }
                                        if (z3) {
                                        }
                                        String p = tm6.p(str41, "_", a);
                                        string = d2.getString(p, null);
                                        String string2 = d2.getString(p.concat("_s"), null);
                                        StringBuilder sb5 = new StringBuilder();
                                        if (string != null) {
                                        }
                                        str25 = str16;
                                        str26 = str20;
                                        z5 = z7;
                                        str27 = str21;
                                        str28 = null;
                                        z8 = false;
                                        if (!z8) {
                                        }
                                        if (!z5) {
                                        }
                                        while (r3 < jArr2.length) {
                                        }
                                        sb3 = sb2;
                                        sb3.append(i7);
                                        if (uri != null) {
                                        }
                                        i8 = i2;
                                        sb3.append(i8);
                                        if (!z) {
                                        }
                                        str28 = Utilities.a(sb3.toString());
                                        if (!z3) {
                                        }
                                        str29 = str28;
                                        str30 = str26;
                                        if (str30 == null) {
                                        }
                                        return str30;
                                    }
                                    try {
                                        sb.append("sound_path_");
                                        sb.append(longValue);
                                        remove.remove(sb.toString()).remove("sound_" + longValue);
                                        q0.deleteNotificationChannel(id);
                                    } catch (Exception e3) {
                                        e = e3;
                                        z4 = true;
                                        xc4.g(e, true);
                                        d.edit().putBoolean("groupsCreated5", z4).commit();
                                        this.T = Boolean.TRUE;
                                        String str412 = "stories";
                                        if (this.U) {
                                        }
                                        SharedPreferences d22 = getAccountInstance().d();
                                        if (z3) {
                                        }
                                        if (z) {
                                        }
                                        if (z2) {
                                        }
                                        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
                                        if (a != null) {
                                        }
                                        if (z3) {
                                        }
                                        String p2 = tm6.p(str412, "_", a);
                                        string = d22.getString(p2, null);
                                        String string22 = d22.getString(p2.concat("_s"), null);
                                        StringBuilder sb52 = new StringBuilder();
                                        if (string != null) {
                                        }
                                        str25 = str16;
                                        str26 = str20;
                                        z5 = z7;
                                        str27 = str21;
                                        str28 = null;
                                        z8 = false;
                                        if (!z8) {
                                        }
                                        if (!z5) {
                                        }
                                        while (r3 < jArr2.length) {
                                        }
                                        sb3 = sb2;
                                        sb3.append(i7);
                                        if (uri != null) {
                                        }
                                        i8 = i2;
                                        sb3.append(i8);
                                        if (!z) {
                                        }
                                        str28 = Utilities.a(sb3.toString());
                                        if (!z3) {
                                        }
                                        str29 = str28;
                                        str30 = str26;
                                        if (str30 == null) {
                                        }
                                        return str30;
                                    }
                                } else {
                                    str2 = str39;
                                    str3 = str38;
                                    q0.deleteNotificationChannel(id);
                                }
                            }
                        }
                        str2 = str39;
                        i5 = i11;
                        str3 = str38;
                        q0.deleteNotificationChannel(id);
                    } else {
                        str4 = str40;
                        str2 = str39;
                        i4 = size;
                        i5 = i11;
                        str3 = str38;
                    }
                    i11 = i5 + 1;
                    size = i4;
                    notificationChannels = list;
                    str40 = str4;
                    str39 = str2;
                    str38 = str3;
                }
                str2 = str39;
                str3 = str38;
                if (editor4 != null) {
                    editor4.commit();
                }
                z4 = true;
            } catch (Exception e4) {
                e = e4;
                str2 = str39;
            }
            d.edit().putBoolean("groupsCreated5", z4).commit();
            this.T = Boolean.TRUE;
        }
        String str4122 = "stories";
        if (this.U) {
            str5 = "priority_group";
            str6 = "reactions";
            str7 = "priority_";
            str8 = "priority_channel";
            str9 = "vibrate_channel";
            str10 = "priority_react";
            str11 = "vibrate_messages";
            str12 = "priority_messages";
            str13 = "vibrate_group";
        } else {
            List<NotificationChannelGroup> notificationChannelGroups = q0.getNotificationChannelGroups();
            str11 = "vibrate_messages";
            StringBuilder sb6 = new StringBuilder("channels");
            str13 = "vibrate_group";
            sb6.append(this.currentAccount);
            String sb7 = sb6.toString();
            String str42 = "groups" + this.currentAccount;
            String str43 = "private" + this.currentAccount;
            String str44 = "stories" + this.currentAccount;
            String str45 = "reactions" + this.currentAccount;
            String str46 = "other" + this.currentAccount;
            int size2 = notificationChannelGroups.size();
            str5 = "priority_group";
            String str47 = str43;
            str10 = "priority_react";
            String str48 = str44;
            str12 = "priority_messages";
            String str49 = str45;
            str7 = "priority_";
            String str50 = str42;
            str9 = "vibrate_channel";
            String str51 = sb7;
            str8 = "priority_channel";
            String str52 = str46;
            int i12 = 0;
            while (i12 < size2) {
                List<NotificationChannelGroup> list2 = notificationChannelGroups;
                String id2 = notificationChannelGroups.get(i12).getId();
                if (str51 != null && str51.equals(id2)) {
                    str51 = null;
                } else if (str50 != null && str50.equals(id2)) {
                    str50 = null;
                } else if (str48 != null && str48.equals(id2)) {
                    str48 = null;
                } else if (str49 != null && str49.equals(id2)) {
                    str49 = null;
                } else if (str47 != null && str47.equals(id2)) {
                    str47 = null;
                } else if (str52 != null && str52.equals(id2)) {
                    str52 = null;
                }
                if (str51 == null && str48 == null && str49 == null && str50 == null && str47 == null && str52 == null) {
                    break;
                }
                i12++;
                notificationChannelGroups = list2;
            }
            if (str51 == null && str50 == null && str49 == null && str48 == null && str47 == null && str52 == null) {
                str6 = "reactions";
            } else {
                w8d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
                if (b2 == null) {
                    getUserConfig().f();
                    sb4 = "";
                    str6 = "reactions";
                } else {
                    StringBuilder sb8 = new StringBuilder(" (");
                    str6 = "reactions";
                    sb8.append(wu2.m(0, b2.first_name, b2.last_name));
                    sb8.append(")");
                    sb4 = sb8.toString();
                }
                ArrayList arrayList = new ArrayList();
                if (str51 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str51, md6.M0(2131747453, null).concat(sb4)));
                }
                if (str50 != null) {
                    ol.f();
                    str37 = null;
                    arrayList.add(new NotificationChannelGroup(str50, md6.M0(2131747439, null).concat(sb4)));
                } else {
                    str37 = null;
                }
                if (str48 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str48, md6.M0(2131747397, str37).concat(sb4)));
                }
                if (str49 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str49, md6.M0(2131747409, str37).concat(sb4)));
                }
                if (str47 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str47, md6.M0(2131747410, str37).concat(sb4)));
                }
                if (str52 != null) {
                    ol.f();
                    arrayList.add(new NotificationChannelGroup(str52, md6.M0(2131747423, str37).concat(sb4)));
                }
                q0.createNotificationChannelGroups(arrayList);
            }
            this.U = true;
        }
        SharedPreferences d222 = getAccountInstance().d();
        if (z3) {
            i6 = i3;
            str16 = "other" + this.currentAccount;
            str14 = str6;
            str15 = null;
        } else {
            i6 = i3;
            if (i6 == 2) {
                str17 = "channels" + this.currentAccount;
                str18 = "overwrite_channel";
            } else if (i6 == 0) {
                str17 = "groups" + this.currentAccount;
                str18 = "overwrite_group";
            } else if (i6 == 3) {
                str17 = "stories" + this.currentAccount;
                str18 = "overwrite_stories";
            } else if (i6 == 4 || i6 == 5) {
                str14 = str6;
                str15 = "overwrite_reactions";
                str16 = str14 + this.currentAccount;
            } else {
                str17 = "private" + this.currentAccount;
                str18 = "overwrite_private";
            }
            str16 = str17;
            str15 = str18;
            str14 = str6;
        }
        boolean z18 = z && pth.B(j);
        z5 = z2 && str15 != null && d222.getBoolean(str15, false);
        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
        if (a != null && a.length() > 5) {
            a = a.substring(0, 5);
        }
        if (z3) {
            str4122 = "silent";
            str19 = md6.M0(2131747404, null);
        } else {
            if (z) {
                a0 = md6.M0(z2 ? 2131747437 : 2131747448, null);
                if (i6 == 2) {
                    str19 = a0;
                    str4122 = z2 ? "channels_ia" : "channels";
                } else if (i6 == 0) {
                    str19 = a0;
                    str4122 = z2 ? "groups_ia" : "groups";
                } else if (i6 == 3) {
                    if (z2) {
                        str4122 = "stories_ia";
                    }
                } else if (i6 == 4 || i6 == 5) {
                    if (z2) {
                        str14 = "reactions_ia";
                    }
                    str19 = a0;
                    str4122 = str14;
                } else {
                    str19 = a0;
                    str4122 = z2 ? "private_ia" : "private";
                }
            } else {
                a0 = z2 ? md6.a0(null, null, 2131747451, str) : str;
                str4122 = (z2 ? "org.telegram.keyia" : "org.telegram.key") + j + "_" + j2;
            }
            str19 = a0;
        }
        String p22 = tm6.p(str4122, "_", a);
        string = d222.getString(p22, null);
        String string222 = d222.getString(p22.concat("_s"), null);
        StringBuilder sb522 = new StringBuilder();
        if (string != null) {
            NotificationChannel notificationChannel = q0.getNotificationChannel(string);
            if (i21.a) {
                str32 = "_";
                sharedPreferences = d222;
                xc4.b("current channel for " + string + " = " + notificationChannel);
            } else {
                str32 = "_";
                sharedPreferences = d222;
            }
            if (notificationChannel == null) {
                jArr2 = jArr;
                i7 = i;
                sb2 = sb522;
                str23 = str19;
                z6 = z18;
                j3 = 0;
                str22 = str32;
                j4 = j;
                str24 = "secret";
                str25 = str16;
                str27 = null;
                str26 = null;
                str28 = null;
                z8 = false;
                if (!z8) {
                }
                if (!z5) {
                }
                while (r3 < jArr2.length) {
                }
                sb3 = sb2;
                sb3.append(i7);
                if (uri != null) {
                }
                i8 = i2;
                sb3.append(i8);
                if (!z) {
                    sb3.append(str24);
                }
                str28 = Utilities.a(sb3.toString());
                if (!z3) {
                    q0.deleteNotificationChannel(str26);
                    if (i21.a) {
                    }
                    str29 = str28;
                    str30 = null;
                    if (str30 == null) {
                    }
                    return str30;
                }
                str29 = str28;
                str30 = str26;
                if (str30 == null) {
                }
                return str30;
            }
            if (!z3 && !z5) {
                int importance2 = notificationChannel.getImportance();
                Uri sound = notificationChannel.getSound();
                long[] vibrationPattern = notificationChannel.getVibrationPattern();
                boolean shouldVibrate = notificationChannel.shouldVibrate();
                if (shouldVibrate || vibrationPattern != null) {
                    z9 = shouldVibrate;
                    uri3 = sound;
                    jArr3 = vibrationPattern;
                } else {
                    z9 = shouldVibrate;
                    uri3 = sound;
                    jArr3 = new long[]{0, 0};
                }
                int lightColor = notificationChannel.getLightColor();
                str23 = str19;
                z6 = z18;
                if (jArr3 != null) {
                    int i13 = 0;
                    while (true) {
                        z10 = z5;
                        if (i13 >= jArr3.length) {
                            break;
                        }
                        sb522.append(jArr3[i13]);
                        i13++;
                        z5 = z10;
                    }
                } else {
                    z10 = z5;
                }
                sb522.append(lightColor);
                if (uri3 != null) {
                    sb522.append(uri3.toString());
                }
                sb522.append(importance2);
                if (!z && z6) {
                    sb522.append("secret");
                }
                if (i21.a) {
                    StringBuilder sb9 = new StringBuilder("current channel settings for ");
                    sb9.append(string);
                    sb9.append(" = ");
                    sb9.append((Object) sb522);
                    sb9.append(" old = ");
                    s98.q(string222, sb9);
                }
                String a2 = Utilities.a(sb522.toString());
                sb522.setLength(0);
                if (z2 && i2 != importance2) {
                    i7 = i;
                    str33 = string;
                    str34 = string222;
                    sb2 = sb522;
                    j3 = 0;
                    str22 = str32;
                    z12 = false;
                    z11 = true;
                    jArr2 = jArr;
                    str35 = a2;
                    str24 = "secret";
                    str25 = str16;
                    j4 = j;
                } else if (a2.equals(string222)) {
                    i7 = i;
                    str33 = string;
                    str34 = string222;
                    sb2 = sb522;
                    j3 = 0;
                    str22 = str32;
                    jArr2 = jArr;
                    str35 = a2;
                    str24 = "secret";
                    str25 = str16;
                    j4 = j;
                    z11 = z10;
                    z12 = false;
                } else {
                    str33 = string;
                    str34 = string222;
                    sb2 = sb522;
                    if (importance2 == 0) {
                        SharedPreferences.Editor edit6 = sharedPreferences.edit();
                        if (z) {
                            if (z2) {
                                z16 = z9;
                                editor3 = edit6;
                                j3 = 0;
                                z15 = true;
                            } else {
                                if (i6 == 3) {
                                    edit6.putBoolean("EnableAllStories", false);
                                    z17 = true;
                                } else {
                                    z17 = true;
                                    if (i6 == 4) {
                                        edit6.putBoolean("EnableReactionsMessages", true);
                                        edit6.putBoolean("EnableReactionsStories", true);
                                    } else {
                                        edit6.putInt(l(i6), ConnectionsManager.DEFAULT_DATACENTER_ID);
                                    }
                                }
                                h0(i6);
                                z16 = z9;
                                editor3 = edit6;
                                z15 = z17;
                                j3 = 0;
                            }
                            i10 = lightColor;
                        } else {
                            z15 = true;
                            if (i6 == 3) {
                                StringBuilder sb10 = new StringBuilder("stories_");
                                j5 = 0;
                                sb10.append(r(j, 0L, false));
                                edit6.putBoolean(sb10.toString(), false);
                                i10 = lightColor;
                                editor2 = edit6;
                            } else {
                                editor2 = edit6;
                                j5 = 0;
                                i10 = lightColor;
                                editor2.putInt("notify2_" + r(j, 0L, false), 2);
                            }
                            editor3 = editor2;
                            j3 = j5;
                            z16 = z9;
                            i0(j, 0L, true);
                        }
                        jArr4 = jArr3;
                        str25 = str16;
                        i9 = i10;
                        str22 = str32;
                        editor = editor3;
                        z13 = z16;
                        str35 = a2;
                        str24 = "secret";
                        z12 = z15;
                        str36 = str2;
                        j4 = j;
                    } else {
                        i9 = lightColor;
                        j3 = 0;
                        str22 = str32;
                        str35 = a2;
                        str24 = "secret";
                        str25 = str16;
                        str36 = str2;
                        z13 = z9;
                        jArr4 = jArr3;
                        j4 = j;
                        if (importance2 != i2) {
                            if (z2) {
                                editor = null;
                            } else {
                                SharedPreferences.Editor edit7 = sharedPreferences.edit();
                                int i14 = (importance2 == 4 || importance2 == 5) ? 1 : importance2 == 1 ? 4 : importance2 == 2 ? 5 : 0;
                                if (z) {
                                    if (i6 == 3) {
                                        edit7.putBoolean("EnableAllStories", true);
                                    } else if (i6 == 4) {
                                        edit7.putBoolean("EnableReactionsMessages", true);
                                        edit7.putBoolean("EnableReactionsStories", true);
                                    } else {
                                        edit7.putInt(l(i6), 0);
                                    }
                                    if (i6 == 2) {
                                        edit7.putInt(str8, i14);
                                    } else if (i6 == 0) {
                                        edit7.putInt(str5, i14);
                                    } else if (i6 == 3) {
                                        edit7.putInt("priority_stories", i14);
                                    } else if (i6 == 4 || i6 == 5) {
                                        edit7.putInt(str10, i14);
                                    } else {
                                        edit7.putInt(str12, i14);
                                    }
                                } else if (i6 == 3) {
                                    edit7.putBoolean("stories_" + j4, true);
                                } else {
                                    edit7.putInt("notify2_" + j4, 0);
                                    edit7.remove("notifyuntil_" + j4);
                                    edit7.putInt(str7 + j4, i14);
                                }
                                editor = edit7;
                            }
                            z12 = true;
                        } else {
                            z12 = false;
                            editor = null;
                        }
                    }
                    jArr2 = jArr;
                    if (jArr != null && jArr2.length != 0) {
                        for (long j6 : jArr2) {
                            if (j6 == j3) {
                            }
                        }
                        z14 = true;
                        if ((!z14) != z13) {
                            if (!z2) {
                                if (editor == null) {
                                    editor = sharedPreferences.edit();
                                }
                                if (!z) {
                                    editor.putInt(tm6.o(j4, str3), z13 ? 0 : 2);
                                } else if (i6 == 2) {
                                    editor.putInt(str9, z13 ? 0 : 2);
                                } else if (i6 == 0) {
                                    editor.putInt(str13, z13 ? 0 : 2);
                                } else if (i6 == 3) {
                                    editor.putInt("vibrate_stories", z13 ? 0 : 2);
                                } else if (i6 == 4 || i6 == 5) {
                                    editor.putInt(str36, z13 ? 0 : 2);
                                } else {
                                    editor.putInt(str11, z13 ? 0 : 2);
                                }
                            }
                            jArr2 = jArr4;
                            z12 = true;
                        }
                        i7 = i;
                        if (i9 != i7) {
                            if (!z2) {
                                if (editor == null) {
                                    editor = sharedPreferences.edit();
                                }
                                if (!z) {
                                    editor.putInt("color_" + j4, i9);
                                } else if (i6 == 2) {
                                    editor.putInt("ChannelLed", i9);
                                } else if (i6 == 0) {
                                    editor.putInt("GroupLed", i9);
                                } else if (i6 == 3) {
                                    editor.putInt("StoriesLed", i9);
                                } else if (i6 == 5 || i6 == 4) {
                                    editor.putInt("ReactionsLed", i9);
                                } else {
                                    editor.putInt("MessagesLed", i9);
                                }
                            }
                            i7 = i9;
                            z12 = true;
                        }
                        if (editor != null) {
                            editor.commit();
                        }
                        z11 = z10;
                    }
                    z14 = false;
                    if ((!z14) != z13) {
                    }
                    i7 = i;
                    if (i9 != i7) {
                    }
                    if (editor != null) {
                    }
                    z11 = z10;
                }
                str26 = str33;
                z8 = z12;
                z5 = z11;
                str28 = str35;
                str27 = str34;
                if (!z8 && str28 != null) {
                    sharedPreferences.edit().putString(p22, str26).putString(p22.concat("_s"), str28).commit();
                    if (i21.a) {
                        xc4.b("change edited channel " + str26);
                    }
                } else if (!z5 || str28 == null || !z2 || !z) {
                    for (long j7 : jArr2) {
                        sb2.append(j7);
                    }
                    sb3 = sb2;
                    sb3.append(i7);
                    if (uri != null) {
                        sb3.append(uri.toString());
                    }
                    i8 = i2;
                    sb3.append(i8);
                    if (!z && z6) {
                        sb3.append(str24);
                    }
                    str28 = Utilities.a(sb3.toString());
                    if (!z3 && str26 != null && (z5 || !str27.equals(str28))) {
                        try {
                            q0.deleteNotificationChannel(str26);
                        } catch (Exception e5) {
                            xc4.g(e5, true);
                        }
                        if (i21.a) {
                            xc4.b("delete channel by settings change ".concat(str26));
                        }
                        str29 = str28;
                        str30 = null;
                        if (str30 == null) {
                            int i15 = this.currentAccount;
                            str30 = z ? i15 + "channel_" + p22 + str22 + Utilities.b.nextLong() : i15 + "channel_" + j4 + str22 + Utilities.b.nextLong();
                            ol.g();
                            if (z6) {
                                uri2 = null;
                                str31 = md6.M0(2131745222, null);
                            } else {
                                uri2 = null;
                                str31 = str23;
                            }
                            NotificationChannel notificationChannel2 = new NotificationChannel(str30, str31, i8);
                            notificationChannel2.setGroup(str25);
                            if (i7 != 0) {
                                notificationChannel2.enableLights(true);
                                notificationChannel2.setLightColor(i7);
                            } else {
                                notificationChannel2.enableLights(false);
                            }
                            if (jArr2 != null && jArr2.length != 0) {
                                for (long j8 : jArr2) {
                                    if (j8 == j3) {
                                    }
                                }
                                notificationChannel2.enableVibration(false);
                                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                                builder.setContentType(4);
                                builder.setUsage(5);
                                if (uri == null) {
                                    notificationChannel2.setSound(uri, builder.build());
                                } else {
                                    notificationChannel2.setSound(uri2, builder.build());
                                }
                                if (i21.a) {
                                    xc4.b("create new channel ".concat(str30));
                                }
                                this.S = SystemClock.elapsedRealtime();
                                q0.createNotificationChannel(notificationChannel2);
                                sharedPreferences.edit().putString(p22, str30).putString(p22.concat("_s"), str29).commit();
                            }
                            notificationChannel2.enableVibration(true);
                            if (jArr2.length > 0) {
                                notificationChannel2.setVibrationPattern(jArr2);
                            }
                            AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
                            builder2.setContentType(4);
                            builder2.setUsage(5);
                            if (uri == null) {
                            }
                            if (i21.a) {
                            }
                            this.S = SystemClock.elapsedRealtime();
                            q0.createNotificationChannel(notificationChannel2);
                            sharedPreferences.edit().putString(p22, str30).putString(p22.concat("_s"), str29).commit();
                        }
                        return str30;
                    }
                    str29 = str28;
                    str30 = str26;
                    if (str30 == null) {
                    }
                    return str30;
                }
                i8 = i2;
                str29 = str28;
                str30 = str26;
                if (str30 == null) {
                }
                return str30;
            }
            i7 = i;
            str20 = string;
            str21 = string222;
            sb2 = sb522;
            str23 = str19;
            z6 = z18;
            z7 = z5;
            j3 = 0;
            str22 = str32;
            j4 = j;
            jArr2 = jArr;
            str24 = "secret";
        } else {
            str20 = string;
            str21 = string222;
            sb2 = sb522;
            str22 = "_";
            sharedPreferences = d222;
            str23 = str19;
            str24 = "secret";
            z6 = z18;
            z7 = z5;
            j3 = 0;
            j4 = j;
            jArr2 = jArr;
            i7 = i;
        }
        str25 = str16;
        str26 = str20;
        z5 = z7;
        str27 = str21;
        str28 = null;
        z8 = false;
        if (!z8) {
        }
        if (!z5) {
        }
        while (r3 < jArr2.length) {
        }
        sb3 = sb2;
        sb3.append(i7);
        if (uri != null) {
        }
        i8 = i2;
        sb3.append(i8);
        if (!z) {
        }
        str28 = Utilities.a(sb3.toString());
        if (!z3) {
        }
        str29 = str28;
        str30 = str26;
        if (str30 == null) {
        }
        return str30;
    }

    public final int p(long j, long j2) {
        int e = this.k0.e(-1, j, j2, "notify2_");
        if (e != 3 || this.k0.e(0, j, j2, "notifyuntil_") < getConnectionsManager().getCurrentTime()) {
            return e;
        }
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0200, code lost:
    
        if (r15.getBoolean("EnablePreviewAll", true) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:713:0x108a, code lost:
    
        if (n57.Y4(r3.document) != false) goto L738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:714:0x1098, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:735:0x1096, code lost:
    
        if ((((bec) r7).flags & 4) != 0) goto L738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:874:0x020c, code lost:
    
        if (r15.getBoolean("EnablePreviewGroup", r7) == false) goto L890;
     */
    /* JADX WARN: Code restructure failed: missing block: B:878:0x0214, code lost:
    
        if (r15.getBoolean("EnablePreviewChannel", r7) != false) goto L146;
     */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String s(n57 n57Var, String[] strArr, boolean[] zArr) {
        long j;
        String u;
        long j2;
        jlb jlbVar;
        char c;
        String G;
        String u2;
        char c2;
        CharSequence charSequence;
        char c3;
        CharSequence charSequence2;
        char c4;
        CharSequence charSequence3;
        cec cecVar;
        ylc ylcVar;
        cec cecVar2;
        ylc ylcVar2;
        if (pm.q2() || yda.A) {
            return md6.L0(2131747551);
        }
        a9c a9cVar = n57Var.k;
        boolean z = n57Var.f;
        String str = n57Var.b;
        long j3 = a9cVar.dialog_id;
        ylc ylcVar3 = a9cVar.peer_id;
        long j4 = ylcVar3.chat_id;
        if (j4 == 0) {
            j4 = ylcVar3.channel_id;
        }
        long j5 = ylcVar3.user_id;
        zArr[0] = true;
        SharedPreferences d = getAccountInstance().d();
        boolean z2 = tm6.z("content_preview_", j3, d, true);
        boolean z3 = false;
        if (n57Var.w3()) {
            if (j4 != 0) {
                if (n57Var.k.peer_id.channel_id == 0 || n57Var.N4()) {
                    strArr[0] = n57Var.c;
                } else if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!z2 || (z ? !d.getBoolean("EnablePreviewChannel", true) : !d.getBoolean("EnablePreviewGroup", true))) {
                    zArr[0] = false;
                    return (n57Var.k.peer_id.channel_id == 0 || n57Var.N4()) ? md6.Z(2131747522, n57Var.c, str) : md6.Z(2131752297, str);
                }
            } else if (j5 != 0) {
                if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!z2 || !d.getBoolean("EnablePreviewAll", true)) {
                    zArr[0] = false;
                    return md6.L0(2131748209);
                }
            }
            return T(n57Var);
        }
        long e = getUserConfig().e();
        if (j5 == 0) {
            j5 = n57Var.d1();
            if (j5 == 0) {
                j5 = -j4;
            }
        } else if (j5 == e) {
            j5 = n57Var.d1();
        }
        if (j3 == 0) {
            if (j4 != 0) {
                j3 = -j4;
            } else if (j5 != 0) {
                j3 = j5;
            }
        }
        if (hif.A(j3) && (cecVar2 = n57Var.k.fwd_from) != null && (ylcVar2 = cecVar2.from_id) != null) {
            j5 = n57.G1(ylcVar2);
        }
        if (j5 > 0) {
            j = e;
            w8d b2 = getMessagesController().b2(Long.valueOf(j5));
            if (b2 != null) {
                u = hif.r(b2);
                if (j4 != 0) {
                    strArr[0] = u;
                } else if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = u;
                } else {
                    strArr[0] = null;
                }
            }
            u = null;
        } else {
            j = e;
            jlb O0 = getMessagesController().O0(Long.valueOf(-j5));
            if (O0 != null) {
                u = u(O0);
                strArr[0] = u;
            }
            u = null;
        }
        if (u != null && j5 > 0 && hif.A(j3) && (cecVar = n57Var.k.fwd_from) != null && (ylcVar = cecVar.saved_from_peer) != null) {
            long G1 = n57.G1(ylcVar);
            if (pth.y(G1)) {
                j2 = j3;
                jlb O02 = getMessagesController().O0(Long.valueOf(-G1));
                if (O02 != null) {
                    StringBuilder l = b50.l(u, " @ ");
                    l.append(u(O02));
                    u = l.toString();
                    if (strArr[0] != null) {
                        strArr[0] = u;
                    }
                }
                if (u != null) {
                    if (j4 != 0) {
                        jlbVar = getMessagesController().O0(Long.valueOf(j4));
                        if (jlbVar != null) {
                            if (lc2.T(jlbVar) && !jlbVar.megagroup && Build.VERSION.SDK_INT <= 27) {
                                strArr[0] = null;
                            }
                        }
                    } else {
                        jlbVar = null;
                    }
                    if (pth.B(j2)) {
                        strArr[0] = null;
                        return md6.L0(2131747551);
                    }
                    boolean z4 = lc2.T(jlbVar) && !jlbVar.megagroup;
                    a9c a9cVar2 = n57Var.k;
                    if (a9cVar2 != null && a9cVar2.rich_message != null) {
                        return n57Var.v.toString();
                    }
                    if (z2) {
                        boolean z5 = (j4 != 0 || j5 == 0) ? true : true;
                        if (j4 != 0) {
                            if (!z4) {
                            }
                            a9c a9cVar3 = n57Var.k;
                            if (!(a9cVar3 instanceof ogc)) {
                                if (n57Var.T3()) {
                                    return !TextUtils.isEmpty(n57Var.k.message) ? T(n57Var) : md6.L0(2131748209);
                                }
                                if (n57Var.D == 29 && (n57.r1(n57Var) instanceof yec)) {
                                    yec yecVar = (yec) n57.r1(n57Var);
                                    int size = yecVar.extended_media.size();
                                    boolean z6 = false;
                                    for (int i = 0; i < size; i++) {
                                        zdc zdcVar = yecVar.extended_media.get(i);
                                        if (zdcVar instanceof aec) {
                                            fec fecVar = ((aec) zdcVar).media;
                                            if (fecVar instanceof kec) {
                                            }
                                            z6 = false;
                                        } else if (zdcVar instanceof bec) {
                                        }
                                        if (z6) {
                                            break;
                                        }
                                    }
                                    if (size == 1) {
                                        G = md6.L0(z6 ? 2131753886 : 2131753901);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G = md6.G(size, z6 ? "Media" : "Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = G;
                                    return md6.Z(2131753902, objArr);
                                }
                                if (n57Var.g5()) {
                                    return md6.L0(2131753904);
                                }
                                if (n57Var.t4()) {
                                    return md6.L0(2131753903);
                                }
                                a9c a9cVar4 = n57Var.k;
                                if (a9cVar4.media instanceof zec) {
                                    if (TextUtils.isEmpty(a9cVar4.message)) {
                                        return n57Var.k.media.ttl_seconds != 0 ? md6.L0(2131753930) : md6.L0(2131753901);
                                    }
                                    return "🖼 " + T(n57Var);
                                }
                                boolean V4 = n57Var.V4();
                                a9c a9cVar5 = n57Var.k;
                                if (V4) {
                                    if (TextUtils.isEmpty(a9cVar5.message)) {
                                        return n57Var.k.media.ttl_seconds != 0 ? md6.L0(2131753929) : md6.L0(2131753886);
                                    }
                                    return "📹 " + T(n57Var);
                                }
                                if (n57.s1(a9cVar5) instanceof oec) {
                                    return md6.L0(2131753925);
                                }
                                if (n57Var.d5()) {
                                    return md6.L0(2131753935);
                                }
                                if (n57Var.u4()) {
                                    return md6.L0(2131753894);
                                }
                                if (n57Var.W3()) {
                                    return md6.L0(2131753905);
                                }
                                a9c a9cVar6 = n57Var.k;
                                fec fecVar2 = a9cVar6.media;
                                if (fecVar2 instanceof gec) {
                                    return md6.L0(2131753932);
                                }
                                if (fecVar2 instanceof bfc) {
                                    return ((bfc) fecVar2).poll.quiz ? md6.L0(2131745976) : md6.L0(2131746716);
                                }
                                if (fecVar2 instanceof efc) {
                                    return md6.L0(2131743458);
                                }
                                if (fecVar2 instanceof kfc) {
                                    return TextUtils.isEmpty(a9cVar6.message) ? md6.L0(2131753879) : T(n57Var);
                                }
                                if (fecVar2 instanceof sec) {
                                    return md6.L0(2131753447);
                                }
                                if (fecVar2 instanceof tec) {
                                    return md6.L0(2131753347);
                                }
                                if ((fecVar2 instanceof pec) || (fecVar2 instanceof gfc)) {
                                    return md6.L0(2131753914);
                                }
                                if (fecVar2 instanceof qec) {
                                    return md6.L0(2131753919);
                                }
                                if (!(fecVar2 instanceof kec)) {
                                    if (!(fecVar2 instanceof dfc)) {
                                        return !TextUtils.isEmpty(n57Var.v) ? T(n57Var) : md6.L0(2131748209);
                                    }
                                    if (!((dfc) fecVar2).via_mention) {
                                        return md6.L0(2131744118);
                                    }
                                    String str2 = strArr[0];
                                    return md6.Z(2131743974, str2 != null ? str2 : "");
                                }
                                if (n57Var.G4() || n57Var.V2()) {
                                    String d2 = n57Var.d2();
                                    if (d2 == null) {
                                        return md6.L0(2131753889);
                                    }
                                    StringBuilder l2 = b50.l(d2, " ");
                                    l2.append(md6.L0(2131753889));
                                    return l2.toString();
                                }
                                boolean E3 = n57Var.E3();
                                a9c a9cVar7 = n57Var.k;
                                if (E3) {
                                    if (TextUtils.isEmpty(a9cVar7.message)) {
                                        return md6.L0(2131753924);
                                    }
                                    return "🎬 " + T(n57Var);
                                }
                                if (TextUtils.isEmpty(a9cVar7.message)) {
                                    return md6.L0(2131753928);
                                }
                                return "📎 " + T(n57Var);
                            }
                            strArr[0] = null;
                            b9c b9cVar = a9cVar3.action;
                            if (b9cVar instanceof rac) {
                                return m(n57Var, u);
                            }
                            if (b9cVar instanceof bcc) {
                                return md6.L0(2131742198);
                            }
                            if (b9cVar instanceof xbc) {
                                return md6.L0(2131742200);
                            }
                            if (b9cVar instanceof gac) {
                                return n57Var.v.toString();
                            }
                            if ((b9cVar instanceof TLRPC.TL_messageActionUserJoined) || (b9cVar instanceof cac)) {
                                return md6.Z(2131747579, u);
                            }
                            if (b9cVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                return md6.Z(2131747578, u);
                            }
                            if (b9cVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                String Z = md6.Z(2131742030, md6.D0().B0().format(n57Var.k.date * 1000), md6.D0().o0().format(n57Var.k.date * 1000));
                                String str3 = getUserConfig().f().first_name;
                                b9c b9cVar2 = n57Var.k.action;
                                return md6.Z(2131747459, str3, Z, b9cVar2.title, b9cVar2.address);
                            }
                            if (dj0.r(b9cVar, fac.class, hbc.class, ibc.class, ccc.class, jac.class, gcc.class, dbc.class, fbc.class, mac.class, g9c.class, dcc.class)) {
                                return n57Var.v.toString();
                            }
                            a9c a9cVar8 = n57Var.k;
                            b9c b9cVar3 = a9cVar8.action;
                            if (b9cVar3 instanceof lbc) {
                                return b9cVar3.video ? md6.L0(2131752553) : md6.L0(2131752560);
                            }
                            if (b9cVar3 instanceof bac) {
                                return b9cVar3.video ? md6.L0(2131752555) : md6.L0(2131752562);
                            }
                            if (b9cVar3 instanceof m9c) {
                                long j6 = b9cVar3.user_id;
                                if (j6 == 0 && b9cVar3.users.size() == 1) {
                                    j6 = n57Var.k.action.users.get(0).longValue();
                                }
                                if (j6 == 0) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i2 = 0; i2 < n57Var.k.action.users.size(); i2++) {
                                        w8d b22 = getMessagesController().b2(n57Var.k.action.users.get(i2));
                                        if (b22 != null) {
                                            String r = hif.r(b22);
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            sb.append(r);
                                        }
                                    }
                                    return md6.Z(2131747566, u, u(jlbVar), sb.toString());
                                }
                                if (n57Var.k.peer_id.channel_id != 0 && !jlbVar.megagroup) {
                                    return md6.Z(2131752462, u, u(jlbVar));
                                }
                                if (j6 == j) {
                                    return md6.Z(2131747549, u, u(jlbVar));
                                }
                                w8d b23 = getMessagesController().b2(Long.valueOf(j6));
                                if (b23 != null) {
                                    return j5 == b23.id ? jlbVar.megagroup ? md6.Z(2131747564, u, u(jlbVar)) : md6.Z(2131747565, u, u(jlbVar)) : md6.Z(2131747566, u, u(jlbVar), hif.r(b23));
                                }
                            } else {
                                if (b9cVar3 instanceof tac) {
                                    return b9cVar3.duration != 0 ? md6.Z(2131747561, u, u(jlbVar)) : md6.Z(2131747562, u, u(jlbVar));
                                }
                                if (b9cVar3 instanceof uac) {
                                    return n57Var.v.toString();
                                }
                                if (b9cVar3 instanceof wac) {
                                    long j7 = b9cVar3.user_id;
                                    if (j7 == 0 && b9cVar3.users.size() == 1) {
                                        j7 = n57Var.k.action.users.get(0).longValue();
                                    }
                                    if (j7 == 0) {
                                        StringBuilder sb2 = new StringBuilder();
                                        for (int i3 = 0; i3 < n57Var.k.action.users.size(); i3++) {
                                            w8d b24 = getMessagesController().b2(n57Var.k.action.users.get(i3));
                                            if (b24 != null) {
                                                String r2 = hif.r(b24);
                                                if (sb2.length() != 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(r2);
                                            }
                                        }
                                        return md6.Z(2131747558, u, u(jlbVar), sb2.toString());
                                    }
                                    if (j7 == j) {
                                        return md6.Z(2131747557, u, u(jlbVar));
                                    }
                                    w8d b25 = getMessagesController().b2(Long.valueOf(j7));
                                    if (b25 != null) {
                                        return md6.Z(2131747558, u, u(jlbVar), hif.r(b25));
                                    }
                                } else {
                                    if (b9cVar3 instanceof hac) {
                                        return md6.L0(2131753265);
                                    }
                                    if (b9cVar3 instanceof v9c) {
                                        return md6.Z(2131747548, u, u(jlbVar));
                                    }
                                    if (b9cVar3 instanceof u9c) {
                                        return md6.Z(2131747576, u, b9cVar3.title);
                                    }
                                    if ((b9cVar3 instanceof t9c) || (b9cVar3 instanceof q9c)) {
                                        return (a9cVar8.peer_id.channel_id == 0 || jlbVar.megagroup) ? n57Var.W4() ? md6.Z(2131747574, u, u(jlbVar)) : md6.Z(2131747575, u, u(jlbVar)) : n57Var.W4() ? md6.Z(2131752189, u(jlbVar)) : md6.Z(2131752260, u(jlbVar));
                                    }
                                    if (b9cVar3 instanceof r9c) {
                                        long j8 = b9cVar3.user_id;
                                        if (j8 == j) {
                                            return md6.Z(2131747555, u, u(jlbVar));
                                        }
                                        if (j8 == j5) {
                                            return md6.Z(2131747554, u, u(jlbVar));
                                        }
                                        w8d b26 = getMessagesController().b2(Long.valueOf(n57Var.k.action.user_id));
                                        if (b26 != null) {
                                            return md6.Z(2131747556, u, u(jlbVar), hif.r(b26));
                                        }
                                    } else {
                                        if (b9cVar3 instanceof o9c) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof j9c) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof z9c) {
                                            return md6.Z(2131754595, u(jlbVar));
                                        }
                                        if (b9cVar3 instanceof k9c) {
                                            return md6.Z(2131754595, b9cVar3.title);
                                        }
                                        if (b9cVar3 instanceof sbc) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof nac) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof pac) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof jcc) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof mbc) {
                                            if (jlbVar == null) {
                                                n57 n57Var2 = n57Var.C;
                                                if (n57Var2 == null) {
                                                    return md6.Z(2131747619, u);
                                                }
                                                if (n57Var2.W3()) {
                                                    return md6.Z(2131747622, u);
                                                }
                                                if (n57Var2.V4()) {
                                                    if (TextUtils.isEmpty(n57Var2.k.message)) {
                                                        return md6.Z(2131747592, u);
                                                    }
                                                    return md6.Z(2131747598, u, "📹 " + n57Var2.k.message);
                                                }
                                                if (n57Var2.E3()) {
                                                    if (TextUtils.isEmpty(n57Var2.k.message)) {
                                                        return md6.Z(2131747628, u);
                                                    }
                                                    return md6.Z(2131747598, u, "🎬 " + n57Var2.k.message);
                                                }
                                                if (n57Var2.d5()) {
                                                    return md6.Z(2131747589, u);
                                                }
                                                if (n57Var2.u4()) {
                                                    return md6.Z(2131747607, u);
                                                }
                                                if (n57Var2.G4() || n57Var2.V2()) {
                                                    String d22 = n57Var2.d2();
                                                    return d22 != null ? md6.Z(2131747602, u, d22) : md6.Z(2131747601, u);
                                                }
                                                a9c a9cVar9 = n57Var2.k;
                                                fec fecVar3 = a9cVar9.media;
                                                if (fecVar3 instanceof kec) {
                                                    if (TextUtils.isEmpty(a9cVar9.message)) {
                                                        return md6.Z(2131747643, u);
                                                    }
                                                    return md6.Z(2131747598, u, "📎 " + n57Var2.k.message);
                                                }
                                                if ((fecVar3 instanceof pec) || (fecVar3 instanceof gfc)) {
                                                    return md6.Z(2131747631, u);
                                                }
                                                if (fecVar3 instanceof qec) {
                                                    return md6.Z(2131747632, u);
                                                }
                                                if (fecVar3 instanceof gec) {
                                                    gec gecVar = (gec) fecVar3;
                                                    return md6.Z(2131747646, u, wu2.o(gecVar.first_name, gecVar.last_name));
                                                }
                                                if (fecVar3 instanceof bfc) {
                                                    aoc aocVar = ((bfc) fecVar3).poll;
                                                    boolean z7 = aocVar.quiz;
                                                    h1d h1dVar = aocVar.question;
                                                    return z7 ? md6.Z(2131747610, u, h1dVar.text) : md6.Z(2131747613, u, h1dVar.text);
                                                }
                                                if (fecVar3 instanceof efc) {
                                                    return md6.Z(2131747595, u, ((efc) fecVar3).todo.title.text);
                                                }
                                                if (fecVar3 instanceof zec) {
                                                    if (TextUtils.isEmpty(a9cVar9.message)) {
                                                        return md6.Z(2131747616, u);
                                                    }
                                                    return md6.Z(2131747598, u, "🖼 " + n57Var2.k.message);
                                                }
                                                if (fecVar3 instanceof oec) {
                                                    return md6.Z(2131747637, u);
                                                }
                                                CharSequence charSequence4 = n57Var2.v;
                                                if (charSequence4 == null || charSequence4.length() <= 0) {
                                                    return md6.Z(2131747619, u);
                                                }
                                                CharSequence charSequence5 = n57Var2.v;
                                                if (charSequence5.length() > 20) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    c2 = 0;
                                                    sb3.append((Object) charSequence5.subSequence(0, 20));
                                                    sb3.append("...");
                                                    charSequence = sb3.toString();
                                                } else {
                                                    c2 = 0;
                                                    charSequence = charSequence5;
                                                }
                                                Object[] objArr2 = new Object[2];
                                                objArr2[c2] = u;
                                                objArr2[1] = charSequence;
                                                return md6.Z(2131747598, objArr2);
                                            }
                                            if (lc2.T(jlbVar) && !jlbVar.megagroup) {
                                                n57 n57Var3 = n57Var.C;
                                                if (n57Var3 == null) {
                                                    return md6.Z(2131747620, u(jlbVar));
                                                }
                                                if (n57Var3.W3()) {
                                                    return md6.Z(2131747623, u(jlbVar));
                                                }
                                                if (n57Var3.V4()) {
                                                    if (TextUtils.isEmpty(n57Var3.k.message)) {
                                                        return md6.Z(2131747593, u(jlbVar));
                                                    }
                                                    return md6.Z(2131747599, u(jlbVar), "📹 " + n57Var3.k.message);
                                                }
                                                if (n57Var3.E3()) {
                                                    if (TextUtils.isEmpty(n57Var3.k.message)) {
                                                        return md6.Z(2131747629, u(jlbVar));
                                                    }
                                                    return md6.Z(2131747599, u(jlbVar), "🎬 " + n57Var3.k.message);
                                                }
                                                if (n57Var3.d5()) {
                                                    return md6.Z(2131747590, u(jlbVar));
                                                }
                                                if (n57Var3.u4()) {
                                                    return md6.Z(2131747608, u(jlbVar));
                                                }
                                                if (n57Var3.G4() || n57Var3.V2()) {
                                                    String d23 = n57Var3.d2();
                                                    return d23 != null ? md6.Z(2131747603, u(jlbVar), d23) : md6.Z(2131747605, u(jlbVar));
                                                }
                                                a9c a9cVar10 = n57Var3.k;
                                                fec fecVar4 = a9cVar10.media;
                                                if (fecVar4 instanceof kec) {
                                                    if (TextUtils.isEmpty(a9cVar10.message)) {
                                                        return md6.Z(2131747644, u(jlbVar));
                                                    }
                                                    return md6.Z(2131747599, u(jlbVar), "📎 " + n57Var3.k.message);
                                                }
                                                if ((fecVar4 instanceof pec) || (fecVar4 instanceof gfc)) {
                                                    return md6.Z(2131747635, u(jlbVar));
                                                }
                                                if (fecVar4 instanceof qec) {
                                                    return md6.Z(2131747633, u(jlbVar));
                                                }
                                                if (fecVar4 instanceof gec) {
                                                    gec gecVar2 = (gec) fecVar4;
                                                    return md6.Z(2131747647, u(jlbVar), wu2.o(gecVar2.first_name, gecVar2.last_name));
                                                }
                                                if (fecVar4 instanceof bfc) {
                                                    bfc bfcVar = (bfc) fecVar4;
                                                    return bfcVar.poll.quiz ? md6.Z(2131747611, u(jlbVar), bfcVar.poll.question.text) : md6.Z(2131747614, u(jlbVar), bfcVar.poll.question.text);
                                                }
                                                if (fecVar4 instanceof efc) {
                                                    return md6.Z(2131747596, u(jlbVar), ((efc) fecVar4).todo.title.text);
                                                }
                                                if (fecVar4 instanceof zec) {
                                                    if (TextUtils.isEmpty(a9cVar10.message)) {
                                                        return md6.Z(2131747617, u(jlbVar));
                                                    }
                                                    return md6.Z(2131747599, u(jlbVar), "🖼 " + n57Var3.k.message);
                                                }
                                                if (fecVar4 instanceof oec) {
                                                    return md6.Z(2131747641, u(jlbVar));
                                                }
                                                CharSequence charSequence6 = n57Var3.v;
                                                if (charSequence6 == null || charSequence6.length() <= 0) {
                                                    return md6.Z(2131747620, u(jlbVar));
                                                }
                                                CharSequence charSequence7 = n57Var3.v;
                                                if (charSequence7.length() > 20) {
                                                    StringBuilder sb4 = new StringBuilder();
                                                    c4 = 0;
                                                    sb4.append((Object) charSequence7.subSequence(0, 20));
                                                    sb4.append("...");
                                                    charSequence3 = sb4.toString();
                                                } else {
                                                    c4 = 0;
                                                    charSequence3 = charSequence7;
                                                }
                                                Object[] objArr3 = new Object[2];
                                                objArr3[c4] = u(jlbVar);
                                                objArr3[1] = charSequence3;
                                                return md6.Z(2131747599, objArr3);
                                            }
                                            n57 n57Var4 = n57Var.C;
                                            if (n57Var4 == null) {
                                                return md6.Z(2131747621, u, u(jlbVar));
                                            }
                                            if (n57Var4.W3()) {
                                                return md6.Z(2131747624, u, u(jlbVar));
                                            }
                                            if (n57Var4.V4()) {
                                                if (TextUtils.isEmpty(n57Var4.k.message)) {
                                                    return md6.Z(2131747594, u, u(jlbVar));
                                                }
                                                return md6.Z(2131747600, u, "📹 " + n57Var4.k.message, u(jlbVar));
                                            }
                                            if (n57Var4.E3()) {
                                                if (TextUtils.isEmpty(n57Var4.k.message)) {
                                                    return md6.Z(2131747630, u, u(jlbVar));
                                                }
                                                return md6.Z(2131747600, u, "🎬 " + n57Var4.k.message, u(jlbVar));
                                            }
                                            if (n57Var4.d5()) {
                                                return md6.Z(2131747591, u, u(jlbVar));
                                            }
                                            if (n57Var4.u4()) {
                                                return md6.Z(2131747609, u, u(jlbVar));
                                            }
                                            if (n57Var4.G4() || n57Var4.V2()) {
                                                String d24 = n57Var4.d2();
                                                return d24 != null ? md6.Z(2131747604, u, u(jlbVar), d24) : md6.Z(2131747606, u, u(jlbVar));
                                            }
                                            a9c a9cVar11 = n57Var4.k;
                                            fec fecVar5 = a9cVar11.media;
                                            if (fecVar5 instanceof kec) {
                                                if (TextUtils.isEmpty(a9cVar11.message)) {
                                                    return md6.Z(2131747645, u, u(jlbVar));
                                                }
                                                return md6.Z(2131747600, u, "📎 " + n57Var4.k.message, u(jlbVar));
                                            }
                                            if ((fecVar5 instanceof pec) || (fecVar5 instanceof gfc)) {
                                                return md6.Z(2131747636, u, u(jlbVar));
                                            }
                                            if (fecVar5 instanceof qec) {
                                                return md6.Z(2131747634, u, u(jlbVar));
                                            }
                                            if (fecVar5 instanceof gec) {
                                                gec gecVar3 = (gec) fecVar5;
                                                return md6.Z(2131747648, u, u(jlbVar), wu2.o(gecVar3.first_name, gecVar3.last_name));
                                            }
                                            if (fecVar5 instanceof bfc) {
                                                bfc bfcVar2 = (bfc) fecVar5;
                                                return bfcVar2.poll.quiz ? md6.Z(2131747612, u, u(jlbVar), bfcVar2.poll.question.text) : md6.Z(2131747615, u, u(jlbVar), bfcVar2.poll.question.text);
                                            }
                                            if (fecVar5 instanceof efc) {
                                                return md6.Z(2131747597, u, u(jlbVar), ((efc) fecVar5).todo.title.text);
                                            }
                                            if (fecVar5 instanceof zec) {
                                                if (TextUtils.isEmpty(a9cVar11.message)) {
                                                    return md6.Z(2131747618, u, u(jlbVar));
                                                }
                                                return md6.Z(2131747600, u, "🖼 " + n57Var4.k.message, u(jlbVar));
                                            }
                                            if (fecVar5 instanceof oec) {
                                                return md6.Z(2131747642, u, u(jlbVar));
                                            }
                                            CharSequence charSequence8 = n57Var4.v;
                                            if (charSequence8 == null || charSequence8.length() <= 0) {
                                                return md6.Z(2131747621, u, u(jlbVar));
                                            }
                                            CharSequence charSequence9 = n57Var4.v;
                                            if (charSequence9.length() > 20) {
                                                StringBuilder sb5 = new StringBuilder();
                                                c3 = 0;
                                                sb5.append((Object) charSequence9.subSequence(0, 20));
                                                sb5.append("...");
                                                charSequence2 = sb5.toString();
                                            } else {
                                                c3 = 0;
                                                charSequence2 = charSequence9;
                                            }
                                            String u3 = u(jlbVar);
                                            Object[] objArr4 = new Object[3];
                                            objArr4[c3] = u;
                                            objArr4[1] = charSequence2;
                                            objArr4[2] = u3;
                                            return md6.Z(2131747600, objArr4);
                                        }
                                        if (b9cVar3 instanceof vbc) {
                                            String q = dj0.q(((vbc) b9cVar3).theme);
                                            return TextUtils.isEmpty(q) ? j2 == j ? md6.Z(2131752124, new Object[0]) : md6.Z(2131752125, u, q) : j2 == j ? md6.Z(2131752127, q) : md6.Z(2131752128, u, q);
                                        }
                                        if (b9cVar3 instanceof x9c) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof pbc) {
                                            pbc pbcVar = (pbc) b9cVar3;
                                            long n = pth.n(pbcVar.boost_peer);
                                            if (n >= 0) {
                                                u2 = hif.l(getMessagesController().b2(Long.valueOf(n)));
                                            } else {
                                                jlb O03 = getMessagesController().O0(Long.valueOf(-n));
                                                u2 = O03 != null ? u(O03) : "";
                                            }
                                            return md6.J((int) pbcVar.stars, "BoostingReceivedStars", u2);
                                        }
                                        if (b9cVar3 instanceof gbc) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof pcc) {
                                            return n57Var.v.toString();
                                        }
                                        if (b9cVar3 instanceof occ) {
                                            return n57Var.v.toString();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z3 = false;
                    zArr[z3 ? 1 : 0] = z3;
                    return md6.L0(2131748209);
                }
                return null;
            }
        }
        j2 = j3;
        if (u != null) {
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v47 jlb, still in use, count: 2, list:
          (r5v47 jlb) from 0x018b: IF  (r5v47 jlb) == (null jlb)  -> B:964:0x1079 A[HIDDEN] (LINE:396)
          (r5v47 jlb) from 0x0191: PHI (r5v2 jlb) = (r5v1 jlb), (r5v47 jlb) binds: [B:963:0x018f, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.String t(n57 r30, boolean[] r31) {
        /*
            Method dump skipped, instructions count: 6084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: is7.t(n57, boolean[]):java.lang.String");
    }

    public final String u(jlb jlbVar) {
        if (jlbVar == null) {
            return null;
        }
        return jlbVar.monoforum ? dp4.i(this.currentAccount, jlbVar, false) : jlbVar.title;
    }

    public final int v() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (yhf.h(i2).o() && (yda.M0 || yhf.w0 == i2)) {
                is7 o = o(i2);
                if (o.V) {
                    boolean z = o.X;
                    boolean z2 = o.W;
                    if (z) {
                        if (z2) {
                            try {
                                ArrayList arrayList = new ArrayList(rd7.w1(i2).y);
                                int size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    krb krbVar = (krb) arrayList.get(i3);
                                    if (krbVar != null && pth.y(krbVar.id)) {
                                        jlb O0 = getMessagesController().O0(Long.valueOf(-krbVar.id));
                                        if (!lc2.r0(O0)) {
                                            if (lc2.Y(O0)) {
                                            }
                                        }
                                    }
                                    if (krbVar != null) {
                                        i += rd7.w1(i2).X0(krbVar);
                                    }
                                }
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        } else {
                            i += o.M;
                        }
                    } else if (z2) {
                        try {
                            int size2 = rd7.w1(i2).y.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                krb krbVar2 = (krb) rd7.w1(i2).y.get(i4);
                                if (pth.y(krbVar2.id)) {
                                    jlb O02 = getMessagesController().O0(Long.valueOf(-krbVar2.id));
                                    if (!lc2.r0(O02)) {
                                        if (lc2.Y(O02)) {
                                        }
                                    }
                                }
                                if (rd7.w1(i2).X0(krbVar2) != 0) {
                                    i++;
                                }
                            }
                        } catch (Exception e2) {
                            xc4.g(e2, false);
                        }
                    } else {
                        i += o.f.m();
                    }
                }
            }
        }
        return i;
    }

    public final boolean w(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (n57.E0(((n57) arrayList.get(i)).k) == j) {
                return true;
            }
            i++;
        }
    }

    public final boolean x() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return false;
            }
            n57 n57Var = (n57) arrayList.get(i);
            long E0 = n57.E0(n57Var.k);
            if (!n57Var.I) {
                a9c a9cVar = n57Var.k;
                if ((!a9cVar.mentioned || !(a9cVar.action instanceof mbc)) && !pth.B(E0) && ((n57Var.k.peer_id.channel_id == 0 || n57Var.N4()) && E0 != 489000 && E0 != 489001)) {
                    return true;
                }
            }
            i++;
        }
    }

    public final boolean y(int i) {
        return i == 4 ? getAccountInstance().d().getBoolean("EnableReactionsMessages", true) : i == 5 ? getAccountInstance().d().getBoolean("EnableReactionsStories", true) : i == 3 ? getAccountInstance().d().getBoolean("EnableAllStories", true) : getAccountInstance().d().getInt(l(i), 0) < getConnectionsManager().getCurrentTime();
    }

    public final boolean z(long j) {
        return A(j, null, false, false);
    }
}
