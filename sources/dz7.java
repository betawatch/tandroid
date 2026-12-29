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
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.core.content.FileProvider;
import androidx.core.graphics.drawable.IconCompat;
import j$.util.Comparator$-CC;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dz7 extends ph0 implements ax7 {
    public static String n0;
    public static jy7 p0;
    public static NotificationManager q0;
    public static AudioManager s0;
    public static volatile dz7[] t0;
    public static final Object[] u0;
    public static final sp6 v0;
    public final ArrayList H;
    public final sp6 I;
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
    public final ry7 Y;
    public final PowerManager.WakeLock Z;
    public final ArrayList a;
    public long a0;
    public final ArrayList b;
    public SoundPool b0;
    public final sp6 c;
    public int c0;
    public final sp6 d;
    public int d0;
    public final sp6 e;
    public boolean e0;
    public final sp6 f;
    public boolean f0;
    public final AlarmManager g0;
    public final sp6 h;
    public final int h0;
    public final String i0;
    public final kza j0;
    public final rz7 k0;
    public final char[] l0;
    public final ry7 m0;
    public final sp6 n;
    public final sp6 r;
    public final HashSet s;
    public final ArrayList w;
    public ArrayList x;
    public final HashSet y;
    public static final js3 o0 = new js3("notificationsQueue");
    public static final long r0 = gj3.E(1);

    static {
        p0 = null;
        q0 = null;
        if (Build.VERSION.SDK_INT >= 26 && a.b != null) {
            p0 = new jy7(a.b);
            q0 = (NotificationManager) a.b.getSystemService("notification");
            c();
        }
        s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        t0 = new dz7[4];
        u0 = new Object[4];
        for (int i = 0; i < 4; i++) {
            u0[i] = new Object();
        }
        v0 = new sp6();
    }

    public dz7(int i) {
        super(i);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new sp6();
        this.d = new sp6();
        this.e = new sp6();
        this.f = new sp6();
        this.h = new sp6();
        this.n = new sp6();
        this.r = new sp6();
        this.s = new HashSet();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new HashSet();
        this.H = new ArrayList();
        this.I = new sp6();
        this.J = 0L;
        this.K = 0L;
        this.L = 5000;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = 0;
        this.R = -1;
        this.j0 = new kza();
        this.l0 = new char[]{10252, 10338, 10385, 10280, 10277, 10286, 10321};
        this.m0 = new ry7(this, (byte) 11);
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
        p0 = new jy7(a.b);
        q0 = (NotificationManager) a.b.getSystemService("notification");
        try {
            s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            this.g0 = (AlarmManager) a.b.getSystemService("alarm");
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) a.b.getSystemService("power")).newWakeLock(1, "telegram:notification_delay_lock");
            this.Z = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        } catch (Exception e3) {
            ug4.g(e3, true);
        }
        this.Y = new ry7(this, (byte) 12);
        this.k0 = new rz7(this.currentAccount);
        nm.h3(new ry7(this, (byte) 13));
    }

    public static Bitmap F(ArrayList arrayList) {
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
        int M = nm.M(64.0f);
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
                    canvas.drawCircle(f4, f5, nm.M(2.0f) + f3, paint3);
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
                    options.inSampleSize = fib.d(options, i3, i3);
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
                if (obj instanceof k2d) {
                    k2d k2dVar = (k2d) obj;
                    paint2.setShader(new LinearGradient(size, size2, size, size2 + f2, new int[]{yle.v0(null, yle.j8[sd0.d(k2dVar.id)], false), yle.v0(null, yle.k8[sd0.d(k2dVar.id)], false)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                    canvas.drawCircle(f4, f5, f3, paint2);
                    if (textPaint == null) {
                        z = true;
                        TextPaint textPaint2 = new TextPaint(1);
                        try {
                            textPaint2.setTypeface(nm.o());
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
                    sd0.a(k2dVar.first_name, k2dVar.last_name, null, sb);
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

    public static void W(Notification notification, rx7 rx7Var, boolean z) {
        if (z) {
            rx7Var.y = n0;
        } else {
            rx7Var.y = notification.getChannelId();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r0 == 2) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(ArrayList arrayList, dc7 dc7Var, long j, boolean z, SharedPreferences sharedPreferences) {
        int i;
        if (dc7Var.J) {
            return 0;
        }
        if (!gj3.B(j)) {
            if (zt6.y("custom_", j, sharedPreferences, false)) {
                i = sharedPreferences.getInt("popup_" + j, 0);
            } else {
                i = 0;
            }
            if (i == 0) {
                if (z) {
                    i = sharedPreferences.getInt("popupChannel", 0);
                } else {
                    i = sharedPreferences.getInt(gj3.y(j) ? "popupGroup" : "popupAll", 0);
                }
            } else if (i == 1) {
                i = 3;
            }
            if (i != 0 && dc7Var.k.peer_id.channel_id != 0 && !dc7Var.N4()) {
                i = 0;
            }
            if (i != 0) {
                arrayList.add(0, dc7Var);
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
                    ug4.g(e, true);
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
            String M0 = fj6.M0(2131748831, null);
            if (notificationChannel != null && !TextUtils.equals(notificationChannel.getName(), M0)) {
                notificationChannel.setName(M0);
                try {
                    q0.createNotificationChannel(notificationChannel);
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            }
            if (notificationChannel == null) {
                ml.g();
                NotificationChannel notificationChannel2 = new NotificationChannel(n0, M0, 3);
                notificationChannel2.enableLights(false);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setSound(null, null);
                try {
                    q0.createNotificationChannel(notificationChannel2);
                } catch (Exception e3) {
                    ug4.g(e3, true);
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

    public static String k(int i) {
        return i == 0 ? "EnableGroup2" : i == 1 ? "EnableAll2" : "EnableChannel2";
    }

    public static String l(dc7 dc7Var, String str) {
        TLRPC.Message message = dc7Var.k;
        mfc mfcVar = (mfc) message.action;
        boolean C = faf.C(dc7.E0(message));
        if (C && !TextUtils.isEmpty(mfcVar.onramp_provider_name)) {
            return fj6.a0(null, null, 2131747569, c.y(mfcVar.amount, false), q63.d(mfcVar.onramp_provider_name, Locale.getDefault()));
        }
        boolean z = (mfcVar.comment_encrypted || TextUtils.isEmpty(mfcVar.comment)) ? false : true;
        return fj6.a0(null, null, C ? z ? 2131747567 : 2131747568 : z ? 2131747570 : 2131747571, str, c.y(mfcVar.amount, false), mfcVar.comment);
    }

    public static hjc m(SharedPreferences sharedPreferences, String str, String str2, String str3) {
        long j = sharedPreferences.getLong(str2, 0L);
        String string = sharedPreferences.getString(str3, "NoSound");
        if (j != 0) {
            ljc ljcVar = new ljc();
            ljcVar.id = j;
            return ljcVar;
        }
        if (string == null) {
            return new ijc();
        }
        if (string.equalsIgnoreCase("NoSound")) {
            return new kjc();
        }
        jjc jjcVar = new jjc();
        jjcVar.title = sharedPreferences.getString(str, null);
        jjcVar.data = string;
        return jjcVar;
    }

    public static dz7 n(int i) {
        dz7 dz7Var;
        dz7 dz7Var2 = t0[i];
        if (dz7Var2 != null) {
            return dz7Var2;
        }
        synchronized (u0[i]) {
            dz7Var = t0[i];
            if (dz7Var == null) {
                dz7[] dz7VarArr = t0;
                dz7 dz7Var3 = new dz7(i);
                dz7VarArr[i] = dz7Var3;
                dz7Var = dz7Var3;
            }
        }
        return dz7Var;
    }

    public static String p(long j, long j2, boolean z) {
        String valueOf;
        if (z) {
            if (j2 == 0) {
                return String.valueOf(j);
            }
            Locale locale = Locale.US;
            return j + "_" + j2;
        }
        long j3 = (j2 << 12) + j;
        sp6 sp6Var = v0;
        int h = sp6Var.h(j3);
        if (h >= 0) {
            return (String) sp6Var.n(h);
        }
        if (j2 != 0) {
            Locale locale2 = Locale.US;
            valueOf = j + "_" + j2;
        } else {
            valueOf = String.valueOf(j);
        }
        sp6Var.k(j3, valueOf);
        return valueOf;
    }

    public static boolean y(dc7 dc7Var) {
        aec aecVar;
        TLRPC.Message message = dc7Var.k;
        ukc ukcVar = message.peer_id;
        return (ukcVar != null && ukcVar.chat_id == 0 && ukcVar.channel_id == 0 && ((aecVar = message.action) == null || (aecVar instanceof bfc))) || dc7Var.J;
    }

    public final void A() {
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
                        if (z21.a) {
                            ug4.b("delete all channel " + str);
                        }
                    }
                    edit.remove(key);
                }
            }
            edit.commit();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void C(ArrayList arrayList, sp6 sp6Var, ArrayList arrayList2, Collection collection) {
        long j;
        boolean z;
        long j2;
        boolean x;
        zhc zhcVar;
        long j3;
        TLRPC.Message message;
        long j4;
        TLRPC.Message message2;
        SparseArray sparseArray;
        dc7 dc7Var;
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
        sp6 sp6Var2 = new sp6();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message3 = (TLRPC.Message) arrayList.get(i);
            if (message3 != null && ((zhcVar = message3.fwd_from) == null || !zhcVar.imported)) {
                aec aecVar = message3.action;
                if (!(aecVar instanceof sgc) && (!message3.silent || (!(aecVar instanceof zec) && !(aecVar instanceof TLRPC.TL_messageActionUserJoined)))) {
                    long j6 = message3.peer_id.channel_id;
                    long j7 = j6 != 0 ? -j6 : 0L;
                    SparseArray sparseArray3 = (SparseArray) this.c.f(j7);
                    if (sparseArray3 == null || sparseArray3.indexOfKey(message3.id) < 0) {
                        dc7 dc7Var2 = new dc7(this.currentAccount, message3, false, false);
                        if (y(dc7Var2)) {
                            this.N++;
                        }
                        long E0 = dc7.E0(dc7Var2.k);
                        long j22 = dc7.j2(this.currentAccount, dc7Var2.k, getMessagesController().A2(dc7Var2), false);
                        if (dc7Var2.k.mentioned) {
                            message = message3;
                            j4 = dc7Var2.d1();
                            j3 = j7;
                        } else {
                            j3 = j7;
                            message = message3;
                            j4 = E0;
                        }
                        int h = sp6Var2.h(j4);
                        if (h < 0 || j22 != 0) {
                            int o = o(j4, j22);
                            if (o == -1) {
                                message2 = message;
                                sparseArray = sparseArray3;
                                j5 = j3;
                                z2 = x(j4, null, dc7Var2.I, dc7Var2.J);
                                dc7Var = dc7Var2;
                            } else {
                                message2 = message;
                                sparseArray = sparseArray3;
                                dc7Var = dc7Var2;
                                j5 = j3;
                                z2 = o != 2;
                            }
                            sp6Var2.k(j4, Boolean.valueOf(z2));
                        } else {
                            z2 = ((Boolean) sp6Var2.n(h)).booleanValue();
                            message2 = message;
                            sparseArray = sparseArray3;
                            dc7Var = dc7Var2;
                            j5 = j3;
                        }
                        if (z2 && (j4 != this.J || !a.w)) {
                            if (sparseArray == null) {
                                sparseArray2 = new SparseArray();
                                this.c.k(j5, sparseArray2);
                            } else {
                                sparseArray2 = sparseArray;
                            }
                            sparseArray2.put(message2.id, dc7Var);
                            b(dc7Var);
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
        while (i2 < sp6Var.m()) {
            long j9 = sp6Var.j(i2);
            int h2 = sp6Var2.h(j9);
            if (h2 >= 0) {
                x = ((Boolean) sp6Var2.n(h2)).booleanValue();
            } else {
                int o2 = o(j9, j8);
                x = o2 == -1 ? x(j9, null, false, false) : o2 != 2;
                sp6Var2.k(j9, Boolean.valueOf(x));
            }
            if (x) {
                Integer num2 = (Integer) sp6Var.n(i2);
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
            dc7 dc7Var3 = (dc7) arrayList2.get(i4);
            int j1 = dc7Var3.j1();
            if (this.c.h(j1) < 0) {
                if (y(dc7Var3)) {
                    this.N++;
                }
                long E02 = dc7.E0(dc7Var3.k);
                long j23 = dc7.j2(this.currentAccount, dc7Var3.k, getMessagesController().A2(dc7Var3), false);
                TLRPC.Message message4 = dc7Var3.k;
                long j10 = message4.random_id;
                long d1 = message4.mentioned ? dc7Var3.d1() : E02;
                int h3 = sp6Var2.h(d1);
                if (h3 < 0 || j23 != 0) {
                    int o3 = o(d1, j23);
                    if (o3 == -1) {
                        j = d1;
                        z = x(j, null, dc7Var3.I, dc7Var3.J);
                    } else {
                        j = d1;
                        z = o3 != 2;
                    }
                    sp6Var2.k(j, Boolean.valueOf(z));
                } else {
                    long j11 = d1;
                    z = ((Boolean) sp6Var2.n(h3)).booleanValue();
                    j = j11;
                }
                if (z && (j != this.J || !a.w)) {
                    if (j1 != 0) {
                        boolean z3 = dc7Var3.J;
                        TLRPC.Message message5 = dc7Var3.k;
                        if (z3) {
                            j2 = dc7.E0(message5);
                        } else {
                            long j12 = message5.peer_id.channel_id;
                            j2 = j12 != 0 ? -j12 : 0L;
                        }
                        SparseArray sparseArray4 = (SparseArray) this.c.f(j2);
                        if (sparseArray4 == null) {
                            sparseArray4 = new SparseArray();
                            this.c.k(j2, sparseArray4);
                        }
                        sparseArray4.put(j1, dc7Var3);
                    } else if (j10 != 0) {
                        this.d.k(j10, dc7Var3);
                    }
                    b(dc7Var3);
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
                cz7 cz7Var = (cz7) it.next();
                long j13 = cz7Var.a;
                cz7 cz7Var2 = (cz7) this.I.f(j13);
                if (cz7Var2 != null) {
                    cz7Var2.c.putAll(cz7Var.c);
                } else {
                    this.H.add(cz7Var);
                    this.I.k(j13, cz7Var);
                }
            }
            Collections.sort(this.H, Comparator$-CC.comparingLong(new pf((byte) 3)));
        }
        nm.h3(new xy7(this, this.f.m(), (byte) 4));
        Z(SystemClock.elapsedRealtime() / 1000 < 60);
        if (this.V) {
            S(t());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02cc, code lost:
    
        if (dz7.s0.getRingerMode() == 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if ((r12 instanceof org.telegram.tgnet.TLRPC.TL_messageActionUserJoined) == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0266  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        int i;
        Integer num;
        long j;
        long j2;
        SharedPreferences sharedPreferences;
        boolean z4;
        long j3;
        long j4;
        dc7 dc7Var;
        int i2;
        boolean z5;
        long j5;
        dc7 dc7Var2;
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
        dz7 dz7Var;
        int i3;
        SparseArray sparseArray2;
        long j11;
        dc7 dc7Var3;
        dz7 dz7Var2 = this;
        ArrayList arrayList3 = arrayList;
        sp6 sp6Var = new sp6();
        SharedPreferences d = dz7Var2.getAccountInstance().d();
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
            dc7 dc7Var4 = (dc7) arrayList3.get(i4);
            if (dc7Var4.k != null) {
                if (!dc7Var4.M3()) {
                    TLRPC.Message message = dc7Var4.k;
                    aec aecVar = message.action;
                    if (!(aecVar instanceof sgc)) {
                        if (message.silent) {
                            if (!(aecVar instanceof zec)) {
                            }
                        }
                    }
                }
                if (z21.a) {
                    ug4.b("skipped message because 1");
                }
                i2 = i4;
                z5 = z8;
                sharedPreferences2 = d;
                dz7Var = dz7Var2;
                sharedPreferences3 = sharedPreferences2;
                z8 = z5;
                i4 = i2 + 1;
                dz7Var2 = dz7Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (!dc7.R4(dc7Var4)) {
                if (dc7Var4.K) {
                    long currentTimeMillis = dc7Var4.k == null ? System.currentTimeMillis() : r5.date * 1000;
                    long E0 = dc7.E0(dc7Var4.k);
                    int j1 = dc7Var4.j1();
                    cz7 cz7Var = (cz7) dz7Var2.I.f(E0);
                    byte b2 = 15;
                    if (cz7Var != null) {
                        cz7Var.c.put(Integer.valueOf(j1), new Pair(Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis + 86400000)));
                        boolean z12 = cz7Var.d;
                        boolean z13 = dc7Var4.M;
                        if (z12 != z13) {
                            cz7Var.d = z13;
                            z11 = true;
                        }
                        cz7Var.e = cz7Var.a();
                        cn7 messagesStorage = dz7Var2.getMessagesStorage();
                        messagesStorage.a.b(new fk7(messagesStorage, cz7Var, b2));
                        z9 = true;
                    } else {
                        cz7 cz7Var2 = new cz7(dc7Var4.b, E0, j1, currentTimeMillis, currentTimeMillis + 86400000);
                        cz7Var2.d = dc7Var4.M;
                        dz7Var2.H.add(cz7Var2);
                        dz7Var2.I.k(E0, cz7Var2);
                        cn7 messagesStorage2 = dz7Var2.getMessagesStorage();
                        messagesStorage2.a.b(new fk7(messagesStorage2, cz7Var2, b2));
                        z8 = true;
                        z11 = true;
                    }
                    Collections.sort(dz7Var2.H, Comparator$-CC.comparingLong(new pf(b)));
                    dz7Var = dz7Var2;
                    i2 = i4;
                    sharedPreferences3 = d;
                } else {
                    if (dc7Var4.O) {
                        TLRPC.Message message2 = dc7Var4.k;
                        if (message2 != null) {
                            int i6 = message2.id;
                            long j12 = message2.date + 60;
                            long currentTime = ConnectionsManager.getInstance(dz7Var2.currentAccount).getCurrentTime();
                            if (currentTime <= j12) {
                                nm.i3(new xy7(dz7Var2, i6, (byte) 6), (j12 - currentTime) * 1000);
                            }
                        }
                        i2 = i4;
                        z5 = z8;
                        sharedPreferences2 = d;
                        dz7Var = dz7Var2;
                        sharedPreferences3 = sharedPreferences2;
                        z8 = z5;
                    }
                    int j13 = dc7Var4.j1();
                    if (dc7Var4.w3()) {
                        j = 0;
                        j2 = dc7Var4.k.random_id;
                    } else {
                        j = 0;
                        j2 = 0;
                    }
                    long E02 = dc7.E0(dc7Var4.k);
                    if (dc7Var4.w3()) {
                        z4 = dc7Var4.f;
                        sharedPreferences = d;
                    } else if (gj3.y(E02)) {
                        sharedPreferences = d;
                        bxb O0 = dz7Var2.getMessagesController().O0(Long.valueOf(-E02));
                        z4 = qe2.T(O0) && !O0.megagroup;
                    } else {
                        sharedPreferences = d;
                        z4 = false;
                    }
                    boolean z14 = dc7Var4.J;
                    TLRPC.Message message3 = dc7Var4.k;
                    if (z14) {
                        j3 = j2;
                        j4 = dc7.E0(message3);
                    } else {
                        j3 = j2;
                        long j14 = message3.peer_id.channel_id;
                        j4 = j14 != j ? -j14 : j;
                    }
                    SparseArray sparseArray3 = (SparseArray) dz7Var2.c.f(j4);
                    dc7 dc7Var5 = sparseArray3 != null ? (dc7) sparseArray3.get(j13) : null;
                    if (dc7Var5 == null) {
                        dc7Var = dc7Var5;
                        i2 = i4;
                        long j15 = dc7Var4.k.random_id;
                        if (j15 != j) {
                            dc7Var2 = (dc7) dz7Var2.d.f(j15);
                            if (dc7Var2 != null) {
                                z5 = z8;
                                j5 = E02;
                                dz7Var2.d.l(dc7Var4.k.random_id);
                            } else {
                                z5 = z8;
                                j5 = E02;
                            }
                            byte b3 = 10;
                            if (dc7Var2 == null) {
                                if (dc7Var2.w3()) {
                                    if (sparseArray3 == null) {
                                        sparseArray3 = new SparseArray();
                                        dz7Var2.c.k(j4, sparseArray3);
                                    }
                                    sparseArray3.put(j13, dc7Var4);
                                    int indexOf = dz7Var2.a.indexOf(dc7Var2);
                                    if (indexOf >= 0) {
                                        dz7Var2.a.set(indexOf, dc7Var4);
                                        j11 = j4;
                                        dc7Var3 = dc7Var4;
                                        i5 = a(arrayList2, dc7Var3, j5, z4, sharedPreferences);
                                    } else {
                                        j11 = j4;
                                        dc7Var3 = dc7Var4;
                                    }
                                    if (z) {
                                        boolean z15 = dc7Var3.i;
                                        if (z15) {
                                            cn7 messagesStorage3 = dz7Var2.getMessagesStorage();
                                            messagesStorage3.a.b(new pg2(messagesStorage3, dc7Var3, b3));
                                        }
                                        z9 = z15;
                                    }
                                } else {
                                    j11 = j4;
                                }
                                if (z21.a) {
                                    ug4.b("skipped message because old message with same dialog and message ids exist: did=" + j11 + ", mid=" + j13);
                                }
                                dz7Var = dz7Var2;
                                sharedPreferences3 = sharedPreferences;
                                z8 = z5;
                            } else {
                                long j16 = j4;
                                if (!z9) {
                                    if (z && !dc7Var4.O) {
                                        cn7 messagesStorage4 = dz7Var2.getMessagesStorage();
                                        messagesStorage4.a.b(new pg2(messagesStorage4, dc7Var4, b3));
                                    }
                                    long j22 = dc7.j2(dz7Var2.currentAccount, dc7Var4.k, dz7Var2.getMessagesController().A2(dc7Var4), false);
                                    if (j5 != dz7Var2.J || !a.w || dc7Var4.J || dc7Var4.O) {
                                        sharedPreferences2 = sharedPreferences;
                                        long j17 = j5;
                                        TLRPC.Message message4 = dc7Var4.k;
                                        if (!message4.mentioned) {
                                            j6 = j16;
                                            j7 = j17;
                                        } else if (z7 || !(message4.action instanceof hgc)) {
                                            j6 = j16;
                                            j7 = dc7Var4.d1();
                                        } else {
                                            if (z21.a) {
                                                ug4.b("skipped message because message is mention of pinned");
                                            }
                                            dz7Var = dz7Var2;
                                            sharedPreferences3 = sharedPreferences2;
                                            z8 = z5;
                                        }
                                        if (y(dc7Var4)) {
                                            dz7Var2.N++;
                                        }
                                        int h = sp6Var.h(j7);
                                        if (h < 0 || j22 != j) {
                                            int o = dz7Var2.o(j7, j22);
                                            if (o == -1) {
                                                j8 = j22;
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                j9 = j7;
                                                boolean x = x(j9, Boolean.valueOf(z4), dc7Var4.I, dc7Var4.J);
                                                if (z21.a) {
                                                    ug4.b("NotificationsController: process new messages, isGlobalNotificationsEnabled(" + j9 + ", " + z4 + ", " + dc7Var4.I + ", " + dc7Var4.J + ") = " + x);
                                                }
                                                str = ", ";
                                                z6 = x;
                                            } else {
                                                j8 = j22;
                                                j9 = j7;
                                                str = ", ";
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                z6 = o != 2;
                                            }
                                            sp6Var.k(j9, Boolean.valueOf(z6));
                                        } else {
                                            z6 = ((Boolean) sp6Var.n(h)).booleanValue();
                                            j8 = j22;
                                            j9 = j7;
                                            str = ", ";
                                            sharedPreferences3 = sharedPreferences2;
                                            sparseArray = sparseArray3;
                                            j10 = j6;
                                        }
                                        if (z21.a) {
                                            ug4.b("NotificationsController: process new messages, value is " + z6 + " (" + j9 + str + z4 + str + dc7Var4.I + str + dc7Var4.J + ")");
                                        }
                                        dz7Var = this;
                                        if (z6) {
                                            if (!z) {
                                                long j18 = j9;
                                                i5 = a(arrayList2, dc7Var4, j18, z4, sharedPreferences3);
                                                j9 = j18;
                                            }
                                            if (!z10) {
                                                z10 = dc7Var4.k.from_scheduled;
                                            }
                                            dz7Var.b.add(dc7Var4);
                                            dz7Var.b(dc7Var4);
                                            if (j13 != 0) {
                                                if (sparseArray == null) {
                                                    SparseArray sparseArray4 = new SparseArray();
                                                    dz7Var.c.k(j10, sparseArray4);
                                                    sparseArray2 = sparseArray4;
                                                } else {
                                                    sparseArray2 = sparseArray;
                                                }
                                                i3 = j13;
                                                sparseArray2.put(i3, dc7Var4);
                                            } else {
                                                i3 = j13;
                                                if (j3 != j) {
                                                    dz7Var.d.k(j3, dc7Var4);
                                                }
                                            }
                                            if (j17 != j9) {
                                                Integer num2 = (Integer) dz7Var.r.f(j17);
                                                dz7Var.r.k(j17, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                                            }
                                        } else {
                                            i3 = j13;
                                        }
                                        if (dc7Var4.I) {
                                            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                                            sparseBooleanArray.put(i3, true);
                                            dz7Var.getMessagesController().N(j9, j8, sparseBooleanArray, true);
                                        }
                                        z8 = true;
                                    } else {
                                        if (!z && dz7Var2.Q) {
                                            MediaController x2 = MediaController.x();
                                            v40 v40Var = x2.z1;
                                            if (x2.A1 == null && (v40Var == null || !v40Var.g)) {
                                                try {
                                                } catch (Exception e) {
                                                    ug4.g(e, true);
                                                }
                                            }
                                        }
                                        if (z21.a) {
                                            ug4.b("skipped message because chat is already opened (openedDialogId = " + dz7Var2.J + ")");
                                        }
                                    }
                                } else if (z21.a) {
                                    ug4.b("skipped message because edited");
                                }
                                sharedPreferences2 = sharedPreferences;
                                dz7Var = dz7Var2;
                                sharedPreferences3 = sharedPreferences2;
                                z8 = z5;
                            }
                        }
                    } else {
                        dc7Var = dc7Var5;
                        i2 = i4;
                    }
                    z5 = z8;
                    j5 = E02;
                    dc7Var2 = dc7Var;
                    byte b32 = 10;
                    if (dc7Var2 == null) {
                    }
                }
                i4 = i2 + 1;
                dz7Var2 = dz7Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (z21.a) {
            }
            i2 = i4;
            z5 = z8;
            sharedPreferences2 = d;
            dz7Var = dz7Var2;
            sharedPreferences3 = sharedPreferences2;
            z8 = z5;
            i4 = i2 + 1;
            dz7Var2 = dz7Var;
            d = sharedPreferences3;
            arrayList3 = arrayList;
        }
        dz7 dz7Var3 = dz7Var2;
        boolean z16 = z8;
        byte b4 = 0;
        if (z16) {
            dz7Var3.O = z2;
        }
        if (!arrayList2.isEmpty() && !nm.r2(false) && !apa.A) {
            nm.h3(new nb5((Object) dz7Var3, (Object) arrayList2, i5, (byte) 20));
        }
        if (z || z10) {
            if (z9) {
                if (z21.a) {
                    ug4.b("NotificationsController processNewMessages: edited branch, showOrUpdateNotification " + dz7Var3.O);
                }
                dz7Var3.b.clear();
                dz7Var3.Z(dz7Var3.O);
            } else if (z16) {
                if (z21.a) {
                    ug4.b("NotificationsController processNewMessages: added branch");
                }
                dc7 dc7Var6 = (dc7) arrayList.get(0);
                long E03 = dc7.E0(dc7Var6.k);
                long j23 = dc7.j2(dz7Var3.currentAccount, dc7Var6.k, dz7Var3.getMessagesController().z2(E03), false);
                Boolean valueOf = dc7Var6.w3() ? Boolean.valueOf(dc7Var6.f) : null;
                int i7 = dz7Var3.M;
                int o2 = dz7Var3.o(E03, j23);
                boolean x3 = o2 == -1 ? dz7Var3.x(E03, valueOf, dc7Var6.I, dc7Var6.J) : o2 != 2;
                Integer num3 = (Integer) dz7Var3.f.f(E03);
                if (num3 != null) {
                    z3 = true;
                    i = num3.intValue() + 1;
                } else {
                    z3 = true;
                    i = 1;
                }
                if (dz7Var3.O && !x3 && (num = (Integer) dz7Var3.r.f(E03)) != null && num.intValue() != 0) {
                    i = num.intValue();
                    x3 = z3;
                }
                if (x3 && !dc7Var6.K) {
                    if (!dz7Var3.getMessagesController().r2(E03)) {
                        if (dz7Var3.getMessagesController().z2(E03)) {
                            int i8 = dz7Var3.M - ((num3 == null || num3.intValue() <= 0) ? 0 : z3);
                            dz7Var3.M = i8;
                            dz7Var3.M = i8 + (i > 0 ? z3 : 0);
                        } else {
                            if (num3 != null) {
                                dz7Var3.M -= num3.intValue();
                            }
                            dz7Var3.M += i;
                        }
                    }
                    dz7Var3.f.k(E03, Integer.valueOf(i));
                }
                if (i7 != dz7Var3.M || z11) {
                    dz7Var3.b.clear();
                    if (z21.a) {
                        ug4.b("NotificationsController processNewMessages: added branch: " + dz7Var3.O);
                    }
                    dz7Var3.Z(dz7Var3.O);
                    nm.h3(new xy7(dz7Var3, dz7Var3.f.m(), b4));
                }
                dz7Var3.O = false;
                if (dz7Var3.V) {
                    dz7Var3.S(dz7Var3.t());
                }
            }
        }
        if (z11) {
            dz7Var3.d0();
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
            return;
        }
        return;
        try {
            dz7Var2.getAccountInstance().d();
            if (dz7Var2.o(dz7Var2.J, dz7Var2.K) != 2) {
                o0.b(new ry7(dz7Var2, (byte) 5));
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        if (z21.a) {
        }
        sharedPreferences2 = sharedPreferences;
        dz7Var = dz7Var2;
        sharedPreferences3 = sharedPreferences2;
        z8 = z5;
        i4 = i2 + 1;
        dz7Var2 = dz7Var;
        d = sharedPreferences3;
        arrayList3 = arrayList;
    }

    public final void E(long j, String str) {
        if (getUserConfig().o()) {
            if (apa.M0 || this.currentAccount == t9f.w0) {
                try {
                    String str2 = "wallet_tonconnect_" + this.currentAccount;
                    if (Build.VERSION.SDK_INT >= 26) {
                        NotificationManager notificationManager = q0;
                        ml.g();
                        notificationManager.createNotificationChannel(new NotificationChannel(str2, "TON Connect", 3));
                    }
                    String M0 = (TextUtils.isEmpty(str) || (nm.r2(false) || apa.A || !getAccountInstance().d().getBoolean("EnablePreviewAll", true))) ? fj6.M0(2131747458, null) : fj6.a0(null, null, 2131747457, str);
                    Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse("tg://resolve?domain=sendgrams"));
                    intent.putExtra("currentAccount", this.currentAccount);
                    intent.addFlags(67108864);
                    PendingIntent activity = PendingIntent.getActivity(a.b, this.currentAccount, intent, 201326592);
                    rx7 rx7Var = new rx7(a.b, str2);
                    rx7Var.F.icon = R.drawable.notification;
                    rx7Var.e = rx7.c(fj6.M0(R.string.AppName, null));
                    rx7Var.f = rx7.c(M0);
                    mx7 mx7Var = new mx7((byte) 0);
                    mx7Var.f = rx7.c(M0);
                    rx7Var.i(mx7Var);
                    rx7Var.u = "event";
                    rx7Var.x = 0;
                    rx7Var.F.when = j;
                    rx7Var.f(16, true);
                    rx7Var.g = activity;
                    p0.e("wallet_tonconnect", this.currentAccount, rx7Var.b());
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    public final void G(long j, long j2, boolean z) {
        int i = this.currentAccount;
        if (z) {
            n(i).H(j, ConnectionsManager.DEFAULT_DATACENTER_ID, j2);
            return;
        }
        boolean x = n(i).x(j, null, false, false);
        boolean z2 = j2 != 0;
        SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
        if (!x || z2) {
            edit.putInt("notify2_" + p(j, j2, false), 0);
        } else {
            edit.remove("notify2_" + p(j, j2, false));
        }
        if (j2 == 0) {
            getMessagesStorage().L1(j, 0L);
            g0c g0cVar = (g0c) getMessagesController().W.f(j);
            if (g0cVar != null) {
                g0cVar.notify_settings = new alc();
            }
        }
        edit.apply();
        c0(j, j2, true);
    }

    public final void H(long j, int i, long j2) {
        long j3 = 0;
        if (j != 0) {
            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).c4.edit();
            boolean z = j2 != 0;
            boolean x = n(this.currentAccount).x(j, null, false, false);
            String p = p(j, j2, false);
            if (i != Integer.MAX_VALUE) {
                edit.putInt("notify2_" + p, 3);
                edit.putInt("notifyuntil_" + p, getConnectionsManager().getCurrentTime() + i);
                j3 = (((long) i) << 32) | 1;
            } else if (x || z) {
                edit.putInt("notify2_" + p, 2);
                j3 = 1L;
            } else {
                edit.remove("notify2_" + p);
            }
            edit.apply();
            if (j2 == 0) {
                n(this.currentAccount).N(j);
                cn7.c0(this.currentAccount).L1(j, j3);
                g0c g0cVar = (g0c) mk7.w1(this.currentAccount).W.f(j);
                if (g0cVar != null) {
                    alc alcVar = new alc();
                    g0cVar.notify_settings = alcVar;
                    if (i != Integer.MAX_VALUE || x) {
                        alcVar.mute_until = i;
                    }
                }
            }
            n(this.currentAccount).c0(j, j2, true);
        }
    }

    public final Pair I(ArrayList arrayList, ArrayList arrayList2) {
        int i;
        String str;
        TLRPC.FileLocation fileLocation;
        ArrayList arrayList3 = this.H;
        int min = Math.min(3, arrayList3.size());
        boolean z = false;
        int i2 = 0;
        for (0; i < min; i + 1) {
            cz7 cz7Var = (cz7) arrayList3.get(i);
            HashMap hashMap = cz7Var.c;
            long j = cz7Var.a;
            i2 += hashMap.size();
            z |= cz7Var.d;
            k2d b2 = getMessagesController().b2(Long.valueOf(j));
            if (b2 == null && (b2 = getMessagesStorage().l0(j)) != null) {
                getMessagesController().n4(b2, true, false);
            }
            File file = null;
            if (b2 != null) {
                str = faf.r(b2);
                TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                if (userProfilePhoto != null && (fileLocation = userProfilePhoto.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                    pg4 fileLoader = getFileLoader();
                    TLRPC.FileLocation fileLocation2 = b2.photo.photo_small;
                    fileLoader.getClass();
                    File M = pg4.M(fileLocation2, null, true, true);
                    if (!M.exists()) {
                        if (b2.photo.photo_big != null) {
                            pg4 fileLoader2 = getFileLoader();
                            TLRPC.FileLocation fileLocation3 = b2.photo.photo_big;
                            fileLoader2.getClass();
                            M = pg4.M(fileLocation3, null, true, true);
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
                str = cz7Var.b;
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

    public final void J(LongSparseIntArray longSparseIntArray) {
        o0.b(new wy7(this, longSparseIntArray, new ArrayList(), (byte) 0));
    }

    public final void K(ArrayList arrayList, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        boolean z4;
        if (z21.a) {
            StringBuilder sb = new StringBuilder("NotificationsController: processNewMessages msgs.size()=");
            sb.append(Integer.valueOf(arrayList.size()));
            sb.append(" isLast=");
            z3 = z;
            sb.append(z3);
            sb.append(" isFcm=");
            z4 = z2;
            sb.append(z4);
            sb.append(")");
            ug4.b(sb.toString());
        } else {
            z3 = z;
            z4 = z2;
        }
        int i = 0;
        while (i < arrayList.size()) {
            dc7 dc7Var = (dc7) arrayList.get(i);
            if (dc7Var != null && dc7Var.k != null && !dc7Var.c4()) {
                aec aecVar = dc7Var.k.action;
                if (aecVar instanceof yec) {
                    yec yecVar = (yec) aecVar;
                    if (yecVar.active || yecVar.missed || getConnectionsManager().getCurrentTime() - dc7Var.k.date >= getMessagesController().f3 / 1000) {
                        VoIPGroupNotification.hide(a.b, this.currentAccount, dc7Var.j1());
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(dc7.E0(dc7Var.k)));
                        ArrayList<ukc> arrayList2 = yecVar.other_participants;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            ukc ukcVar = arrayList2.get(i2);
                            i2++;
                            hashSet.add(Long.valueOf(gj3.n(ukcVar)));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            long longValue = ((Long) it.next()).longValue();
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(gj3.r(this.currentAccount, longValue));
                        }
                        VoIPGroupNotification.request(a.b, this.currentAccount, dc7.E0(dc7Var.k), sb2.toString(), yecVar.call_id, dc7Var.j1(), yecVar.video);
                        arrayList.remove(i);
                        i--;
                    }
                }
            }
            i++;
        }
        if (!arrayList.isEmpty()) {
            o0.b(new ai7(this, arrayList, new ArrayList(0), z4, z3, countDownLatch, (byte) 2));
        } else if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final void L(LongSparseIntArray longSparseIntArray, long j, int i, int i2, boolean z) {
        o0.b(new hx6(this, longSparseIntArray, new ArrayList(0), j, i2, i, z));
    }

    public final void M(sp6 sp6Var, boolean z) {
        o0.b(new pj7((Object) this, (Object) sp6Var, z, (Object) new ArrayList(0), (byte) 5));
    }

    public final void N(long j) {
        L(null, j, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        longSparseIntArray.put(j, 0);
        J(longSparseIntArray);
    }

    public final String O(dc7 dc7Var) {
        String str;
        TLRPC.Message message = dc7Var.k;
        if (message == null || (str = message.message) == null || message.entities == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        if (dc7Var.L2) {
            return sb.toString();
        }
        for (int i = 0; i < dc7Var.k.entities.size(); i++) {
            if (dc7Var.k.entities.get(i) instanceof TLRPC.TL_messageEntitySpoiler) {
                TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = (TLRPC.TL_messageEntitySpoiler) dc7Var.k.entities.get(i);
                for (int i2 = 0; i2 < tL_messageEntitySpoiler.length; i2++) {
                    int i3 = tL_messageEntitySpoiler.offset + i2;
                    char[] cArr = this.l0;
                    sb.setCharAt(i3, cArr[i2 % cArr.length]);
                }
            }
        }
        return sb.toString();
    }

    public final void P(rx7 rx7Var, long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        ug4.b("resetNotificationSound");
        Uri uri2 = Settings.System.DEFAULT_RINGTONE_URI;
        if (uri2 == null || uri == null || TextUtils.equals(uri2.toString(), uri.toString())) {
            return;
        }
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        String uri3 = uri2.toString();
        String M0 = fj6.M0(2131751522, null);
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
            edit.putString("sound_" + p(j, j2, false), M0);
            edit.putString("sound_path_" + p(j, j2, false), uri3);
            i(j, j2);
        }
        edit.commit();
        rx7Var.y = e0(j, j2, str, jArr, i, uri2, i2, z, z2, z3, i3);
        p0.e(null, this.h0, rx7Var.b());
    }

    public final void Q(boolean z) {
        ry7 ry7Var = this.Y;
        try {
            if (z21.a) {
                ug4.b("delay notification start, onlineReason = " + z);
            }
            this.Z.acquire(10000L);
            js3 js3Var = o0;
            js3Var.a(ry7Var);
            js3Var.c(ry7Var, z ? 3000 : 1000);
        } catch (Exception e) {
            ug4.g(e, true);
            Z(this.O);
        }
    }

    public final void R() {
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
            ug4.g(e, true);
        }
    }

    public final void S(int i) {
        if (this.R != i) {
            ug4.b("setBadge " + i);
            this.R = i;
            try {
                if (uw7.c == null && !uw7.b) {
                    uw7.b();
                    uw7.b = true;
                }
                sw7 sw7Var = uw7.c;
                if (sw7Var != null) {
                    sw7Var.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void T(long j, int i, long j2) {
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        g0c g0cVar = (g0c) mk7.w1(t9f.w0).W.f(j);
        if (i == 4) {
            if (x(j, null, false, false)) {
                edit.remove("notify2_" + p(j, j2, false));
            } else {
                edit.putInt("notify2_" + p(j, j2, false), 0);
            }
            getMessagesStorage().L1(j, 0L);
            if (g0cVar != null) {
                g0cVar.notify_settings = new alc();
            }
        } else {
            int currentTime = ConnectionsManager.getInstance(t9f.w0).getCurrentTime();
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
                edit.putInt("notify2_" + p(j, j2, false), 2);
            } else {
                edit.putInt("notify2_" + p(j, j2, false), 3);
                edit.putInt("notifyuntil_" + p(j, j2, false), currentTime);
                j3 = 1 | (((long) currentTime) << 32);
            }
            n(t9f.w0).N(j);
            cn7.c0(t9f.w0).L1(j, j3);
            if (g0cVar != null) {
                alc alcVar = new alc();
                g0cVar.notify_settings = alcVar;
                alcVar.mute_until = currentTime;
            }
        }
        edit.commit();
        c0(j, j2, true);
    }

    public final void U(int i, int i2) {
        getAccountInstance().d().edit().putInt(k(i), i2).commit();
        b0(i);
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new rk7(messagesStorage, (byte) 14));
        g(i);
    }

    public final void V(int i) {
        o0.b(new xy7(this, i, (byte) 7));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(87:51|(2:53|(3:55|56|57)(4:58|(2:61|59)|62|63))(1:895)|64|65|(1:67)(3:890|(1:892)(1:894)|893)|68|(4:71|(2:73|74)(1:76)|75|69)|77|78|(5:80|(2:(1:83)(1:761)|84)(1:762)|(1:760)(2:90|(2:94|95))|759|95)(3:763|(3:(1:875)(1:772)|773|(13:775|(2:777|(1:779)(5:828|(1:830)|831|380|381))(2:832|(1:840)(2:836|(1:838)))|780|781|(1:783)(2:818|(1:820)(2:821|(1:823)(2:824|(1:826)(7:827|785|786|(1:817)(4:791|(4:793|(1:807)(2:797|(2:801|802))|806|802)(2:808|(2:810|(2:812|(1:814))))|803|(1:805))|816|803|(0)))))|784|785|786|(0)|817|816|803|(0))(9:841|(2:843|(1:845)(5:847|(1:849)|831|380|381))(9:850|(1:874)(1:854)|855|(1:873)(2:859|(1:861))|872|863|(2:865|(1:867))(1:871)|(1:869)|870)|846|786|(0)|817|816|803|(0)))(3:876|(5:878|(2:880|(1:882))(2:883|(2:885|(1:887)))|831|380|381)(1:889)|888)|57)|(1:758)(2:99|(1:101))|102|(3:104|(1:106)(1:756)|107)(1:757)|108|(3:110|(3:112|(1:114)(3:743|744|(3:746|(1:748)(1:750)|749)(1:751))|115)|754)(1:755)|(2:(1:741)(3:122|(1:124)(2:(2:737|738)|736)|125)|126)(1:742)|127|(5:700|(5:702|(4:705|(2:713|714)|715|703)|720|721|(4:723|(1:725)|726|727)(1:733))(1:734)|728|(1:730)(1:732)|731)(1:130)|131|(1:133)|134|(1:136)(1:690)|137|(1:689)(1:141)|142|143|(1:688)(3:146|(1:148)|(3:653|654|(59:658|659|660|(6:664|(1:666)(2:(2:678|679)|682)|667|668|669|670)|151|(1:652)(1:155)|(1:651)(1:158)|159|(1:650)|166|(1:649)(1:173)|174|(11:176|(1:178)(2:377|(4:379|380|381|57)(2:382|(1:(1:385)(1:386))(2:387|(1:389)(2:390|(1:395)(1:394)))))|179|(2:182|180)|183|184|(1:376)(1:187)|188|(1:190)|(1:192)(1:375)|193)(4:396|(5:398|(1:400)(3:404|(1:406)(2:634|(2:639|(1:641)(2:642|(1:646)))(1:638))|(3:408|(1:410)|411)(14:412|(1:414)|415|(2:630|(1:632)(1:633))(1:421)|422|423|(3:622|(1:(1:625)(2:626|(1:628)))|629)(1:427)|428|(2:(2:431|(1:(2:434|(1:436))(1:616))(2:617|(1:619)))(1:620)|615)(1:621)|(4:548|(1:614)(5:554|(1:613)(4:557|(1:561)|(1:612)(2:567|(1:571))|611)|(2:576|(2:578|(1:588))(2:589|(1:599)))|(1:601)(1:(2:606|607))|602)|610|602)(1:440)|441|(7:443|(1:544)(8:456|(1:543)(3:460|(9:525|526|527|528|529|530|531|532|533)(1:462)|463)|464|(1:466)(1:524)|467|468|(2:519|520)(3:470|(3:515|(1:517)|518)|472)|(7:474|(1:476)|477|(2:479|(1:481))|482|483|(2:488|(2:490|(3:492|(2:497|498)(1:494)|(1:496))(2:501|(2:503|(1:505)))))))|512|(3:514|483|(3:486|488|(0)))|482|483|(0))(2:545|(1:547))|506|(2:508|(3:510|511|403))))|401|402|403)|647|648)|194|195|(44:197|(1:199)(2:349|(1:351)(2:352|(43:354|(1:356)(1:(1:359))|357|201|(1:203)|204|(1:206)|207|(2:209|(1:211)(1:344))(2:345|(1:347)(1:348))|(1:213)|214|(4:216|(2:219|217)|220|221)(1:343)|222|(1:224)(1:342)|225|(1:341)(1:231)|232|233|234|235|(1:237)|(4:239|240|241|(1:243))(1:337)|244|(1:246)|(2:250|(20:252|(4:255|(2:256|(2:258|(2:261|262)(1:260))(1:331))|(1:264)(1:265)|253)|332|266|(1:268)|269|(2:(1:274)|(1:281))|282|(1:288)|289|(1:291)|(1:293)|294|(3:299|(4:301|(3:303|(4:305|(1:307)|308|309)(2:311|312)|310)|313|314)|315)|(1:330)(2:318|(2:322|(1:324)))|325|(1:327)|328|329|57))|333|(0)|269|(3:271|(0)|(2:276|281))|282|(3:284|286|288)|289|(0)|(0)|294|(4:296|299|(0)|315)|(0)|330|325|(0)|328|329|57)))|200|201|(0)|204|(0)|207|(0)(0)|(0)|214|(0)(0)|222|(0)(0)|225|(1:227)|341|232|233|234|235|(0)|(0)(0)|244|(0)|(3:248|250|(0))|333|(0)|269|(0)|282|(0)|289|(0)|(0)|294|(0)|(0)|330|325|(0)|328|329|57)|360|(4:362|(2:365|363)|366|367)(2:368|(1:370)(2:371|(1:373)(1:374)))|201|(0)|204|(0)|207|(0)(0)|(0)|214|(0)(0)|222|(0)(0)|225|(0)|341|232|233|234|235|(0)|(0)(0)|244|(0)|(0)|333|(0)|269|(0)|282|(0)|289|(0)|(0)|294|(0)|(0)|330|325|(0)|328|329|57)))|150|151|(1:153)|652|(0)|651|159|(1:161)|650|166|(1:169)|649|174|(0)(0)|194|195|(0)|360|(0)(0)|201|(0)|204|(0)|207|(0)(0)|(0)|214|(0)(0)|222|(0)(0)|225|(0)|341|232|233|234|235|(0)|(0)(0)|244|(0)|(0)|333|(0)|269|(0)|282|(0)|289|(0)|(0)|294|(0)|(0)|330|325|(0)|328|329|57) */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x138b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x138c, code lost:
    
        r4 = r73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:815:0x054f, code lost:
    
        if (r5.local_id != 0) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:839:0x03f5, code lost:
    
        if (r0.local_id != 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:862:0x04ba, code lost:
    
        if (r7.local_id != 0) goto L179;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x08f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x091c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x110c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x11aa  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x11cc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x1226  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x127f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x12a3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x1300  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x132e  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x1361 A[Catch: Exception -> 0x138b, TRY_LEAVE, TryCatch #2 {Exception -> 0x138b, blocks: (B:235:0x1343, B:237:0x1361), top: B:234:0x1343 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x1369  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x1393  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x139c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x13a6  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x13f3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x1435  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x143b  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x145a  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x146f  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x1474  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x1481  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x148e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x14ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x1535  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x1376  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x1307  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x12ca  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x125b  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x1155  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x117b  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0ae5  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0eee  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0f1a  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0f75  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0fec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0ffc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x1092  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0fe2  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0efb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0ef2  */
    /* JADX WARN: Removed duplicated region for block: B:788:0x04f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:805:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:900:0x15a3  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x160c  */
    /* JADX WARN: Removed duplicated region for block: B:922:0x166d  */
    /* JADX WARN: Removed duplicated region for block: B:948:0x15e2  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x01b7 A[EDGE_INSN: B:954:0x01b7->B:898:0x01b7 BREAK  A[LOOP:2: B:48:0x01a9->B:57:0x1587], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:955:0x0174  */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v111 */
    /* JADX WARN: Type inference failed for: r8v112, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v113 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(rx7 rx7Var, String str, long j, long j2, String str2, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        boolean z4;
        sp6 sp6Var;
        boolean z5;
        long e;
        boolean z6;
        sp6 sp6Var2;
        int size;
        ArrayList arrayList;
        boolean z7;
        sp6 sp6Var3;
        ArrayList arrayList2;
        String str3;
        int i4;
        int size2;
        int i5;
        sp6 sp6Var4;
        boolean z8;
        int i6;
        boolean z9;
        Notification notification;
        long j3;
        long j4;
        sp6 sp6Var5;
        int j1;
        dc7 dc7Var;
        ArrayList arrayList3;
        int i7;
        Integer num;
        int i8;
        sp6 sp6Var6;
        Notification notification2;
        Integer num2;
        int i9;
        int i10;
        bz7 bz7Var;
        long j5;
        String str4;
        String str5;
        k2d k2dVar;
        k2d k2dVar2;
        String L0;
        TLRPC.FileLocation fileLocation;
        bxb bxbVar;
        boolean z10;
        boolean z11;
        boolean z12;
        SharedPreferences sharedPreferences;
        sp6 sp6Var7;
        ArrayList arrayList4;
        long j6;
        bxb O0;
        TLRPC.FileLocation fileLocation2;
        String str6;
        k2d k2dVar3;
        int i11;
        k2d k2dVar4;
        int i12;
        TLRPC.FileLocation fileLocation3;
        TLRPC.FileLocation fileLocation4;
        TLRPC.FileLocation fileLocation5;
        TLRPC.FileLocation fileLocation6;
        String r;
        k2d k2dVar5;
        TLRPC.FileLocation fileLocation7;
        String L02;
        Notification notification3;
        int i13;
        String str7;
        TLRPC.FileLocation fileLocation8;
        int i14;
        Bitmap bitmap;
        File file;
        String str8;
        String str9;
        Bitmap bitmap2;
        String str10;
        k2d k2dVar6;
        bxb bxbVar2;
        ?? r4;
        boolean z13;
        String Z;
        int i15;
        gx7 b;
        gx7 gx7Var;
        long j7;
        zx7 zx7Var;
        int i16;
        dc7 dc7Var2;
        StringBuilder sb;
        bz7 bz7Var2;
        long j8;
        String str11;
        int i17;
        Bitmap bitmap3;
        String str12;
        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList5;
        int i18;
        String[] strArr;
        boolean[] zArr;
        long j9;
        String str13;
        String str14;
        StringBuilder sb2;
        long j10;
        long j11;
        IconCompat iconCompat;
        char c;
        int i19;
        int i20;
        int i21;
        File file2;
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation9;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.FileLocation fileLocation10;
        TLRPC.UserProfilePhoto userProfilePhoto2;
        TLRPC.FileLocation fileLocation11;
        bz7 bz7Var3;
        sp6 sp6Var8;
        dc7 dc7Var3;
        ArrayList arrayList6;
        char c2;
        ArrayList arrayList7;
        Uri uri2;
        File file3;
        File file4;
        Uri c3;
        File file5;
        long j12;
        long j13;
        Bitmap bitmap4;
        gx7 gx7Var2;
        String str15;
        dc7 dc7Var4;
        long j14;
        dc7 dc7Var5;
        TL_keyboard.KeyboardInlineButton keyboardInlineButton;
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy;
        long j15;
        k2d k2dVar7;
        int size3;
        int i22;
        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList8;
        TLRPC.Message message;
        TLRPC.ReplyMarkup replyMarkup;
        ArrayList arrayList9;
        boolean z14;
        ?? r8;
        String G;
        TLRPC.UserProfilePhoto userProfilePhoto3;
        TLRPC.FileLocation fileLocation12;
        IconCompat iconCompat2;
        IconCompat iconCompat3;
        int i23;
        Bitmap bitmap5;
        String G2;
        TLRPC.UserProfilePhoto userProfilePhoto4;
        TLRPC.FileLocation fileLocation13;
        dz7 dz7Var = this;
        ug4.b("showExtraNotifications pushMessages.size()=" + dz7Var.a.size());
        if (Build.VERSION.SDK_INT >= 26) {
            z4 = z3;
            rx7Var.y = dz7Var.e0(j, j2, str2, jArr, i, uri, i2, z, z2, z4, i3);
        } else {
            z4 = z3;
        }
        rx7Var.f(8, z4);
        Notification b2 = rx7Var.b();
        SharedPreferences d = dz7Var.getAccountInstance().d();
        ArrayList arrayList10 = new ArrayList();
        if (!dz7Var.H.isEmpty()) {
            arrayList10.add(new bz7(0L, 0L, true));
        }
        sp6 sp6Var9 = new sp6();
        int i24 = 0;
        for (int i25 = 0; i25 < dz7Var.a.size(); i25++) {
            dc7 dc7Var6 = (dc7) dz7Var.a.get(i25);
            long D0 = dc7Var6.D0();
            long i26 = dc7.i2(dz7Var.currentAccount, dc7Var6.k, dz7Var.getMessagesController().A2(dc7Var6));
            int i27 = d.getInt("dismissDate" + D0, 0);
            if (dc7Var6.K || dc7Var6.k.date > i27) {
                ArrayList arrayList11 = (ArrayList) sp6Var9.f(D0);
                if (arrayList11 == null) {
                    arrayList11 = zt6.s(sp6Var9, D0);
                    ug4.b("showExtraNotifications: sortedDialogs += " + D0);
                    arrayList10.add(new bz7(D0, i26, false));
                }
                arrayList11.add(dc7Var6);
            } else {
                StringBuilder o = nu8.o(D0, "showExtraNotifications: dialog ", " is skipped, message date (");
                o.append(dc7Var6.k.date);
                o.append(" <= ");
                o.append(i27);
                o.append(")");
                ug4.b(o.toString());
            }
        }
        sp6 sp6Var10 = new sp6();
        int i28 = 0;
        while (true) {
            int m = dz7Var.h.m();
            sp6Var = dz7Var.h;
            if (i28 >= m) {
                break;
            }
            sp6Var10.k(sp6Var.j(i28), (Integer) dz7Var.h.n(i28));
            i28++;
        }
        sp6Var.b();
        ArrayList arrayList12 = new ArrayList();
        int i29 = Build.VERSION.SDK_INT;
        if (i29 > 27) {
            if (arrayList10.size() <= (dz7Var.H.isEmpty() ? 1 : 2)) {
                z5 = false;
                if (z5 && i29 >= 26) {
                    c();
                }
                e = dz7Var.getUserConfig().e();
                z6 = !nm.q2() || apa.A;
                ug4.b("showExtraNotifications: passcode=" + (apa.q.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
                sp6Var2 = new sp6();
                size = arrayList10.size();
                arrayList = arrayList12;
                while (true) {
                    if (i24 >= size) {
                        break;
                    }
                    if (arrayList.size() >= 7) {
                        ug4.b("showExtraNotifications: break from holders, count over 7");
                        break;
                    }
                    bz7 bz7Var4 = (bz7) arrayList10.get(i24);
                    ArrayList arrayList13 = arrayList10;
                    if (bz7Var4.c) {
                        ArrayList arrayList14 = new ArrayList();
                        if (dz7Var.H.isEmpty()) {
                            StringBuilder sb3 = new StringBuilder("showExtraNotifications: [");
                            z8 = z6;
                            sb3.append(bz7Var4.a);
                            sb3.append("] continue; story but storyPushMessages is empty");
                            ug4.b(sb3.toString());
                            z9 = z5;
                            notification3 = b2;
                            sharedPreferences = d;
                            sp6Var5 = sp6Var9;
                            i8 = i24;
                            sp6Var6 = sp6Var10;
                            sp6Var7 = sp6Var2;
                            i6 = size;
                            j6 = e;
                            arrayList4 = arrayList;
                            i24 = i8 + 1;
                            arrayList = arrayList4;
                            arrayList10 = arrayList13;
                            z5 = z9;
                            z6 = z8;
                            size = i6;
                            sp6Var9 = sp6Var5;
                            sp6Var10 = sp6Var6;
                            d = sharedPreferences;
                            e = j6;
                            b2 = notification3;
                            sp6Var2 = sp6Var7;
                        } else {
                            z8 = z6;
                            i6 = size;
                            long j16 = ((cz7) dz7Var.H.get(0)).a;
                            int i30 = 0;
                            for (Iterator it = ((cz7) dz7Var.H.get(0)).c.keySet().iterator(); it.hasNext(); it = it) {
                                i30 = Math.max(i30, ((Integer) it.next()).intValue());
                            }
                            z9 = z5;
                            arrayList3 = arrayList14;
                            sp6Var5 = sp6Var9;
                            j1 = i30;
                            j3 = j16;
                            j4 = 0;
                            notification = b2;
                            dc7Var = null;
                        }
                    } else {
                        z8 = z6;
                        i6 = size;
                        long j17 = bz7Var4.a;
                        z9 = z5;
                        notification = b2;
                        long j18 = bz7Var4.b;
                        ArrayList arrayList15 = (ArrayList) sp6Var9.f(j17);
                        j3 = j17;
                        j4 = j18;
                        sp6Var5 = sp6Var9;
                        j1 = ((dc7) arrayList15.get(0)).j1();
                        dc7Var = (dc7) arrayList15.get(0);
                        arrayList3 = arrayList15;
                    }
                    long j19 = e;
                    Integer num3 = (Integer) sp6Var10.f(bz7Var4.a);
                    if (bz7Var4.c) {
                        num = 2147483646;
                        i7 = 32;
                    } else {
                        i7 = 32;
                        long j20 = bz7Var4.a;
                        if (num3 == null) {
                            num3 = Integer.valueOf(((int) j20) + ((int) (j20 >> 32)));
                        } else {
                            sp6Var10.l(j20);
                        }
                        num = num3;
                    }
                    i8 = i24;
                    int i31 = 0;
                    for (int i32 = 0; i32 < arrayList3.size(); i32++) {
                        if (i31 < ((dc7) arrayList3.get(i32)).k.date) {
                            i31 = ((dc7) arrayList3.get(i32)).k.date;
                        }
                    }
                    if (bz7Var4.c) {
                        sp6Var6 = sp6Var10;
                        k2d b22 = dz7Var.getMessagesController().b2(Long.valueOf(j3));
                        notification2 = notification;
                        if (dz7Var.H.size() == 1) {
                            G2 = b22 != null ? faf.j(b22) : ((cz7) dz7Var.H.get(0)).b;
                            num2 = num;
                        } else {
                            num2 = num;
                            G2 = fj6.G(dz7Var.H.size(), "Stories", new Object[0]);
                        }
                        if (b22 == null || (userProfilePhoto4 = b22.photo) == null || (fileLocation13 = userProfilePhoto4.photo_small) == null) {
                            i9 = i31;
                        } else {
                            i9 = i31;
                            if (fileLocation13.volume_id != 0 && fileLocation13.local_id != 0) {
                                i10 = j1;
                                bz7Var = bz7Var4;
                                j5 = j3;
                                z10 = false;
                                z11 = false;
                                z12 = false;
                                str4 = "showExtraNotifications: [";
                                str5 = "Stories";
                                fileLocation = fileLocation13;
                                k2dVar2 = b22;
                                L0 = G2;
                                bxbVar = null;
                            }
                        }
                        i10 = j1;
                        bz7Var = bz7Var4;
                        j5 = j3;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        str4 = "showExtraNotifications: [";
                        str5 = "Stories";
                        fileLocation = null;
                        k2dVar2 = b22;
                        L0 = G2;
                        bxbVar = null;
                    } else {
                        sp6Var6 = sp6Var10;
                        notification2 = notification;
                        num2 = num;
                        i9 = i31;
                        if (gj3.B(j3)) {
                            i10 = j1;
                            bz7Var = bz7Var4;
                            j5 = j3;
                            str4 = "showExtraNotifications: [";
                            str5 = "Stories";
                            if (j5 != r0) {
                                int h = gj3.h(j5);
                                TLRPC.EncryptedChat c1 = dz7Var.getMessagesController().c1(Integer.valueOf(h));
                                if (c1 != null) {
                                    k2dVar = dz7Var.getMessagesController().b2(Long.valueOf(c1.user_id));
                                    if (k2dVar == null) {
                                        if (z21.a) {
                                            ug4.l("not found secret chat user to show dialog notification " + c1.user_id);
                                        }
                                    }
                                } else if (z21.a) {
                                    ug4.l("not found secret chat to show dialog notification " + h);
                                }
                                sharedPreferences = d;
                                sp6Var7 = sp6Var2;
                                arrayList4 = arrayList;
                                j6 = j19;
                                notification3 = notification2;
                            } else {
                                k2dVar = null;
                            }
                            k2dVar2 = k2dVar;
                            L0 = fj6.L0(2131745222);
                            fileLocation = null;
                            bxbVar = null;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                        } else {
                            boolean z15 = (dc7Var == null || dc7Var.I || dc7Var.J || j3 == 777000) ? false : true;
                            if (gj3.D(j3)) {
                                k2d b23 = dz7Var.getMessagesController().b2(Long.valueOf(j3));
                                if (b23 != null) {
                                    j5 = j3;
                                    r = faf.r(b23);
                                    z10 = z15;
                                    TLRPC.UserProfilePhoto userProfilePhoto5 = b23.photo;
                                    if (userProfilePhoto5 == null || (fileLocation7 = userProfilePhoto5.photo_small) == null) {
                                        str5 = "Stories";
                                        k2dVar5 = b23;
                                    } else {
                                        str5 = "Stories";
                                        k2dVar5 = b23;
                                        if (fileLocation7.volume_id != 0) {
                                        }
                                    }
                                } else if (dc7Var.w3()) {
                                    r = dc7Var.b;
                                    k2dVar5 = b23;
                                    j5 = j3;
                                    z10 = z15;
                                    str5 = "Stories";
                                } else {
                                    if (z21.a) {
                                        ug4.l("not found user to show dialog notification " + j3);
                                    }
                                    sharedPreferences = d;
                                    sp6Var7 = sp6Var2;
                                    arrayList4 = arrayList;
                                    j6 = j19;
                                    notification3 = notification2;
                                }
                                fileLocation7 = null;
                                if (j5 == 489001) {
                                    L02 = fj6.L0(2131753076);
                                } else if (j5 == 489000) {
                                    L02 = fj6.L0(2131743031);
                                } else if (faf.A(j5)) {
                                    L02 = fj6.L0(2131745795);
                                } else if (j5 == j19) {
                                    L02 = fj6.L0(2131748133);
                                } else {
                                    fileLocation2 = fileLocation7;
                                    i10 = j1;
                                    bz7Var = bz7Var4;
                                    str6 = r;
                                    O0 = null;
                                    z12 = false;
                                    str4 = "showExtraNotifications: [";
                                    k2dVar3 = k2dVar5;
                                    z11 = false;
                                    i11 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                    if (i11 == 0 || dc7Var == null || dc7Var.a1() == null) {
                                        k2dVar4 = k2dVar3;
                                        i12 = i11;
                                        fileLocation3 = fileLocation2;
                                    } else {
                                        Long a1 = dc7Var.a1();
                                        k2dVar4 = k2dVar3;
                                        i12 = i11;
                                        long longValue = a1.longValue();
                                        if (gj3.D(longValue)) {
                                            TLRPC.UserProfilePhoto userProfilePhoto6 = dz7Var.getMessagesController().b2(a1).photo;
                                            if (userProfilePhoto6 == null || (fileLocation6 = userProfilePhoto6.photo_small) == null) {
                                                fileLocation4 = fileLocation2;
                                            } else {
                                                fileLocation4 = fileLocation2;
                                                if (fileLocation6.volume_id != 0 && fileLocation6.local_id != 0) {
                                                    fileLocation5 = fileLocation6;
                                                    fileLocation = fileLocation5;
                                                }
                                            }
                                            fileLocation5 = fileLocation4;
                                            fileLocation = fileLocation5;
                                        } else {
                                            fileLocation3 = fileLocation2;
                                            TLRPC.ChatPhoto chatPhoto2 = dz7Var.getMessagesController().O0(Long.valueOf(-longValue)).photo;
                                            if (chatPhoto2 != null) {
                                                fileLocation = chatPhoto2.photo_small;
                                                if (fileLocation != null) {
                                                    if (fileLocation.volume_id != 0) {
                                                    }
                                                }
                                            }
                                        }
                                        String str16 = str6;
                                        bxbVar = O0;
                                        L0 = str16;
                                        k2dVar2 = k2dVar4;
                                        if (i12 == 0) {
                                            z10 = false;
                                        }
                                    }
                                    fileLocation = fileLocation3;
                                    String str162 = str6;
                                    bxbVar = O0;
                                    L0 = str162;
                                    k2dVar2 = k2dVar4;
                                    if (i12 == 0) {
                                    }
                                }
                                i10 = j1;
                                str6 = L02;
                                bz7Var = bz7Var4;
                                z12 = false;
                                fileLocation2 = fileLocation7;
                                str4 = "showExtraNotifications: [";
                                k2dVar3 = k2dVar5;
                                O0 = null;
                                z11 = false;
                                i11 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                if (i11 == 0) {
                                }
                                k2dVar4 = k2dVar3;
                                i12 = i11;
                                fileLocation3 = fileLocation2;
                                fileLocation = fileLocation3;
                                String str1622 = str6;
                                bxbVar = O0;
                                L0 = str1622;
                                k2dVar2 = k2dVar4;
                                if (i12 == 0) {
                                }
                            } else {
                                j5 = j3;
                                z10 = z15;
                                str5 = "Stories";
                                O0 = dz7Var.getMessagesController().O0(Long.valueOf(-j5));
                                if (O0 != null) {
                                    boolean z16 = O0.megagroup;
                                    boolean z17 = qe2.T(O0) && !O0.megagroup;
                                    String s = dz7Var.s(O0);
                                    z11 = z16;
                                    TLRPC.ChatPhoto chatPhoto3 = O0.photo;
                                    if (chatPhoto3 == null || (fileLocation2 = chatPhoto3.photo_small) == null) {
                                        z12 = z17;
                                        bz7Var = bz7Var4;
                                    } else {
                                        z12 = z17;
                                        bz7Var = bz7Var4;
                                        if (fileLocation2.volume_id != 0) {
                                        }
                                    }
                                    fileLocation2 = null;
                                    if (j4 != 0) {
                                        str4 = "showExtraNotifications: [";
                                        i10 = j1;
                                        TLRPC.TL_forumTopic g = dz7Var.getMessagesController().m4.g(O0.id, j4);
                                        if (g != null) {
                                            s = zt6.q(g.title, " in ", s, new StringBuilder());
                                        }
                                    } else {
                                        str4 = "showExtraNotifications: [";
                                        i10 = j1;
                                    }
                                    if (z10) {
                                        z10 = qe2.q(O0);
                                    }
                                    str6 = s;
                                } else if (dc7Var.w3()) {
                                    boolean N4 = dc7Var.N4();
                                    str6 = dc7Var.b;
                                    i10 = j1;
                                    z11 = N4;
                                    bz7Var = bz7Var4;
                                    z12 = dc7Var.f;
                                    fileLocation2 = null;
                                    z10 = false;
                                    str4 = "showExtraNotifications: [";
                                } else {
                                    if (z21.a) {
                                        ug4.l("not found chat to show dialog notification " + j5);
                                    }
                                    sharedPreferences = d;
                                    sp6Var7 = sp6Var2;
                                    arrayList4 = arrayList;
                                    j6 = j19;
                                    notification3 = notification2;
                                }
                                k2dVar3 = null;
                                i11 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                if (i11 == 0) {
                                }
                                k2dVar4 = k2dVar3;
                                i12 = i11;
                                fileLocation3 = fileLocation2;
                                fileLocation = fileLocation3;
                                String str16222 = str6;
                                bxbVar = O0;
                                L0 = str16222;
                                k2dVar2 = k2dVar4;
                                if (i12 == 0) {
                                }
                            }
                        }
                        i24 = i8 + 1;
                        arrayList = arrayList4;
                        arrayList10 = arrayList13;
                        z5 = z9;
                        z6 = z8;
                        size = i6;
                        sp6Var9 = sp6Var5;
                        sp6Var10 = sp6Var6;
                        d = sharedPreferences;
                        e = j6;
                        b2 = notification3;
                        sp6Var2 = sp6Var7;
                    }
                    if (dc7Var == null || !dc7Var.J) {
                        i13 = 2131747553;
                    } else {
                        i13 = 2131747553;
                        if (!d.getBoolean("EnableReactionsPreview", true)) {
                            L0 = fj6.L0(2131747553);
                            fileLocation = null;
                            z10 = false;
                        }
                    }
                    if (z8) {
                        str7 = gj3.y(j5) ? fj6.L0(i13) : fj6.L0(2131747550);
                        fileLocation8 = null;
                        z10 = false;
                    } else {
                        TLRPC.FileLocation fileLocation14 = fileLocation;
                        str7 = L0;
                        fileLocation8 = fileLocation14;
                    }
                    if (fileLocation8 != null) {
                        dz7Var.getFileLoader().getClass();
                        i14 = 2131747550;
                        file = pg4.N(fileLocation8, true);
                        if (Build.VERSION.SDK_INT < 28) {
                            BitmapDrawable y = zt5.z().y(fileLocation8);
                            if (y != null) {
                                bitmap5 = y.getBitmap();
                            } else {
                                try {
                                    if (file.exists()) {
                                        float M = 160.0f / nm.M(50.0f);
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inSampleSize = M < 1.0f ? 1 : (int) M;
                                        bitmap5 = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                                    } else {
                                        bitmap5 = null;
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                            bitmap = bitmap5;
                        }
                        bitmap = null;
                    } else {
                        i14 = 2131747550;
                        bitmap = null;
                        file = null;
                    }
                    if (bxbVar != null) {
                        if (file == null || !file.exists() || (i23 = Build.VERSION.SDK_INT) < 28) {
                            str9 = str4;
                            iconCompat3 = null;
                        } else {
                            if (j5 == 489001) {
                                iconCompat3 = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                            } else {
                                if (i23 >= 28) {
                                    try {
                                        iconCompat3 = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), new vy7()));
                                    } catch (Throwable unused2) {
                                    }
                                }
                                iconCompat3 = null;
                            }
                            str9 = str4;
                        }
                        long j21 = -bxbVar.id;
                        sharedPreferences = d;
                        gh8 gh8Var = new gh8();
                        gh8Var.a = str7;
                        gh8Var.b = iconCompat3;
                        str8 = str7;
                        gh8Var.c = null;
                        gh8Var.d = null;
                        gh8Var.e = false;
                        gh8Var.f = false;
                        sp6Var2.k(j21, gh8Var);
                    } else {
                        sharedPreferences = d;
                        str8 = str7;
                        str9 = str4;
                    }
                    String str17 = "currentAccount";
                    if ((!z12 || z11) && z10 && !apa.A && j19 != j5 && !faf.A(j5) && mk7.w1(dz7Var.currentAccount).Q1(j5) <= 0) {
                        bitmap2 = bitmap;
                        Intent intent = new Intent(a.b, (Class<?>) WearReplyReceiver.class);
                        intent.putExtra("dialog_id", j5);
                        int i33 = i10;
                        intent.putExtra("max_id", i33);
                        intent.putExtra("topic_id", j4);
                        intent.putExtra("currentAccount", dz7Var.currentAccount);
                        if (arrayList3.isEmpty()) {
                            str10 = "max_id";
                            k2dVar6 = k2dVar2;
                            bxbVar2 = bxbVar;
                        } else {
                            ArrayList arrayList16 = new ArrayList();
                            k2dVar6 = k2dVar2;
                            bxbVar2 = bxbVar;
                            for (int i34 = 0; i34 < arrayList3.size(); i34++) {
                                dc7 dc7Var7 = (dc7) arrayList3.get(i34);
                                if (dc7Var7 != null && dc7Var7.d5() && dc7Var7.f3() && !dc7Var7.b4()) {
                                    arrayList16.add(Integer.valueOf(dc7Var7.j1()));
                                }
                            }
                            if (arrayList16.isEmpty()) {
                                str10 = "max_id";
                            } else {
                                int size4 = arrayList16.size();
                                int[] iArr = new int[size4];
                                str10 = "max_id";
                                for (int i35 = 0; i35 < size4; i35++) {
                                    iArr[i35] = ((Integer) arrayList16.get(i35)).intValue();
                                }
                                intent.putExtra("voice_msg_ids", iArr);
                            }
                        }
                        PendingIntent broadcast = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                        qj9 qj9Var = new qj9(fj6.L0(2131745792), new Bundle(), new HashSet());
                        if (gj3.y(j5)) {
                            r4 = 1;
                            z13 = false;
                            Z = fj6.Z(2131745780, str8);
                        } else {
                            r4 = 1;
                            z13 = false;
                            Z = fj6.Z(2131745773, str8);
                        }
                        i15 = i33;
                        fx7 fx7Var = new fx7(R.drawable.ic_reply_icon, broadcast, Z);
                        fx7Var.d = r4;
                        fx7Var.g = r4;
                        fx7Var.a(qj9Var);
                        fx7Var.h = z13;
                        b = fx7Var.b();
                    } else {
                        str10 = "max_id";
                        bitmap2 = bitmap;
                        k2dVar6 = k2dVar2;
                        i15 = i10;
                        bxbVar2 = bxbVar;
                        b = null;
                    }
                    Integer num4 = (Integer) dz7Var.f.f(j5);
                    if (num4 == null) {
                        num4 = 0;
                    }
                    bz7 bz7Var5 = bz7Var;
                    int size5 = bz7Var5.c ? dz7Var.H.size() : Math.max(num4.intValue(), arrayList3.size());
                    String format = (size5 <= 1 || Build.VERSION.SDK_INT >= 28) ? str8 : String.format("%1$s (%2$d)", str8, Integer.valueOf(size5));
                    gh8 gh8Var2 = (gh8) sp6Var2.f(j19);
                    int i36 = Build.VERSION.SDK_INT;
                    if (i36 < 28 || gh8Var2 != null) {
                        gx7Var = b;
                    } else {
                        gx7Var = b;
                        k2d b24 = dz7Var.getMessagesController().b2(Long.valueOf(j19));
                        if (b24 == null) {
                            b24 = dz7Var.getUserConfig().f();
                        }
                        if (b24 != null) {
                            try {
                                userProfilePhoto3 = b24.photo;
                            } catch (Throwable th) {
                                th = th;
                                j7 = j4;
                            }
                            if (userProfilePhoto3 != null && (fileLocation12 = userProfilePhoto3.photo_small) != null) {
                                j7 = j4;
                                try {
                                    if (fileLocation12.volume_id != 0 && fileLocation12.local_id != 0) {
                                        String L03 = fj6.L0(2131750383);
                                        pg4 fileLoader = dz7Var.getFileLoader();
                                        TLRPC.FileLocation fileLocation15 = b24.photo.photo_small;
                                        fileLoader.getClass();
                                        File N = pg4.N(fileLocation15, true);
                                        if (dz7Var.getUserConfig().e() == 489001) {
                                            iconCompat2 = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                        } else {
                                            if (N != null && i36 >= 28) {
                                                try {
                                                    iconCompat2 = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(N), new vy7()));
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            iconCompat2 = null;
                                        }
                                        gh8 gh8Var3 = new gh8();
                                        gh8Var3.a = L03;
                                        gh8Var3.b = iconCompat2;
                                        gh8Var3.c = null;
                                        gh8Var3.d = null;
                                        gh8Var3.e = false;
                                        gh8Var3.f = false;
                                        try {
                                            sp6Var2.k(j19, gh8Var3);
                                            gh8Var2 = gh8Var3;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            gh8Var2 = gh8Var3;
                                            ug4.f(th);
                                            gh8 gh8Var4 = gh8Var2;
                                            if (gh8Var4 == null) {
                                            }
                                            i16 = Build.VERSION.SDK_INT;
                                            if (i16 >= 28) {
                                            }
                                            zx7Var.h = format;
                                            zx7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && gj3.y(j5)) || faf.A(j5));
                                            StringBuilder sb4 = new StringBuilder();
                                            String[] strArr2 = new String[1];
                                            boolean[] zArr2 = new boolean[1];
                                            if (bz7Var5.c) {
                                            }
                                            ArrayList arrayList17 = arrayList3;
                                            long j22 = j5;
                                            sp6 sp6Var11 = sp6Var2;
                                            Intent intent2 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                            intent2.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                            intent2.setFlags(67108864);
                                            intent2.addCategory("android.intent.category.LAUNCHER");
                                            dc7 dc7Var8 = dc7Var2;
                                            if (dc7Var2 != null) {
                                            }
                                            j12 = j22;
                                            if (bz7Var2.c) {
                                            }
                                            j13 = j8;
                                            nu8.r(j13, nu8.o(j12, "show extra notifications chatId ", " topicId "));
                                            if (j13 != 0) {
                                            }
                                            String str18 = str11;
                                            intent2.putExtra(str18, dz7Var.currentAccount);
                                            PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 1140850688);
                                            zzf zzfVar = new zzf((byte) 12);
                                            gx7 gx7Var3 = gx7Var;
                                            if (gx7Var != null) {
                                            }
                                            int i37 = i17;
                                            Intent intent3 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                            intent3.addFlags(i7);
                                            intent3.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                            intent3.putExtra("dialog_id", j12);
                                            int i38 = i15;
                                            intent3.putExtra(str10, i38);
                                            intent3.putExtra(str18, dz7Var.currentAccount);
                                            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList18 = arrayList5;
                                            bitmap4 = bitmap3;
                                            fx7 fx7Var2 = new fx7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent3, 167772160), fj6.L0(2131748287));
                                            fx7Var2.g = (byte) 2;
                                            fx7Var2.h = false;
                                            gx7 b3 = fx7Var2.b();
                                            if (gj3.B(j12)) {
                                            }
                                            if (str15 != null) {
                                            }
                                            long j23 = j6;
                                            zzfVar.e = zt6.n(j23, "tgaccount");
                                            if (bz7Var2.c) {
                                            }
                                            rx7 rx7Var2 = new rx7(a.b);
                                            rx7Var2.e(str12);
                                            rx7Var2.F.icon = R.drawable.notification;
                                            rx7Var2.d(sb.toString());
                                            rx7Var2.f(16, true);
                                            rx7Var2.i = bz7Var2.c ? dz7Var.H.size() : arrayList17.size();
                                            rx7Var2.w = -15618822;
                                            rx7Var2.r = false;
                                            rx7Var2.F.when = j14;
                                            rx7Var2.k = true;
                                            rx7Var2.i(zx7Var);
                                            rx7Var2.g = activity;
                                            zzfVar.i(rx7Var2);
                                            rx7Var2.s = String.valueOf(Long.MAX_VALUE - j14);
                                            rx7Var2.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                            rx7Var2.u = "msg";
                                            Intent intent4 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                            intent4.putExtra("messageDate", i9);
                                            intent4.putExtra("dialogId", j12);
                                            intent4.putExtra(str18, dz7Var.currentAccount);
                                            if (bz7Var2.c) {
                                            }
                                            if (dc7Var4 != null) {
                                            }
                                            rx7Var2.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent4, 167772160);
                                            if (z9) {
                                            }
                                            if (dc7Var5 != null) {
                                            }
                                            keyboardInlineButton = null;
                                            tL_inlineButtonTypeCopy = null;
                                            if (keyboardInlineButton != null) {
                                            }
                                            j15 = bz7Var2.a;
                                            if (j15 != 489000) {
                                            }
                                            if (arrayList13.size() == 1) {
                                            }
                                            if (gj3.B(j12)) {
                                            }
                                            if (bitmap4 != null) {
                                            }
                                            if (!nm.r2(false)) {
                                            }
                                            if (bxbVar2 == null) {
                                            }
                                            k2dVar7 = k2dVar6;
                                            boolean z18 = z9;
                                            Notification notification4 = notification2;
                                            if (Build.VERSION.SDK_INT >= 26) {
                                            }
                                            ug4.b("showExtraNotifications: holders.add " + j12);
                                            notification3 = notification4;
                                            z9 = z18;
                                            sp6Var7 = sp6Var11;
                                            long j24 = j12;
                                            az7 az7Var = new az7(dz7Var, num2.intValue(), j24, bz7Var2.c, str12, k2dVar7, bxbVar2, rx7Var2, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                            arrayList4 = arrayList;
                                            arrayList4.add(az7Var);
                                            dz7Var.h.k(j24, num2);
                                            i24 = i8 + 1;
                                            arrayList = arrayList4;
                                            arrayList10 = arrayList13;
                                            z5 = z9;
                                            z6 = z8;
                                            size = i6;
                                            sp6Var9 = sp6Var5;
                                            sp6Var10 = sp6Var6;
                                            d = sharedPreferences;
                                            e = j6;
                                            b2 = notification3;
                                            sp6Var2 = sp6Var7;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                gh8 gh8Var42 = gh8Var2;
                                zx7Var = (gh8Var42 == null && (dc7Var != null || !(dc7Var.k.action instanceof uec))) ? new zx7(gh8Var42) : new zx7();
                                i16 = Build.VERSION.SDK_INT;
                                if (i16 >= 28 || ((gj3.y(j5) && !z12) || faf.A(j5))) {
                                    zx7Var.h = format;
                                }
                                zx7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && gj3.y(j5)) || faf.A(j5));
                                StringBuilder sb42 = new StringBuilder();
                                String[] strArr22 = new String[1];
                                boolean[] zArr22 = new boolean[1];
                                if (bz7Var5.c) {
                                    ArrayList arrayList19 = new ArrayList();
                                    ArrayList arrayList20 = new ArrayList();
                                    Pair I = dz7Var.I(arrayList19, arrayList20);
                                    int intValue = ((Integer) I.first).intValue();
                                    boolean booleanValue = ((Boolean) I.second).booleanValue();
                                    if (booleanValue) {
                                        arrayList9 = arrayList20;
                                        j6 = j19;
                                        z14 = booleanValue;
                                        sb42.append(fj6.G(intValue, "StoryNotificationHidden", new Object[0]));
                                    } else {
                                        j6 = j19;
                                        arrayList9 = arrayList20;
                                        z14 = booleanValue;
                                        if (arrayList19.isEmpty()) {
                                            ug4.b(str9 + j5 + "] continue; story but names is empty");
                                            sp6Var7 = sp6Var2;
                                            arrayList4 = arrayList;
                                            notification3 = notification2;
                                            i24 = i8 + 1;
                                            arrayList = arrayList4;
                                            arrayList10 = arrayList13;
                                            z5 = z9;
                                            z6 = z8;
                                            size = i6;
                                            sp6Var9 = sp6Var5;
                                            sp6Var10 = sp6Var6;
                                            d = sharedPreferences;
                                            e = j6;
                                            b2 = notification3;
                                            sp6Var2 = sp6Var7;
                                        } else if (arrayList19.size() == 1) {
                                            if (intValue == 1) {
                                                sb42.append(fj6.N0("StoryNotificationSingle"));
                                            } else {
                                                sb42.append(fj6.G(intValue, "StoryNotification1", arrayList19.get(0)));
                                            }
                                        } else if (arrayList19.size() == 2) {
                                            sb42.append(fj6.Z(2131744018, arrayList19.get(0), arrayList19.get(1)));
                                        } else if (arrayList19.size() == 3 && dz7Var.H.size() == 3) {
                                            sb42.append(fj6.Z(2131744017, e((String) arrayList19.get(0)), e((String) arrayList19.get(1)), e((String) arrayList19.get(2))));
                                        } else {
                                            sb42.append(fj6.G(dz7Var.H.size() - 2, "StoryNotification4", e((String) arrayList19.get(0)), e((String) arrayList19.get(1))));
                                        }
                                    }
                                    long j25 = Long.MAX_VALUE;
                                    for (int i39 = 0; i39 < dz7Var.H.size(); i39++) {
                                        j25 = Math.min(((cz7) dz7Var.H.get(i39)).e, j25);
                                    }
                                    zx7Var.i = Boolean.FALSE;
                                    if (arrayList19.size() != 1 || z14) {
                                        r8 = 0;
                                        G = fj6.G(intValue, str5, new Object[0]);
                                    } else {
                                        r8 = 0;
                                        G = (String) arrayList19.get(0);
                                    }
                                    gh8 gh8Var5 = new gh8();
                                    gh8Var5.a = G;
                                    gh8Var5.b = null;
                                    gh8Var5.c = null;
                                    gh8Var5.d = null;
                                    gh8Var5.e = r8;
                                    gh8Var5.f = r8;
                                    yx7 yx7Var = new yx7(sb42, j25, gh8Var5);
                                    ArrayList arrayList21 = zx7Var.e;
                                    arrayList21.add(yx7Var);
                                    if (arrayList21.size() > 25) {
                                        arrayList21.remove((int) r8);
                                    }
                                    bitmap3 = !z14 ? F(arrayList9) : null;
                                    dc7Var2 = dc7Var;
                                    sb = sb42;
                                    bz7Var2 = bz7Var5;
                                    j8 = j7;
                                    arrayList5 = null;
                                    str12 = G;
                                    str11 = "currentAccount";
                                    i17 = 0;
                                } else {
                                    j6 = j19;
                                    String str19 = str9;
                                    int size6 = arrayList3.size() - 1;
                                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList22 = null;
                                    int i40 = 0;
                                    while (size6 >= 0) {
                                        int i41 = size6;
                                        dc7 dc7Var9 = (dc7) arrayList3.get(size6);
                                        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList23 = arrayList22;
                                        ArrayList arrayList24 = arrayList3;
                                        dc7 dc7Var10 = dc7Var;
                                        long i210 = dc7.i2(dz7Var.currentAccount, dc7Var9.k, dz7Var.getMessagesController().A2(dc7Var9));
                                        if (j7 != i210) {
                                            StringBuilder o2 = nu8.o(j5, str19, "] continue; topic id is not equal: topicId=");
                                            o2.append(j7);
                                            o2.append(" messageTopicId=");
                                            o2.append(i210);
                                            o2.append("; selfId=");
                                            o2.append(dz7Var.getUserConfig().e());
                                            ug4.b(o2.toString());
                                            sb2 = sb42;
                                            bz7Var3 = bz7Var5;
                                            str13 = str19;
                                            strArr = strArr22;
                                            zArr = zArr22;
                                            j11 = j5;
                                            j10 = j7;
                                            str14 = str17;
                                            sp6Var8 = sp6Var2;
                                        } else {
                                            long j26 = j7;
                                            String q = dz7Var.q(dc7Var9, strArr22, zArr22);
                                            int i42 = (j5 > 489001L ? 1 : (j5 == 489001L ? 0 : -1));
                                            if (i42 == 0) {
                                                strArr22[0] = fj6.L0(2131753076);
                                                i18 = i42;
                                                strArr = strArr22;
                                                zArr = zArr22;
                                            } else if (j5 != 489000 || dc7Var9.a1() == null) {
                                                i18 = i42;
                                                strArr = strArr22;
                                                zArr = zArr22;
                                                if (j5 == j6) {
                                                    strArr[0] = str8;
                                                } else if (gj3.y(j5) && dc7Var9.k.from_scheduled) {
                                                    strArr[0] = fj6.L0(2131747494);
                                                }
                                            } else {
                                                i18 = i42;
                                                strArr = strArr22;
                                                zArr = zArr22;
                                                strArr[0] = dz7Var.getMessagesController().D1(dc7Var9.a1().longValue());
                                            }
                                            if (q == null) {
                                                if (z21.a) {
                                                    ug4.l("message text is null for " + dc7Var9.j1() + " did = " + dc7Var9.D0());
                                                }
                                                j10 = j26;
                                                sb2 = sb42;
                                                bz7Var3 = bz7Var5;
                                                str13 = str19;
                                                str14 = str17;
                                                sp6Var8 = sp6Var2;
                                                j11 = j5;
                                            } else {
                                                if (sb42.length() > 0) {
                                                    sb42.append("\n\n");
                                                }
                                                if (j5 != j6 && dc7Var9.k.from_scheduled && gj3.D(j5)) {
                                                    q = String.format("%1$s: %2$s", fj6.L0(2131747494), q);
                                                    sb42.append(q);
                                                } else {
                                                    String str20 = strArr[0];
                                                    if (str20 != null) {
                                                        sb42.append(String.format("%1$s: %2$s", str20, q));
                                                    } else {
                                                        sb42.append(q);
                                                    }
                                                }
                                                String str21 = q;
                                                int i43 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                                if (i43 != 0 || dc7Var9.a1() == null) {
                                                    if (!gj3.D(j5)) {
                                                        if (z12) {
                                                            j9 = -j5;
                                                        } else if (gj3.y(j5)) {
                                                            j9 = dc7Var9.Z1();
                                                        }
                                                    }
                                                    j9 = j5;
                                                } else {
                                                    j9 = dc7Var9.a1().longValue();
                                                }
                                                str13 = str19;
                                                str14 = str17;
                                                gh8 gh8Var6 = (gh8) sp6Var2.f(j9 + (j26 << 16));
                                                String str22 = strArr[0];
                                                sb2 = sb42;
                                                if (str22 == null) {
                                                    if (!z8) {
                                                        j10 = j26;
                                                    } else if (!gj3.y(j5)) {
                                                        j10 = j26;
                                                        if (Build.VERSION.SDK_INT > 27) {
                                                            str22 = fj6.L0(i14);
                                                        }
                                                    } else if (z12) {
                                                        j10 = j26;
                                                        if (Build.VERSION.SDK_INT > 27) {
                                                            str22 = fj6.L0(i13);
                                                        }
                                                    } else {
                                                        j10 = j26;
                                                        str22 = fj6.L0(2131747552);
                                                    }
                                                    str22 = "";
                                                } else {
                                                    j10 = j26;
                                                }
                                                if (gh8Var6 == null || !TextUtils.equals(gh8Var6.a, str22)) {
                                                    if (!zArr[0] || gj3.B(j5) || (i19 = Build.VERSION.SDK_INT) < 28) {
                                                        j11 = j5;
                                                    } else {
                                                        if (gj3.D(j5) || z12) {
                                                            i20 = i43;
                                                            i21 = i19;
                                                            j11 = j5;
                                                            file2 = file;
                                                        } else {
                                                            long Z1 = dc7Var9.Z1();
                                                            i20 = i43;
                                                            i21 = i19;
                                                            k2d b25 = dz7Var.getMessagesController().b2(Long.valueOf(Z1));
                                                            if (b25 == null && (b25 = dz7Var.getMessagesStorage().l0(Z1)) != null) {
                                                                dz7Var.getMessagesController().n4(b25, true, false);
                                                            }
                                                            if (b25 == null || (userProfilePhoto2 = b25.photo) == null || (fileLocation11 = userProfilePhoto2.photo_small) == null) {
                                                                j11 = j5;
                                                            } else {
                                                                j11 = j5;
                                                                if (fileLocation11.volume_id != 0 && fileLocation11.local_id != 0) {
                                                                    pg4 fileLoader2 = dz7Var.getFileLoader();
                                                                    TLRPC.FileLocation fileLocation16 = b25.photo.photo_small;
                                                                    fileLoader2.getClass();
                                                                    file2 = pg4.N(fileLocation16, true);
                                                                }
                                                            }
                                                            file2 = null;
                                                        }
                                                        if (file2 == null && i20 == 0 && dc7Var9.a1() != null) {
                                                            if (j9 >= 0) {
                                                                k2d b26 = dz7Var.getMessagesController().b2(Long.valueOf(j9));
                                                                if (b26 != null && (userProfilePhoto = b26.photo) != null && (fileLocation10 = userProfilePhoto.photo_small) != null && fileLocation10.volume_id != 0 && fileLocation10.local_id != 0) {
                                                                    pg4 fileLoader3 = dz7Var.getFileLoader();
                                                                    TLRPC.FileLocation fileLocation17 = b26.photo.photo_small;
                                                                    fileLoader3.getClass();
                                                                    file2 = pg4.N(fileLocation17, true);
                                                                }
                                                            } else {
                                                                bxb O02 = dz7Var.getMessagesController().O0(Long.valueOf(-j9));
                                                                if (O02 != null && (chatPhoto = O02.photo) != null && (fileLocation9 = chatPhoto.photo_small) != null && fileLocation9.volume_id != 0 && fileLocation9.local_id != 0) {
                                                                    pg4 fileLoader4 = dz7Var.getFileLoader();
                                                                    TLRPC.FileLocation fileLocation18 = O02.photo.photo_small;
                                                                    fileLoader4.getClass();
                                                                    file2 = pg4.N(fileLocation18, true);
                                                                }
                                                            }
                                                        }
                                                        if (i18 == 0) {
                                                            iconCompat = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                                        } else if (file2 != null && i21 >= 28) {
                                                            try {
                                                                iconCompat = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(file2), new vy7()));
                                                            } catch (Throwable unused4) {
                                                            }
                                                        }
                                                        gh8Var6 = new gh8();
                                                        gh8Var6.a = str22;
                                                        gh8Var6.b = iconCompat;
                                                        gh8Var6.c = null;
                                                        gh8Var6.d = null;
                                                        c = 0;
                                                        gh8Var6.e = false;
                                                        gh8Var6.f = false;
                                                        sp6Var2.k(j9, gh8Var6);
                                                    }
                                                    iconCompat = null;
                                                    gh8Var6 = new gh8();
                                                    gh8Var6.a = str22;
                                                    gh8Var6.b = iconCompat;
                                                    gh8Var6.c = null;
                                                    gh8Var6.d = null;
                                                    c = 0;
                                                    gh8Var6.e = false;
                                                    gh8Var6.f = false;
                                                    sp6Var2.k(j9, gh8Var6);
                                                } else {
                                                    j11 = j5;
                                                    c = 0;
                                                }
                                                if (gj3.B(j11)) {
                                                    bz7Var3 = bz7Var5;
                                                    sp6Var8 = sp6Var2;
                                                    dc7Var3 = dc7Var9;
                                                    yx7 yx7Var2 = new yx7(str21, dc7Var3.k.date * 1000, gh8Var6);
                                                    ArrayList arrayList25 = zx7Var.e;
                                                    arrayList25.add(yx7Var2);
                                                    if (arrayList25.size() > 25) {
                                                        arrayList25.remove(0);
                                                    }
                                                } else {
                                                    if (!zArr[c] || Build.VERSION.SDK_INT < 28 || ((ActivityManager) a.b.getSystemService("activity")).isLowRamDevice() || z8 || dc7Var9.y4() || !(dc7Var9.D == 1 || dc7Var9.G4())) {
                                                        bz7Var3 = bz7Var5;
                                                        sp6Var8 = sp6Var2;
                                                        dc7Var3 = dc7Var9;
                                                    } else {
                                                        pg4 fileLoader5 = dz7Var.getFileLoader();
                                                        TLRPC.Message message2 = dc7Var9.k;
                                                        fileLoader5.getClass();
                                                        File O = pg4.O(message2);
                                                        if (O.exists() && dc7Var9.E2()) {
                                                            file4 = new File(O.getParentFile(), O.getName() + ".blur.jpg");
                                                            if (file4.exists()) {
                                                                sp6Var8 = sp6Var2;
                                                                file5 = O;
                                                            } else {
                                                                try {
                                                                    Bitmap decodeFile = BitmapFactory.decodeFile(O.getAbsolutePath());
                                                                    Bitmap D = Utilities.D(decodeFile);
                                                                    decodeFile.recycle();
                                                                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(D, decodeFile.getWidth(), decodeFile.getHeight(), true);
                                                                    Utilities.stackBlurBitmap(createScaledBitmap, 5);
                                                                    D.recycle();
                                                                    Canvas canvas = new Canvas(createScaledBitmap);
                                                                    sp6Var8 = sp6Var2;
                                                                    try {
                                                                        dz7Var.j0.h(so2.p(-1, 82));
                                                                        file5 = O;
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        file5 = O;
                                                                        ug4.f(e);
                                                                        file3 = file5;
                                                                        bz7Var3 = bz7Var5;
                                                                        dc7Var3 = dc7Var9;
                                                                        yx7 yx7Var3 = new yx7(str21, dc7Var9.k.date * 1000, gh8Var6);
                                                                        String str23 = dc7Var3.G4() ? "image/webp" : "image/jpeg";
                                                                        if (file3.exists()) {
                                                                        }
                                                                        if (c3 != null) {
                                                                        }
                                                                        yx7 yx7Var4 = new yx7(str21, dc7Var3.k.date * 1000, gh8Var6);
                                                                        arrayList6 = zx7Var.e;
                                                                        arrayList6.add(yx7Var4);
                                                                        if (arrayList6.size() > 25) {
                                                                        }
                                                                        c2 = 0;
                                                                        if (zArr[c2]) {
                                                                        }
                                                                        if (j11 == 777000) {
                                                                        }
                                                                        arrayList22 = arrayList23;
                                                                        size6 = i41 - 1;
                                                                        bz7Var5 = bz7Var3;
                                                                        str17 = str14;
                                                                        sp6Var2 = sp6Var8;
                                                                        arrayList3 = arrayList24;
                                                                        dc7Var = dc7Var10;
                                                                        str19 = str13;
                                                                        strArr22 = strArr;
                                                                        zArr22 = zArr;
                                                                        sb42 = sb2;
                                                                        j7 = j10;
                                                                        j5 = j11;
                                                                    }
                                                                    try {
                                                                        dz7Var.j0.setBounds(0, 0, createScaledBitmap.getWidth(), createScaledBitmap.getHeight());
                                                                        dz7Var.j0.draw(canvas);
                                                                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                                                        fileOutputStream.close();
                                                                        createScaledBitmap.recycle();
                                                                        file3 = file4;
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                        ug4.f(e);
                                                                        file3 = file5;
                                                                        bz7Var3 = bz7Var5;
                                                                        dc7Var3 = dc7Var9;
                                                                        yx7 yx7Var32 = new yx7(str21, dc7Var9.k.date * 1000, gh8Var6);
                                                                        String str232 = dc7Var3.G4() ? "image/webp" : "image/jpeg";
                                                                        if (file3.exists()) {
                                                                        }
                                                                        if (c3 != null) {
                                                                        }
                                                                        yx7 yx7Var42 = new yx7(str21, dc7Var3.k.date * 1000, gh8Var6);
                                                                        arrayList6 = zx7Var.e;
                                                                        arrayList6.add(yx7Var42);
                                                                        if (arrayList6.size() > 25) {
                                                                        }
                                                                        c2 = 0;
                                                                        if (zArr[c2]) {
                                                                        }
                                                                        if (j11 == 777000) {
                                                                        }
                                                                        arrayList22 = arrayList23;
                                                                        size6 = i41 - 1;
                                                                        bz7Var5 = bz7Var3;
                                                                        str17 = str14;
                                                                        sp6Var2 = sp6Var8;
                                                                        arrayList3 = arrayList24;
                                                                        dc7Var = dc7Var10;
                                                                        str19 = str13;
                                                                        strArr22 = strArr;
                                                                        zArr22 = zArr;
                                                                        sb42 = sb2;
                                                                        j7 = j10;
                                                                        j5 = j11;
                                                                    }
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    sp6Var8 = sp6Var2;
                                                                }
                                                            }
                                                            file3 = file5;
                                                        } else {
                                                            sp6Var8 = sp6Var2;
                                                            file3 = O;
                                                            file4 = null;
                                                        }
                                                        bz7Var3 = bz7Var5;
                                                        dc7Var3 = dc7Var9;
                                                        yx7 yx7Var322 = new yx7(str21, dc7Var9.k.date * 1000, gh8Var6);
                                                        String str2322 = dc7Var3.G4() ? "image/webp" : "image/jpeg";
                                                        if (file3.exists()) {
                                                            try {
                                                                Context context = a.b;
                                                                StringBuilder sb5 = new StringBuilder();
                                                                a.d();
                                                                sb5.append("org.telegram.messenger.beta");
                                                                sb5.append(".provider");
                                                                c3 = FileProvider.c(context, sb5.toString(), file3);
                                                            } catch (Exception e5) {
                                                                ug4.f(e5);
                                                            }
                                                        } else {
                                                            if (dz7Var.getFileLoader().V(file3.getName())) {
                                                                Uri.Builder scheme = new Uri.Builder().scheme("content");
                                                                String str24 = NotificationImageProvider.d;
                                                                if (str24 == null) {
                                                                    a.d();
                                                                    str24 = "org.telegram.messenger.beta.notification_image_provider";
                                                                    NotificationImageProvider.d = "org.telegram.messenger.beta.notification_image_provider";
                                                                }
                                                                c3 = scheme.authority(str24).appendPath("msg_media_raw").appendPath(dz7Var.currentAccount + "").appendPath(file3.getName()).appendQueryParameter("final_path", file3.getAbsolutePath()).build();
                                                            }
                                                            c3 = null;
                                                        }
                                                        if (c3 != null) {
                                                            yx7Var322.e = str2322;
                                                            yx7Var322.f = c3;
                                                            ArrayList arrayList26 = zx7Var.e;
                                                            arrayList26.add(yx7Var322);
                                                            if (arrayList26.size() > 25) {
                                                                arrayList26.remove(0);
                                                            }
                                                            a.b.grantUriPermission("com.android.systemui", c3, 1);
                                                            nm.i3(new lv7(c3, file4, (byte) 7), 20000L);
                                                            if (!TextUtils.isEmpty(dc7Var3.z)) {
                                                                yx7 yx7Var5 = new yx7(dc7Var3.z, dc7Var3.k.date * 1000, gh8Var6);
                                                                ArrayList arrayList27 = zx7Var.e;
                                                                arrayList27.add(yx7Var5);
                                                                if (arrayList27.size() > 25) {
                                                                    arrayList27.remove(0);
                                                                }
                                                            }
                                                            c2 = 0;
                                                            if (zArr[c2] && !z8 && dc7Var3.d5()) {
                                                                arrayList7 = zx7Var.e;
                                                                if (!arrayList7.isEmpty()) {
                                                                    pg4 fileLoader6 = dz7Var.getFileLoader();
                                                                    TLRPC.Message message3 = dc7Var3.k;
                                                                    fileLoader6.getClass();
                                                                    File O2 = pg4.O(message3);
                                                                    if (O2.exists()) {
                                                                        if (Build.VERSION.SDK_INT >= 24) {
                                                                            try {
                                                                                Context context2 = a.b;
                                                                                StringBuilder sb6 = new StringBuilder();
                                                                                a.d();
                                                                                sb6.append("org.telegram.messenger.beta");
                                                                                sb6.append(".provider");
                                                                                uri2 = FileProvider.c(context2, sb6.toString(), O2);
                                                                            } catch (Exception unused5) {
                                                                                uri2 = null;
                                                                            }
                                                                        } else {
                                                                            uri2 = Uri.fromFile(O2);
                                                                        }
                                                                        if (uri2 != null) {
                                                                            yx7 yx7Var6 = (yx7) h50.g(1, arrayList7);
                                                                            yx7Var6.e = "audio/ogg";
                                                                            yx7Var6.f = uri2;
                                                                        }
                                                                    } else if (dc7Var3.I0() != null) {
                                                                        String u = pg4.u(dc7Var3.I0());
                                                                        if (!dz7Var.s.contains(u)) {
                                                                            dz7Var.s.add(u);
                                                                            dz7Var.getFileLoader().a0(dc7Var3.I0(), dc7Var3, 3, 0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    yx7 yx7Var422 = new yx7(str21, dc7Var3.k.date * 1000, gh8Var6);
                                                    arrayList6 = zx7Var.e;
                                                    arrayList6.add(yx7Var422);
                                                    if (arrayList6.size() > 25) {
                                                        c2 = 0;
                                                        arrayList6.remove(0);
                                                        if (zArr[c2]) {
                                                            arrayList7 = zx7Var.e;
                                                            if (!arrayList7.isEmpty()) {
                                                            }
                                                        }
                                                    }
                                                    c2 = 0;
                                                    if (zArr[c2]) {
                                                    }
                                                }
                                                if (j11 == 777000) {
                                                    TLRPC.ReplyMarkup replyMarkup2 = dc7Var3.k.reply_markup;
                                                    if (replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) {
                                                        arrayList22 = ((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows;
                                                        i40 = dc7Var3.j1();
                                                        size6 = i41 - 1;
                                                        bz7Var5 = bz7Var3;
                                                        str17 = str14;
                                                        sp6Var2 = sp6Var8;
                                                        arrayList3 = arrayList24;
                                                        dc7Var = dc7Var10;
                                                        str19 = str13;
                                                        strArr22 = strArr;
                                                        zArr22 = zArr;
                                                        sb42 = sb2;
                                                        j7 = j10;
                                                        j5 = j11;
                                                    }
                                                }
                                            }
                                        }
                                        arrayList22 = arrayList23;
                                        size6 = i41 - 1;
                                        bz7Var5 = bz7Var3;
                                        str17 = str14;
                                        sp6Var2 = sp6Var8;
                                        arrayList3 = arrayList24;
                                        dc7Var = dc7Var10;
                                        str19 = str13;
                                        strArr22 = strArr;
                                        zArr22 = zArr;
                                        sb42 = sb2;
                                        j7 = j10;
                                        j5 = j11;
                                    }
                                    dc7Var2 = dc7Var;
                                    sb = sb42;
                                    bz7Var2 = bz7Var5;
                                    j8 = j7;
                                    str11 = str17;
                                    i17 = i40;
                                    bitmap3 = bitmap2;
                                    str12 = str8;
                                    arrayList5 = arrayList22;
                                }
                                ArrayList arrayList172 = arrayList3;
                                long j222 = j5;
                                sp6 sp6Var112 = sp6Var2;
                                Intent intent22 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                intent22.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                intent22.setFlags(67108864);
                                intent22.addCategory("android.intent.category.LAUNCHER");
                                dc7 dc7Var82 = dc7Var2;
                                if (dc7Var2 != null) {
                                    if (dc7Var82.O) {
                                        intent22.putExtra("oauth_url", dc7Var82.b);
                                    } else if (dc7Var82.J) {
                                        intent22.putExtra("storyId", Math.abs(dc7Var82.j1()));
                                    } else if (dc7Var82.N) {
                                        bz7 bz7Var6 = bz7Var2;
                                        j12 = j222;
                                        if (j222 < 0) {
                                            intent22.putExtra("chatId", -j12);
                                        } else if (j222 > 0) {
                                            intent22.putExtra("userId", j12);
                                        }
                                        intent22.putExtra("storyId", Math.abs(dc7Var82.j1()));
                                        bz7Var2 = bz7Var6;
                                        j13 = j8;
                                        nu8.r(j13, nu8.o(j12, "show extra notifications chatId ", " topicId "));
                                        if (j13 != 0) {
                                            intent22.putExtra("topicId", j13);
                                        }
                                        String str182 = str11;
                                        intent22.putExtra(str182, dz7Var.currentAccount);
                                        PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent22, 1140850688);
                                        zzf zzfVar2 = new zzf((byte) 12);
                                        gx7 gx7Var32 = gx7Var;
                                        if (gx7Var != null) {
                                            zzfVar2.a(gx7Var32);
                                        }
                                        int i372 = i17;
                                        Intent intent32 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                        intent32.addFlags(i7);
                                        intent32.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                        intent32.putExtra("dialog_id", j12);
                                        int i382 = i15;
                                        intent32.putExtra(str10, i382);
                                        intent32.putExtra(str182, dz7Var.currentAccount);
                                        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList182 = arrayList5;
                                        bitmap4 = bitmap3;
                                        fx7 fx7Var22 = new fx7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent32, 167772160), fj6.L0(2131748287));
                                        fx7Var22.g = (byte) 2;
                                        fx7Var22.h = false;
                                        gx7 b32 = fx7Var22.b();
                                        if (gj3.B(j12)) {
                                            gx7Var2 = gx7Var32;
                                            str15 = j12 != r0 ? "tgenc" + gj3.h(j12) + "_" + i382 : null;
                                        } else if (gj3.D(j12)) {
                                            str15 = "tguser" + j12 + "_" + i382;
                                            gx7Var2 = gx7Var32;
                                        } else {
                                            StringBuilder sb7 = new StringBuilder("tgchat");
                                            gx7Var2 = gx7Var32;
                                            sb7.append(-j12);
                                            sb7.append("_");
                                            sb7.append(i382);
                                            str15 = sb7.toString();
                                        }
                                        if (str15 != null) {
                                            zzfVar2.d = str15;
                                            zzf zzfVar3 = new zzf((byte) 12);
                                            zzfVar3.d = "summary_".concat(str15);
                                            zzfVar3.i(rx7Var);
                                        }
                                        long j232 = j6;
                                        zzfVar2.e = zt6.n(j232, "tgaccount");
                                        if (bz7Var2.c) {
                                            j6 = j232;
                                            j14 = Long.MAX_VALUE;
                                            int i44 = 0;
                                            while (i44 < dz7Var.H.size()) {
                                                j14 = Math.min(((cz7) dz7Var.H.get(i44)).e, j14);
                                                i44++;
                                                dc7Var82 = dc7Var82;
                                            }
                                            dc7Var4 = dc7Var82;
                                        } else {
                                            dc7Var4 = dc7Var82;
                                            j6 = j232;
                                            j14 = ((dc7) arrayList172.get(0)).k.date * 1000;
                                        }
                                        rx7 rx7Var22 = new rx7(a.b);
                                        rx7Var22.e(str12);
                                        rx7Var22.F.icon = R.drawable.notification;
                                        rx7Var22.d(sb.toString());
                                        rx7Var22.f(16, true);
                                        rx7Var22.i = bz7Var2.c ? dz7Var.H.size() : arrayList172.size();
                                        rx7Var22.w = -15618822;
                                        rx7Var22.r = false;
                                        rx7Var22.F.when = j14;
                                        rx7Var22.k = true;
                                        rx7Var22.i(zx7Var);
                                        rx7Var22.g = activity2;
                                        zzfVar2.i(rx7Var22);
                                        rx7Var22.s = String.valueOf(Long.MAX_VALUE - j14);
                                        rx7Var22.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                        rx7Var22.u = "msg";
                                        Intent intent42 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                        intent42.putExtra("messageDate", i9);
                                        intent42.putExtra("dialogId", j12);
                                        intent42.putExtra(str182, dz7Var.currentAccount);
                                        if (bz7Var2.c) {
                                            intent42.putExtra("story", true);
                                        }
                                        if (dc7Var4 != null) {
                                            dc7Var5 = dc7Var4;
                                            try {
                                                if (dc7Var5.J) {
                                                    intent42.putExtra("storyReaction", true);
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                ug4.f(e);
                                                if (z9) {
                                                }
                                                if (dc7Var5 != null) {
                                                }
                                                keyboardInlineButton = null;
                                                tL_inlineButtonTypeCopy = null;
                                                if (keyboardInlineButton != null) {
                                                }
                                                j15 = bz7Var2.a;
                                                if (j15 != 489000) {
                                                }
                                                if (arrayList13.size() == 1) {
                                                }
                                                if (gj3.B(j12)) {
                                                }
                                                if (bitmap4 != null) {
                                                }
                                                if (!nm.r2(false)) {
                                                }
                                                if (bxbVar2 == null) {
                                                }
                                                k2dVar7 = k2dVar6;
                                                boolean z182 = z9;
                                                Notification notification42 = notification2;
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                }
                                                ug4.b("showExtraNotifications: holders.add " + j12);
                                                notification3 = notification42;
                                                z9 = z182;
                                                sp6Var7 = sp6Var112;
                                                long j242 = j12;
                                                az7 az7Var2 = new az7(dz7Var, num2.intValue(), j242, bz7Var2.c, str12, k2dVar7, bxbVar2, rx7Var22, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                                arrayList4 = arrayList;
                                                arrayList4.add(az7Var2);
                                                dz7Var.h.k(j242, num2);
                                                i24 = i8 + 1;
                                                arrayList = arrayList4;
                                                arrayList10 = arrayList13;
                                                z5 = z9;
                                                z6 = z8;
                                                size = i6;
                                                sp6Var9 = sp6Var5;
                                                sp6Var10 = sp6Var6;
                                                d = sharedPreferences;
                                                e = j6;
                                                b2 = notification3;
                                                sp6Var2 = sp6Var7;
                                            }
                                        } else {
                                            dc7Var5 = dc7Var4;
                                        }
                                        rx7Var22.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent42, 167772160);
                                        if (z9) {
                                            rx7Var22.q = dz7Var.i0;
                                            rx7Var22.C = true;
                                        }
                                        if (dc7Var5 != null && (message = dc7Var5.k) != null) {
                                            replyMarkup = message.reply_markup;
                                            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                                TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                                                tL_inlineButtonTypeCopy = null;
                                                TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = null;
                                                for (int i45 = 0; i45 < tL_replyInlineMarkup.rows.size(); i45++) {
                                                    int i46 = 0;
                                                    while (true) {
                                                        if (i46 >= tL_replyInlineMarkup.rows.get(i45).buttons.size()) {
                                                            break;
                                                        }
                                                        TL_keyboard.KeyboardInlineButton keyboardInlineButton3 = tL_replyInlineMarkup.rows.get(i45).buttons.get(i46);
                                                        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy2 = (TL_keyboard.TL_inlineButtonTypeCopy) hmd.a(keyboardInlineButton3, TL_keyboard.TL_inlineButtonTypeCopy.class);
                                                        if (tL_inlineButtonTypeCopy2 != null) {
                                                            keyboardInlineButton2 = keyboardInlineButton3;
                                                            tL_inlineButtonTypeCopy = tL_inlineButtonTypeCopy2;
                                                            break;
                                                        } else {
                                                            i46++;
                                                            tL_inlineButtonTypeCopy = tL_inlineButtonTypeCopy2;
                                                        }
                                                    }
                                                    if (keyboardInlineButton2 != null) {
                                                        break;
                                                    }
                                                }
                                                keyboardInlineButton = keyboardInlineButton2;
                                                if (keyboardInlineButton != null) {
                                                    Intent intent5 = new Intent(a.b, (Class<?>) CopyCodeReceiver.class);
                                                    intent5.addFlags(32);
                                                    intent5.setAction("org.telegram.messenger.ACTION_COPY_CODE");
                                                    intent5.putExtra("text", tL_inlineButtonTypeCopy.copy_text);
                                                    fx7 fx7Var3 = new fx7(R.drawable.msg_copy, PendingIntent.getBroadcast(a.b, num2.intValue(), intent5, 167772160), keyboardInlineButton.text);
                                                    fx7Var3.h = false;
                                                    rx7Var22.b.add(fx7Var3.b());
                                                }
                                                j15 = bz7Var2.a;
                                                if (j15 != 489000 && j15 != 489001) {
                                                    if (gx7Var2 != null) {
                                                        rx7Var22.b.add(gx7Var2);
                                                    }
                                                    if (!z8 && !bz7Var2.c && (dc7Var5 == null || !dc7Var5.J)) {
                                                        rx7Var22.b.add(b32);
                                                    }
                                                }
                                                if (arrayList13.size() == 1 && !TextUtils.isEmpty(str) && !bz7Var2.c) {
                                                    rx7Var22.j(str);
                                                }
                                                if (gj3.B(j12)) {
                                                    rx7Var22.t = true;
                                                }
                                                if (bitmap4 != null) {
                                                    rx7Var22.g(bitmap4);
                                                }
                                                if (!nm.r2(false) && !apa.A && arrayList182 != null) {
                                                    size3 = arrayList182.size();
                                                    for (i22 = 0; i22 < size3; i22++) {
                                                        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList28 = arrayList182;
                                                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList28.get(i22);
                                                        int size7 = keyboardInlineButtonRow.buttons.size();
                                                        int i47 = 0;
                                                        while (i47 < size7) {
                                                            TL_keyboard.KeyboardInlineButton keyboardInlineButton4 = keyboardInlineButtonRow.buttons.get(i47);
                                                            int i48 = size3;
                                                            TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) hmd.a(keyboardInlineButton4, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                                            int i49 = i47;
                                                            if (tL_inlineButtonTypeCallback != null) {
                                                                arrayList8 = arrayList28;
                                                                Intent intent6 = new Intent(a.b, (Class<?>) NotificationCallbackReceiver.class);
                                                                intent6.putExtra(str182, dz7Var.currentAccount);
                                                                intent6.putExtra("did", j12);
                                                                byte[] bArr = tL_inlineButtonTypeCallback.data;
                                                                if (bArr != null) {
                                                                    intent6.putExtra("data", bArr);
                                                                }
                                                                intent6.putExtra("mid", i372);
                                                                String str25 = keyboardInlineButton4.text;
                                                                Context context3 = a.b;
                                                                int i50 = dz7Var.L;
                                                                dz7Var.L = i50 + 1;
                                                                rx7Var22.a(0, PendingIntent.getBroadcast(context3, i50, intent6, 167772160), str25);
                                                            } else {
                                                                arrayList8 = arrayList28;
                                                            }
                                                            i47 = i49 + 1;
                                                            size3 = i48;
                                                            arrayList28 = arrayList8;
                                                        }
                                                        arrayList182 = arrayList28;
                                                    }
                                                }
                                                if (bxbVar2 == null || k2dVar6 == null) {
                                                    k2dVar7 = k2dVar6;
                                                } else {
                                                    k2dVar7 = k2dVar6;
                                                    String str26 = k2dVar7.phone;
                                                    if (str26 != null && str26.length() > 0) {
                                                        String str27 = "tel:+" + k2dVar7.phone;
                                                        if (!str27.isEmpty()) {
                                                            rx7Var22.G.add(str27);
                                                        }
                                                    }
                                                }
                                                boolean z1822 = z9;
                                                Notification notification422 = notification2;
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                    W(notification422, rx7Var22, z1822);
                                                }
                                                ug4.b("showExtraNotifications: holders.add " + j12);
                                                notification3 = notification422;
                                                z9 = z1822;
                                                sp6Var7 = sp6Var112;
                                                long j2422 = j12;
                                                az7 az7Var22 = new az7(dz7Var, num2.intValue(), j2422, bz7Var2.c, str12, k2dVar7, bxbVar2, rx7Var22, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                                arrayList4 = arrayList;
                                                arrayList4.add(az7Var22);
                                                dz7Var.h.k(j2422, num2);
                                                i24 = i8 + 1;
                                                arrayList = arrayList4;
                                                arrayList10 = arrayList13;
                                                z5 = z9;
                                                z6 = z8;
                                                size = i6;
                                                sp6Var9 = sp6Var5;
                                                sp6Var10 = sp6Var6;
                                                d = sharedPreferences;
                                                e = j6;
                                                b2 = notification3;
                                                sp6Var2 = sp6Var7;
                                            }
                                        }
                                        keyboardInlineButton = null;
                                        tL_inlineButtonTypeCopy = null;
                                        if (keyboardInlineButton != null) {
                                        }
                                        j15 = bz7Var2.a;
                                        if (j15 != 489000) {
                                            if (gx7Var2 != null) {
                                            }
                                            if (!z8) {
                                                rx7Var22.b.add(b32);
                                            }
                                        }
                                        if (arrayList13.size() == 1) {
                                            rx7Var22.j(str);
                                        }
                                        if (gj3.B(j12)) {
                                        }
                                        if (bitmap4 != null) {
                                        }
                                        if (!nm.r2(false)) {
                                            size3 = arrayList182.size();
                                            while (i22 < size3) {
                                            }
                                        }
                                        if (bxbVar2 == null) {
                                        }
                                        k2dVar7 = k2dVar6;
                                        boolean z18222 = z9;
                                        Notification notification4222 = notification2;
                                        if (Build.VERSION.SDK_INT >= 26) {
                                        }
                                        ug4.b("showExtraNotifications: holders.add " + j12);
                                        notification3 = notification4222;
                                        z9 = z18222;
                                        sp6Var7 = sp6Var112;
                                        long j24222 = j12;
                                        az7 az7Var222 = new az7(dz7Var, num2.intValue(), j24222, bz7Var2.c, str12, k2dVar7, bxbVar2, rx7Var22, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                        arrayList4 = arrayList;
                                        arrayList4.add(az7Var222);
                                        dz7Var.h.k(j24222, num2);
                                        i24 = i8 + 1;
                                        arrayList = arrayList4;
                                        arrayList10 = arrayList13;
                                        z5 = z9;
                                        z6 = z8;
                                        size = i6;
                                        sp6Var9 = sp6Var5;
                                        sp6Var10 = sp6Var6;
                                        d = sharedPreferences;
                                        e = j6;
                                        b2 = notification3;
                                        sp6Var2 = sp6Var7;
                                    }
                                    j12 = j222;
                                    j13 = j8;
                                    nu8.r(j13, nu8.o(j12, "show extra notifications chatId ", " topicId "));
                                    if (j13 != 0) {
                                    }
                                    String str1822 = str11;
                                    intent22.putExtra(str1822, dz7Var.currentAccount);
                                    PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent22, 1140850688);
                                    zzf zzfVar22 = new zzf((byte) 12);
                                    gx7 gx7Var322 = gx7Var;
                                    if (gx7Var != null) {
                                    }
                                    int i3722 = i17;
                                    Intent intent322 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                    intent322.addFlags(i7);
                                    intent322.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                    intent322.putExtra("dialog_id", j12);
                                    int i3822 = i15;
                                    intent322.putExtra(str10, i3822);
                                    intent322.putExtra(str1822, dz7Var.currentAccount);
                                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList1822 = arrayList5;
                                    bitmap4 = bitmap3;
                                    fx7 fx7Var222 = new fx7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent322, 167772160), fj6.L0(2131748287));
                                    fx7Var222.g = (byte) 2;
                                    fx7Var222.h = false;
                                    gx7 b322 = fx7Var222.b();
                                    if (gj3.B(j12)) {
                                    }
                                    if (str15 != null) {
                                    }
                                    long j2322 = j6;
                                    zzfVar22.e = zt6.n(j2322, "tgaccount");
                                    if (bz7Var2.c) {
                                    }
                                    rx7 rx7Var222 = new rx7(a.b);
                                    rx7Var222.e(str12);
                                    rx7Var222.F.icon = R.drawable.notification;
                                    rx7Var222.d(sb.toString());
                                    rx7Var222.f(16, true);
                                    rx7Var222.i = bz7Var2.c ? dz7Var.H.size() : arrayList172.size();
                                    rx7Var222.w = -15618822;
                                    rx7Var222.r = false;
                                    rx7Var222.F.when = j14;
                                    rx7Var222.k = true;
                                    rx7Var222.i(zx7Var);
                                    rx7Var222.g = activity22;
                                    zzfVar22.i(rx7Var222);
                                    rx7Var222.s = String.valueOf(Long.MAX_VALUE - j14);
                                    rx7Var222.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                    rx7Var222.u = "msg";
                                    Intent intent422 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent422.putExtra("messageDate", i9);
                                    intent422.putExtra("dialogId", j12);
                                    intent422.putExtra(str1822, dz7Var.currentAccount);
                                    if (bz7Var2.c) {
                                    }
                                    if (dc7Var4 != null) {
                                    }
                                    rx7Var222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent422, 167772160);
                                    if (z9) {
                                    }
                                    if (dc7Var5 != null) {
                                        replyMarkup = message.reply_markup;
                                        if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                        }
                                    }
                                    keyboardInlineButton = null;
                                    tL_inlineButtonTypeCopy = null;
                                    if (keyboardInlineButton != null) {
                                    }
                                    j15 = bz7Var2.a;
                                    if (j15 != 489000) {
                                    }
                                    if (arrayList13.size() == 1) {
                                    }
                                    if (gj3.B(j12)) {
                                    }
                                    if (bitmap4 != null) {
                                    }
                                    if (!nm.r2(false)) {
                                    }
                                    if (bxbVar2 == null) {
                                    }
                                    k2dVar7 = k2dVar6;
                                    boolean z182222 = z9;
                                    Notification notification42222 = notification2;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                    }
                                    ug4.b("showExtraNotifications: holders.add " + j12);
                                    notification3 = notification42222;
                                    z9 = z182222;
                                    sp6Var7 = sp6Var112;
                                    long j242222 = j12;
                                    az7 az7Var2222 = new az7(dz7Var, num2.intValue(), j242222, bz7Var2.c, str12, k2dVar7, bxbVar2, rx7Var222, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                    arrayList4 = arrayList;
                                    arrayList4.add(az7Var2222);
                                    dz7Var.h.k(j242222, num2);
                                    i24 = i8 + 1;
                                    arrayList = arrayList4;
                                    arrayList10 = arrayList13;
                                    z5 = z9;
                                    z6 = z8;
                                    size = i6;
                                    sp6Var9 = sp6Var5;
                                    sp6Var10 = sp6Var6;
                                    d = sharedPreferences;
                                    e = j6;
                                    b2 = notification3;
                                    sp6Var2 = sp6Var7;
                                }
                                j12 = j222;
                                if (bz7Var2.c) {
                                    long[] jArr2 = new long[dz7Var.H.size()];
                                    for (int i51 = 0; i51 < dz7Var.H.size(); i51++) {
                                        jArr2[i51] = ((cz7) dz7Var.H.get(i51)).a;
                                    }
                                    intent22.putExtra("storyDialogIds", jArr2);
                                } else if (gj3.B(j12)) {
                                    intent22.putExtra("encId", gj3.h(j12));
                                } else if (gj3.D(j12)) {
                                    intent22.putExtra("userId", j12);
                                } else {
                                    intent22.putExtra("chatId", -j12);
                                }
                                j13 = j8;
                                nu8.r(j13, nu8.o(j12, "show extra notifications chatId ", " topicId "));
                                if (j13 != 0) {
                                }
                                String str18222 = str11;
                                intent22.putExtra(str18222, dz7Var.currentAccount);
                                PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent22, 1140850688);
                                zzf zzfVar222 = new zzf((byte) 12);
                                gx7 gx7Var3222 = gx7Var;
                                if (gx7Var != null) {
                                }
                                int i37222 = i17;
                                Intent intent3222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                intent3222.addFlags(i7);
                                intent3222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                intent3222.putExtra("dialog_id", j12);
                                int i38222 = i15;
                                intent3222.putExtra(str10, i38222);
                                intent3222.putExtra(str18222, dz7Var.currentAccount);
                                ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList18222 = arrayList5;
                                bitmap4 = bitmap3;
                                fx7 fx7Var2222 = new fx7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent3222, 167772160), fj6.L0(2131748287));
                                fx7Var2222.g = (byte) 2;
                                fx7Var2222.h = false;
                                gx7 b3222 = fx7Var2222.b();
                                if (gj3.B(j12)) {
                                }
                                if (str15 != null) {
                                }
                                long j23222 = j6;
                                zzfVar222.e = zt6.n(j23222, "tgaccount");
                                if (bz7Var2.c) {
                                }
                                rx7 rx7Var2222 = new rx7(a.b);
                                rx7Var2222.e(str12);
                                rx7Var2222.F.icon = R.drawable.notification;
                                rx7Var2222.d(sb.toString());
                                rx7Var2222.f(16, true);
                                rx7Var2222.i = bz7Var2.c ? dz7Var.H.size() : arrayList172.size();
                                rx7Var2222.w = -15618822;
                                rx7Var2222.r = false;
                                rx7Var2222.F.when = j14;
                                rx7Var2222.k = true;
                                rx7Var2222.i(zx7Var);
                                rx7Var2222.g = activity222;
                                zzfVar222.i(rx7Var2222);
                                rx7Var2222.s = String.valueOf(Long.MAX_VALUE - j14);
                                rx7Var2222.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                rx7Var2222.u = "msg";
                                Intent intent4222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                intent4222.putExtra("messageDate", i9);
                                intent4222.putExtra("dialogId", j12);
                                intent4222.putExtra(str18222, dz7Var.currentAccount);
                                if (bz7Var2.c) {
                                }
                                if (dc7Var4 != null) {
                                }
                                rx7Var2222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent4222, 167772160);
                                if (z9) {
                                }
                                if (dc7Var5 != null) {
                                }
                                keyboardInlineButton = null;
                                tL_inlineButtonTypeCopy = null;
                                if (keyboardInlineButton != null) {
                                }
                                j15 = bz7Var2.a;
                                if (j15 != 489000) {
                                }
                                if (arrayList13.size() == 1) {
                                }
                                if (gj3.B(j12)) {
                                }
                                if (bitmap4 != null) {
                                }
                                if (!nm.r2(false)) {
                                }
                                if (bxbVar2 == null) {
                                }
                                k2dVar7 = k2dVar6;
                                boolean z1822222 = z9;
                                Notification notification422222 = notification2;
                                if (Build.VERSION.SDK_INT >= 26) {
                                }
                                ug4.b("showExtraNotifications: holders.add " + j12);
                                notification3 = notification422222;
                                z9 = z1822222;
                                sp6Var7 = sp6Var112;
                                long j2422222 = j12;
                                az7 az7Var22222 = new az7(dz7Var, num2.intValue(), j2422222, bz7Var2.c, str12, k2dVar7, bxbVar2, rx7Var2222, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                arrayList4 = arrayList;
                                arrayList4.add(az7Var22222);
                                dz7Var.h.k(j2422222, num2);
                                i24 = i8 + 1;
                                arrayList = arrayList4;
                                arrayList10 = arrayList13;
                                z5 = z9;
                                z6 = z8;
                                size = i6;
                                sp6Var9 = sp6Var5;
                                sp6Var10 = sp6Var6;
                                d = sharedPreferences;
                                e = j6;
                                b2 = notification3;
                                sp6Var2 = sp6Var7;
                            }
                        }
                    }
                    j7 = j4;
                    gh8 gh8Var422 = gh8Var2;
                    if (gh8Var422 == null) {
                    }
                    i16 = Build.VERSION.SDK_INT;
                    if (i16 >= 28) {
                    }
                    zx7Var.h = format;
                    zx7Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && gj3.y(j5)) || faf.A(j5));
                    StringBuilder sb422 = new StringBuilder();
                    String[] strArr222 = new String[1];
                    boolean[] zArr222 = new boolean[1];
                    if (bz7Var5.c) {
                    }
                    ArrayList arrayList1722 = arrayList3;
                    long j2222 = j5;
                    sp6 sp6Var1122 = sp6Var2;
                    Intent intent222 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                    intent222.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                    intent222.setFlags(67108864);
                    intent222.addCategory("android.intent.category.LAUNCHER");
                    dc7 dc7Var822 = dc7Var2;
                    if (dc7Var2 != null) {
                    }
                    j12 = j2222;
                    if (bz7Var2.c) {
                    }
                    j13 = j8;
                    nu8.r(j13, nu8.o(j12, "show extra notifications chatId ", " topicId "));
                    if (j13 != 0) {
                    }
                    String str182222 = str11;
                    intent222.putExtra(str182222, dz7Var.currentAccount);
                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent222, 1140850688);
                    zzf zzfVar2222 = new zzf((byte) 12);
                    gx7 gx7Var32222 = gx7Var;
                    if (gx7Var != null) {
                    }
                    int i372222 = i17;
                    Intent intent32222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                    intent32222.addFlags(i7);
                    intent32222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                    intent32222.putExtra("dialog_id", j12);
                    int i382222 = i15;
                    intent32222.putExtra(str10, i382222);
                    intent32222.putExtra(str182222, dz7Var.currentAccount);
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList182222 = arrayList5;
                    bitmap4 = bitmap3;
                    fx7 fx7Var22222 = new fx7(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent32222, 167772160), fj6.L0(2131748287));
                    fx7Var22222.g = (byte) 2;
                    fx7Var22222.h = false;
                    gx7 b32222 = fx7Var22222.b();
                    if (gj3.B(j12)) {
                    }
                    if (str15 != null) {
                    }
                    long j232222 = j6;
                    zzfVar2222.e = zt6.n(j232222, "tgaccount");
                    if (bz7Var2.c) {
                    }
                    rx7 rx7Var22222 = new rx7(a.b);
                    rx7Var22222.e(str12);
                    rx7Var22222.F.icon = R.drawable.notification;
                    rx7Var22222.d(sb.toString());
                    rx7Var22222.f(16, true);
                    rx7Var22222.i = bz7Var2.c ? dz7Var.H.size() : arrayList1722.size();
                    rx7Var22222.w = -15618822;
                    rx7Var22222.r = false;
                    rx7Var22222.F.when = j14;
                    rx7Var22222.k = true;
                    rx7Var22222.i(zx7Var);
                    rx7Var22222.g = activity2222;
                    zzfVar2222.i(rx7Var22222);
                    rx7Var22222.s = String.valueOf(Long.MAX_VALUE - j14);
                    rx7Var22222.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                    rx7Var22222.u = "msg";
                    Intent intent42222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                    intent42222.putExtra("messageDate", i9);
                    intent42222.putExtra("dialogId", j12);
                    intent42222.putExtra(str182222, dz7Var.currentAccount);
                    if (bz7Var2.c) {
                    }
                    if (dc7Var4 != null) {
                    }
                    rx7Var22222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent42222, 167772160);
                    if (z9) {
                    }
                    if (dc7Var5 != null) {
                    }
                    keyboardInlineButton = null;
                    tL_inlineButtonTypeCopy = null;
                    if (keyboardInlineButton != null) {
                    }
                    j15 = bz7Var2.a;
                    if (j15 != 489000) {
                    }
                    if (arrayList13.size() == 1) {
                    }
                    if (gj3.B(j12)) {
                    }
                    if (bitmap4 != null) {
                    }
                    if (!nm.r2(false)) {
                    }
                    if (bxbVar2 == null) {
                    }
                    k2dVar7 = k2dVar6;
                    boolean z18222222 = z9;
                    Notification notification4222222 = notification2;
                    if (Build.VERSION.SDK_INT >= 26) {
                    }
                    ug4.b("showExtraNotifications: holders.add " + j12);
                    notification3 = notification4222222;
                    z9 = z18222222;
                    sp6Var7 = sp6Var1122;
                    long j24222222 = j12;
                    az7 az7Var222222 = new az7(dz7Var, num2.intValue(), j24222222, bz7Var2.c, str12, k2dVar7, bxbVar2, rx7Var22222, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                    arrayList4 = arrayList;
                    arrayList4.add(az7Var222222);
                    dz7Var.h.k(j24222222, num2);
                    i24 = i8 + 1;
                    arrayList = arrayList4;
                    arrayList10 = arrayList13;
                    z5 = z9;
                    z6 = z8;
                    size = i6;
                    sp6Var9 = sp6Var5;
                    sp6Var10 = sp6Var6;
                    d = sharedPreferences;
                    e = j6;
                    b2 = notification3;
                    sp6Var2 = sp6Var7;
                }
                z7 = z5;
                Notification notification5 = b2;
                sp6Var3 = sp6Var10;
                sp6 sp6Var12 = sp6Var2;
                ArrayList arrayList29 = arrayList;
                if (z7) {
                    arrayList2 = arrayList29;
                    if (dz7Var.y.isEmpty()) {
                        if (z21.a) {
                            h50.q(dz7Var.h0, new StringBuilder("cancel summary with id "));
                        }
                        str3 = null;
                        p0.b(dz7Var.h0, null);
                        i4 = 0;
                        while (i4 < sp6Var3.m()) {
                            sp6 sp6Var13 = sp6Var3;
                            if (!dz7Var.y.contains(Long.valueOf(sp6Var13.j(i4)))) {
                                Integer num5 = (Integer) sp6Var13.n(i4);
                                if (z21.a) {
                                    ug4.b("cancel notification id " + num5);
                                }
                                p0.b(num5.intValue(), str3);
                            }
                            i4++;
                            sp6Var3 = sp6Var13;
                        }
                        ArrayList arrayList30 = new ArrayList(arrayList2.size());
                        ug4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                        size2 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size2) {
                            ArrayList arrayList31 = arrayList2;
                            az7 az7Var3 = (az7) arrayList31.get(i5);
                            arrayList30.clear();
                            int i52 = Build.VERSION.SDK_INT;
                            if (i52 < 29 || gj3.B(az7Var3.b)) {
                                sp6Var4 = sp6Var12;
                            } else {
                                rx7 rx7Var3 = az7Var3.g;
                                long j27 = az7Var3.b;
                                sp6Var4 = sp6Var12;
                                String d2 = dz7Var.d(rx7Var3, j27, az7Var3.d, az7Var3.e, az7Var3.f, (gh8) sp6Var4.f(j27), !az7Var3.c);
                                if (d2 != null) {
                                    arrayList30.add(d2);
                                }
                            }
                            ug4.b("showExtraNotifications: holders[" + i5 + "].call()");
                            az7Var3.a();
                            if (i52 >= 29 && apa.l0 && !arrayList30.isEmpty()) {
                                tta.p(a.b, arrayList30);
                            }
                            i5++;
                            dz7Var = this;
                            arrayList2 = arrayList31;
                            sp6Var12 = sp6Var4;
                        }
                    }
                } else {
                    if (z21.a) {
                        h50.q(dz7Var.h0, new StringBuilder("show summary with id "));
                    }
                    try {
                        p0.d(dz7Var.h0, notification5);
                        arrayList2 = arrayList29;
                    } catch (SecurityException e7) {
                        ug4.f(e7);
                        arrayList2 = arrayList29;
                        dz7Var.P(rx7Var, j, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                    }
                }
                str3 = null;
                i4 = 0;
                while (i4 < sp6Var3.m()) {
                }
                ArrayList arrayList302 = new ArrayList(arrayList2.size());
                ug4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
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
        e = dz7Var.getUserConfig().e();
        if (nm.q2()) {
        }
        if (apa.q.length() <= 0) {
        }
        ug4.b("showExtraNotifications: passcode=" + (apa.q.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
        sp6Var2 = new sp6();
        size = arrayList10.size();
        arrayList = arrayList12;
        while (true) {
            if (i24 >= size) {
            }
            i24 = i8 + 1;
            arrayList = arrayList4;
            arrayList10 = arrayList13;
            z5 = z9;
            z6 = z8;
            size = i6;
            sp6Var9 = sp6Var5;
            sp6Var10 = sp6Var6;
            d = sharedPreferences;
            e = j6;
            b2 = notification3;
            sp6Var2 = sp6Var7;
        }
        z7 = z5;
        Notification notification52 = b2;
        sp6Var3 = sp6Var10;
        sp6 sp6Var122 = sp6Var2;
        ArrayList arrayList292 = arrayList;
        if (z7) {
        }
        str3 = null;
        i4 = 0;
        while (i4 < sp6Var3.m()) {
        }
        ArrayList arrayList3022 = new ArrayList(arrayList2.size());
        ug4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
        size2 = arrayList2.size();
        i5 = 0;
        while (i5 < size2) {
        }
    }

    public final void Y() {
        o0.b(new ry7(this, (byte) 4));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(57:589|(4:120|(2:122|(1:124)(1:584))(1:585)|125|(1:127)(3:579|580|(1:582)(1:583)))(1:586)|128|129|(3:558|(1:578)(1:562)|(4:(1:(2:572|(1:574)(1:575))(1:567))(1:576)|568|(1:570)|571)(1:577))(4:132|(5:134|(2:136|(7:143|(3:145|(1:151)(1:149)|150)|152|(1:163)(1:(1:156)(2:159|(1:161)(1:162)))|157|158|142))(1:164)|140|141|142)|165|166)|(3:169|(1:556)(1:174)|(50:178|(1:555)(5:183|(1:185)(1:554)|(2:187|(1:189)(2:190|(2:192|193)(2:549|(1:551)(1:552))))|553|193)|(2:195|(42:197|198|(5:200|(1:202)(1:545)|203|(1:205)(1:544)|206)(1:546)|207|208|(5:535|(1:537)(1:543)|538|(1:540)(1:542)|541)(1:(2:(3:214|(1:216)(1:511)|217)(3:512|(1:514)(1:516)|515)|218)(2:517|(6:(1:520)(1:533)|521|(1:523)(2:(1:530)(1:532)|531)|524|(1:526)(1:528)|527)(33:534|(1:221)(1:510)|222|(1:509)(1:226)|227|(1:508)(1:230)|(1:234)|(1:507)(1:239)|(6:241|(1:243)|244|(1:246)(1:505)|247|(1:249)(1:504))(1:506)|(3:253|254|(1:258))|(1:263)|264|(1:266)|267|268|(1:270)(3:442|443|(2:(2:446|447)(2:449|(1:451))|448)(2:452|(4:454|(2:457|455)|458|459)(17:460|(5:462|(1:(1:465)(2:466|(1:468)))|469|(21:(3:478|(1:486)|487)(3:488|(2:490|(1:498))|487)|274|(2:281|(1:283))|284|285|286|(1:288)|289|(1:291)(1:439)|292|(1:294)(1:(2:423|(1:425)(3:426|427|(4:429|(1:431)(1:436)|432|(1:434)))))|295|(2:419|420)(1:(4:300|301|(1:303)|399)(5:400|(2:402|(1:404)(3:405|(2:407|(1:409))(2:410|(2:412|(2:414|415)))|399))|416|(1:418)|399))|304|(1:398)(6:(3:393|(1:395)(1:397)|396)|(3:314|315|(5:317|(1:378)(1:(1:322)(1:377))|(1:324)(1:376)|325|(1:327)(2:365|(1:367)(1:(1:375)(2:371|(1:373)(1:374)))))(2:379|(1:381)(2:(2:383|(2:387|388))|391)))|392|(0)(0)|325|(0)(0))|328|(2:334|(7:336|(4:338|(3:340|(4:342|(1:344)|345|346)(2:348|349)|347)|350|351)|352|353|(1:361)|362|363))|364|(4:355|357|359|361)|362|363)|272)(2:499|(1:503))|273|274|(4:277|279|281|(0))|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(1:297)|419|420)))|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420)))|219|(0)(0)|222|(1:224)|509|227|(0)|508|(2:232|234)|(1:236)|507|(0)(0)|(4:251|253|254|(2:256|258))|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))(1:548)|547|198|(0)(0)|207|208|(1:210)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))|557|(1:180)|555|(0)(0)|547|198|(0)(0)|207|208|(0)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420) */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0baa, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 26) goto L522;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0b10, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0b11, code lost:
    
        ug4.f(r0);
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
    /* JADX WARN: Type inference failed for: r53v0, types: [dz7, ph0] */
    /* JADX WARN: Type inference failed for: r5v82, types: [dc7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(boolean z) {
        long j;
        long j2;
        dc7 dc7Var;
        Bitmap bitmap;
        String str;
        long j3;
        long j4;
        String str2;
        String str3;
        long j5;
        bxb bxbVar;
        boolean z2;
        long j6;
        long j7;
        long j8;
        long j9;
        bxb bxbVar2;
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
        String r;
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
        k2d k2dVar;
        bxb bxbVar3;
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
        if (!getUserConfig().o() || ((this.a.isEmpty() && this.H.isEmpty()) || !(apa.M0 || this.currentAccount == t9f.w0))) {
            j();
            return;
        }
        try {
            getConnectionsManager().resumeNetworkMaybe();
            long j16 = 0;
            cz7 cz7Var = null;
            for (int i25 = 0; i25 < this.a.size(); i25++) {
                ?? r5 = (dc7) this.a.get(i25);
                long j17 = r5.k.date;
                if (j16 < j17) {
                    cz7Var = r5;
                    j16 = j17;
                }
            }
            for (int i26 = 0; i26 < this.H.size(); i26++) {
                cz7 cz7Var2 = (cz7) this.H.get(i26);
                long j18 = cz7Var2.e;
                if (j16 < j18 / 1000) {
                    cz7Var = cz7Var2;
                    j16 = j18 / 1000;
                }
            }
            if (cz7Var == null) {
                return;
            }
            if (cz7Var instanceof cz7) {
                cz7 cz7Var3 = cz7Var;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                boolean z29 = false;
                int i27 = 0;
                j = 1000;
                for (int i28 = 0; i28 < this.H.size(); i28++) {
                    z29 |= ((cz7) this.H.get(i28)).d;
                    tL_message.date = Math.min(tL_message.date, (int) (((cz7) this.H.get(i28)).e / 1000));
                    i27 += ((cz7) this.H.get(i28)).c.size();
                }
                j2 = 0;
                llc llcVar = new llc();
                long j19 = cz7Var3.a;
                llcVar.user_id = j19;
                tL_message.dialog_id = j19;
                tL_message.peer_id = llcVar;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                I(arrayList, arrayList2);
                Bitmap F = apa.o() >= 1 ? F(arrayList2) : null;
                String G2 = (z29 || this.H.size() >= 2 || arrayList.isEmpty()) ? fj6.G(i27, "Stories", new Object[0]) : (String) arrayList.get(0);
                if (z29) {
                    G = fj6.G(i27, "StoryNotificationHidden", new Object[0]);
                    tL_message.message = G;
                } else if (arrayList.isEmpty()) {
                    tL_message.message = "";
                    str17 = "";
                    dc7 dc7Var2 = new dc7(this.currentAccount, tL_message, str17, G2, G2, false, false, false, false);
                    dc7Var2.K = true;
                    dc7Var = dc7Var2;
                    bitmap = F;
                } else if (arrayList.size() == 1) {
                    if (i27 == 1) {
                        G = fj6.N0("StoryNotificationSingle");
                        tL_message.message = G;
                    } else {
                        G = fj6.G(i27, "StoryNotification1", arrayList.get(0));
                        tL_message.message = G;
                    }
                } else if (arrayList.size() == 2) {
                    G = fj6.Z(2131744018, arrayList.get(0), arrayList.get(1));
                    tL_message.message = G;
                } else if (arrayList.size() == 3 && this.H.size() == 3) {
                    G = fj6.Z(2131744017, e((String) arrayList.get(0)), e((String) arrayList.get(1)), e((String) arrayList.get(2)));
                    tL_message.message = G;
                } else {
                    G = fj6.G(this.H.size() - 2, "StoryNotification4", e((String) arrayList.get(0)), e((String) arrayList.get(1)));
                    tL_message.message = G;
                }
                str17 = G;
                dc7 dc7Var22 = new dc7(this.currentAccount, tL_message, str17, G2, G2, false, false, false, false);
                dc7Var22.K = true;
                dc7Var = dc7Var22;
                bitmap = F;
            } else {
                j = 1000;
                j2 = 0;
                dc7Var = (dc7) this.a.get(0);
                bitmap = null;
            }
            SharedPreferences d = getAccountInstance().d();
            int i29 = d.getInt("dismissDate", 0);
            if (!dc7Var.K && dc7Var.k.date <= i29) {
                j();
                return;
            }
            long D0 = dc7Var.D0();
            long i210 = dc7.i2(this.currentAccount, dc7Var.k, getMessagesController().A2(dc7Var));
            boolean z30 = dc7Var.K;
            if (dc7Var.k.mentioned) {
                str = "";
                j3 = dc7Var.d1();
            } else {
                str = "";
                j3 = D0;
            }
            dc7Var.j1();
            ukc ukcVar = dc7Var.k.peer_id;
            long j20 = ukcVar.chat_id;
            if (j20 == j2) {
                j20 = ukcVar.channel_id;
            }
            long j21 = j3;
            long j22 = ukcVar.user_id;
            if (dc7Var.D3() && (j22 == j2 || j22 == getUserConfig().e())) {
                j22 = dc7Var.k.from_id.user_id;
            }
            if (dc7Var.D0() == 489000 && dc7Var.a1() != null) {
                if (dc7Var.a1().longValue() >= j2) {
                    j22 = dc7Var.a1().longValue();
                    j20 = j2;
                } else {
                    j20 = dc7Var.a1().longValue();
                    j22 = j2;
                }
            }
            k2d b2 = getMessagesController().b2(Long.valueOf(j22));
            if (j20 != j2) {
                j4 = j20;
                bxbVar = getMessagesController().O0(Long.valueOf(j4));
                z2 = (bxbVar == null && dc7Var.w3()) ? dc7Var.f : qe2.T(bxbVar) && !bxbVar.megagroup;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
            } else {
                j4 = j20;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
                bxbVar = null;
                z2 = false;
            }
            int o = o(j5, i210);
            if (o == -1) {
                Boolean valueOf = Boolean.valueOf(z2);
                boolean z31 = dc7Var.I;
                j7 = j5;
                j6 = i210;
                j9 = j4;
                bxbVar2 = bxbVar;
                z3 = x(D0, valueOf, z31, z31);
                j8 = D0;
            } else {
                j6 = i210;
                j7 = j5;
                j8 = D0;
                j9 = j4;
                bxbVar2 = bxbVar;
                z3 = o != 2;
            }
            String s = (((j20 == j2 || bxbVar2 != null) && b2 != null) || !dc7Var.w3()) ? bxbVar2 != null ? s(bxbVar2) : faf.r(b2) : dc7Var.b;
            boolean z32 = nm.q2() || apa.A;
            String str18 = s;
            boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
            if (gj3.B(j8)) {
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
                    if (!dc7Var.I || dc7Var.J) {
                        str4 = L0;
                        if (!d.getBoolean("EnableReactionsPreview", true)) {
                            L02 = fj6.L0(2131747550);
                            if (z4) {
                                z6 = z5;
                                z7 = z3;
                                bitmap2 = bitmap;
                                z8 = z30;
                                str5 = str;
                            } else {
                                z6 = z5;
                                if (t9f.c() <= 1) {
                                    str5 = str;
                                } else if (this.f.m() == 1) {
                                    str5 = faf.j(getUserConfig().f());
                                } else {
                                    str5 = faf.j(getUserConfig().f()) + "・";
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
                                        sb.append(fj6.G(this.M, "NewMessages", new Object[0]));
                                        str5 = sb.toString();
                                    } else {
                                        bitmap2 = bitmap;
                                        str5 = str5 + fj6.Z(2131747477, fj6.G(this.M, "NewMessages", new Object[0]), fj6.G(this.f.m(), "FromChats", new Object[0]));
                                    }
                                }
                            }
                            rx7 rx7Var = new rx7(a.b);
                            bxb bxbVar4 = bxbVar2;
                            if (this.a.size() > 1 || z4) {
                                sharedPreferences = d;
                                j10 = j22;
                                String str19 = str;
                                boolean[] zArr2 = new boolean[1];
                                r = r(dc7Var, zArr2);
                                boolean z33 = !dc7Var.k.silent || dc7Var.I;
                                if (r == null) {
                                    return;
                                }
                                if (!z6) {
                                    str6 = r;
                                } else if (bxbVar4 != null && !z4) {
                                    str6 = r.replace(" @ " + L02, str19);
                                } else if (zArr2[0]) {
                                    str6 = r.replace(L02 + ": ", str19);
                                } else {
                                    str6 = r.replace(L02 + " ", str19);
                                }
                                rx7Var.d(str6);
                                if (z4) {
                                    str5 = str6;
                                }
                                mx7 mx7Var = new mx7((byte) 0);
                                mx7Var.e(str6);
                                rx7Var.i(mx7Var);
                                z9 = z33;
                                str7 = str19;
                            } else {
                                rx7Var.d(str5);
                                mx7 mx7Var2 = new mx7((byte) 1);
                                mx7Var2.f(L02);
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
                                    dc7 dc7Var3 = (dc7) this.a.get(i30);
                                    int i32 = i30;
                                    String r2 = r(dc7Var3, zArr3);
                                    if (r2 != null) {
                                        zArr = zArr3;
                                        if (dc7Var3.K || dc7Var3.k.date > i29) {
                                            r12 = r12;
                                            if (r12 == 2) {
                                                r12 = dc7Var3.k.silent || dc7Var3.I;
                                                str20 = r2;
                                            }
                                            if (this.f.m() != 1 || !z6) {
                                                charSequence = str21;
                                            } else if (bxbVar4 != null) {
                                                charSequence = str21;
                                                r2 = r2.replace(" @ " + L02, charSequence);
                                            } else {
                                                charSequence = str21;
                                                r2 = zArr[0] ? r2.replace(L02 + ": ", charSequence) : r2.replace(L02 + " ", charSequence);
                                            }
                                            mx7Var2.d(r2);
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
                                mx7Var2.g(str5);
                                rx7Var.i(mx7Var2);
                                r = str20;
                                z9 = r12;
                            }
                            if (z && z7) {
                                MediaController x = MediaController.x();
                                v40 v40Var = x.z1;
                                if (!(x.A1 != null || (v40Var != null && v40Var.g)) && !z9) {
                                    z10 = false;
                                    if (z10 && j8 == j7 && bxbVar4 != null) {
                                        sharedPreferences2 = sharedPreferences;
                                        boolean z34 = sharedPreferences2.getBoolean("custom_" + j8, false);
                                        int i33 = ex7.J2;
                                        if (z34) {
                                            i24 = sharedPreferences2.getInt("smart_max_count_" + j8, 2);
                                            i33 = sharedPreferences2.getInt("smart_delay_" + j8, ex7.J2);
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
                                        sb2.append(p(j8, j11, false));
                                        if (!sharedPreferences2.getBoolean(sb2.toString(), true)) {
                                            z12 = true;
                                            String path = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                                            z13 = a.x;
                                            boolean z35 = !z13;
                                            p(j8, j11, false);
                                            if (this.k0.e(j8, j11)) {
                                                long j23 = j8;
                                                z14 = z8;
                                                long j24 = j11;
                                                int c = this.k0.c(0, j23, j24, "vibrate_");
                                                int c2 = this.k0.c(3, j23, j24, "priority_");
                                                j13 = j23;
                                                str9 = r;
                                                str10 = str8;
                                                long d2 = this.k0.d(j13, j24);
                                                if (d2 != j2) {
                                                    str11 = getMediaDataController().D0.e(d2);
                                                    z15 = true;
                                                } else {
                                                    str11 = this.k0.f(j13, j24);
                                                    z15 = false;
                                                }
                                                j12 = j24;
                                                int c3 = this.k0.c(0, j13, j12, "color_");
                                                num = c3 != 0 ? Integer.valueOf(c3) : null;
                                                i2 = c;
                                                i = c2;
                                            } else {
                                                str9 = r;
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
                                            if (!dc7Var.I || dc7Var.J) {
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
                                                i3 = dc7Var.J ? 5 : 4;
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
                                                        } catch (Exception e) {
                                                            ug4.f(e);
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
                                                    if (dc7Var.O) {
                                                        intent.putExtra("oauth_url", dc7Var.b);
                                                    }
                                                    if (dc7Var.J) {
                                                        str14 = str13;
                                                        if (dc7Var.N) {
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
                                                            intent.putExtra("storyId", Math.abs(dc7Var.j1()));
                                                            z23 = z15;
                                                            i12 = i13;
                                                        } else {
                                                            i11 = i10;
                                                            long j30 = j10;
                                                            long j31 = j9;
                                                            i12 = i4;
                                                            z23 = z15;
                                                            if (dc7Var.K) {
                                                                long[] jArr2 = new long[this.H.size()];
                                                                for (int i42 = 0; i42 < this.H.size(); i42++) {
                                                                    jArr2[i42] = ((cz7) this.H.get(i42)).a;
                                                                }
                                                                intent.putExtra("storyDialogIds", jArr2);
                                                            } else {
                                                                boolean B = gj3.B(j14);
                                                                sp6 sp6Var = this.f;
                                                                if (B) {
                                                                    z24 = z36;
                                                                    k2dVar = b2;
                                                                    bxbVar3 = bxbVar4;
                                                                    if (sp6Var.m() == 1 && j14 != r0) {
                                                                        intent.putExtra("encId", gj3.h(j14));
                                                                    }
                                                                } else {
                                                                    z24 = z36;
                                                                    if (sp6Var.m() == 1) {
                                                                        if (j20 != j2) {
                                                                            intent.putExtra("chatId", j31);
                                                                        } else if (j30 != 0) {
                                                                            intent.putExtra("userId", j30);
                                                                        }
                                                                    }
                                                                    if (!nm.q2() && !apa.A && this.f.m() == 1 && Build.VERSION.SDK_INT < 28) {
                                                                        if (bxbVar4 != null) {
                                                                            bxbVar3 = bxbVar4;
                                                                            TLRPC.ChatPhoto chatPhoto = bxbVar3.photo;
                                                                            if (chatPhoto != null && (fileLocation2 = chatPhoto.photo_small) != null && fileLocation2.volume_id != 0 && fileLocation2.local_id != 0) {
                                                                                fileLocation = fileLocation2;
                                                                                k2dVar = b2;
                                                                            }
                                                                            k2dVar = b2;
                                                                        } else {
                                                                            bxbVar3 = bxbVar4;
                                                                            if (b2 != null) {
                                                                                k2dVar = b2;
                                                                                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                                                                                if (userProfilePhoto != null && (fileLocation = userProfilePhoto.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                                                                                }
                                                                            }
                                                                            k2dVar = b2;
                                                                        }
                                                                        String str24 = str3;
                                                                        intent.putExtra(str24, this.currentAccount);
                                                                        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                        rx7Var.e(str14);
                                                                        rx7Var.F.icon = R.drawable.notification;
                                                                        rx7Var.f(16, true);
                                                                        rx7Var.i = this.M;
                                                                        rx7Var.g = activity;
                                                                        rx7Var.q = this.i0;
                                                                        rx7Var.r = true;
                                                                        rx7Var.k = true;
                                                                        rx7Var.F.when = dc7Var.k.date * j;
                                                                        rx7Var.w = -15618822;
                                                                        rx7Var.u = "msg";
                                                                        if (bxbVar3 == null && k2dVar != null && (str15 = k2dVar.phone) != null && str15.length() > 0) {
                                                                            str16 = "tel:+" + k2dVar.phone;
                                                                            if (!str16.isEmpty()) {
                                                                                rx7Var.G.add(str16);
                                                                            }
                                                                        }
                                                                        Intent intent2 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                        intent2.putExtra("messageDate", dc7Var.k.date);
                                                                        intent2.putExtra(str24, this.currentAccount);
                                                                        if (dc7Var.K) {
                                                                            intent2.putExtra("story", true);
                                                                        }
                                                                        if (dc7Var.J) {
                                                                            i22 = 1;
                                                                        } else {
                                                                            i22 = 1;
                                                                            intent2.putExtra("storyReaction", true);
                                                                        }
                                                                        rx7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2, 167772160);
                                                                        if (bitmap2 == null) {
                                                                            rx7Var.g(bitmap2);
                                                                        } else if (fileLocation != null) {
                                                                            BitmapDrawable y = zt5.z().y(fileLocation);
                                                                            if (y != null) {
                                                                                rx7Var.g(y.getBitmap());
                                                                            } else {
                                                                                try {
                                                                                    getFileLoader().getClass();
                                                                                    File N = pg4.N(fileLocation, true);
                                                                                    if (N.exists()) {
                                                                                        float M = 160.0f / nm.M(50.0f);
                                                                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                                                                        options.inSampleSize = M < 1.0f ? 1 : (int) M;
                                                                                        Bitmap decodeFile = BitmapFactory.decodeFile(N.getAbsolutePath(), options);
                                                                                        if (decodeFile != null) {
                                                                                            rx7Var.g(decodeFile);
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable unused) {
                                                                                }
                                                                            }
                                                                        }
                                                                        boolean z37 = z11;
                                                                        if (z || z37) {
                                                                            rx7Var.j = -1;
                                                                        } else if (i9 == 0) {
                                                                            rx7Var.j = 0;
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
                                                                                        rx7Var.j = -2;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 1;
                                                                                        }
                                                                                    } else if (i9 == 5) {
                                                                                        rx7Var.j = -1;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 2;
                                                                                        }
                                                                                    }
                                                                                    i14 = 0;
                                                                                }
                                                                            }
                                                                            rx7Var.j = i43;
                                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                                                i14 = 4;
                                                                            }
                                                                            i14 = 0;
                                                                        }
                                                                        if (z37 || z16) {
                                                                            i15 = i12;
                                                                            long[] jArr3 = {0, 0};
                                                                            rx7Var.F.vibrate = jArr3;
                                                                            jArr = jArr3;
                                                                            uri = null;
                                                                        } else {
                                                                            if (z13 || (sharedPreferences2.getBoolean("EnableInAppPreview", true) && str9 != null)) {
                                                                                rx7Var.k(str9.length() > 100 ? str9.substring(0, 100).replace('\n', ' ').trim() + "..." : str9);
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
                                                                                        Notification notification = rx7Var.F;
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
                                                                                        rx7Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 1) {
                                                                                        jArr = new long[]{0, 100, 0, 100};
                                                                                        rx7Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 0 || i21 == 4) {
                                                                                        rx7Var.F.defaults = 2;
                                                                                        jArr = new long[0];
                                                                                    } else if (i21 == 3) {
                                                                                        jArr = new long[]{0, 1000};
                                                                                        rx7Var.F.vibrate = jArr;
                                                                                    } else {
                                                                                        jArr = null;
                                                                                    }
                                                                                } else if (str11.equals(path)) {
                                                                                    rx7Var.h(Settings.System.DEFAULT_NOTIFICATION_URI);
                                                                                } else {
                                                                                    if (i44 >= 24) {
                                                                                        String str25 = str2;
                                                                                        if (str11.startsWith(str25) && !nm.K1(Uri.parse(str11), 0)) {
                                                                                            try {
                                                                                                Context context2 = a.b;
                                                                                                StringBuilder sb5 = new StringBuilder();
                                                                                                a.d();
                                                                                                sb5.append("org.telegram.messenger.beta");
                                                                                                sb5.append(".provider");
                                                                                                Uri c4 = FileProvider.c(context2, sb5.toString(), new File(str11.replace(str25, str10)));
                                                                                                a.b.grantUriPermission("com.android.systemui", c4, 1);
                                                                                                rx7Var.h(c4);
                                                                                            } catch (Exception unused2) {
                                                                                                rx7Var.h(Uri.parse(str11));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    rx7Var.h(Uri.parse(str11));
                                                                                }
                                                                            }
                                                                            uri = null;
                                                                            if (i12 == 0) {
                                                                            }
                                                                            i21 = i11;
                                                                            if (i21 != 2) {
                                                                            }
                                                                        }
                                                                        if (!nm.q2() && !apa.A && dc7Var.D0() == 777000) {
                                                                            TLRPC.ReplyMarkup replyMarkup = dc7Var.k.reply_markup;
                                                                            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                                                                ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList3 = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                                                                                int size = arrayList3.size();
                                                                                int i45 = 0;
                                                                                boolean z38 = false;
                                                                                while (i45 < size) {
                                                                                    TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList3.get(i45);
                                                                                    int size2 = keyboardInlineButtonRow.buttons.size();
                                                                                    boolean z39 = z38;
                                                                                    int i46 = 0;
                                                                                    while (i46 < size2) {
                                                                                        TL_keyboard.KeyboardInlineButton keyboardInlineButton = keyboardInlineButtonRow.buttons.get(i46);
                                                                                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) hmd.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                                                                        if (tL_inlineButtonTypeCallback != null) {
                                                                                            uri3 = uri;
                                                                                            i18 = i14;
                                                                                            i19 = size;
                                                                                            Intent intent3 = new Intent(a.b, (Class<?>) NotificationCallbackReceiver.class);
                                                                                            intent3.putExtra(str24, this.currentAccount);
                                                                                            i20 = i15;
                                                                                            long j32 = j14;
                                                                                            intent3.putExtra("did", j32);
                                                                                            byte[] bArr = tL_inlineButtonTypeCallback.data;
                                                                                            if (bArr != null) {
                                                                                                intent3.putExtra("data", bArr);
                                                                                            }
                                                                                            intent3.putExtra("mid", dc7Var.j1());
                                                                                            String str26 = keyboardInlineButton.text;
                                                                                            Context context3 = a.b;
                                                                                            int i47 = this.L;
                                                                                            j14 = j32;
                                                                                            this.L = i47 + 1;
                                                                                            rx7Var.a(0, PendingIntent.getBroadcast(context3, i47, intent3, 167772160), str26);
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
                                                                                if (!z25 && Build.VERSION.SDK_INT < 24 && apa.q.length() == 0 && u()) {
                                                                                    Intent intent4 = new Intent(a.b, (Class<?>) PopupReplyReceiver.class);
                                                                                    intent4.putExtra(str24, this.currentAccount);
                                                                                    rx7Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent4, 167772160), fj6.L0(2131745792));
                                                                                }
                                                                                X(rx7Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
                                                                                R();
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
                                                                            rx7Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent42, 167772160), fj6.L0(2131745792));
                                                                        }
                                                                        X(rx7Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
                                                                        R();
                                                                        return;
                                                                    }
                                                                    k2dVar = b2;
                                                                    bxbVar3 = bxbVar4;
                                                                }
                                                                fileLocation = null;
                                                                String str242 = str3;
                                                                intent.putExtra(str242, this.currentAccount);
                                                                PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                rx7Var.e(str14);
                                                                rx7Var.F.icon = R.drawable.notification;
                                                                rx7Var.f(16, true);
                                                                rx7Var.i = this.M;
                                                                rx7Var.g = activity2;
                                                                rx7Var.q = this.i0;
                                                                rx7Var.r = true;
                                                                rx7Var.k = true;
                                                                rx7Var.F.when = dc7Var.k.date * j;
                                                                rx7Var.w = -15618822;
                                                                rx7Var.u = "msg";
                                                                if (bxbVar3 == null) {
                                                                    str16 = "tel:+" + k2dVar.phone;
                                                                    if (!str16.isEmpty()) {
                                                                    }
                                                                }
                                                                Intent intent22 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                intent22.putExtra("messageDate", dc7Var.k.date);
                                                                intent22.putExtra(str242, this.currentAccount);
                                                                if (dc7Var.K) {
                                                                }
                                                                if (dc7Var.J) {
                                                                }
                                                                rx7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22, 167772160);
                                                                if (bitmap2 == null) {
                                                                }
                                                                boolean z372 = z11;
                                                                if (z) {
                                                                }
                                                                rx7Var.j = -1;
                                                            }
                                                        }
                                                    } else {
                                                        intent.putExtra("storyId", Math.abs(dc7Var.j1()));
                                                        i11 = i10;
                                                        i12 = i4;
                                                        str14 = str13;
                                                        z23 = z15;
                                                    }
                                                    z24 = z36;
                                                    k2dVar = b2;
                                                    bxbVar3 = bxbVar4;
                                                    fileLocation = null;
                                                    String str2422 = str3;
                                                    intent.putExtra(str2422, this.currentAccount);
                                                    PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                    rx7Var.e(str14);
                                                    rx7Var.F.icon = R.drawable.notification;
                                                    rx7Var.f(16, true);
                                                    rx7Var.i = this.M;
                                                    rx7Var.g = activity22;
                                                    rx7Var.q = this.i0;
                                                    rx7Var.r = true;
                                                    rx7Var.k = true;
                                                    rx7Var.F.when = dc7Var.k.date * j;
                                                    rx7Var.w = -15618822;
                                                    rx7Var.u = "msg";
                                                    if (bxbVar3 == null) {
                                                    }
                                                    Intent intent222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                    intent222.putExtra("messageDate", dc7Var.k.date);
                                                    intent222.putExtra(str2422, this.currentAccount);
                                                    if (dc7Var.K) {
                                                    }
                                                    if (dc7Var.J) {
                                                    }
                                                    rx7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222, 167772160);
                                                    if (bitmap2 == null) {
                                                    }
                                                    boolean z3722 = z11;
                                                    if (z) {
                                                    }
                                                    rx7Var.j = -1;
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
                                            if (dc7Var.O) {
                                            }
                                            if (dc7Var.J) {
                                            }
                                            z24 = z362;
                                            k2dVar = b2;
                                            bxbVar3 = bxbVar4;
                                            fileLocation = null;
                                            String str24222 = str3;
                                            intent5.putExtra(str24222, this.currentAccount);
                                            PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent5, 1140850688);
                                            rx7Var.e(str14);
                                            rx7Var.F.icon = R.drawable.notification;
                                            rx7Var.f(16, true);
                                            rx7Var.i = this.M;
                                            rx7Var.g = activity222;
                                            rx7Var.q = this.i0;
                                            rx7Var.r = true;
                                            rx7Var.k = true;
                                            rx7Var.F.when = dc7Var.k.date * j;
                                            rx7Var.w = -15618822;
                                            rx7Var.u = "msg";
                                            if (bxbVar3 == null) {
                                            }
                                            Intent intent2222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                            intent2222.putExtra("messageDate", dc7Var.k.date);
                                            intent2222.putExtra(str24222, this.currentAccount);
                                            if (dc7Var.K) {
                                            }
                                            if (dc7Var.J) {
                                            }
                                            rx7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2222, 167772160);
                                            if (bitmap2 == null) {
                                            }
                                            boolean z37222 = z11;
                                            if (z) {
                                            }
                                            rx7Var.j = -1;
                                        }
                                    } else {
                                        j11 = j6;
                                    }
                                    z12 = z10;
                                    String path2 = Settings.System.DEFAULT_NOTIFICATION_URI.getPath();
                                    z13 = a.x;
                                    boolean z352 = !z13;
                                    p(j8, j11, false);
                                    if (this.k0.e(j8, j11)) {
                                    }
                                    String str222 = str5;
                                    if (dc7Var.I) {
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
                                    i3 = dc7Var.J ? 5 : 4;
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
                                    if (dc7Var.O) {
                                    }
                                    if (dc7Var.J) {
                                    }
                                    z24 = z3622;
                                    k2dVar = b2;
                                    bxbVar3 = bxbVar4;
                                    fileLocation = null;
                                    String str242222 = str3;
                                    intent52.putExtra(str242222, this.currentAccount);
                                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent52, 1140850688);
                                    rx7Var.e(str14);
                                    rx7Var.F.icon = R.drawable.notification;
                                    rx7Var.f(16, true);
                                    rx7Var.i = this.M;
                                    rx7Var.g = activity2222;
                                    rx7Var.q = this.i0;
                                    rx7Var.r = true;
                                    rx7Var.k = true;
                                    rx7Var.F.when = dc7Var.k.date * j;
                                    rx7Var.w = -15618822;
                                    rx7Var.u = "msg";
                                    if (bxbVar3 == null) {
                                    }
                                    Intent intent22222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent22222.putExtra("messageDate", dc7Var.k.date);
                                    intent22222.putExtra(str242222, this.currentAccount);
                                    if (dc7Var.K) {
                                    }
                                    if (dc7Var.J) {
                                    }
                                    rx7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22222, 167772160);
                                    if (bitmap2 == null) {
                                    }
                                    boolean z372222 = z11;
                                    if (z) {
                                    }
                                    rx7Var.j = -1;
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
                            p(j8, j11, false);
                            if (this.k0.e(j8, j11)) {
                            }
                            String str2222 = str5;
                            if (dc7Var.I) {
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
                            i3 = dc7Var.J ? 5 : 4;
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
                            if (dc7Var.O) {
                            }
                            if (dc7Var.J) {
                            }
                            z24 = z36222;
                            k2dVar = b2;
                            bxbVar3 = bxbVar4;
                            fileLocation = null;
                            String str2422222 = str3;
                            intent522.putExtra(str2422222, this.currentAccount);
                            PendingIntent activity22222 = PendingIntent.getActivity(a.b, 0, intent522, 1140850688);
                            rx7Var.e(str14);
                            rx7Var.F.icon = R.drawable.notification;
                            rx7Var.f(16, true);
                            rx7Var.i = this.M;
                            rx7Var.g = activity22222;
                            rx7Var.q = this.i0;
                            rx7Var.r = true;
                            rx7Var.k = true;
                            rx7Var.F.when = dc7Var.k.date * j;
                            rx7Var.w = -15618822;
                            rx7Var.u = "msg";
                            if (bxbVar3 == null) {
                            }
                            Intent intent222222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                            intent222222.putExtra("messageDate", dc7Var.k.date);
                            intent222222.putExtra(str2422222, this.currentAccount);
                            if (dc7Var.K) {
                            }
                            if (dc7Var.J) {
                            }
                            rx7Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222222, 167772160);
                            if (bitmap2 == null) {
                            }
                            boolean z3722222 = z11;
                            if (z) {
                            }
                            rx7Var.j = -1;
                        }
                    } else {
                        str4 = L0;
                    }
                    L02 = str4;
                    if (z4) {
                    }
                    rx7 rx7Var2 = new rx7(a.b);
                    bxb bxbVar42 = bxbVar2;
                    if (this.a.size() > 1) {
                    }
                    sharedPreferences = d;
                    j10 = j22;
                    String str192 = str;
                    boolean[] zArr22 = new boolean[1];
                    r = r(dc7Var, zArr22);
                    if (dc7Var.k.silent) {
                    }
                    if (r == null) {
                    }
                }
            }
            L0 = z32 ? j20 != j2 ? fj6.L0(2131747553) : fj6.L0(2131747550) : fj6.L0(R.string.AppName);
            z5 = false;
            if (dc7Var.I) {
            }
            str4 = L0;
            if (!d.getBoolean("EnableReactionsPreview", true)) {
            }
            L02 = str4;
            if (z4) {
            }
            rx7 rx7Var22 = new rx7(a.b);
            bxb bxbVar422 = bxbVar2;
            if (this.a.size() > 1) {
            }
            sharedPreferences = d;
            j10 = j22;
            String str1922 = str;
            boolean[] zArr222 = new boolean[1];
            r = r(dc7Var, zArr222);
            if (dc7Var.k.silent) {
            }
            if (r == null) {
            }
        } catch (Exception e2) {
            ug4.f(e2);
        }
    }

    public final void a0(long j, String str) {
        o0.b(new oj6((Object) this, (Object) str, j, (byte) 24));
    }

    public final void b(dc7 dc7Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                arrayList.add(0, dc7Var);
                return;
            } else if (((dc7) arrayList.get(i)).j1() == dc7Var.j1() && dc7.E0(((dc7) arrayList.get(i)).k) == dc7.E0(dc7Var.k) && ((dc7) arrayList.get(i)).K == dc7Var.K) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b0(int i) {
        SharedPreferences d = getAccountInstance().d();
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        if (i == 4 || i == 5) {
            mpd mpdVar = new mpd();
            mpdVar.settings = new vnc();
            boolean z = d.getBoolean("EnableReactionsMessages", true);
            unc uncVar = unc.a;
            unc uncVar2 = unc.b;
            if (z) {
                mpdVar.settings.flags |= 1;
                boolean z2 = d.getBoolean("EnableReactionsMessagesContacts", false);
                vnc vncVar = mpdVar.settings;
                if (z2) {
                    vncVar.messages_notify_from = uncVar2;
                } else {
                    vncVar.messages_notify_from = uncVar;
                }
            }
            if (d.getBoolean("EnableReactionsStories", true)) {
                mpdVar.settings.flags |= 2;
                boolean z3 = d.getBoolean("EnableReactionsStoriesContacts", false);
                vnc vncVar2 = mpdVar.settings;
                if (z3) {
                    vncVar2.stories_notify_from = uncVar2;
                } else {
                    vncVar2.stories_notify_from = uncVar;
                }
            }
            mpdVar.settings.show_previews = d.getBoolean("EnableReactionsPreview", true);
            mpdVar.settings.sound = m(d, "ReactionSound", "ReactionSoundDocId", "ReactionSoundPath");
            getConnectionsManager().sendRequest(mpdVar, new bg1(b));
            return;
        }
        cqd cqdVar = new cqd();
        h8c h8cVar = new h8c();
        cqdVar.settings = h8cVar;
        h8cVar.flags = 5;
        if (i == 0) {
            cqdVar.peer = new u7c(b3);
            cqdVar.settings.mute_until = d.getInt("EnableGroup2", 0);
            cqdVar.settings.show_previews = d.getBoolean("EnablePreviewGroup", true);
            h8c h8cVar2 = cqdVar.settings;
            h8cVar2.flags |= 8;
            h8cVar2.sound = m(d, "GroupSound", "GroupSoundDocId", "GroupSoundPath");
        } else if (i == 1 || i == 3) {
            cqdVar.peer = new u7c(b);
            cqdVar.settings.mute_until = d.getInt("EnableAll2", 0);
            cqdVar.settings.show_previews = d.getBoolean("EnablePreviewAll", true);
            h8c h8cVar3 = cqdVar.settings;
            h8cVar3.flags |= 128;
            h8cVar3.stories_hide_sender = d.getBoolean("EnableHideStoriesSenders", false);
            if (d.contains("EnableAllStories")) {
                h8c h8cVar4 = cqdVar.settings;
                h8cVar4.flags |= 64;
                h8cVar4.stories_muted = !d.getBoolean("EnableAllStories", true);
            }
            h8c h8cVar5 = cqdVar.settings;
            h8cVar5.flags |= 8;
            h8cVar5.sound = m(d, "GlobalSound", "GlobalSoundDocId", "GlobalSoundPath");
            h8c h8cVar6 = cqdVar.settings;
            h8cVar6.flags |= 256;
            h8cVar6.stories_sound = m(d, "StoriesSound", "StoriesSoundDocId", "StoriesSoundPath");
        } else {
            cqdVar.peer = new u7c(b2);
            cqdVar.settings.mute_until = d.getInt("EnableChannel2", 0);
            cqdVar.settings.show_previews = d.getBoolean("EnablePreviewChannel", true);
            h8c h8cVar7 = cqdVar.settings;
            h8cVar7.flags |= 8;
            h8cVar7.sound = m(d, "ChannelSound", "ChannelSoundDocId", "ChannelSoundPath");
        }
        getConnectionsManager().sendRequest(cqdVar, new bg1(b));
    }

    public final void c0(long j, long j2, boolean z) {
        dz7 dz7Var;
        if (z) {
            getNotificationCenter().k(ex7.h0, new Object[0]);
        }
        if (gj3.B(j)) {
            return;
        }
        SharedPreferences d = getAccountInstance().d();
        cqd cqdVar = new cqd();
        cqdVar.settings = new h8c();
        String p = p(j, j2, false);
        h8c h8cVar = cqdVar.settings;
        h8cVar.flags |= 1;
        h8cVar.show_previews = d.getBoolean("content_preview_" + p, true);
        h8c h8cVar2 = cqdVar.settings;
        byte b = 2;
        h8cVar2.flags |= 2;
        h8cVar2.silent = d.getBoolean("silent_" + p, false);
        if (d.contains("stories_" + p)) {
            h8c h8cVar3 = cqdVar.settings;
            h8cVar3.flags |= 64;
            h8cVar3.stories_muted = !d.getBoolean("stories_" + p, true);
        }
        int i = d.getInt("notify2_" + p(j, j2, false), -1);
        if (i != -1) {
            h8c h8cVar4 = cqdVar.settings;
            h8cVar4.flags |= 4;
            if (i == 3) {
                h8cVar4.mute_until = d.getInt("notifyuntil_" + p(j, j2, false), 0);
            } else {
                h8cVar4.mute_until = i != 2 ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
        }
        long j3 = d.getLong("sound_document_id_" + p(j, j2, false), 0L);
        String string = d.getString("sound_path_" + p(j, j2, false), null);
        h8c h8cVar5 = cqdVar.settings;
        h8cVar5.flags = h8cVar5.flags | 8;
        if (j3 != 0) {
            ljc ljcVar = new ljc();
            ljcVar.id = j3;
            cqdVar.settings.sound = ljcVar;
        } else if (string == null) {
            h8cVar5.sound = new ijc();
        } else if (string.equalsIgnoreCase("NoSound")) {
            cqdVar.settings.sound = new kjc();
        } else {
            jjc jjcVar = new jjc();
            jjcVar.title = d.getString("sound_" + p(j, j2, false), null);
            jjcVar.data = string;
            cqdVar.settings.sound = jjcVar;
        }
        if (j2 == 0 || j == getUserConfig().e()) {
            dz7Var = this;
            int i2 = dz7Var.currentAccount;
            if (j >= 0 || !qe2.Y(mk7.w1(i2).O0(Long.valueOf(-j)))) {
                x7c x7cVar = new x7c();
                x7cVar.peer = dz7Var.getMessagesController().n1(j);
                cqdVar.peer = x7cVar;
            } else {
                v7c v7cVar = new v7c();
                v7cVar.community = dz7Var.getMessagesController().j1(-j);
                cqdVar.peer = v7cVar;
            }
        } else {
            w7c w7cVar = new w7c();
            w7cVar.peer = getMessagesController().n1(j);
            w7cVar.top_msg_id = (int) j2;
            cqdVar.peer = w7cVar;
            dz7Var = this;
        }
        dz7Var.getConnectionsManager().sendRequest(cqdVar, new bg1(b));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0027, B:16:0x005f, B:17:0x0067, B:20:0x007b, B:22:0x009a, B:24:0x00a6, B:25:0x00ac, B:27:0x00b4, B:29:0x00b8, B:31:0x00bb, B:33:0x00c8, B:35:0x00cc, B:37:0x00d1, B:38:0x00d8, B:40:0x00dc, B:41:0x00e1, B:43:0x0106, B:44:0x010e, B:46:0x0117, B:48:0x013f, B:50:0x014a, B:55:0x0158, B:59:0x0175, B:60:0x017c, B:61:0x017d, B:64:0x0122, B:67:0x012f, B:69:0x0134, B:70:0x010a, B:71:0x0181, B:72:0x0188, B:73:0x0189, B:74:0x0190, B:76:0x0077, B:77:0x0063), top: B:12:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0189 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0027, B:16:0x005f, B:17:0x0067, B:20:0x007b, B:22:0x009a, B:24:0x00a6, B:25:0x00ac, B:27:0x00b4, B:29:0x00b8, B:31:0x00bb, B:33:0x00c8, B:35:0x00cc, B:37:0x00d1, B:38:0x00d8, B:40:0x00dc, B:41:0x00e1, B:43:0x0106, B:44:0x010e, B:46:0x0117, B:48:0x013f, B:50:0x014a, B:55:0x0158, B:59:0x0175, B:60:0x017c, B:61:0x017d, B:64:0x0122, B:67:0x012f, B:69:0x0134, B:70:0x010a, B:71:0x0181, B:72:0x0188, B:73:0x0189, B:74:0x0190, B:76:0x0077, B:77:0x0063), top: B:12:0x0027 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String d(rx7 rx7Var, long j, String str, k2d k2dVar, bxb bxbVar, gh8 gh8Var, boolean z) {
        Bitmap bitmap;
        IconCompat d;
        if (Build.VERSION.SDK_INT < 29 || !apa.l0) {
            return null;
        }
        if (qe2.T(bxbVar) && !bxbVar.megagroup) {
            return null;
        }
        try {
            String str2 = "ndid_" + j;
            Intent intent = new Intent(a.b, (Class<?>) OpenChatReceiver.class);
            intent.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
            if (j > 0) {
                intent.putExtra("userId", j);
            } else {
                intent.putExtra("chatId", -j);
            }
            Context context = a.b;
            ota otaVar = new ota();
            otaVar.a = context;
            otaVar.b = str2;
            otaVar.e = bxbVar != null ? str : faf.k(k2dVar, true);
            otaVar.f = str;
            new Intent("android.intent.action.VIEW");
            otaVar.c = new Intent[]{intent};
            otaVar.l = true;
            otaVar.k = new ql6(str2);
            if (gh8Var != null) {
                otaVar.i = new gh8[]{gh8Var};
                IconCompat iconCompat = gh8Var.b;
                otaVar.h = iconCompat;
                if (iconCompat != null) {
                    bitmap = iconCompat.f();
                    if (!TextUtils.isEmpty(otaVar.e)) {
                        throw new IllegalArgumentException("Shortcut must have a non-empty label");
                    }
                    Intent[] intentArr = otaVar.c;
                    if (intentArr == null || intentArr.length == 0) {
                        throw new IllegalArgumentException("Shortcut must have an intent");
                    }
                    tta.n(a.b, otaVar);
                    String str3 = otaVar.b;
                    rx7Var.z = str3;
                    if (rx7Var.A == null) {
                        ql6 ql6Var = otaVar.k;
                        if (ql6Var != null) {
                            rx7Var.A = ql6Var;
                        } else if (str3 != null) {
                            rx7Var.A = new ql6(str3);
                        }
                    }
                    if (rx7Var.e == null) {
                        rx7Var.e(otaVar.e);
                    }
                    Intent intent2 = new Intent(a.b, (Class<?>) BubbleActivity.class);
                    intent2.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                    if (gj3.D(j)) {
                        intent2.putExtra("userId", j);
                    } else {
                        intent2.putExtra("chatId", -j);
                    }
                    intent2.putExtra("currentAccount", this.currentAccount);
                    if (bitmap != null) {
                        d = new IconCompat(5);
                        d.b = bitmap;
                    } else if (k2dVar != null) {
                        d = IconCompat.d(a.b, k2dVar.bot ? R.drawable.book_bot : R.drawable.book_user);
                    } else {
                        d = IconCompat.d(a.b, R.drawable.book_group);
                    }
                    if (!z) {
                        rx7Var.E = null;
                        return str2;
                    }
                    PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 167772160);
                    if (activity == null) {
                        throw new NullPointerException("Bubble requires non-null pending intent");
                    }
                    int i = (this.J > j ? 1 : (this.J == j ? 0 : -1)) == 0 ? 2 : 0;
                    int max = Math.max(nm.M(640.0f), 0);
                    px7 px7Var = new px7();
                    px7Var.a = activity;
                    px7Var.b = d;
                    px7Var.c = max;
                    px7Var.d = i & (-2);
                    rx7Var.E = px7Var;
                    return str2;
                }
            }
            bitmap = null;
            if (!TextUtils.isEmpty(otaVar.e)) {
            }
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public final void d0() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            Iterator it = ((cz7) arrayList.get(i)).c.values().iterator();
            while (it.hasNext()) {
                j = Math.min(j, ((Long) ((Pair) it.next()).second).longValue());
            }
            i++;
        }
        js3 js3Var = o0;
        ry7 ry7Var = this.m0;
        js3Var.a(ry7Var);
        long currentTimeMillis = j - System.currentTimeMillis();
        if (j != Long.MAX_VALUE) {
            js3Var.c(ry7Var, Math.max(0L, currentTimeMillis));
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.a2) {
            o0.b(new lv7(this, (String) objArr[0], (byte) 8));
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
    public final String e0(long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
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
                    NotificationChannel f = dn7.f(notificationChannels.get(i11));
                    List<NotificationChannel> list = notificationChannels;
                    String id = f.getId();
                    if (id.startsWith(str40)) {
                        str4 = str40;
                        int importance = f.getImportance();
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
                                    } catch (Exception e) {
                                        e = e;
                                        str3 = str38;
                                        z4 = true;
                                        ug4.g(e, true);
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
                                        String o = zt6.o(str41, "_", a);
                                        string = d2.getString(o, null);
                                        String string2 = d2.getString(o.concat("_s"), null);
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
                                    } catch (Exception e2) {
                                        e = e2;
                                        z4 = true;
                                        ug4.g(e, true);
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
                                        String o2 = zt6.o(str412, "_", a);
                                        string = d22.getString(o2, null);
                                        String string22 = d22.getString(o2.concat("_s"), null);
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
            } catch (Exception e3) {
                e = e3;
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
                k2d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
                if (b2 == null) {
                    getUserConfig().f();
                    sb4 = "";
                    str6 = "reactions";
                } else {
                    StringBuilder sb8 = new StringBuilder(" (");
                    str6 = "reactions";
                    sb8.append(jx2.m(0, b2.first_name, b2.last_name));
                    sb8.append(")");
                    sb4 = sb8.toString();
                }
                ArrayList arrayList = new ArrayList();
                if (str51 != null) {
                    ml.f();
                    arrayList.add(new NotificationChannelGroup(str51, fj6.M0(2131747453, null).concat(sb4)));
                }
                if (str50 != null) {
                    ml.f();
                    str37 = null;
                    arrayList.add(new NotificationChannelGroup(str50, fj6.M0(2131747439, null).concat(sb4)));
                } else {
                    str37 = null;
                }
                if (str48 != null) {
                    ml.f();
                    arrayList.add(new NotificationChannelGroup(str48, fj6.M0(2131747397, str37).concat(sb4)));
                }
                if (str49 != null) {
                    ml.f();
                    arrayList.add(new NotificationChannelGroup(str49, fj6.M0(2131747409, str37).concat(sb4)));
                }
                if (str47 != null) {
                    ml.f();
                    arrayList.add(new NotificationChannelGroup(str47, fj6.M0(2131747410, str37).concat(sb4)));
                }
                if (str52 != null) {
                    ml.f();
                    arrayList.add(new NotificationChannelGroup(str52, fj6.M0(2131747423, str37).concat(sb4)));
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
        boolean z18 = z && gj3.B(j);
        z5 = z2 && str15 != null && d222.getBoolean(str15, false);
        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
        if (a != null && a.length() > 5) {
            a = a.substring(0, 5);
        }
        if (z3) {
            str4122 = "silent";
            str19 = fj6.M0(2131747404, null);
        } else {
            if (z) {
                a0 = fj6.M0(z2 ? 2131747437 : 2131747448, null);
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
                a0 = z2 ? fj6.a0(null, null, 2131747451, str) : str;
                str4122 = (z2 ? "org.telegram.keyia" : "org.telegram.key") + j + "_" + j2;
            }
            str19 = a0;
        }
        String o22 = zt6.o(str4122, "_", a);
        string = d222.getString(o22, null);
        String string222 = d222.getString(o22.concat("_s"), null);
        StringBuilder sb522 = new StringBuilder();
        if (string != null) {
            NotificationChannel notificationChannel = q0.getNotificationChannel(string);
            if (z21.a) {
                str32 = "_";
                sharedPreferences = d222;
                ug4.b("current channel for " + string + " = " + notificationChannel);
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
                    if (z21.a) {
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
                if (z21.a) {
                    StringBuilder sb9 = new StringBuilder("current channel settings for ");
                    sb9.append(string);
                    sb9.append(" = ");
                    sb9.append((Object) sb522);
                    sb9.append(" old = ");
                    y69.r(string222, sb9);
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
                                        edit6.putInt(k(i6), ConnectionsManager.DEFAULT_DATACENTER_ID);
                                    }
                                }
                                b0(i6);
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
                                sb10.append(p(j, 0L, false));
                                edit6.putBoolean(sb10.toString(), false);
                                i10 = lightColor;
                                editor2 = edit6;
                            } else {
                                editor2 = edit6;
                                j5 = 0;
                                i10 = lightColor;
                                editor2.putInt("notify2_" + p(j, 0L, false), 2);
                            }
                            editor3 = editor2;
                            j3 = j5;
                            z16 = z9;
                            c0(j, 0L, true);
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
                                        edit7.putInt(k(i6), 0);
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
                                    editor.putInt(zt6.n(j4, str3), z13 ? 0 : 2);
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
                    sharedPreferences.edit().putString(o22, str26).putString(o22.concat("_s"), str28).commit();
                    if (z21.a) {
                        ug4.b("change edited channel " + str26);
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
                        } catch (Exception e4) {
                            ug4.g(e4, true);
                        }
                        if (z21.a) {
                            ug4.b("delete channel by settings change ".concat(str26));
                        }
                        str29 = str28;
                        str30 = null;
                        if (str30 == null) {
                            int i15 = this.currentAccount;
                            str30 = z ? i15 + "channel_" + o22 + str22 + Utilities.b.nextLong() : i15 + "channel_" + j4 + str22 + Utilities.b.nextLong();
                            ml.g();
                            if (z6) {
                                uri2 = null;
                                str31 = fj6.M0(2131745222, null);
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
                                if (z21.a) {
                                    ug4.b("create new channel ".concat(str30));
                                }
                                this.S = SystemClock.elapsedRealtime();
                                q0.createNotificationChannel(notificationChannel2);
                                sharedPreferences.edit().putString(o22, str30).putString(o22.concat("_s"), str29).commit();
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
                            if (z21.a) {
                            }
                            this.S = SystemClock.elapsedRealtime();
                            q0.createNotificationChannel(notificationChannel2);
                            sharedPreferences.edit().putString(o22, str30).putString(o22.concat("_s"), str29).commit();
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

    public final void f(long j, long j2) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new sy7(this, j, j2, (byte) 1));
    }

    public final void g(int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new xy7(this, i, (byte) 8));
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
                        ug4.g(e, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel global internal ".concat(string));
                    }
                }
                String str2 = i == 2 ? "channels_ia" : i == 0 ? "groups_ia" : i == 3 ? "stories_ia" : (i == 4 || i == 5) ? "reactions_ia" : "private_ia";
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel global internal ".concat(string2));
                    }
                }
                edit.remove(i == 2 ? "overwrite_channel" : i == 0 ? "overwrite_group" : i == 3 ? "overwrite_stories" : (i == 4 || i == 5) ? "overwrite_reactions" : "overwrite_private");
                edit.commit();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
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
                        ug4.g(e, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel internal ".concat(string));
                    }
                }
                String str2 = "org.telegram.keyia" + j;
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                    if (z21.a) {
                        ug4.b("delete channel internal ".concat(string2));
                    }
                }
                edit.commit();
            } catch (Exception e3) {
                ug4.g(e3, true);
            }
        }
    }

    public final void j() {
        sp6 sp6Var = this.h;
        ug4.b("NotificationsController dismissNotification");
        try {
            p0.b(this.h0, null);
            this.a.clear();
            this.c.b();
            this.n.b();
            for (int i = 0; i < sp6Var.m(); i++) {
                if (!this.y.contains(Long.valueOf(sp6Var.j(i)))) {
                    p0.b(((Integer) sp6Var.n(i)).intValue(), null);
                }
            }
            sp6Var.b();
            nm.h3(new ln6((byte) 10));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final int o(long j, long j2) {
        int c = this.k0.c(-1, j, j2, "notify2_");
        if (c != 3 || this.k0.c(0, j, j2, "notifyuntil_") < getConnectionsManager().getCurrentTime()) {
            return c;
        }
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0200, code lost:
    
        if (r15.getBoolean("EnablePreviewAll", true) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:713:0x108a, code lost:
    
        if (dc7.Y4(r3.document) != false) goto L738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:714:0x1098, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:735:0x1096, code lost:
    
        if ((((yhc) r7).flags & 4) != 0) goto L738;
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
    public final String q(dc7 dc7Var, String[] strArr, boolean[] zArr) {
        long j;
        String s;
        long j2;
        bxb bxbVar;
        char c;
        String G;
        String s2;
        char c2;
        CharSequence charSequence;
        char c3;
        CharSequence charSequence2;
        char c4;
        CharSequence charSequence3;
        zhc zhcVar;
        ukc ukcVar;
        zhc zhcVar2;
        ukc ukcVar2;
        if (nm.q2() || apa.A) {
            return fj6.L0(2131747551);
        }
        TLRPC.Message message = dc7Var.k;
        boolean z = dc7Var.f;
        String str = dc7Var.b;
        long j3 = message.dialog_id;
        ukc ukcVar3 = message.peer_id;
        long j4 = ukcVar3.chat_id;
        if (j4 == 0) {
            j4 = ukcVar3.channel_id;
        }
        long j5 = ukcVar3.user_id;
        zArr[0] = true;
        SharedPreferences d = getAccountInstance().d();
        boolean y = zt6.y("content_preview_", j3, d, true);
        boolean z2 = false;
        if (dc7Var.w3()) {
            if (j4 != 0) {
                if (dc7Var.k.peer_id.channel_id == 0 || dc7Var.N4()) {
                    strArr[0] = dc7Var.c;
                } else if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!y || (z ? !d.getBoolean("EnablePreviewChannel", true) : !d.getBoolean("EnablePreviewGroup", true))) {
                    zArr[0] = false;
                    return (dc7Var.k.peer_id.channel_id == 0 || dc7Var.N4()) ? fj6.Z(2131747522, dc7Var.c, str) : fj6.Z(2131752297, str);
                }
            } else if (j5 != 0) {
                if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!y || !d.getBoolean("EnablePreviewAll", true)) {
                    zArr[0] = false;
                    return fj6.L0(2131748209);
                }
            }
            return O(dc7Var);
        }
        long e = getUserConfig().e();
        if (j5 == 0) {
            j5 = dc7Var.d1();
            if (j5 == 0) {
                j5 = -j4;
            }
        } else if (j5 == e) {
            j5 = dc7Var.d1();
        }
        if (j3 == 0) {
            if (j4 != 0) {
                j3 = -j4;
            } else if (j5 != 0) {
                j3 = j5;
            }
        }
        if (faf.A(j3) && (zhcVar2 = dc7Var.k.fwd_from) != null && (ukcVar2 = zhcVar2.from_id) != null) {
            j5 = dc7.G1(ukcVar2);
        }
        if (j5 > 0) {
            j = e;
            k2d b2 = getMessagesController().b2(Long.valueOf(j5));
            if (b2 != null) {
                s = faf.r(b2);
                if (j4 != 0) {
                    strArr[0] = s;
                } else if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = s;
                } else {
                    strArr[0] = null;
                }
            }
            s = null;
        } else {
            j = e;
            bxb O0 = getMessagesController().O0(Long.valueOf(-j5));
            if (O0 != null) {
                s = s(O0);
                strArr[0] = s;
            }
            s = null;
        }
        if (s != null && j5 > 0 && faf.A(j3) && (zhcVar = dc7Var.k.fwd_from) != null && (ukcVar = zhcVar.saved_from_peer) != null) {
            long G1 = dc7.G1(ukcVar);
            if (gj3.y(G1)) {
                j2 = j3;
                bxb O02 = getMessagesController().O0(Long.valueOf(-G1));
                if (O02 != null) {
                    StringBuilder l = h50.l(s, " @ ");
                    l.append(s(O02));
                    s = l.toString();
                    if (strArr[0] != null) {
                        strArr[0] = s;
                    }
                }
                if (s != null) {
                    if (j4 != 0) {
                        bxbVar = getMessagesController().O0(Long.valueOf(j4));
                        if (bxbVar != null) {
                            if (qe2.T(bxbVar) && !bxbVar.megagroup && Build.VERSION.SDK_INT <= 27) {
                                strArr[0] = null;
                            }
                        }
                    } else {
                        bxbVar = null;
                    }
                    if (gj3.B(j2)) {
                        strArr[0] = null;
                        return fj6.L0(2131747551);
                    }
                    boolean z3 = qe2.T(bxbVar) && !bxbVar.megagroup;
                    TLRPC.Message message2 = dc7Var.k;
                    if (message2 != null && message2.rich_message != null) {
                        return dc7Var.v.toString();
                    }
                    if (y) {
                        boolean z4 = (j4 != 0 || j5 == 0) ? true : true;
                        if (j4 != 0) {
                            if (!z3) {
                            }
                            TLRPC.Message message3 = dc7Var.k;
                            if (!(message3 instanceof TLRPC.TL_messageService)) {
                                if (dc7Var.T3()) {
                                    return !TextUtils.isEmpty(dc7Var.k.message) ? O(dc7Var) : fj6.L0(2131748209);
                                }
                                if (dc7Var.D == 29 && (dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7.r1(dc7Var);
                                    int size = tL_messageMediaPaidMedia.extended_media.size();
                                    boolean z5 = false;
                                    for (int i = 0; i < size; i++) {
                                        whc whcVar = tL_messageMediaPaidMedia.extended_media.get(i);
                                        if (whcVar instanceof xhc) {
                                            TLRPC.MessageMedia messageMedia = ((xhc) whcVar).media;
                                            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                            }
                                            z5 = false;
                                        } else if (whcVar instanceof yhc) {
                                        }
                                        if (z5) {
                                            break;
                                        }
                                    }
                                    if (size == 1) {
                                        G = fj6.L0(z5 ? 2131753886 : 2131753901);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G = fj6.G(size, z5 ? "Media" : "Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = G;
                                    return fj6.Z(2131753902, objArr);
                                }
                                if (dc7Var.g5()) {
                                    return fj6.L0(2131753904);
                                }
                                if (dc7Var.t4()) {
                                    return fj6.L0(2131753903);
                                }
                                TLRPC.Message message4 = dc7Var.k;
                                if (message4.media instanceof TLRPC.TL_messageMediaPhoto) {
                                    if (TextUtils.isEmpty(message4.message)) {
                                        return dc7Var.k.media.ttl_seconds != 0 ? fj6.L0(2131753930) : fj6.L0(2131753901);
                                    }
                                    return "🖼 " + O(dc7Var);
                                }
                                boolean V4 = dc7Var.V4();
                                TLRPC.Message message5 = dc7Var.k;
                                if (V4) {
                                    if (TextUtils.isEmpty(message5.message)) {
                                        return dc7Var.k.media.ttl_seconds != 0 ? fj6.L0(2131753929) : fj6.L0(2131753886);
                                    }
                                    return "📹 " + O(dc7Var);
                                }
                                if (dc7.s1(message5) instanceof TLRPC.TL_messageMediaGame) {
                                    return fj6.L0(2131753925);
                                }
                                if (dc7Var.d5()) {
                                    return fj6.L0(2131753935);
                                }
                                if (dc7Var.u4()) {
                                    return fj6.L0(2131753894);
                                }
                                if (dc7Var.W3()) {
                                    return fj6.L0(2131753905);
                                }
                                TLRPC.Message message6 = dc7Var.k;
                                TLRPC.MessageMedia messageMedia2 = message6.media;
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaContact) {
                                    return fj6.L0(2131753932);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                    return ((TLRPC.TL_messageMediaPoll) messageMedia2).poll.quiz ? fj6.L0(2131745976) : fj6.L0(2131746716);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                    return fj6.L0(2131743522);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaWidget) {
                                    return TextUtils.isEmpty(message6.message) ? fj6.L0(2131753879) : O(dc7Var);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                    return fj6.L0(2131753447);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                    return fj6.L0(2131753347);
                                }
                                if ((messageMedia2 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia2 instanceof TLRPC.TL_messageMediaVenue)) {
                                    return fj6.L0(2131753914);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaGeoLive) {
                                    return fj6.L0(2131753919);
                                }
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory)) {
                                        return !TextUtils.isEmpty(dc7Var.v) ? O(dc7Var) : fj6.L0(2131748209);
                                    }
                                    if (!((TLRPC.TL_messageMediaStory) messageMedia2).via_mention) {
                                        return fj6.L0(2131744155);
                                    }
                                    String str2 = strArr[0];
                                    return fj6.Z(2131744011, str2 != null ? str2 : "");
                                }
                                if (dc7Var.G4() || dc7Var.V2()) {
                                    String d2 = dc7Var.d2();
                                    if (d2 == null) {
                                        return fj6.L0(2131753889);
                                    }
                                    StringBuilder l2 = h50.l(d2, " ");
                                    l2.append(fj6.L0(2131753889));
                                    return l2.toString();
                                }
                                boolean E3 = dc7Var.E3();
                                TLRPC.Message message7 = dc7Var.k;
                                if (E3) {
                                    if (TextUtils.isEmpty(message7.message)) {
                                        return fj6.L0(2131753924);
                                    }
                                    return "🎬 " + O(dc7Var);
                                }
                                if (TextUtils.isEmpty(message7.message)) {
                                    return fj6.L0(2131753928);
                                }
                                return "📎 " + O(dc7Var);
                            }
                            strArr[0] = null;
                            aec aecVar = message3.action;
                            if (aecVar instanceof mfc) {
                                return l(dc7Var, s);
                            }
                            if (aecVar instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                                return fj6.L0(2131742262);
                            }
                            if (aecVar instanceof qgc) {
                                return fj6.L0(2131742264);
                            }
                            if (aecVar instanceof dfc) {
                                return dc7Var.v.toString();
                            }
                            if ((aecVar instanceof TLRPC.TL_messageActionUserJoined) || (aecVar instanceof zec)) {
                                return fj6.Z(2131747579, s);
                            }
                            if (aecVar instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                return fj6.Z(2131747578, s);
                            }
                            if (aecVar instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                String Z = fj6.Z(2131742094, fj6.D0().B0().format(dc7Var.k.date * 1000), fj6.D0().o0().format(dc7Var.k.date * 1000));
                                String str3 = getUserConfig().f().first_name;
                                aec aecVar2 = dc7Var.k.action;
                                return fj6.Z(2131747459, str3, Z, aecVar2.title, aecVar2.address);
                            }
                            if (hre.g(aecVar, cfc.class, cgc.class, dgc.class, ugc.class, ffc.class, ygc.class, yfc.class, agc.class, hfc.class, dec.class, vgc.class)) {
                                return dc7Var.v.toString();
                            }
                            TLRPC.Message message8 = dc7Var.k;
                            aec aecVar3 = message8.action;
                            if (aecVar3 instanceof ggc) {
                                return aecVar3.video ? fj6.L0(2131752553) : fj6.L0(2131752560);
                            }
                            if (aecVar3 instanceof yec) {
                                return aecVar3.video ? fj6.L0(2131752555) : fj6.L0(2131752562);
                            }
                            if (aecVar3 instanceof jec) {
                                long j6 = aecVar3.user_id;
                                if (j6 == 0 && aecVar3.users.size() == 1) {
                                    j6 = dc7Var.k.action.users.get(0).longValue();
                                }
                                if (j6 == 0) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i2 = 0; i2 < dc7Var.k.action.users.size(); i2++) {
                                        k2d b22 = getMessagesController().b2(dc7Var.k.action.users.get(i2));
                                        if (b22 != null) {
                                            String r = faf.r(b22);
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            sb.append(r);
                                        }
                                    }
                                    return fj6.Z(2131747566, s, s(bxbVar), sb.toString());
                                }
                                if (dc7Var.k.peer_id.channel_id != 0 && !bxbVar.megagroup) {
                                    return fj6.Z(2131752462, s, s(bxbVar));
                                }
                                if (j6 == j) {
                                    return fj6.Z(2131747549, s, s(bxbVar));
                                }
                                k2d b23 = getMessagesController().b2(Long.valueOf(j6));
                                if (b23 != null) {
                                    return j5 == b23.id ? bxbVar.megagroup ? fj6.Z(2131747564, s, s(bxbVar)) : fj6.Z(2131747565, s, s(bxbVar)) : fj6.Z(2131747566, s, s(bxbVar), faf.r(b23));
                                }
                            } else {
                                if (aecVar3 instanceof ofc) {
                                    return aecVar3.duration != 0 ? fj6.Z(2131747561, s, s(bxbVar)) : fj6.Z(2131747562, s, s(bxbVar));
                                }
                                if (aecVar3 instanceof pfc) {
                                    return dc7Var.v.toString();
                                }
                                if (aecVar3 instanceof rfc) {
                                    long j7 = aecVar3.user_id;
                                    if (j7 == 0 && aecVar3.users.size() == 1) {
                                        j7 = dc7Var.k.action.users.get(0).longValue();
                                    }
                                    if (j7 == 0) {
                                        StringBuilder sb2 = new StringBuilder();
                                        for (int i3 = 0; i3 < dc7Var.k.action.users.size(); i3++) {
                                            k2d b24 = getMessagesController().b2(dc7Var.k.action.users.get(i3));
                                            if (b24 != null) {
                                                String r2 = faf.r(b24);
                                                if (sb2.length() != 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(r2);
                                            }
                                        }
                                        return fj6.Z(2131747558, s, s(bxbVar), sb2.toString());
                                    }
                                    if (j7 == j) {
                                        return fj6.Z(2131747557, s, s(bxbVar));
                                    }
                                    k2d b25 = getMessagesController().b2(Long.valueOf(j7));
                                    if (b25 != null) {
                                        return fj6.Z(2131747558, s, s(bxbVar), faf.r(b25));
                                    }
                                } else {
                                    if (aecVar3 instanceof efc) {
                                        return fj6.L0(2131753265);
                                    }
                                    if (aecVar3 instanceof sec) {
                                        return fj6.Z(2131747548, s, s(bxbVar));
                                    }
                                    if (aecVar3 instanceof rec) {
                                        return fj6.Z(2131747576, s, aecVar3.title);
                                    }
                                    if ((aecVar3 instanceof qec) || (aecVar3 instanceof nec)) {
                                        return (message8.peer_id.channel_id == 0 || bxbVar.megagroup) ? dc7Var.W4() ? fj6.Z(2131747574, s, s(bxbVar)) : fj6.Z(2131747575, s, s(bxbVar)) : dc7Var.W4() ? fj6.Z(2131752189, s(bxbVar)) : fj6.Z(2131752260, s(bxbVar));
                                    }
                                    if (aecVar3 instanceof oec) {
                                        long j8 = aecVar3.user_id;
                                        if (j8 == j) {
                                            return fj6.Z(2131747555, s, s(bxbVar));
                                        }
                                        if (j8 == j5) {
                                            return fj6.Z(2131747554, s, s(bxbVar));
                                        }
                                        k2d b26 = getMessagesController().b2(Long.valueOf(dc7Var.k.action.user_id));
                                        if (b26 != null) {
                                            return fj6.Z(2131747556, s, s(bxbVar), faf.r(b26));
                                        }
                                    } else {
                                        if (aecVar3 instanceof lec) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof gec) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof wec) {
                                            return fj6.Z(2131754595, s(bxbVar));
                                        }
                                        if (aecVar3 instanceof hec) {
                                            return fj6.Z(2131754595, aecVar3.title);
                                        }
                                        if (aecVar3 instanceof mgc) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof ifc) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof kfc) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof jhc) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof hgc) {
                                            if (bxbVar == null) {
                                                dc7 dc7Var2 = dc7Var.C;
                                                if (dc7Var2 == null) {
                                                    return fj6.Z(2131747619, s);
                                                }
                                                if (dc7Var2.W3()) {
                                                    return fj6.Z(2131747622, s);
                                                }
                                                if (dc7Var2.V4()) {
                                                    if (TextUtils.isEmpty(dc7Var2.k.message)) {
                                                        return fj6.Z(2131747592, s);
                                                    }
                                                    return fj6.Z(2131747598, s, "📹 " + dc7Var2.k.message);
                                                }
                                                if (dc7Var2.E3()) {
                                                    if (TextUtils.isEmpty(dc7Var2.k.message)) {
                                                        return fj6.Z(2131747628, s);
                                                    }
                                                    return fj6.Z(2131747598, s, "🎬 " + dc7Var2.k.message);
                                                }
                                                if (dc7Var2.d5()) {
                                                    return fj6.Z(2131747589, s);
                                                }
                                                if (dc7Var2.u4()) {
                                                    return fj6.Z(2131747607, s);
                                                }
                                                if (dc7Var2.G4() || dc7Var2.V2()) {
                                                    String d22 = dc7Var2.d2();
                                                    return d22 != null ? fj6.Z(2131747602, s, d22) : fj6.Z(2131747601, s);
                                                }
                                                TLRPC.Message message9 = dc7Var2.k;
                                                TLRPC.MessageMedia messageMedia3 = message9.media;
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                                                    if (TextUtils.isEmpty(message9.message)) {
                                                        return fj6.Z(2131747643, s);
                                                    }
                                                    return fj6.Z(2131747598, s, "📎 " + dc7Var2.k.message);
                                                }
                                                if ((messageMedia3 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia3 instanceof TLRPC.TL_messageMediaVenue)) {
                                                    return fj6.Z(2131747631, s);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaGeoLive) {
                                                    return fj6.Z(2131747632, s);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaContact) {
                                                    TLRPC.TL_messageMediaContact tL_messageMediaContact = (TLRPC.TL_messageMediaContact) messageMedia3;
                                                    return fj6.Z(2131747646, s, jx2.o(tL_messageMediaContact.first_name, tL_messageMediaContact.last_name));
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaPoll) {
                                                    gmc gmcVar = ((TLRPC.TL_messageMediaPoll) messageMedia3).poll;
                                                    boolean z6 = gmcVar.quiz;
                                                    TLRPC.TL_textWithEntities tL_textWithEntities = gmcVar.question;
                                                    return z6 ? fj6.Z(2131747610, s, tL_textWithEntities.text) : fj6.Z(2131747613, s, tL_textWithEntities.text);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                                                    return fj6.Z(2131747595, s, ((TLRPC.TL_messageMediaToDo) messageMedia3).todo.title.text);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                                                    if (TextUtils.isEmpty(message9.message)) {
                                                        return fj6.Z(2131747616, s);
                                                    }
                                                    return fj6.Z(2131747598, s, "🖼 " + dc7Var2.k.message);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaGame) {
                                                    return fj6.Z(2131747637, s);
                                                }
                                                CharSequence charSequence4 = dc7Var2.v;
                                                if (charSequence4 == null || charSequence4.length() <= 0) {
                                                    return fj6.Z(2131747619, s);
                                                }
                                                CharSequence charSequence5 = dc7Var2.v;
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
                                                objArr2[c2] = s;
                                                objArr2[1] = charSequence;
                                                return fj6.Z(2131747598, objArr2);
                                            }
                                            if (qe2.T(bxbVar) && !bxbVar.megagroup) {
                                                dc7 dc7Var3 = dc7Var.C;
                                                if (dc7Var3 == null) {
                                                    return fj6.Z(2131747620, s(bxbVar));
                                                }
                                                if (dc7Var3.W3()) {
                                                    return fj6.Z(2131747623, s(bxbVar));
                                                }
                                                if (dc7Var3.V4()) {
                                                    if (TextUtils.isEmpty(dc7Var3.k.message)) {
                                                        return fj6.Z(2131747593, s(bxbVar));
                                                    }
                                                    return fj6.Z(2131747599, s(bxbVar), "📹 " + dc7Var3.k.message);
                                                }
                                                if (dc7Var3.E3()) {
                                                    if (TextUtils.isEmpty(dc7Var3.k.message)) {
                                                        return fj6.Z(2131747629, s(bxbVar));
                                                    }
                                                    return fj6.Z(2131747599, s(bxbVar), "🎬 " + dc7Var3.k.message);
                                                }
                                                if (dc7Var3.d5()) {
                                                    return fj6.Z(2131747590, s(bxbVar));
                                                }
                                                if (dc7Var3.u4()) {
                                                    return fj6.Z(2131747608, s(bxbVar));
                                                }
                                                if (dc7Var3.G4() || dc7Var3.V2()) {
                                                    String d23 = dc7Var3.d2();
                                                    return d23 != null ? fj6.Z(2131747603, s(bxbVar), d23) : fj6.Z(2131747605, s(bxbVar));
                                                }
                                                TLRPC.Message message10 = dc7Var3.k;
                                                TLRPC.MessageMedia messageMedia4 = message10.media;
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaDocument) {
                                                    if (TextUtils.isEmpty(message10.message)) {
                                                        return fj6.Z(2131747644, s(bxbVar));
                                                    }
                                                    return fj6.Z(2131747599, s(bxbVar), "📎 " + dc7Var3.k.message);
                                                }
                                                if ((messageMedia4 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia4 instanceof TLRPC.TL_messageMediaVenue)) {
                                                    return fj6.Z(2131747635, s(bxbVar));
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaGeoLive) {
                                                    return fj6.Z(2131747633, s(bxbVar));
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaContact) {
                                                    TLRPC.TL_messageMediaContact tL_messageMediaContact2 = (TLRPC.TL_messageMediaContact) messageMedia4;
                                                    return fj6.Z(2131747647, s(bxbVar), jx2.o(tL_messageMediaContact2.first_name, tL_messageMediaContact2.last_name));
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaPoll) {
                                                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia4;
                                                    return tL_messageMediaPoll.poll.quiz ? fj6.Z(2131747611, s(bxbVar), tL_messageMediaPoll.poll.question.text) : fj6.Z(2131747614, s(bxbVar), tL_messageMediaPoll.poll.question.text);
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaToDo) {
                                                    return fj6.Z(2131747596, s(bxbVar), ((TLRPC.TL_messageMediaToDo) messageMedia4).todo.title.text);
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaPhoto) {
                                                    if (TextUtils.isEmpty(message10.message)) {
                                                        return fj6.Z(2131747617, s(bxbVar));
                                                    }
                                                    return fj6.Z(2131747599, s(bxbVar), "🖼 " + dc7Var3.k.message);
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaGame) {
                                                    return fj6.Z(2131747641, s(bxbVar));
                                                }
                                                CharSequence charSequence6 = dc7Var3.v;
                                                if (charSequence6 == null || charSequence6.length() <= 0) {
                                                    return fj6.Z(2131747620, s(bxbVar));
                                                }
                                                CharSequence charSequence7 = dc7Var3.v;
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
                                                objArr3[c4] = s(bxbVar);
                                                objArr3[1] = charSequence3;
                                                return fj6.Z(2131747599, objArr3);
                                            }
                                            dc7 dc7Var4 = dc7Var.C;
                                            if (dc7Var4 == null) {
                                                return fj6.Z(2131747621, s, s(bxbVar));
                                            }
                                            if (dc7Var4.W3()) {
                                                return fj6.Z(2131747624, s, s(bxbVar));
                                            }
                                            if (dc7Var4.V4()) {
                                                if (TextUtils.isEmpty(dc7Var4.k.message)) {
                                                    return fj6.Z(2131747594, s, s(bxbVar));
                                                }
                                                return fj6.Z(2131747600, s, "📹 " + dc7Var4.k.message, s(bxbVar));
                                            }
                                            if (dc7Var4.E3()) {
                                                if (TextUtils.isEmpty(dc7Var4.k.message)) {
                                                    return fj6.Z(2131747630, s, s(bxbVar));
                                                }
                                                return fj6.Z(2131747600, s, "🎬 " + dc7Var4.k.message, s(bxbVar));
                                            }
                                            if (dc7Var4.d5()) {
                                                return fj6.Z(2131747591, s, s(bxbVar));
                                            }
                                            if (dc7Var4.u4()) {
                                                return fj6.Z(2131747609, s, s(bxbVar));
                                            }
                                            if (dc7Var4.G4() || dc7Var4.V2()) {
                                                String d24 = dc7Var4.d2();
                                                return d24 != null ? fj6.Z(2131747604, s, s(bxbVar), d24) : fj6.Z(2131747606, s, s(bxbVar));
                                            }
                                            TLRPC.Message message11 = dc7Var4.k;
                                            TLRPC.MessageMedia messageMedia5 = message11.media;
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaDocument) {
                                                if (TextUtils.isEmpty(message11.message)) {
                                                    return fj6.Z(2131747645, s, s(bxbVar));
                                                }
                                                return fj6.Z(2131747600, s, "📎 " + dc7Var4.k.message, s(bxbVar));
                                            }
                                            if ((messageMedia5 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia5 instanceof TLRPC.TL_messageMediaVenue)) {
                                                return fj6.Z(2131747636, s, s(bxbVar));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaGeoLive) {
                                                return fj6.Z(2131747634, s, s(bxbVar));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaContact) {
                                                TLRPC.TL_messageMediaContact tL_messageMediaContact3 = (TLRPC.TL_messageMediaContact) messageMedia5;
                                                return fj6.Z(2131747648, s, s(bxbVar), jx2.o(tL_messageMediaContact3.first_name, tL_messageMediaContact3.last_name));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaPoll) {
                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia5;
                                                return tL_messageMediaPoll2.poll.quiz ? fj6.Z(2131747612, s, s(bxbVar), tL_messageMediaPoll2.poll.question.text) : fj6.Z(2131747615, s, s(bxbVar), tL_messageMediaPoll2.poll.question.text);
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaToDo) {
                                                return fj6.Z(2131747597, s, s(bxbVar), ((TLRPC.TL_messageMediaToDo) messageMedia5).todo.title.text);
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaPhoto) {
                                                if (TextUtils.isEmpty(message11.message)) {
                                                    return fj6.Z(2131747618, s, s(bxbVar));
                                                }
                                                return fj6.Z(2131747600, s, "🖼 " + dc7Var4.k.message, s(bxbVar));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaGame) {
                                                return fj6.Z(2131747642, s, s(bxbVar));
                                            }
                                            CharSequence charSequence8 = dc7Var4.v;
                                            if (charSequence8 == null || charSequence8.length() <= 0) {
                                                return fj6.Z(2131747621, s, s(bxbVar));
                                            }
                                            CharSequence charSequence9 = dc7Var4.v;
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
                                            String s3 = s(bxbVar);
                                            Object[] objArr4 = new Object[3];
                                            objArr4[c3] = s;
                                            objArr4[1] = charSequence2;
                                            objArr4[2] = s3;
                                            return fj6.Z(2131747600, objArr4);
                                        }
                                        if (aecVar3 instanceof ogc) {
                                            String f = hre.f(((ogc) aecVar3).theme);
                                            return TextUtils.isEmpty(f) ? j2 == j ? fj6.Z(2131752124, new Object[0]) : fj6.Z(2131752125, s, f) : j2 == j ? fj6.Z(2131752127, f) : fj6.Z(2131752128, s, f);
                                        }
                                        if (aecVar3 instanceof uec) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof kgc) {
                                            kgc kgcVar = (kgc) aecVar3;
                                            long n = gj3.n(kgcVar.boost_peer);
                                            if (n >= 0) {
                                                s2 = faf.l(getMessagesController().b2(Long.valueOf(n)));
                                            } else {
                                                bxb O03 = getMessagesController().O0(Long.valueOf(-n));
                                                s2 = O03 != null ? s(O03) : "";
                                            }
                                            return fj6.J((int) kgcVar.stars, "BoostingReceivedStars", s2);
                                        }
                                        if (aecVar3 instanceof bgc) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof phc) {
                                            return dc7Var.v.toString();
                                        }
                                        if (aecVar3 instanceof ohc) {
                                            return dc7Var.v.toString();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z2 = false;
                    zArr[z2 ? 1 : 0] = z2;
                    return fj6.L0(2131748209);
                }
                return null;
            }
        }
        j2 = j3;
        if (s != null) {
        }
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v47 bxb, still in use, count: 2, list:
          (r5v47 bxb) from 0x018b: IF  (r5v47 bxb) == (null bxb)  -> B:964:0x1079 A[HIDDEN]
          (r5v47 bxb) from 0x0191: PHI (r5v2 bxb) = (r5v1 bxb), (r5v47 bxb) binds: [B:963:0x018f, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]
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
    public final java.lang.String r(dc7 r30, boolean[] r31) {
        /*
            Method dump skipped, instructions count: 6084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dz7.r(dc7, boolean[]):java.lang.String");
    }

    public final String s(bxb bxbVar) {
        if (bxbVar == null) {
            return null;
        }
        return bxbVar.monoforum ? lt4.i(this.currentAccount, bxbVar, false) : bxbVar.title;
    }

    public final int t() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (t9f.h(i2).o() && (apa.M0 || t9f.w0 == i2)) {
                dz7 n = n(i2);
                if (n.V) {
                    boolean z = n.X;
                    boolean z2 = n.W;
                    if (z) {
                        if (z2) {
                            try {
                                ArrayList arrayList = new ArrayList(mk7.w1(i2).y);
                                int size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    g0c g0cVar = (g0c) arrayList.get(i3);
                                    if (g0cVar != null && gj3.y(g0cVar.id)) {
                                        bxb O0 = getMessagesController().O0(Long.valueOf(-g0cVar.id));
                                        if (!qe2.r0(O0)) {
                                            if (qe2.Y(O0)) {
                                            }
                                        }
                                    }
                                    if (g0cVar != null) {
                                        i += mk7.w1(i2).X0(g0cVar);
                                    }
                                }
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        } else {
                            i += n.M;
                        }
                    } else if (z2) {
                        try {
                            int size2 = mk7.w1(i2).y.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                g0c g0cVar2 = (g0c) mk7.w1(i2).y.get(i4);
                                if (gj3.y(g0cVar2.id)) {
                                    bxb O02 = getMessagesController().O0(Long.valueOf(-g0cVar2.id));
                                    if (!qe2.r0(O02)) {
                                        if (qe2.Y(O02)) {
                                        }
                                    }
                                }
                                if (mk7.w1(i2).X0(g0cVar2) != 0) {
                                    i++;
                                }
                            }
                        } catch (Exception e2) {
                            ug4.g(e2, false);
                        }
                    } else {
                        i += n.f.m();
                    }
                }
            }
        }
        return i;
    }

    public final boolean u() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return false;
            }
            dc7 dc7Var = (dc7) arrayList.get(i);
            long E0 = dc7.E0(dc7Var.k);
            if (!dc7Var.I) {
                TLRPC.Message message = dc7Var.k;
                if ((!message.mentioned || !(message.action instanceof hgc)) && !gj3.B(E0) && ((dc7Var.k.peer_id.channel_id == 0 || dc7Var.N4()) && E0 != 489000 && E0 != 489001)) {
                    return true;
                }
            }
            i++;
        }
    }

    public final boolean v(int i) {
        return i == 4 ? getAccountInstance().d().getBoolean("EnableReactionsMessages", true) : i == 5 ? getAccountInstance().d().getBoolean("EnableReactionsStories", true) : i == 3 ? getAccountInstance().d().getBoolean("EnableAllStories", true) : getAccountInstance().d().getInt(k(i), 0) < getConnectionsManager().getCurrentTime();
    }

    public final boolean w(long j) {
        return x(j, null, false, false);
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
    public final boolean x(long j, Boolean bool, boolean z, boolean z2) {
        int i;
        if (z) {
            i = 4;
        } else if (z2) {
            i = 5;
        } else if (!gj3.y(j)) {
            i = 1;
        } else if (bool == null) {
            bxb O0 = getMessagesController().O0(Long.valueOf(-j));
            if (qe2.T(O0)) {
            }
            i = 0;
        }
        return v(i);
    }

    public final void z() {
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
            ug4.g(e, true);
        }
        j();
        S(t());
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
                    String id = dn7.f(notificationChannels.get(i)).getId();
                    if (id.startsWith(str)) {
                        try {
                            q0.deleteNotificationChannel(id);
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        if (z21.a) {
                            ug4.b("delete channel cleanup " + id);
                        }
                    }
                }
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
    }
}
