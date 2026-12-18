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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t38 extends kh0 implements r18 {
    public static String n0;
    public static a38 p0;
    public static NotificationManager q0;
    public static AudioManager s0;
    public static volatile t38[] t0;
    public static final Object[] u0;
    public static final cu6 v0;
    public final ArrayList H;
    public final cu6 I;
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
    public final h38 Y;
    public final PowerManager.WakeLock Z;
    public final ArrayList a;
    public long a0;
    public final ArrayList b;
    public SoundPool b0;
    public final cu6 c;
    public int c0;
    public final cu6 d;
    public int d0;
    public final cu6 e;
    public boolean e0;
    public final cu6 f;
    public boolean f0;
    public final AlarmManager g0;
    public final cu6 h;
    public final int h0;
    public final String i0;
    public final b7b j0;
    public final h48 k0;
    public final char[] l0;
    public final h38 m0;
    public final cu6 n;
    public final cu6 r;
    public final HashSet s;
    public final ArrayList w;
    public ArrayList x;
    public final HashSet y;
    public static final iu3 o0 = new iu3("notificationsQueue");
    public static final long r0 = gl3.E(1);

    static {
        p0 = null;
        q0 = null;
        if (Build.VERSION.SDK_INT >= 26 && a.b != null) {
            p0 = new a38(a.b);
            q0 = (NotificationManager) a.b.getSystemService("notification");
            c();
        }
        s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        t0 = new t38[4];
        u0 = new Object[4];
        for (int i = 0; i < 4; i++) {
            u0[i] = new Object();
        }
        v0 = new cu6();
    }

    public t38(int i) {
        super(i);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new cu6();
        this.d = new cu6();
        this.e = new cu6();
        this.f = new cu6();
        this.h = new cu6();
        this.n = new cu6();
        this.r = new cu6();
        this.s = new HashSet();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new HashSet();
        this.H = new ArrayList();
        this.I = new cu6();
        this.J = 0L;
        this.K = 0L;
        this.L = 5000;
        this.M = 0;
        this.N = 0;
        this.O = false;
        this.P = 0;
        this.R = -1;
        this.j0 = new b7b();
        this.l0 = new char[]{10252, 10338, 10385, 10280, 10277, 10286, 10321};
        this.m0 = new h38(this, (byte) 11);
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
        p0 = new a38(a.b);
        q0 = (NotificationManager) a.b.getSystemService("notification");
        try {
            s0 = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            this.g0 = (AlarmManager) a.b.getSystemService("alarm");
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) a.b.getSystemService("power")).newWakeLock(1, "telegram:notification_delay_lock");
            this.Z = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
        this.Y = new h38(this, (byte) 12);
        this.k0 = new h48(this.currentAccount);
        cm.f3(new h38(this, (byte) 13));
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
        int M = cm.M(64.0f);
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
                    canvas.drawCircle(f4, f5, cm.M(2.0f) + f3, paint3);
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
                    options.inSampleSize = aqb.d(options, i3, i3);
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
                if (obj instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) obj;
                    paint2.setShader(new LinearGradient(size, size2, size, size2 + f2, new int[]{j6c.v0(null, j6c.j8[ld0.d(user.id)], false), j6c.v0(null, j6c.k8[ld0.d(user.id)], false)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
                    canvas.drawCircle(f4, f5, f3, paint2);
                    if (textPaint == null) {
                        z = true;
                        TextPaint textPaint2 = new TextPaint(1);
                        try {
                            textPaint2.setTypeface(cm.o());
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
                    ld0.a(user.first_name, user.last_name, null, sb);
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

    public static void W(Notification notification, i28 i28Var, boolean z) {
        if (z) {
            i28Var.y = n0;
        } else {
            i28Var.y = notification.getChannelId();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r0 == 2) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(ArrayList arrayList, ug7 ug7Var, long j, boolean z, SharedPreferences sharedPreferences) {
        int i;
        if (ug7Var.J) {
            return 0;
        }
        if (!gl3.B(j)) {
            if (ny6.w("custom_", j, sharedPreferences, false)) {
                i = sharedPreferences.getInt("popup_" + j, 0);
            } else {
                i = 0;
            }
            if (i == 0) {
                if (z) {
                    i = sharedPreferences.getInt("popupChannel", 0);
                } else {
                    i = sharedPreferences.getInt(gl3.y(j) ? "popupGroup" : "popupAll", 0);
                }
            } else if (i == 1) {
                i = 3;
            }
            if (i != 0 && ug7Var.k.peer_id.channel_id != 0 && !ug7Var.E4()) {
                i = 0;
            }
            if (i != 0) {
                arrayList.add(0, ug7Var);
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
                    pj4.g(e, true);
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
            String M0 = on6.M0(2131748874, null);
            if (notificationChannel != null && !TextUtils.equals(notificationChannel.getName(), M0)) {
                notificationChannel.setName(M0);
                try {
                    q0.createNotificationChannel(notificationChannel);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            if (notificationChannel == null) {
                bl.g();
                NotificationChannel notificationChannel2 = new NotificationChannel(n0, M0, 3);
                notificationChannel2.enableLights(false);
                notificationChannel2.enableVibration(false);
                notificationChannel2.setSound(null, null);
                try {
                    q0.createNotificationChannel(notificationChannel2);
                } catch (Exception e3) {
                    pj4.g(e3, true);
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

    public static String l(ug7 ug7Var, String str) {
        TLRPC.Message message = ug7Var.k;
        TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer = (TLRPC.TL_messageActionGramTransfer) message.action;
        boolean C = muc.C(ug7.B0(message));
        if (C && !TextUtils.isEmpty(tL_messageActionGramTransfer.onramp_provider_name)) {
            return on6.a0(null, null, 2131747643, c.w(tL_messageActionGramTransfer.amount, false), q83.d(tL_messageActionGramTransfer.onramp_provider_name, Locale.getDefault()));
        }
        boolean z = (tL_messageActionGramTransfer.comment_encrypted || TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) ? false : true;
        return on6.a0(null, null, C ? z ? 2131747641 : 2131747642 : z ? 2131747644 : 2131747645, str, c.w(tL_messageActionGramTransfer.amount, false), tL_messageActionGramTransfer.comment);
    }

    public static TLRPC.NotificationSound m(SharedPreferences sharedPreferences, String str, String str2, String str3) {
        long j = sharedPreferences.getLong(str2, 0L);
        String string = sharedPreferences.getString(str3, "NoSound");
        if (j != 0) {
            TLRPC.TL_notificationSoundRingtone tL_notificationSoundRingtone = new TLRPC.TL_notificationSoundRingtone();
            tL_notificationSoundRingtone.id = j;
            return tL_notificationSoundRingtone;
        }
        if (string == null) {
            return new TLRPC.TL_notificationSoundDefault();
        }
        if (string.equalsIgnoreCase("NoSound")) {
            return new TLRPC.TL_notificationSoundNone();
        }
        TLRPC.TL_notificationSoundLocal tL_notificationSoundLocal = new TLRPC.TL_notificationSoundLocal();
        tL_notificationSoundLocal.title = sharedPreferences.getString(str, null);
        tL_notificationSoundLocal.data = string;
        return tL_notificationSoundLocal;
    }

    public static t38 n(int i) {
        t38 t38Var;
        t38 t38Var2 = t0[i];
        if (t38Var2 != null) {
            return t38Var2;
        }
        synchronized (u0[i]) {
            t38Var = t0[i];
            if (t38Var == null) {
                t38[] t38VarArr = t0;
                t38 t38Var3 = new t38(i);
                t38VarArr[i] = t38Var3;
                t38Var = t38Var3;
            }
        }
        return t38Var;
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
        cu6 cu6Var = v0;
        int h = cu6Var.h(j3);
        if (h >= 0) {
            return (String) cu6Var.n(h);
        }
        if (j2 != 0) {
            Locale locale2 = Locale.US;
            valueOf = j + "_" + j2;
        } else {
            valueOf = String.valueOf(j);
        }
        cu6Var.k(j3, valueOf);
        return valueOf;
    }

    public static boolean y(ug7 ug7Var) {
        TLRPC.MessageAction messageAction;
        TLRPC.Message message = ug7Var.k;
        TLRPC.Peer peer = message.peer_id;
        return (peer != null && peer.chat_id == 0 && peer.channel_id == 0 && ((messageAction = message.action) == null || (messageAction instanceof TLRPC.TL_messageActionEmpty))) || ug7Var.J;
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
                        if (g31.a) {
                            pj4.b("delete all channel " + str);
                        }
                    }
                    edit.remove(key);
                }
            }
            edit.commit();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void C(ArrayList arrayList, cu6 cu6Var, ArrayList arrayList2, Collection collection) {
        long j;
        boolean z;
        long j2;
        boolean x;
        TLRPC.MessageFwdHeader messageFwdHeader;
        long j3;
        TLRPC.Message message;
        long j4;
        TLRPC.Message message2;
        SparseArray sparseArray;
        ug7 ug7Var;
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
        cu6 cu6Var2 = new cu6();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message3 = (TLRPC.Message) arrayList.get(i);
            if (message3 != null && ((messageFwdHeader = message3.fwd_from) == null || !messageFwdHeader.imported)) {
                TLRPC.MessageAction messageAction = message3.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionSetMessagesTTL) && (!message3.silent || (!(messageAction instanceof TLRPC.TL_messageActionContactSignUp) && !(messageAction instanceof TLRPC.TL_messageActionUserJoined)))) {
                    long j6 = message3.peer_id.channel_id;
                    long j7 = j6 != 0 ? -j6 : 0L;
                    SparseArray sparseArray3 = (SparseArray) this.c.f(j7);
                    if (sparseArray3 == null || sparseArray3.indexOfKey(message3.id) < 0) {
                        ug7 ug7Var2 = new ug7(this.currentAccount, message3, false, false);
                        if (y(ug7Var2)) {
                            this.N++;
                        }
                        long B0 = ug7.B0(ug7Var2.k);
                        long e2 = ug7.e2(this.currentAccount, ug7Var2.k, getMessagesController().w2(ug7Var2), false);
                        if (ug7Var2.k.mentioned) {
                            message = message3;
                            j4 = ug7Var2.a1();
                            j3 = j7;
                        } else {
                            j3 = j7;
                            message = message3;
                            j4 = B0;
                        }
                        int h = cu6Var2.h(j4);
                        if (h < 0 || e2 != 0) {
                            int o = o(j4, e2);
                            if (o == -1) {
                                message2 = message;
                                sparseArray = sparseArray3;
                                j5 = j3;
                                z2 = x(j4, null, ug7Var2.I, ug7Var2.J);
                                ug7Var = ug7Var2;
                            } else {
                                message2 = message;
                                sparseArray = sparseArray3;
                                ug7Var = ug7Var2;
                                j5 = j3;
                                z2 = o != 2;
                            }
                            cu6Var2.k(j4, Boolean.valueOf(z2));
                        } else {
                            z2 = ((Boolean) cu6Var2.n(h)).booleanValue();
                            message2 = message;
                            sparseArray = sparseArray3;
                            ug7Var = ug7Var2;
                            j5 = j3;
                        }
                        if (z2 && (j4 != this.J || !a.w)) {
                            if (sparseArray == null) {
                                sparseArray2 = new SparseArray();
                                this.c.k(j5, sparseArray2);
                            } else {
                                sparseArray2 = sparseArray;
                            }
                            sparseArray2.put(message2.id, ug7Var);
                            b(ug7Var);
                            if (B0 != j4) {
                                Integer num = (Integer) this.r.f(B0);
                                this.r.k(B0, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                            }
                        }
                    }
                }
            }
        }
        long j8 = 0;
        int i2 = 0;
        while (i2 < cu6Var.m()) {
            long j9 = cu6Var.j(i2);
            int h2 = cu6Var2.h(j9);
            if (h2 >= 0) {
                x = ((Boolean) cu6Var2.n(h2)).booleanValue();
            } else {
                int o2 = o(j9, j8);
                x = o2 == -1 ? x(j9, null, false, false) : o2 != 2;
                cu6Var2.k(j9, Boolean.valueOf(x));
            }
            if (x) {
                Integer num2 = (Integer) cu6Var.n(i2);
                int intValue = num2.intValue();
                this.f.k(j9, num2);
                if (!getMessagesController().n2(j9)) {
                    boolean v2 = getMessagesController().v2(j9);
                    int i3 = this.M;
                    if (v2) {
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
            ug7 ug7Var3 = (ug7) arrayList2.get(i4);
            int f1 = ug7Var3.f1();
            if (this.c.h(f1) < 0) {
                if (y(ug7Var3)) {
                    this.N++;
                }
                long B02 = ug7.B0(ug7Var3.k);
                long e22 = ug7.e2(this.currentAccount, ug7Var3.k, getMessagesController().w2(ug7Var3), false);
                TLRPC.Message message4 = ug7Var3.k;
                long j10 = message4.random_id;
                long a1 = message4.mentioned ? ug7Var3.a1() : B02;
                int h3 = cu6Var2.h(a1);
                if (h3 < 0 || e22 != 0) {
                    int o3 = o(a1, e22);
                    if (o3 == -1) {
                        j = a1;
                        z = x(j, null, ug7Var3.I, ug7Var3.J);
                    } else {
                        j = a1;
                        z = o3 != 2;
                    }
                    cu6Var2.k(j, Boolean.valueOf(z));
                } else {
                    long j11 = a1;
                    z = ((Boolean) cu6Var2.n(h3)).booleanValue();
                    j = j11;
                }
                if (z && (j != this.J || !a.w)) {
                    if (f1 != 0) {
                        boolean z3 = ug7Var3.J;
                        TLRPC.Message message5 = ug7Var3.k;
                        if (z3) {
                            j2 = ug7.B0(message5);
                        } else {
                            long j12 = message5.peer_id.channel_id;
                            j2 = j12 != 0 ? -j12 : 0L;
                        }
                        SparseArray sparseArray4 = (SparseArray) this.c.f(j2);
                        if (sparseArray4 == null) {
                            sparseArray4 = new SparseArray();
                            this.c.k(j2, sparseArray4);
                        }
                        sparseArray4.put(f1, ug7Var3);
                    } else if (j10 != 0) {
                        this.d.k(j10, ug7Var3);
                    }
                    b(ug7Var3);
                    if (B02 != j) {
                        Integer num3 = (Integer) this.r.f(B02);
                        this.r.k(B02, Integer.valueOf(num3 == null ? 1 : num3.intValue() + 1));
                    }
                    Integer num4 = (Integer) this.f.f(j);
                    int intValue2 = num4 != null ? num4.intValue() + 1 : 1;
                    if (!getMessagesController().n2(j)) {
                        if (getMessagesController().v2(j)) {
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
                s38 s38Var = (s38) it.next();
                long j13 = s38Var.a;
                s38 s38Var2 = (s38) this.I.f(j13);
                if (s38Var2 != null) {
                    s38Var2.c.putAll(s38Var.c);
                } else {
                    this.H.add(s38Var);
                    this.I.k(j13, s38Var);
                }
            }
            Collections.sort(this.H, Comparator$-CC.comparingLong(new ai((byte) 3)));
        }
        cm.f3(new n38(this, this.f.m(), (byte) 4));
        Z(SystemClock.elapsedRealtime() / 1000 < 60);
        if (this.V) {
            S(t());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x02cc, code lost:
    
        if (t38.s0.getRingerMode() == 0) goto L142;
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
        ug7 ug7Var;
        int i2;
        boolean z5;
        long j5;
        ug7 ug7Var2;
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
        t38 t38Var;
        int i3;
        SparseArray sparseArray2;
        long j11;
        ug7 ug7Var3;
        t38 t38Var2 = this;
        ArrayList arrayList3 = arrayList;
        cu6 cu6Var = new cu6();
        SharedPreferences d = t38Var2.getAccountInstance().d();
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
            ug7 ug7Var4 = (ug7) arrayList3.get(i4);
            if (ug7Var4.k != null) {
                if (!ug7Var4.D3()) {
                    TLRPC.Message message = ug7Var4.k;
                    TLRPC.MessageAction messageAction = message.action;
                    if (!(messageAction instanceof TLRPC.TL_messageActionSetMessagesTTL)) {
                        if (message.silent) {
                            if (!(messageAction instanceof TLRPC.TL_messageActionContactSignUp)) {
                            }
                        }
                    }
                }
                if (g31.a) {
                    pj4.b("skipped message because 1");
                }
                i2 = i4;
                z5 = z8;
                sharedPreferences2 = d;
                t38Var = t38Var2;
                sharedPreferences3 = sharedPreferences2;
                z8 = z5;
                i4 = i2 + 1;
                t38Var2 = t38Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (!ug7.I4(ug7Var4)) {
                if (ug7Var4.K) {
                    long currentTimeMillis = ug7Var4.k == null ? System.currentTimeMillis() : r5.date * 1000;
                    long B0 = ug7.B0(ug7Var4.k);
                    int f1 = ug7Var4.f1();
                    s38 s38Var = (s38) t38Var2.I.f(B0);
                    byte b2 = 11;
                    if (s38Var != null) {
                        s38Var.c.put(Integer.valueOf(f1), new Pair(Long.valueOf(currentTimeMillis), Long.valueOf(currentTimeMillis + 86400000)));
                        boolean z12 = s38Var.d;
                        boolean z13 = ug7Var4.M;
                        if (z12 != z13) {
                            s38Var.d = z13;
                            z11 = true;
                        }
                        s38Var.e = s38Var.a();
                        sr7 messagesStorage = t38Var2.getMessagesStorage();
                        messagesStorage.a.b(new dq7(messagesStorage, s38Var, b2));
                        z9 = true;
                    } else {
                        s38 s38Var2 = new s38(ug7Var4.b, B0, f1, currentTimeMillis, currentTimeMillis + 86400000);
                        s38Var2.d = ug7Var4.M;
                        t38Var2.H.add(s38Var2);
                        t38Var2.I.k(B0, s38Var2);
                        sr7 messagesStorage2 = t38Var2.getMessagesStorage();
                        messagesStorage2.a.b(new dq7(messagesStorage2, s38Var2, b2));
                        z8 = true;
                        z11 = true;
                    }
                    Collections.sort(t38Var2.H, Comparator$-CC.comparingLong(new ai(b)));
                    t38Var = t38Var2;
                    i2 = i4;
                    sharedPreferences3 = d;
                } else {
                    if (ug7Var4.O) {
                        TLRPC.Message message2 = ug7Var4.k;
                        if (message2 != null) {
                            int i6 = message2.id;
                            long j12 = message2.date + 60;
                            long currentTime = ConnectionsManager.getInstance(t38Var2.currentAccount).getCurrentTime();
                            if (currentTime <= j12) {
                                cm.g3(new n38(t38Var2, i6, (byte) 6), (j12 - currentTime) * 1000);
                            }
                        }
                        i2 = i4;
                        z5 = z8;
                        sharedPreferences2 = d;
                        t38Var = t38Var2;
                        sharedPreferences3 = sharedPreferences2;
                        z8 = z5;
                    }
                    int f12 = ug7Var4.f1();
                    if (ug7Var4.n3()) {
                        j = 0;
                        j2 = ug7Var4.k.random_id;
                    } else {
                        j = 0;
                        j2 = 0;
                    }
                    long B02 = ug7.B0(ug7Var4.k);
                    if (ug7Var4.n3()) {
                        z4 = ug7Var4.f;
                        sharedPreferences = d;
                    } else if (gl3.y(B02)) {
                        sharedPreferences = d;
                        TLRPC.Chat M0 = t38Var2.getMessagesController().M0(Long.valueOf(-B02));
                        z4 = dg2.T(M0) && !M0.megagroup;
                    } else {
                        sharedPreferences = d;
                        z4 = false;
                    }
                    boolean z14 = ug7Var4.J;
                    TLRPC.Message message3 = ug7Var4.k;
                    if (z14) {
                        j3 = j2;
                        j4 = ug7.B0(message3);
                    } else {
                        j3 = j2;
                        long j13 = message3.peer_id.channel_id;
                        j4 = j13 != j ? -j13 : j;
                    }
                    SparseArray sparseArray3 = (SparseArray) t38Var2.c.f(j4);
                    ug7 ug7Var5 = sparseArray3 != null ? (ug7) sparseArray3.get(f12) : null;
                    if (ug7Var5 == null) {
                        ug7Var = ug7Var5;
                        i2 = i4;
                        long j14 = ug7Var4.k.random_id;
                        if (j14 != j) {
                            ug7Var2 = (ug7) t38Var2.d.f(j14);
                            if (ug7Var2 != null) {
                                z5 = z8;
                                j5 = B02;
                                t38Var2.d.l(ug7Var4.k.random_id);
                            } else {
                                z5 = z8;
                                j5 = B02;
                            }
                            byte b3 = 10;
                            if (ug7Var2 == null) {
                                if (ug7Var2.n3()) {
                                    if (sparseArray3 == null) {
                                        sparseArray3 = new SparseArray();
                                        t38Var2.c.k(j4, sparseArray3);
                                    }
                                    sparseArray3.put(f12, ug7Var4);
                                    int indexOf = t38Var2.a.indexOf(ug7Var2);
                                    if (indexOf >= 0) {
                                        t38Var2.a.set(indexOf, ug7Var4);
                                        j11 = j4;
                                        ug7Var3 = ug7Var4;
                                        i5 = a(arrayList2, ug7Var3, j5, z4, sharedPreferences);
                                    } else {
                                        j11 = j4;
                                        ug7Var3 = ug7Var4;
                                    }
                                    if (z) {
                                        boolean z15 = ug7Var3.i;
                                        if (z15) {
                                            sr7 messagesStorage3 = t38Var2.getMessagesStorage();
                                            messagesStorage3.a.b(new fi2(messagesStorage3, ug7Var3, b3));
                                        }
                                        z9 = z15;
                                    }
                                } else {
                                    j11 = j4;
                                }
                                if (g31.a) {
                                    pj4.b("skipped message because old message with same dialog and message ids exist: did=" + j11 + ", mid=" + f12);
                                }
                                t38Var = t38Var2;
                                sharedPreferences3 = sharedPreferences;
                                z8 = z5;
                            } else {
                                long j15 = j4;
                                if (!z9) {
                                    if (z && !ug7Var4.O) {
                                        sr7 messagesStorage4 = t38Var2.getMessagesStorage();
                                        messagesStorage4.a.b(new fi2(messagesStorage4, ug7Var4, b3));
                                    }
                                    long e2 = ug7.e2(t38Var2.currentAccount, ug7Var4.k, t38Var2.getMessagesController().w2(ug7Var4), false);
                                    if (j5 != t38Var2.J || !a.w || ug7Var4.J || ug7Var4.O) {
                                        sharedPreferences2 = sharedPreferences;
                                        long j16 = j5;
                                        TLRPC.Message message4 = ug7Var4.k;
                                        if (!message4.mentioned) {
                                            j6 = j15;
                                            j7 = j16;
                                        } else if (z7 || !(message4.action instanceof TLRPC.TL_messageActionPinMessage)) {
                                            j6 = j15;
                                            j7 = ug7Var4.a1();
                                        } else {
                                            if (g31.a) {
                                                pj4.b("skipped message because message is mention of pinned");
                                            }
                                            t38Var = t38Var2;
                                            sharedPreferences3 = sharedPreferences2;
                                            z8 = z5;
                                        }
                                        if (y(ug7Var4)) {
                                            t38Var2.N++;
                                        }
                                        int h = cu6Var.h(j7);
                                        if (h < 0 || e2 != j) {
                                            int o = t38Var2.o(j7, e2);
                                            if (o == -1) {
                                                j8 = e2;
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                j9 = j7;
                                                boolean x = x(j9, Boolean.valueOf(z4), ug7Var4.I, ug7Var4.J);
                                                if (g31.a) {
                                                    pj4.b("NotificationsController: process new messages, isGlobalNotificationsEnabled(" + j9 + ", " + z4 + ", " + ug7Var4.I + ", " + ug7Var4.J + ") = " + x);
                                                }
                                                str = ", ";
                                                z6 = x;
                                            } else {
                                                j8 = e2;
                                                j9 = j7;
                                                str = ", ";
                                                sharedPreferences3 = sharedPreferences2;
                                                sparseArray = sparseArray3;
                                                j10 = j6;
                                                z6 = o != 2;
                                            }
                                            cu6Var.k(j9, Boolean.valueOf(z6));
                                        } else {
                                            z6 = ((Boolean) cu6Var.n(h)).booleanValue();
                                            j8 = e2;
                                            j9 = j7;
                                            str = ", ";
                                            sharedPreferences3 = sharedPreferences2;
                                            sparseArray = sparseArray3;
                                            j10 = j6;
                                        }
                                        if (g31.a) {
                                            pj4.b("NotificationsController: process new messages, value is " + z6 + " (" + j9 + str + z4 + str + ug7Var4.I + str + ug7Var4.J + ")");
                                        }
                                        t38Var = this;
                                        if (z6) {
                                            if (!z) {
                                                long j17 = j9;
                                                i5 = a(arrayList2, ug7Var4, j17, z4, sharedPreferences3);
                                                j9 = j17;
                                            }
                                            if (!z10) {
                                                z10 = ug7Var4.k.from_scheduled;
                                            }
                                            t38Var.b.add(ug7Var4);
                                            t38Var.b(ug7Var4);
                                            if (f12 != 0) {
                                                if (sparseArray == null) {
                                                    SparseArray sparseArray4 = new SparseArray();
                                                    t38Var.c.k(j10, sparseArray4);
                                                    sparseArray2 = sparseArray4;
                                                } else {
                                                    sparseArray2 = sparseArray;
                                                }
                                                i3 = f12;
                                                sparseArray2.put(i3, ug7Var4);
                                            } else {
                                                i3 = f12;
                                                if (j3 != j) {
                                                    t38Var.d.k(j3, ug7Var4);
                                                }
                                            }
                                            if (j16 != j9) {
                                                Integer num2 = (Integer) t38Var.r.f(j16);
                                                t38Var.r.k(j16, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                                            }
                                        } else {
                                            i3 = f12;
                                        }
                                        if (ug7Var4.I) {
                                            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                                            sparseBooleanArray.put(i3, true);
                                            t38Var.getMessagesController().N(j9, j8, sparseBooleanArray, true);
                                        }
                                        z8 = true;
                                    } else {
                                        if (!z && t38Var2.Q) {
                                            MediaController x2 = MediaController.x();
                                            l40 l40Var = x2.z1;
                                            if (x2.A1 == null && (l40Var == null || !l40Var.g)) {
                                                try {
                                                } catch (Exception e) {
                                                    pj4.g(e, true);
                                                }
                                            }
                                        }
                                        if (g31.a) {
                                            pj4.b("skipped message because chat is already opened (openedDialogId = " + t38Var2.J + ")");
                                        }
                                    }
                                } else if (g31.a) {
                                    pj4.b("skipped message because edited");
                                }
                                sharedPreferences2 = sharedPreferences;
                                t38Var = t38Var2;
                                sharedPreferences3 = sharedPreferences2;
                                z8 = z5;
                            }
                        }
                    } else {
                        ug7Var = ug7Var5;
                        i2 = i4;
                    }
                    z5 = z8;
                    j5 = B02;
                    ug7Var2 = ug7Var;
                    byte b32 = 10;
                    if (ug7Var2 == null) {
                    }
                }
                i4 = i2 + 1;
                t38Var2 = t38Var;
                d = sharedPreferences3;
                arrayList3 = arrayList;
            }
            if (g31.a) {
            }
            i2 = i4;
            z5 = z8;
            sharedPreferences2 = d;
            t38Var = t38Var2;
            sharedPreferences3 = sharedPreferences2;
            z8 = z5;
            i4 = i2 + 1;
            t38Var2 = t38Var;
            d = sharedPreferences3;
            arrayList3 = arrayList;
        }
        t38 t38Var3 = t38Var2;
        boolean z16 = z8;
        byte b4 = 0;
        if (z16) {
            t38Var3.O = z2;
        }
        if (!arrayList2.isEmpty() && !cm.q2(false) && !hwa.B) {
            cm.f3(new rh5((Object) t38Var3, (Object) arrayList2, i5, (byte) 21));
        }
        if (z || z10) {
            if (z9) {
                if (g31.a) {
                    pj4.b("NotificationsController processNewMessages: edited branch, showOrUpdateNotification " + t38Var3.O);
                }
                t38Var3.b.clear();
                t38Var3.Z(t38Var3.O);
            } else if (z16) {
                if (g31.a) {
                    pj4.b("NotificationsController processNewMessages: added branch");
                }
                ug7 ug7Var6 = (ug7) arrayList.get(0);
                long B03 = ug7.B0(ug7Var6.k);
                long e22 = ug7.e2(t38Var3.currentAccount, ug7Var6.k, t38Var3.getMessagesController().v2(B03), false);
                Boolean valueOf = ug7Var6.n3() ? Boolean.valueOf(ug7Var6.f) : null;
                int i7 = t38Var3.M;
                int o2 = t38Var3.o(B03, e22);
                boolean x3 = o2 == -1 ? t38Var3.x(B03, valueOf, ug7Var6.I, ug7Var6.J) : o2 != 2;
                Integer num3 = (Integer) t38Var3.f.f(B03);
                if (num3 != null) {
                    z3 = true;
                    i = num3.intValue() + 1;
                } else {
                    z3 = true;
                    i = 1;
                }
                if (t38Var3.O && !x3 && (num = (Integer) t38Var3.r.f(B03)) != null && num.intValue() != 0) {
                    i = num.intValue();
                    x3 = z3;
                }
                if (x3 && !ug7Var6.K) {
                    if (!t38Var3.getMessagesController().n2(B03)) {
                        if (t38Var3.getMessagesController().v2(B03)) {
                            int i8 = t38Var3.M - ((num3 == null || num3.intValue() <= 0) ? 0 : z3);
                            t38Var3.M = i8;
                            t38Var3.M = i8 + (i > 0 ? z3 : 0);
                        } else {
                            if (num3 != null) {
                                t38Var3.M -= num3.intValue();
                            }
                            t38Var3.M += i;
                        }
                    }
                    t38Var3.f.k(B03, Integer.valueOf(i));
                }
                if (i7 != t38Var3.M || z11) {
                    t38Var3.b.clear();
                    if (g31.a) {
                        pj4.b("NotificationsController processNewMessages: added branch: " + t38Var3.O);
                    }
                    t38Var3.Z(t38Var3.O);
                    cm.f3(new n38(t38Var3, t38Var3.f.m(), b4));
                }
                t38Var3.O = false;
                if (t38Var3.V) {
                    t38Var3.S(t38Var3.t());
                }
            }
        }
        if (z11) {
            t38Var3.d0();
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
            return;
        }
        return;
        try {
            t38Var2.getAccountInstance().d();
            if (t38Var2.o(t38Var2.J, t38Var2.K) != 2) {
                o0.b(new h38(t38Var2, (byte) 5));
            }
        } catch (Exception e3) {
            pj4.g(e3, true);
        }
        if (g31.a) {
        }
        sharedPreferences2 = sharedPreferences;
        t38Var = t38Var2;
        sharedPreferences3 = sharedPreferences2;
        z8 = z5;
        i4 = i2 + 1;
        t38Var2 = t38Var;
        d = sharedPreferences3;
        arrayList3 = arrayList;
    }

    public final void E(long j, String str) {
        if (getUserConfig().o()) {
            if (hwa.M0 || this.currentAccount == ztc.w0) {
                try {
                    String str2 = "wallet_tonconnect_" + this.currentAccount;
                    if (Build.VERSION.SDK_INT >= 26) {
                        NotificationManager notificationManager = q0;
                        bl.g();
                        notificationManager.createNotificationChannel(new NotificationChannel(str2, "TON Connect", 3));
                    }
                    String M0 = (TextUtils.isEmpty(str) || (cm.q2(false) || hwa.B || !getAccountInstance().d().getBoolean("EnablePreviewAll", true))) ? on6.M0(2131747532, null) : on6.a0(null, null, 2131747531, str);
                    Intent intent = new Intent(a.b, (Class<?>) LaunchActivity.class);
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse("tg://resolve?domain=sendgrams"));
                    intent.putExtra("currentAccount", this.currentAccount);
                    intent.addFlags(67108864);
                    PendingIntent activity = PendingIntent.getActivity(a.b, this.currentAccount, intent, 201326592);
                    i28 i28Var = new i28(a.b, str2);
                    i28Var.F.icon = R.drawable.notification;
                    i28Var.e = i28.c(on6.M0(R.string.AppName, null));
                    i28Var.f = i28.c(M0);
                    d28 d28Var = new d28((byte) 0);
                    d28Var.f = i28.c(M0);
                    i28Var.i(d28Var);
                    i28Var.u = "event";
                    i28Var.x = 0;
                    i28Var.F.when = j;
                    i28Var.f(16, true);
                    i28Var.g = activity;
                    p0.e("wallet_tonconnect", this.currentAccount, i28Var.b());
                } catch (Exception e) {
                    pj4.g(e, true);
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
        SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
        if (!x || z2) {
            edit.putInt("notify2_" + p(j, j2, false), 0);
        } else {
            edit.remove("notify2_" + p(j, j2, false));
        }
        if (j2 == 0) {
            getMessagesStorage().J1(j, 0L);
            TLRPC.Dialog dialog = (TLRPC.Dialog) getMessagesController().W.f(j);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
        }
        edit.apply();
        c0(j, j2, true);
    }

    public final void H(long j, int i, long j2) {
        long j3 = 0;
        if (j != 0) {
            SharedPreferences.Editor edit = ep7.s1(this.currentAccount).c4.edit();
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
                sr7.a0(this.currentAccount).J1(j, j3);
                TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(this.currentAccount).W.f(j);
                if (dialog != null) {
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                    dialog.notify_settings = tL_peerNotifySettings;
                    if (i != Integer.MAX_VALUE || x) {
                        tL_peerNotifySettings.mute_until = i;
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
            s38 s38Var = (s38) arrayList3.get(i);
            HashMap hashMap = s38Var.c;
            long j = s38Var.a;
            i2 += hashMap.size();
            z |= s38Var.d;
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j));
            if (X1 == null && (X1 = getMessagesStorage().j0(j)) != null) {
                getMessagesController().j4(X1, true, false);
            }
            File file = null;
            if (X1 != null) {
                str = muc.r(X1);
                TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                if (userProfilePhoto != null && (fileLocation = userProfilePhoto.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                    kj4 fileLoader = getFileLoader();
                    TLRPC.FileLocation fileLocation2 = X1.photo.photo_small;
                    fileLoader.getClass();
                    File L = kj4.L(fileLocation2, null, true, true);
                    if (!L.exists()) {
                        if (X1.photo.photo_big != null) {
                            kj4 fileLoader2 = getFileLoader();
                            TLRPC.FileLocation fileLocation3 = X1.photo.photo_big;
                            fileLoader2.getClass();
                            L = kj4.L(fileLocation3, null, true, true);
                        } else {
                            L = null;
                        }
                        if (L != null && !L.exists()) {
                            L = null;
                        }
                    }
                    if (L != null) {
                        file = L;
                    }
                }
            } else {
                str = s38Var.b;
                i = str == null ? i + 1 : 0;
            }
            if (str.length() > 50) {
                str = str.substring(0, 25).concat("…");
            }
            arrayList.add(str);
            if (file != null) {
                arrayList2.add(file);
            } else if (X1 != null) {
                arrayList2.add(X1);
            }
        }
        if (z) {
            arrayList2.clear();
        }
        return new Pair(Integer.valueOf(i2), Boolean.valueOf(z));
    }

    public final void J(LongSparseIntArray longSparseIntArray) {
        o0.b(new m38(this, longSparseIntArray, new ArrayList(), (byte) 0));
    }

    public final void K(ArrayList arrayList, boolean z, boolean z2, CountDownLatch countDownLatch) {
        boolean z3;
        boolean z4;
        if (g31.a) {
            StringBuilder sb = new StringBuilder("NotificationsController: processNewMessages msgs.size()=");
            sb.append(Integer.valueOf(arrayList.size()));
            sb.append(" isLast=");
            z3 = z;
            sb.append(z3);
            sb.append(" isFcm=");
            z4 = z2;
            sb.append(z4);
            sb.append(")");
            pj4.b(sb.toString());
        } else {
            z3 = z;
            z4 = z2;
        }
        int i = 0;
        while (i < arrayList.size()) {
            ug7 ug7Var = (ug7) arrayList.get(i);
            if (ug7Var != null && ug7Var.k != null && !ug7Var.T3()) {
                TLRPC.MessageAction messageAction = ug7Var.k.action;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    if (tL_messageActionConferenceCall.active || tL_messageActionConferenceCall.missed || getConnectionsManager().getCurrentTime() - ug7Var.k.date >= getMessagesController().f3 / 1000) {
                        VoIPGroupNotification.hide(a.b, this.currentAccount, ug7Var.f1());
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(ug7.B0(ug7Var.k)));
                        ArrayList<TLRPC.Peer> arrayList2 = tL_messageActionConferenceCall.other_participants;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            TLRPC.Peer peer = arrayList2.get(i2);
                            i2++;
                            hashSet.add(Long.valueOf(gl3.n(peer)));
                        }
                        StringBuilder sb2 = new StringBuilder();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            long longValue = ((Long) it.next()).longValue();
                            if (sb2.length() > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(gl3.r(this.currentAccount, longValue));
                        }
                        VoIPGroupNotification.request(a.b, this.currentAccount, ug7.B0(ug7Var.k), sb2.toString(), tL_messageActionConferenceCall.call_id, ug7Var.f1(), tL_messageActionConferenceCall.video);
                        arrayList.remove(i);
                        i--;
                    }
                }
            }
            i++;
        }
        if (!arrayList.isEmpty()) {
            o0.b(new cn7(this, arrayList, new ArrayList(0), z4, z3, countDownLatch, (byte) 2));
        } else if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final void L(LongSparseIntArray longSparseIntArray, long j, int i, int i2, boolean z) {
        o0.b(new qn2(this, longSparseIntArray, new ArrayList(0), j, i2, i, z));
    }

    public final void M(cu6 cu6Var, boolean z) {
        o0.b(new ho7((Object) this, (Object) cu6Var, z, (Object) new ArrayList(0), (byte) 5));
    }

    public final void N(long j) {
        L(null, j, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        longSparseIntArray.put(j, 0);
        J(longSparseIntArray);
    }

    public final String O(ug7 ug7Var) {
        String str;
        TLRPC.Message message = ug7Var.k;
        if (message == null || (str = message.message) == null || message.entities == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        if (ug7Var.K2) {
            return sb.toString();
        }
        for (int i = 0; i < ug7Var.k.entities.size(); i++) {
            if (ug7Var.k.entities.get(i) instanceof TLRPC.TL_messageEntitySpoiler) {
                TLRPC.TL_messageEntitySpoiler tL_messageEntitySpoiler = (TLRPC.TL_messageEntitySpoiler) ug7Var.k.entities.get(i);
                for (int i2 = 0; i2 < tL_messageEntitySpoiler.length; i2++) {
                    int i3 = tL_messageEntitySpoiler.offset + i2;
                    char[] cArr = this.l0;
                    sb.setCharAt(i3, cArr[i2 % cArr.length]);
                }
            }
        }
        return sb.toString();
    }

    public final void P(i28 i28Var, long j, long j2, String str, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        pj4.b("resetNotificationSound");
        Uri uri2 = Settings.System.DEFAULT_RINGTONE_URI;
        if (uri2 == null || uri == null || TextUtils.equals(uri2.toString(), uri.toString())) {
            return;
        }
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        String uri3 = uri2.toString();
        String M0 = on6.M0(2131751558, null);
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
        i28Var.y = e0(j, j2, str, jArr, i, uri2, i2, z, z2, z3, i3);
        p0.e(null, this.h0, i28Var.b());
    }

    public final void Q(boolean z) {
        h38 h38Var = this.Y;
        try {
            if (g31.a) {
                pj4.b("delay notification start, onlineReason = " + z);
            }
            this.Z.acquire(10000L);
            iu3 iu3Var = o0;
            iu3Var.a(h38Var);
            iu3Var.c(h38Var, z ? 3000 : 1000);
        } catch (Exception e) {
            pj4.g(e, true);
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
            pj4.g(e, true);
        }
    }

    public final void S(int i) {
        if (this.R != i) {
            pj4.b("setBadge " + i);
            this.R = i;
            try {
                if (l18.c == null && !l18.b) {
                    l18.b();
                    l18.b = true;
                }
                i18 i18Var = l18.c;
                if (i18Var != null) {
                    i18Var.a(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void T(long j, int i, long j2) {
        SharedPreferences.Editor edit = getAccountInstance().d().edit();
        TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(ztc.w0).W.f(j);
        if (i == 4) {
            if (x(j, null, false, false)) {
                edit.remove("notify2_" + p(j, j2, false));
            } else {
                edit.putInt("notify2_" + p(j, j2, false), 0);
            }
            getMessagesStorage().J1(j, 0L);
            if (dialog != null) {
                dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
            }
        } else {
            int currentTime = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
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
            n(ztc.w0).N(j);
            sr7.a0(ztc.w0).J1(j, j3);
            if (dialog != null) {
                TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                dialog.notify_settings = tL_peerNotifySettings;
                tL_peerNotifySettings.mute_until = currentTime;
            }
        }
        edit.commit();
        c0(j, j2, true);
    }

    public final void U(int i, int i2) {
        getAccountInstance().d().edit().putInt(k(i), i2).commit();
        b0(i);
        sr7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new qp7(messagesStorage, (byte) 14));
        g(i);
    }

    public final void V(int i) {
        o0.b(new n38(this, i, (byte) 7));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(87:51|(2:53|(3:55|56|57)(4:58|(2:61|59)|62|63))(1:895)|64|65|(1:67)(3:890|(1:892)(1:894)|893)|68|(4:71|(2:73|74)(1:76)|75|69)|77|78|(5:80|(2:(1:83)(1:761)|84)(1:762)|(1:760)(2:90|(2:94|95))|759|95)(3:763|(3:(1:875)(1:772)|773|(13:775|(2:777|(1:779)(5:828|(1:830)|831|380|381))(2:832|(1:840)(2:836|(1:838)))|780|781|(1:783)(2:818|(1:820)(2:821|(1:823)(2:824|(1:826)(7:827|785|786|(1:817)(4:791|(4:793|(1:807)(2:797|(2:801|802))|806|802)(2:808|(2:810|(2:812|(1:814))))|803|(1:805))|816|803|(0)))))|784|785|786|(0)|817|816|803|(0))(9:841|(2:843|(1:845)(5:847|(1:849)|831|380|381))(9:850|(1:874)(1:854)|855|(1:873)(2:859|(1:861))|872|863|(2:865|(1:867))(1:871)|(1:869)|870)|846|786|(0)|817|816|803|(0)))(3:876|(5:878|(2:880|(1:882))(2:883|(2:885|(1:887)))|831|380|381)(1:889)|888)|57)|(1:758)(2:99|(1:101))|102|(3:104|(1:106)(1:756)|107)(1:757)|108|(3:110|(3:112|(1:114)(3:743|744|(3:746|(1:748)(1:750)|749)(1:751))|115)|754)(1:755)|(2:(1:741)(3:122|(1:124)(2:(2:737|738)|736)|125)|126)(1:742)|127|(5:700|(5:702|(4:705|(2:713|714)|715|703)|720|721|(4:723|(1:725)|726|727)(1:733))(1:734)|728|(1:730)(1:732)|731)(1:130)|131|(1:133)|134|(1:136)(1:690)|137|(1:689)(1:141)|142|143|(1:688)(3:146|(1:148)|(3:653|654|(59:658|659|660|(6:664|(1:666)(2:(2:678|679)|682)|667|668|669|670)|151|(1:652)(1:155)|(1:651)(1:158)|159|(1:650)|166|(1:649)(1:173)|174|(11:176|(1:178)(2:377|(4:379|380|381|57)(2:382|(1:(1:385)(1:386))(2:387|(1:389)(2:390|(1:395)(1:394)))))|179|(2:182|180)|183|184|(1:376)(1:187)|188|(1:190)|(1:192)(1:375)|193)(4:396|(5:398|(1:400)(3:404|(1:406)(2:634|(2:639|(1:641)(2:642|(1:646)))(1:638))|(3:408|(1:410)|411)(14:412|(1:414)|415|(2:630|(1:632)(1:633))(1:421)|422|423|(3:622|(1:(1:625)(2:626|(1:628)))|629)(1:427)|428|(2:(2:431|(1:(2:434|(1:436))(1:616))(2:617|(1:619)))(1:620)|615)(1:621)|(4:548|(1:614)(5:554|(1:613)(4:557|(1:561)|(1:612)(2:567|(1:571))|611)|(2:576|(2:578|(1:588))(2:589|(1:599)))|(1:601)(1:(2:606|607))|602)|610|602)(1:440)|441|(7:443|(1:544)(8:456|(1:543)(3:460|(9:525|526|527|528|529|530|531|532|533)(1:462)|463)|464|(1:466)(1:524)|467|468|(2:519|520)(3:470|(3:515|(1:517)|518)|472)|(7:474|(1:476)|477|(2:479|(1:481))|482|483|(2:488|(2:490|(3:492|(2:497|498)(1:494)|(1:496))(2:501|(2:503|(1:505)))))))|512|(3:514|483|(3:486|488|(0)))|482|483|(0))(2:545|(1:547))|506|(2:508|(3:510|511|403))))|401|402|403)|647|648)|194|195|(44:197|(1:199)(2:349|(1:351)(2:352|(43:354|(1:356)(1:(1:359))|357|201|(1:203)|204|(1:206)|207|(2:209|(1:211)(1:344))(2:345|(1:347)(1:348))|(1:213)|214|(4:216|(2:219|217)|220|221)(1:343)|222|(1:224)(1:342)|225|(1:341)(1:231)|232|233|234|235|(1:237)|(4:239|240|241|(1:243))(1:337)|244|(1:246)|(2:250|(20:252|(4:255|(2:256|(2:258|(2:261|262)(1:260))(1:331))|(1:264)(1:265)|253)|332|266|(1:268)|269|(2:(1:274)|(1:281))|282|(1:288)|289|(1:291)|(1:293)|294|(3:299|(4:301|(3:303|(4:305|(1:307)|308|309)(2:311|312)|310)|313|314)|315)|(1:330)(2:318|(2:322|(1:324)))|325|(1:327)|328|329|57))|333|(0)|269|(3:271|(0)|(2:276|281))|282|(3:284|286|288)|289|(0)|(0)|294|(4:296|299|(0)|315)|(0)|330|325|(0)|328|329|57)))|200|201|(0)|204|(0)|207|(0)(0)|(0)|214|(0)(0)|222|(0)(0)|225|(1:227)|341|232|233|234|235|(0)|(0)(0)|244|(0)|(3:248|250|(0))|333|(0)|269|(0)|282|(0)|289|(0)|(0)|294|(0)|(0)|330|325|(0)|328|329|57)|360|(4:362|(2:365|363)|366|367)(2:368|(1:370)(2:371|(1:373)(1:374)))|201|(0)|204|(0)|207|(0)(0)|(0)|214|(0)(0)|222|(0)(0)|225|(0)|341|232|233|234|235|(0)|(0)(0)|244|(0)|(0)|333|(0)|269|(0)|282|(0)|289|(0)|(0)|294|(0)|(0)|330|325|(0)|328|329|57)))|150|151|(1:153)|652|(0)|651|159|(1:161)|650|166|(1:169)|649|174|(0)(0)|194|195|(0)|360|(0)(0)|201|(0)|204|(0)|207|(0)(0)|(0)|214|(0)(0)|222|(0)(0)|225|(0)|341|232|233|234|235|(0)|(0)(0)|244|(0)|(0)|333|(0)|269|(0)|282|(0)|289|(0)|(0)|294|(0)|(0)|330|325|(0)|328|329|57) */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x138b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x138c, code lost:
    
        r4 = r72;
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
    /* JADX WARN: Type inference failed for: r8v112 */
    /* JADX WARN: Type inference failed for: r8v113, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v114 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(i28 i28Var, String str, long j, long j2, String str2, long[] jArr, int i, Uri uri, int i2, boolean z, boolean z2, boolean z3, int i3) {
        boolean z4;
        cu6 cu6Var;
        boolean z5;
        long e;
        boolean z6;
        cu6 cu6Var2;
        int size;
        ArrayList arrayList;
        boolean z7;
        cu6 cu6Var3;
        ArrayList arrayList2;
        String str3;
        int i4;
        int size2;
        int i5;
        cu6 cu6Var4;
        boolean z8;
        int i6;
        boolean z9;
        Notification notification;
        long j3;
        long j4;
        cu6 cu6Var5;
        int f1;
        ug7 ug7Var;
        ArrayList arrayList3;
        int i7;
        Integer num;
        int i8;
        cu6 cu6Var6;
        Notification notification2;
        Integer num2;
        int i9;
        int i10;
        r38 r38Var;
        long j5;
        String str4;
        String str5;
        TLRPC.User user;
        TLRPC.User user2;
        String L0;
        TLRPC.FileLocation fileLocation;
        TLRPC.Chat chat;
        boolean z10;
        boolean z11;
        boolean z12;
        SharedPreferences sharedPreferences;
        cu6 cu6Var7;
        ArrayList arrayList4;
        long j6;
        TLRPC.Chat M0;
        TLRPC.FileLocation fileLocation2;
        String str6;
        TLRPC.User user3;
        int i11;
        TLRPC.User user4;
        int i12;
        TLRPC.FileLocation fileLocation3;
        TLRPC.FileLocation fileLocation4;
        TLRPC.FileLocation fileLocation5;
        TLRPC.FileLocation fileLocation6;
        String r;
        TLRPC.User user5;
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
        TLRPC.User user6;
        TLRPC.Chat chat2;
        ?? r4;
        boolean z13;
        String Z;
        int i15;
        x18 b;
        x18 x18Var;
        long j7;
        q28 q28Var;
        int i16;
        ug7 ug7Var2;
        StringBuilder sb;
        r38 r38Var2;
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
        r38 r38Var3;
        cu6 cu6Var8;
        ug7 ug7Var3;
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
        x18 x18Var2;
        String str15;
        ug7 ug7Var4;
        long j14;
        ug7 ug7Var5;
        TL_keyboard.KeyboardInlineButton keyboardInlineButton;
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy;
        long j15;
        TLRPC.User user7;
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
        t38 t38Var = this;
        pj4.b("showExtraNotifications pushMessages.size()=" + t38Var.a.size());
        if (Build.VERSION.SDK_INT >= 26) {
            z4 = z3;
            i28Var.y = t38Var.e0(j, j2, str2, jArr, i, uri, i2, z, z2, z4, i3);
        } else {
            z4 = z3;
        }
        i28Var.f(8, z4);
        Notification b2 = i28Var.b();
        SharedPreferences d = t38Var.getAccountInstance().d();
        ArrayList arrayList10 = new ArrayList();
        if (!t38Var.H.isEmpty()) {
            arrayList10.add(new r38(0L, 0L, true));
        }
        cu6 cu6Var9 = new cu6();
        int i24 = 0;
        for (int i25 = 0; i25 < t38Var.a.size(); i25++) {
            ug7 ug7Var6 = (ug7) t38Var.a.get(i25);
            long A0 = ug7Var6.A0();
            long d2 = ug7.d2(t38Var.currentAccount, ug7Var6.k, t38Var.getMessagesController().w2(ug7Var6));
            int i26 = d.getInt("dismissDate" + A0, 0);
            if (ug7Var6.K || ug7Var6.k.date > i26) {
                ArrayList arrayList11 = (ArrayList) cu6Var9.f(A0);
                if (arrayList11 == null) {
                    arrayList11 = ny6.q(cu6Var9, A0);
                    pj4.b("showExtraNotifications: sortedDialogs += " + A0);
                    arrayList10.add(new r38(A0, d2, false));
                }
                arrayList11.add(ug7Var6);
            } else {
                StringBuilder o = wz8.o(A0, "showExtraNotifications: dialog ", " is skipped, message date (");
                o.append(ug7Var6.k.date);
                o.append(" <= ");
                o.append(i26);
                o.append(")");
                pj4.b(o.toString());
            }
        }
        cu6 cu6Var10 = new cu6();
        int i27 = 0;
        while (true) {
            int m = t38Var.h.m();
            cu6Var = t38Var.h;
            if (i27 >= m) {
                break;
            }
            cu6Var10.k(cu6Var.j(i27), (Integer) t38Var.h.n(i27));
            i27++;
        }
        cu6Var.b();
        ArrayList arrayList12 = new ArrayList();
        int i28 = Build.VERSION.SDK_INT;
        if (i28 > 27) {
            if (arrayList10.size() <= (t38Var.H.isEmpty() ? 1 : 2)) {
                z5 = false;
                if (z5 && i28 >= 26) {
                    c();
                }
                e = t38Var.getUserConfig().e();
                z6 = !cm.p2() || hwa.B;
                pj4.b("showExtraNotifications: passcode=" + (hwa.r.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
                cu6Var2 = new cu6();
                size = arrayList10.size();
                arrayList = arrayList12;
                while (true) {
                    if (i24 >= size) {
                        break;
                    }
                    if (arrayList.size() >= 7) {
                        pj4.b("showExtraNotifications: break from holders, count over 7");
                        break;
                    }
                    r38 r38Var4 = (r38) arrayList10.get(i24);
                    ArrayList arrayList13 = arrayList10;
                    if (r38Var4.c) {
                        ArrayList arrayList14 = new ArrayList();
                        if (t38Var.H.isEmpty()) {
                            StringBuilder sb3 = new StringBuilder("showExtraNotifications: [");
                            z8 = z6;
                            sb3.append(r38Var4.a);
                            sb3.append("] continue; story but storyPushMessages is empty");
                            pj4.b(sb3.toString());
                            z9 = z5;
                            notification3 = b2;
                            sharedPreferences = d;
                            cu6Var5 = cu6Var9;
                            i8 = i24;
                            cu6Var6 = cu6Var10;
                            cu6Var7 = cu6Var2;
                            i6 = size;
                            j6 = e;
                            arrayList4 = arrayList;
                            i24 = i8 + 1;
                            arrayList = arrayList4;
                            arrayList10 = arrayList13;
                            z5 = z9;
                            z6 = z8;
                            size = i6;
                            cu6Var9 = cu6Var5;
                            cu6Var10 = cu6Var6;
                            d = sharedPreferences;
                            e = j6;
                            b2 = notification3;
                            cu6Var2 = cu6Var7;
                        } else {
                            z8 = z6;
                            i6 = size;
                            long j16 = ((s38) t38Var.H.get(0)).a;
                            int i29 = 0;
                            for (Iterator it = ((s38) t38Var.H.get(0)).c.keySet().iterator(); it.hasNext(); it = it) {
                                i29 = Math.max(i29, ((Integer) it.next()).intValue());
                            }
                            z9 = z5;
                            arrayList3 = arrayList14;
                            cu6Var5 = cu6Var9;
                            f1 = i29;
                            j3 = j16;
                            j4 = 0;
                            notification = b2;
                            ug7Var = null;
                        }
                    } else {
                        z8 = z6;
                        i6 = size;
                        long j17 = r38Var4.a;
                        z9 = z5;
                        notification = b2;
                        long j18 = r38Var4.b;
                        ArrayList arrayList15 = (ArrayList) cu6Var9.f(j17);
                        j3 = j17;
                        j4 = j18;
                        cu6Var5 = cu6Var9;
                        f1 = ((ug7) arrayList15.get(0)).f1();
                        ug7Var = (ug7) arrayList15.get(0);
                        arrayList3 = arrayList15;
                    }
                    long j19 = e;
                    Integer num3 = (Integer) cu6Var10.f(r38Var4.a);
                    if (r38Var4.c) {
                        num = 2147483646;
                        i7 = 32;
                    } else {
                        i7 = 32;
                        long j20 = r38Var4.a;
                        if (num3 == null) {
                            num3 = Integer.valueOf(((int) j20) + ((int) (j20 >> 32)));
                        } else {
                            cu6Var10.l(j20);
                        }
                        num = num3;
                    }
                    i8 = i24;
                    int i30 = 0;
                    for (int i31 = 0; i31 < arrayList3.size(); i31++) {
                        if (i30 < ((ug7) arrayList3.get(i31)).k.date) {
                            i30 = ((ug7) arrayList3.get(i31)).k.date;
                        }
                    }
                    if (r38Var4.c) {
                        cu6Var6 = cu6Var10;
                        TLRPC.User X1 = t38Var.getMessagesController().X1(Long.valueOf(j3));
                        notification2 = notification;
                        if (t38Var.H.size() == 1) {
                            G2 = X1 != null ? muc.j(X1) : ((s38) t38Var.H.get(0)).b;
                            num2 = num;
                        } else {
                            num2 = num;
                            G2 = on6.G(t38Var.H.size(), "Stories", new Object[0]);
                        }
                        if (X1 == null || (userProfilePhoto4 = X1.photo) == null || (fileLocation13 = userProfilePhoto4.photo_small) == null) {
                            i9 = i30;
                        } else {
                            i9 = i30;
                            if (fileLocation13.volume_id != 0 && fileLocation13.local_id != 0) {
                                i10 = f1;
                                r38Var = r38Var4;
                                j5 = j3;
                                z10 = false;
                                z11 = false;
                                z12 = false;
                                str4 = "showExtraNotifications: [";
                                str5 = "Stories";
                                fileLocation = fileLocation13;
                                user2 = X1;
                                L0 = G2;
                                chat = null;
                            }
                        }
                        i10 = f1;
                        r38Var = r38Var4;
                        j5 = j3;
                        z10 = false;
                        z11 = false;
                        z12 = false;
                        str4 = "showExtraNotifications: [";
                        str5 = "Stories";
                        fileLocation = null;
                        user2 = X1;
                        L0 = G2;
                        chat = null;
                    } else {
                        cu6Var6 = cu6Var10;
                        notification2 = notification;
                        num2 = num;
                        i9 = i30;
                        if (gl3.B(j3)) {
                            i10 = f1;
                            r38Var = r38Var4;
                            j5 = j3;
                            str4 = "showExtraNotifications: [";
                            str5 = "Stories";
                            if (j5 != r0) {
                                int h = gl3.h(j5);
                                TLRPC.EncryptedChat a1 = t38Var.getMessagesController().a1(Integer.valueOf(h));
                                if (a1 != null) {
                                    user = t38Var.getMessagesController().X1(Long.valueOf(a1.user_id));
                                    if (user == null) {
                                        if (g31.a) {
                                            pj4.l("not found secret chat user to show dialog notification " + a1.user_id);
                                        }
                                    }
                                } else if (g31.a) {
                                    pj4.l("not found secret chat to show dialog notification " + h);
                                }
                                sharedPreferences = d;
                                cu6Var7 = cu6Var2;
                                arrayList4 = arrayList;
                                j6 = j19;
                                notification3 = notification2;
                            } else {
                                user = null;
                            }
                            user2 = user;
                            L0 = on6.L0(2131745297);
                            fileLocation = null;
                            chat = null;
                            z10 = false;
                            z11 = false;
                            z12 = false;
                        } else {
                            boolean z15 = (ug7Var == null || ug7Var.I || ug7Var.J || j3 == 777000) ? false : true;
                            if (gl3.D(j3)) {
                                TLRPC.User X12 = t38Var.getMessagesController().X1(Long.valueOf(j3));
                                if (X12 != null) {
                                    j5 = j3;
                                    r = muc.r(X12);
                                    z10 = z15;
                                    TLRPC.UserProfilePhoto userProfilePhoto5 = X12.photo;
                                    if (userProfilePhoto5 == null || (fileLocation7 = userProfilePhoto5.photo_small) == null) {
                                        str5 = "Stories";
                                        user5 = X12;
                                    } else {
                                        str5 = "Stories";
                                        user5 = X12;
                                        if (fileLocation7.volume_id != 0) {
                                        }
                                    }
                                } else if (ug7Var.n3()) {
                                    r = ug7Var.b;
                                    user5 = X12;
                                    j5 = j3;
                                    z10 = z15;
                                    str5 = "Stories";
                                } else {
                                    if (g31.a) {
                                        pj4.l("not found user to show dialog notification " + j3);
                                    }
                                    sharedPreferences = d;
                                    cu6Var7 = cu6Var2;
                                    arrayList4 = arrayList;
                                    j6 = j19;
                                    notification3 = notification2;
                                }
                                fileLocation7 = null;
                                if (j5 == 489001) {
                                    L02 = on6.L0(2131753108);
                                } else if (j5 == 489000) {
                                    L02 = on6.L0(2131743138);
                                } else if (muc.A(j5)) {
                                    L02 = on6.L0(2131745870);
                                } else if (j5 == j19) {
                                    L02 = on6.L0(2131748209);
                                } else {
                                    fileLocation2 = fileLocation7;
                                    i10 = f1;
                                    r38Var = r38Var4;
                                    str6 = r;
                                    M0 = null;
                                    z12 = false;
                                    str4 = "showExtraNotifications: [";
                                    user3 = user5;
                                    z11 = false;
                                    i11 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                    if (i11 == 0 || ug7Var == null || ug7Var.X0() == null) {
                                        user4 = user3;
                                        i12 = i11;
                                        fileLocation3 = fileLocation2;
                                    } else {
                                        Long X0 = ug7Var.X0();
                                        user4 = user3;
                                        i12 = i11;
                                        long longValue = X0.longValue();
                                        if (gl3.D(longValue)) {
                                            TLRPC.UserProfilePhoto userProfilePhoto6 = t38Var.getMessagesController().X1(X0).photo;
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
                                            TLRPC.ChatPhoto chatPhoto2 = t38Var.getMessagesController().M0(Long.valueOf(-longValue)).photo;
                                            if (chatPhoto2 != null) {
                                                fileLocation = chatPhoto2.photo_small;
                                                if (fileLocation != null) {
                                                    if (fileLocation.volume_id != 0) {
                                                    }
                                                }
                                            }
                                        }
                                        String str16 = str6;
                                        chat = M0;
                                        L0 = str16;
                                        user2 = user4;
                                        if (i12 == 0) {
                                            z10 = false;
                                        }
                                    }
                                    fileLocation = fileLocation3;
                                    String str162 = str6;
                                    chat = M0;
                                    L0 = str162;
                                    user2 = user4;
                                    if (i12 == 0) {
                                    }
                                }
                                i10 = f1;
                                str6 = L02;
                                r38Var = r38Var4;
                                z12 = false;
                                fileLocation2 = fileLocation7;
                                str4 = "showExtraNotifications: [";
                                user3 = user5;
                                M0 = null;
                                z11 = false;
                                i11 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                if (i11 == 0) {
                                }
                                user4 = user3;
                                i12 = i11;
                                fileLocation3 = fileLocation2;
                                fileLocation = fileLocation3;
                                String str1622 = str6;
                                chat = M0;
                                L0 = str1622;
                                user2 = user4;
                                if (i12 == 0) {
                                }
                            } else {
                                j5 = j3;
                                z10 = z15;
                                str5 = "Stories";
                                M0 = t38Var.getMessagesController().M0(Long.valueOf(-j5));
                                if (M0 != null) {
                                    boolean z16 = M0.megagroup;
                                    boolean z17 = dg2.T(M0) && !M0.megagroup;
                                    String s = t38Var.s(M0);
                                    z11 = z16;
                                    TLRPC.ChatPhoto chatPhoto3 = M0.photo;
                                    if (chatPhoto3 == null || (fileLocation2 = chatPhoto3.photo_small) == null) {
                                        z12 = z17;
                                        r38Var = r38Var4;
                                    } else {
                                        z12 = z17;
                                        r38Var = r38Var4;
                                        if (fileLocation2.volume_id != 0) {
                                        }
                                    }
                                    fileLocation2 = null;
                                    if (j4 != 0) {
                                        str4 = "showExtraNotifications: [";
                                        i10 = f1;
                                        TLRPC.TL_forumTopic f = t38Var.getMessagesController().m4.f(M0.id, j4);
                                        if (f != null) {
                                            s = ny6.o(f.title, " in ", s, new StringBuilder());
                                        }
                                    } else {
                                        str4 = "showExtraNotifications: [";
                                        i10 = f1;
                                    }
                                    if (z10) {
                                        z10 = dg2.q(M0);
                                    }
                                    str6 = s;
                                } else if (ug7Var.n3()) {
                                    boolean E4 = ug7Var.E4();
                                    str6 = ug7Var.b;
                                    i10 = f1;
                                    z11 = E4;
                                    r38Var = r38Var4;
                                    z12 = ug7Var.f;
                                    fileLocation2 = null;
                                    z10 = false;
                                    str4 = "showExtraNotifications: [";
                                } else {
                                    if (g31.a) {
                                        pj4.l("not found chat to show dialog notification " + j5);
                                    }
                                    sharedPreferences = d;
                                    cu6Var7 = cu6Var2;
                                    arrayList4 = arrayList;
                                    j6 = j19;
                                    notification3 = notification2;
                                }
                                user3 = null;
                                i11 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                if (i11 == 0) {
                                }
                                user4 = user3;
                                i12 = i11;
                                fileLocation3 = fileLocation2;
                                fileLocation = fileLocation3;
                                String str16222 = str6;
                                chat = M0;
                                L0 = str16222;
                                user2 = user4;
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
                        cu6Var9 = cu6Var5;
                        cu6Var10 = cu6Var6;
                        d = sharedPreferences;
                        e = j6;
                        b2 = notification3;
                        cu6Var2 = cu6Var7;
                    }
                    if (ug7Var == null || !ug7Var.J) {
                        i13 = 2131747627;
                    } else {
                        i13 = 2131747627;
                        if (!d.getBoolean("EnableReactionsPreview", true)) {
                            L0 = on6.L0(2131747627);
                            fileLocation = null;
                            z10 = false;
                        }
                    }
                    if (z8) {
                        str7 = gl3.y(j5) ? on6.L0(i13) : on6.L0(2131747624);
                        fileLocation8 = null;
                        z10 = false;
                    } else {
                        TLRPC.FileLocation fileLocation14 = fileLocation;
                        str7 = L0;
                        fileLocation8 = fileLocation14;
                    }
                    if (fileLocation8 != null) {
                        t38Var.getFileLoader().getClass();
                        i14 = 2131747624;
                        file = kj4.M(fileLocation8, true);
                        if (Build.VERSION.SDK_INT < 28) {
                            BitmapDrawable y = py5.z().y(fileLocation8);
                            if (y != null) {
                                bitmap5 = y.getBitmap();
                            } else {
                                try {
                                    if (file.exists()) {
                                        float M = 160.0f / cm.M(50.0f);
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
                        i14 = 2131747624;
                        bitmap = null;
                        file = null;
                    }
                    if (chat != null) {
                        if (file == null || !file.exists() || (i23 = Build.VERSION.SDK_INT) < 28) {
                            str9 = str4;
                            iconCompat3 = null;
                        } else {
                            if (j5 == 489001) {
                                iconCompat3 = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                            } else {
                                if (i23 >= 28) {
                                    try {
                                        iconCompat3 = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(file), new l38()));
                                    } catch (Throwable unused2) {
                                    }
                                }
                                iconCompat3 = null;
                            }
                            str9 = str4;
                        }
                        long j21 = -chat.id;
                        sharedPreferences = d;
                        km8 km8Var = new km8();
                        km8Var.a = str7;
                        km8Var.b = iconCompat3;
                        str8 = str7;
                        km8Var.c = null;
                        km8Var.d = null;
                        km8Var.e = false;
                        km8Var.f = false;
                        cu6Var2.k(j21, km8Var);
                    } else {
                        sharedPreferences = d;
                        str8 = str7;
                        str9 = str4;
                    }
                    String str17 = "currentAccount";
                    if ((!z12 || z11) && z10 && !hwa.B && j19 != j5 && !muc.A(j5) && ep7.s1(t38Var.currentAccount).M1(j5) <= 0) {
                        bitmap2 = bitmap;
                        Intent intent = new Intent(a.b, (Class<?>) WearReplyReceiver.class);
                        intent.putExtra("dialog_id", j5);
                        int i32 = i10;
                        intent.putExtra("max_id", i32);
                        intent.putExtra("topic_id", j4);
                        intent.putExtra("currentAccount", t38Var.currentAccount);
                        if (arrayList3.isEmpty()) {
                            str10 = "max_id";
                            user6 = user2;
                            chat2 = chat;
                        } else {
                            ArrayList arrayList16 = new ArrayList();
                            user6 = user2;
                            chat2 = chat;
                            for (int i33 = 0; i33 < arrayList3.size(); i33++) {
                                ug7 ug7Var7 = (ug7) arrayList3.get(i33);
                                if (ug7Var7 != null && ug7Var7.U4() && ug7Var7.W2() && !ug7Var7.S3()) {
                                    arrayList16.add(Integer.valueOf(ug7Var7.f1()));
                                }
                            }
                            if (arrayList16.isEmpty()) {
                                str10 = "max_id";
                            } else {
                                int size4 = arrayList16.size();
                                int[] iArr = new int[size4];
                                str10 = "max_id";
                                for (int i34 = 0; i34 < size4; i34++) {
                                    iArr[i34] = ((Integer) arrayList16.get(i34)).intValue();
                                }
                                intent.putExtra("voice_msg_ids", iArr);
                            }
                        }
                        PendingIntent broadcast = PendingIntent.getBroadcast(a.b, num2.intValue(), intent, 167772160);
                        rp9 rp9Var = new rp9(on6.L0(2131745867), new Bundle(), new HashSet());
                        if (gl3.y(j5)) {
                            r4 = 1;
                            z13 = false;
                            Z = on6.Z(2131745855, str8);
                        } else {
                            r4 = 1;
                            z13 = false;
                            Z = on6.Z(2131745848, str8);
                        }
                        i15 = i32;
                        w18 w18Var = new w18(R.drawable.ic_reply_icon, broadcast, Z);
                        w18Var.d = r4;
                        w18Var.g = r4;
                        w18Var.a(rp9Var);
                        w18Var.h = z13;
                        b = w18Var.b();
                    } else {
                        str10 = "max_id";
                        bitmap2 = bitmap;
                        user6 = user2;
                        i15 = i10;
                        chat2 = chat;
                        b = null;
                    }
                    Integer num4 = (Integer) t38Var.f.f(j5);
                    if (num4 == null) {
                        num4 = 0;
                    }
                    r38 r38Var5 = r38Var;
                    int size5 = r38Var5.c ? t38Var.H.size() : Math.max(num4.intValue(), arrayList3.size());
                    String format = (size5 <= 1 || Build.VERSION.SDK_INT >= 28) ? str8 : String.format("%1$s (%2$d)", str8, Integer.valueOf(size5));
                    km8 km8Var2 = (km8) cu6Var2.f(j19);
                    int i35 = Build.VERSION.SDK_INT;
                    if (i35 < 28 || km8Var2 != null) {
                        x18Var = b;
                    } else {
                        x18Var = b;
                        TLRPC.User X13 = t38Var.getMessagesController().X1(Long.valueOf(j19));
                        if (X13 == null) {
                            X13 = t38Var.getUserConfig().f();
                        }
                        if (X13 != null) {
                            try {
                                userProfilePhoto3 = X13.photo;
                            } catch (Throwable th) {
                                th = th;
                                j7 = j4;
                            }
                            if (userProfilePhoto3 != null && (fileLocation12 = userProfilePhoto3.photo_small) != null) {
                                j7 = j4;
                                try {
                                    if (fileLocation12.volume_id != 0 && fileLocation12.local_id != 0) {
                                        String L03 = on6.L0(2131750430);
                                        kj4 fileLoader = t38Var.getFileLoader();
                                        TLRPC.FileLocation fileLocation15 = X13.photo.photo_small;
                                        fileLoader.getClass();
                                        File M2 = kj4.M(fileLocation15, true);
                                        if (t38Var.getUserConfig().e() == 489001) {
                                            iconCompat2 = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                        } else {
                                            if (M2 != null && i35 >= 28) {
                                                try {
                                                    iconCompat2 = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(M2), new l38()));
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            iconCompat2 = null;
                                        }
                                        km8 km8Var3 = new km8();
                                        km8Var3.a = L03;
                                        km8Var3.b = iconCompat2;
                                        km8Var3.c = null;
                                        km8Var3.d = null;
                                        km8Var3.e = false;
                                        km8Var3.f = false;
                                        try {
                                            cu6Var2.k(j19, km8Var3);
                                            km8Var2 = km8Var3;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            km8Var2 = km8Var3;
                                            pj4.f(th);
                                            km8 km8Var4 = km8Var2;
                                            if (km8Var4 == null) {
                                            }
                                            i16 = Build.VERSION.SDK_INT;
                                            if (i16 >= 28) {
                                            }
                                            q28Var.h = format;
                                            q28Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && gl3.y(j5)) || muc.A(j5));
                                            StringBuilder sb4 = new StringBuilder();
                                            String[] strArr2 = new String[1];
                                            boolean[] zArr2 = new boolean[1];
                                            if (r38Var5.c) {
                                            }
                                            ArrayList arrayList17 = arrayList3;
                                            long j22 = j5;
                                            cu6 cu6Var11 = cu6Var2;
                                            Intent intent2 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                            intent2.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                            intent2.setFlags(67108864);
                                            intent2.addCategory("android.intent.category.LAUNCHER");
                                            ug7 ug7Var8 = ug7Var2;
                                            if (ug7Var2 != null) {
                                            }
                                            j12 = j22;
                                            if (r38Var2.c) {
                                            }
                                            j13 = j8;
                                            wz8.r(j13, wz8.o(j12, "show extra notifications chatId ", " topicId "));
                                            if (j13 != 0) {
                                            }
                                            String str18 = str11;
                                            intent2.putExtra(str18, t38Var.currentAccount);
                                            PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 1140850688);
                                            zjd zjdVar = new zjd((byte) 11);
                                            x18 x18Var3 = x18Var;
                                            if (x18Var != null) {
                                            }
                                            int i36 = i17;
                                            Intent intent3 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                            intent3.addFlags(i7);
                                            intent3.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                            intent3.putExtra("dialog_id", j12);
                                            int i37 = i15;
                                            intent3.putExtra(str10, i37);
                                            intent3.putExtra(str18, t38Var.currentAccount);
                                            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList18 = arrayList5;
                                            bitmap4 = bitmap3;
                                            w18 w18Var2 = new w18(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent3, 167772160), on6.L0(2131748363));
                                            w18Var2.g = (byte) 2;
                                            w18Var2.h = false;
                                            x18 b3 = w18Var2.b();
                                            if (gl3.B(j12)) {
                                            }
                                            if (str15 != null) {
                                            }
                                            long j23 = j6;
                                            zjdVar.e = ny6.l(j23, "tgaccount");
                                            if (r38Var2.c) {
                                            }
                                            i28 i28Var2 = new i28(a.b);
                                            i28Var2.e(str12);
                                            i28Var2.F.icon = R.drawable.notification;
                                            i28Var2.d(sb.toString());
                                            i28Var2.f(16, true);
                                            i28Var2.i = r38Var2.c ? t38Var.H.size() : arrayList17.size();
                                            i28Var2.w = -15618822;
                                            i28Var2.r = false;
                                            i28Var2.F.when = j14;
                                            i28Var2.k = true;
                                            i28Var2.i(q28Var);
                                            i28Var2.g = activity;
                                            zjdVar.i(i28Var2);
                                            i28Var2.s = String.valueOf(Long.MAX_VALUE - j14);
                                            i28Var2.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                            i28Var2.u = "msg";
                                            Intent intent4 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                            intent4.putExtra("messageDate", i9);
                                            intent4.putExtra("dialogId", j12);
                                            intent4.putExtra(str18, t38Var.currentAccount);
                                            if (r38Var2.c) {
                                            }
                                            if (ug7Var4 != null) {
                                            }
                                            i28Var2.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent4, 167772160);
                                            if (z9) {
                                            }
                                            if (ug7Var5 != null) {
                                            }
                                            keyboardInlineButton = null;
                                            tL_inlineButtonTypeCopy = null;
                                            if (keyboardInlineButton != null) {
                                            }
                                            j15 = r38Var2.a;
                                            if (j15 != 489000) {
                                            }
                                            if (arrayList13.size() == 1) {
                                            }
                                            if (gl3.B(j12)) {
                                            }
                                            if (bitmap4 != null) {
                                            }
                                            if (!cm.q2(false)) {
                                            }
                                            if (chat2 == null) {
                                            }
                                            user7 = user6;
                                            boolean z18 = z9;
                                            Notification notification4 = notification2;
                                            if (Build.VERSION.SDK_INT >= 26) {
                                            }
                                            pj4.b("showExtraNotifications: holders.add " + j12);
                                            notification3 = notification4;
                                            z9 = z18;
                                            cu6Var7 = cu6Var11;
                                            long j24 = j12;
                                            q38 q38Var = new q38(t38Var, num2.intValue(), j24, r38Var2.c, str12, user7, chat2, i28Var2, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                            arrayList4 = arrayList;
                                            arrayList4.add(q38Var);
                                            t38Var.h.k(j24, num2);
                                            i24 = i8 + 1;
                                            arrayList = arrayList4;
                                            arrayList10 = arrayList13;
                                            z5 = z9;
                                            z6 = z8;
                                            size = i6;
                                            cu6Var9 = cu6Var5;
                                            cu6Var10 = cu6Var6;
                                            d = sharedPreferences;
                                            e = j6;
                                            b2 = notification3;
                                            cu6Var2 = cu6Var7;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                km8 km8Var42 = km8Var2;
                                q28Var = (km8Var42 == null && (ug7Var != null || !(ug7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) ? new q28(km8Var42) : new q28();
                                i16 = Build.VERSION.SDK_INT;
                                if (i16 >= 28 || ((gl3.y(j5) && !z12) || muc.A(j5))) {
                                    q28Var.h = format;
                                }
                                q28Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && gl3.y(j5)) || muc.A(j5));
                                StringBuilder sb42 = new StringBuilder();
                                String[] strArr22 = new String[1];
                                boolean[] zArr22 = new boolean[1];
                                if (r38Var5.c) {
                                    ArrayList arrayList19 = new ArrayList();
                                    ArrayList arrayList20 = new ArrayList();
                                    Pair I = t38Var.I(arrayList19, arrayList20);
                                    int intValue = ((Integer) I.first).intValue();
                                    boolean booleanValue = ((Boolean) I.second).booleanValue();
                                    if (booleanValue) {
                                        arrayList9 = arrayList20;
                                        j6 = j19;
                                        z14 = booleanValue;
                                        sb42.append(on6.G(intValue, "StoryNotificationHidden", new Object[0]));
                                    } else {
                                        j6 = j19;
                                        arrayList9 = arrayList20;
                                        z14 = booleanValue;
                                        if (arrayList19.isEmpty()) {
                                            pj4.b(str9 + j5 + "] continue; story but names is empty");
                                            cu6Var7 = cu6Var2;
                                            arrayList4 = arrayList;
                                            notification3 = notification2;
                                            i24 = i8 + 1;
                                            arrayList = arrayList4;
                                            arrayList10 = arrayList13;
                                            z5 = z9;
                                            z6 = z8;
                                            size = i6;
                                            cu6Var9 = cu6Var5;
                                            cu6Var10 = cu6Var6;
                                            d = sharedPreferences;
                                            e = j6;
                                            b2 = notification3;
                                            cu6Var2 = cu6Var7;
                                        } else if (arrayList19.size() == 1) {
                                            if (intValue == 1) {
                                                sb42.append(on6.N0("StoryNotificationSingle"));
                                            } else {
                                                sb42.append(on6.G(intValue, "StoryNotification1", arrayList19.get(0)));
                                            }
                                        } else if (arrayList19.size() == 2) {
                                            sb42.append(on6.Z(2131744123, arrayList19.get(0), arrayList19.get(1)));
                                        } else if (arrayList19.size() == 3 && t38Var.H.size() == 3) {
                                            sb42.append(on6.Z(2131744122, e((String) arrayList19.get(0)), e((String) arrayList19.get(1)), e((String) arrayList19.get(2))));
                                        } else {
                                            sb42.append(on6.G(t38Var.H.size() - 2, "StoryNotification4", e((String) arrayList19.get(0)), e((String) arrayList19.get(1))));
                                        }
                                    }
                                    long j25 = Long.MAX_VALUE;
                                    for (int i38 = 0; i38 < t38Var.H.size(); i38++) {
                                        j25 = Math.min(((s38) t38Var.H.get(i38)).e, j25);
                                    }
                                    q28Var.i = Boolean.FALSE;
                                    if (arrayList19.size() != 1 || z14) {
                                        r8 = 0;
                                        G = on6.G(intValue, str5, new Object[0]);
                                    } else {
                                        r8 = 0;
                                        G = (String) arrayList19.get(0);
                                    }
                                    km8 km8Var5 = new km8();
                                    km8Var5.a = G;
                                    km8Var5.b = null;
                                    km8Var5.c = null;
                                    km8Var5.d = null;
                                    km8Var5.e = r8;
                                    km8Var5.f = r8;
                                    p28 p28Var = new p28(sb42, j25, km8Var5);
                                    ArrayList arrayList21 = q28Var.e;
                                    arrayList21.add(p28Var);
                                    if (arrayList21.size() > 25) {
                                        arrayList21.remove((int) r8);
                                    }
                                    bitmap3 = !z14 ? F(arrayList9) : null;
                                    ug7Var2 = ug7Var;
                                    sb = sb42;
                                    r38Var2 = r38Var5;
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
                                    int i39 = 0;
                                    while (size6 >= 0) {
                                        int i40 = size6;
                                        ug7 ug7Var9 = (ug7) arrayList3.get(size6);
                                        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList23 = arrayList22;
                                        ArrayList arrayList24 = arrayList3;
                                        ug7 ug7Var10 = ug7Var;
                                        long d22 = ug7.d2(t38Var.currentAccount, ug7Var9.k, t38Var.getMessagesController().w2(ug7Var9));
                                        if (j7 != d22) {
                                            StringBuilder o2 = wz8.o(j5, str19, "] continue; topic id is not equal: topicId=");
                                            o2.append(j7);
                                            o2.append(" messageTopicId=");
                                            o2.append(d22);
                                            o2.append("; selfId=");
                                            o2.append(t38Var.getUserConfig().e());
                                            pj4.b(o2.toString());
                                            sb2 = sb42;
                                            r38Var3 = r38Var5;
                                            str13 = str19;
                                            strArr = strArr22;
                                            zArr = zArr22;
                                            j11 = j5;
                                            j10 = j7;
                                            str14 = str17;
                                            cu6Var8 = cu6Var2;
                                        } else {
                                            long j26 = j7;
                                            String q = t38Var.q(ug7Var9, strArr22, zArr22);
                                            int i41 = (j5 > 489001L ? 1 : (j5 == 489001L ? 0 : -1));
                                            if (i41 == 0) {
                                                strArr22[0] = on6.L0(2131753108);
                                                i18 = i41;
                                                strArr = strArr22;
                                                zArr = zArr22;
                                            } else if (j5 != 489000 || ug7Var9.X0() == null) {
                                                i18 = i41;
                                                strArr = strArr22;
                                                zArr = zArr22;
                                                if (j5 == j6) {
                                                    strArr[0] = str8;
                                                } else if (gl3.y(j5) && ug7Var9.k.from_scheduled) {
                                                    strArr[0] = on6.L0(2131747568);
                                                }
                                            } else {
                                                i18 = i41;
                                                strArr = strArr22;
                                                zArr = zArr22;
                                                strArr[0] = t38Var.getMessagesController().z1(ug7Var9.X0().longValue());
                                            }
                                            if (q == null) {
                                                if (g31.a) {
                                                    pj4.l("message text is null for " + ug7Var9.f1() + " did = " + ug7Var9.A0());
                                                }
                                                j10 = j26;
                                                sb2 = sb42;
                                                r38Var3 = r38Var5;
                                                str13 = str19;
                                                str14 = str17;
                                                cu6Var8 = cu6Var2;
                                                j11 = j5;
                                            } else {
                                                if (sb42.length() > 0) {
                                                    sb42.append("\n\n");
                                                }
                                                if (j5 != j6 && ug7Var9.k.from_scheduled && gl3.D(j5)) {
                                                    q = String.format("%1$s: %2$s", on6.L0(2131747568), q);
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
                                                int i42 = (j5 > 489000L ? 1 : (j5 == 489000L ? 0 : -1));
                                                if (i42 != 0 || ug7Var9.X0() == null) {
                                                    if (!gl3.D(j5)) {
                                                        if (z12) {
                                                            j9 = -j5;
                                                        } else if (gl3.y(j5)) {
                                                            j9 = ug7Var9.U1();
                                                        }
                                                    }
                                                    j9 = j5;
                                                } else {
                                                    j9 = ug7Var9.X0().longValue();
                                                }
                                                str13 = str19;
                                                str14 = str17;
                                                km8 km8Var6 = (km8) cu6Var2.f(j9 + (j26 << 16));
                                                String str22 = strArr[0];
                                                sb2 = sb42;
                                                if (str22 == null) {
                                                    if (!z8) {
                                                        j10 = j26;
                                                    } else if (!gl3.y(j5)) {
                                                        j10 = j26;
                                                        if (Build.VERSION.SDK_INT > 27) {
                                                            str22 = on6.L0(i14);
                                                        }
                                                    } else if (z12) {
                                                        j10 = j26;
                                                        if (Build.VERSION.SDK_INT > 27) {
                                                            str22 = on6.L0(i13);
                                                        }
                                                    } else {
                                                        j10 = j26;
                                                        str22 = on6.L0(2131747626);
                                                    }
                                                    str22 = "";
                                                } else {
                                                    j10 = j26;
                                                }
                                                if (km8Var6 == null || !TextUtils.equals(km8Var6.a, str22)) {
                                                    if (!zArr[0] || gl3.B(j5) || (i19 = Build.VERSION.SDK_INT) < 28) {
                                                        j11 = j5;
                                                    } else {
                                                        if (gl3.D(j5) || z12) {
                                                            i20 = i42;
                                                            i21 = i19;
                                                            j11 = j5;
                                                            file2 = file;
                                                        } else {
                                                            long U1 = ug7Var9.U1();
                                                            i20 = i42;
                                                            i21 = i19;
                                                            TLRPC.User X14 = t38Var.getMessagesController().X1(Long.valueOf(U1));
                                                            if (X14 == null && (X14 = t38Var.getMessagesStorage().j0(U1)) != null) {
                                                                t38Var.getMessagesController().j4(X14, true, false);
                                                            }
                                                            if (X14 == null || (userProfilePhoto2 = X14.photo) == null || (fileLocation11 = userProfilePhoto2.photo_small) == null) {
                                                                j11 = j5;
                                                            } else {
                                                                j11 = j5;
                                                                if (fileLocation11.volume_id != 0 && fileLocation11.local_id != 0) {
                                                                    kj4 fileLoader2 = t38Var.getFileLoader();
                                                                    TLRPC.FileLocation fileLocation16 = X14.photo.photo_small;
                                                                    fileLoader2.getClass();
                                                                    file2 = kj4.M(fileLocation16, true);
                                                                }
                                                            }
                                                            file2 = null;
                                                        }
                                                        if (file2 == null && i20 == 0 && ug7Var9.X0() != null) {
                                                            if (j9 >= 0) {
                                                                TLRPC.User X15 = t38Var.getMessagesController().X1(Long.valueOf(j9));
                                                                if (X15 != null && (userProfilePhoto = X15.photo) != null && (fileLocation10 = userProfilePhoto.photo_small) != null && fileLocation10.volume_id != 0 && fileLocation10.local_id != 0) {
                                                                    kj4 fileLoader3 = t38Var.getFileLoader();
                                                                    TLRPC.FileLocation fileLocation17 = X15.photo.photo_small;
                                                                    fileLoader3.getClass();
                                                                    file2 = kj4.M(fileLocation17, true);
                                                                }
                                                            } else {
                                                                TLRPC.Chat M02 = t38Var.getMessagesController().M0(Long.valueOf(-j9));
                                                                if (M02 != null && (chatPhoto = M02.photo) != null && (fileLocation9 = chatPhoto.photo_small) != null && fileLocation9.volume_id != 0 && fileLocation9.local_id != 0) {
                                                                    kj4 fileLoader4 = t38Var.getFileLoader();
                                                                    TLRPC.FileLocation fileLocation18 = M02.photo.photo_small;
                                                                    fileLoader4.getClass();
                                                                    file2 = kj4.M(fileLocation18, true);
                                                                }
                                                            }
                                                        }
                                                        if (i18 == 0) {
                                                            iconCompat = IconCompat.d(a.b, R.drawable.ic_launcher_dr);
                                                        } else if (file2 != null && i21 >= 28) {
                                                            try {
                                                                iconCompat = IconCompat.c(ImageDecoder.decodeBitmap(ImageDecoder.createSource(file2), new l38()));
                                                            } catch (Throwable unused4) {
                                                            }
                                                        }
                                                        km8Var6 = new km8();
                                                        km8Var6.a = str22;
                                                        km8Var6.b = iconCompat;
                                                        km8Var6.c = null;
                                                        km8Var6.d = null;
                                                        c = 0;
                                                        km8Var6.e = false;
                                                        km8Var6.f = false;
                                                        cu6Var2.k(j9, km8Var6);
                                                    }
                                                    iconCompat = null;
                                                    km8Var6 = new km8();
                                                    km8Var6.a = str22;
                                                    km8Var6.b = iconCompat;
                                                    km8Var6.c = null;
                                                    km8Var6.d = null;
                                                    c = 0;
                                                    km8Var6.e = false;
                                                    km8Var6.f = false;
                                                    cu6Var2.k(j9, km8Var6);
                                                } else {
                                                    j11 = j5;
                                                    c = 0;
                                                }
                                                if (gl3.B(j11)) {
                                                    r38Var3 = r38Var5;
                                                    cu6Var8 = cu6Var2;
                                                    ug7Var3 = ug7Var9;
                                                    p28 p28Var2 = new p28(str21, ug7Var3.k.date * 1000, km8Var6);
                                                    ArrayList arrayList25 = q28Var.e;
                                                    arrayList25.add(p28Var2);
                                                    if (arrayList25.size() > 25) {
                                                        arrayList25.remove(0);
                                                    }
                                                } else {
                                                    if (!zArr[c] || Build.VERSION.SDK_INT < 28 || ((ActivityManager) a.b.getSystemService("activity")).isLowRamDevice() || z8 || ug7Var9.p4() || !(ug7Var9.D == 1 || ug7Var9.x4())) {
                                                        r38Var3 = r38Var5;
                                                        cu6Var8 = cu6Var2;
                                                        ug7Var3 = ug7Var9;
                                                    } else {
                                                        kj4 fileLoader5 = t38Var.getFileLoader();
                                                        TLRPC.Message message2 = ug7Var9.k;
                                                        fileLoader5.getClass();
                                                        File N = kj4.N(message2);
                                                        if (N.exists() && ug7Var9.x2()) {
                                                            file4 = new File(N.getParentFile(), N.getName() + ".blur.jpg");
                                                            if (file4.exists()) {
                                                                cu6Var8 = cu6Var2;
                                                                file5 = N;
                                                            } else {
                                                                try {
                                                                    Bitmap decodeFile = BitmapFactory.decodeFile(N.getAbsolutePath());
                                                                    Bitmap C = Utilities.C(decodeFile);
                                                                    decodeFile.recycle();
                                                                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(C, decodeFile.getWidth(), decodeFile.getHeight(), true);
                                                                    Utilities.stackBlurBitmap(createScaledBitmap, 5);
                                                                    C.recycle();
                                                                    Canvas canvas = new Canvas(createScaledBitmap);
                                                                    cu6Var8 = cu6Var2;
                                                                    try {
                                                                        t38Var.j0.h(lq2.o(-1, 82));
                                                                        file5 = N;
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        file5 = N;
                                                                        pj4.f(e);
                                                                        file3 = file5;
                                                                        r38Var3 = r38Var5;
                                                                        ug7Var3 = ug7Var9;
                                                                        p28 p28Var3 = new p28(str21, ug7Var9.k.date * 1000, km8Var6);
                                                                        String str23 = ug7Var3.x4() ? "image/webp" : "image/jpeg";
                                                                        if (file3.exists()) {
                                                                        }
                                                                        if (c3 != null) {
                                                                        }
                                                                        p28 p28Var4 = new p28(str21, ug7Var3.k.date * 1000, km8Var6);
                                                                        arrayList6 = q28Var.e;
                                                                        arrayList6.add(p28Var4);
                                                                        if (arrayList6.size() > 25) {
                                                                        }
                                                                        c2 = 0;
                                                                        if (zArr[c2]) {
                                                                        }
                                                                        if (j11 == 777000) {
                                                                        }
                                                                        arrayList22 = arrayList23;
                                                                        size6 = i40 - 1;
                                                                        r38Var5 = r38Var3;
                                                                        str17 = str14;
                                                                        cu6Var2 = cu6Var8;
                                                                        arrayList3 = arrayList24;
                                                                        ug7Var = ug7Var10;
                                                                        str19 = str13;
                                                                        strArr22 = strArr;
                                                                        zArr22 = zArr;
                                                                        sb42 = sb2;
                                                                        j7 = j10;
                                                                        j5 = j11;
                                                                    }
                                                                    try {
                                                                        t38Var.j0.setBounds(0, 0, createScaledBitmap.getWidth(), createScaledBitmap.getHeight());
                                                                        t38Var.j0.draw(canvas);
                                                                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                                                        fileOutputStream.close();
                                                                        createScaledBitmap.recycle();
                                                                        file3 = file4;
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                        pj4.f(e);
                                                                        file3 = file5;
                                                                        r38Var3 = r38Var5;
                                                                        ug7Var3 = ug7Var9;
                                                                        p28 p28Var32 = new p28(str21, ug7Var9.k.date * 1000, km8Var6);
                                                                        String str232 = ug7Var3.x4() ? "image/webp" : "image/jpeg";
                                                                        if (file3.exists()) {
                                                                        }
                                                                        if (c3 != null) {
                                                                        }
                                                                        p28 p28Var42 = new p28(str21, ug7Var3.k.date * 1000, km8Var6);
                                                                        arrayList6 = q28Var.e;
                                                                        arrayList6.add(p28Var42);
                                                                        if (arrayList6.size() > 25) {
                                                                        }
                                                                        c2 = 0;
                                                                        if (zArr[c2]) {
                                                                        }
                                                                        if (j11 == 777000) {
                                                                        }
                                                                        arrayList22 = arrayList23;
                                                                        size6 = i40 - 1;
                                                                        r38Var5 = r38Var3;
                                                                        str17 = str14;
                                                                        cu6Var2 = cu6Var8;
                                                                        arrayList3 = arrayList24;
                                                                        ug7Var = ug7Var10;
                                                                        str19 = str13;
                                                                        strArr22 = strArr;
                                                                        zArr22 = zArr;
                                                                        sb42 = sb2;
                                                                        j7 = j10;
                                                                        j5 = j11;
                                                                    }
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    cu6Var8 = cu6Var2;
                                                                }
                                                            }
                                                            file3 = file5;
                                                        } else {
                                                            cu6Var8 = cu6Var2;
                                                            file3 = N;
                                                            file4 = null;
                                                        }
                                                        r38Var3 = r38Var5;
                                                        ug7Var3 = ug7Var9;
                                                        p28 p28Var322 = new p28(str21, ug7Var9.k.date * 1000, km8Var6);
                                                        String str2322 = ug7Var3.x4() ? "image/webp" : "image/jpeg";
                                                        if (file3.exists()) {
                                                            try {
                                                                Context context = a.b;
                                                                StringBuilder sb5 = new StringBuilder();
                                                                a.d();
                                                                sb5.append("org.telegram.messenger.beta");
                                                                sb5.append(".provider");
                                                                c3 = FileProvider.c(context, sb5.toString(), file3);
                                                            } catch (Exception e5) {
                                                                pj4.f(e5);
                                                            }
                                                        } else {
                                                            if (t38Var.getFileLoader().U(file3.getName())) {
                                                                Uri.Builder scheme = new Uri.Builder().scheme("content");
                                                                String str24 = NotificationImageProvider.d;
                                                                if (str24 == null) {
                                                                    a.d();
                                                                    str24 = "org.telegram.messenger.beta.notification_image_provider";
                                                                    NotificationImageProvider.d = "org.telegram.messenger.beta.notification_image_provider";
                                                                }
                                                                c3 = scheme.authority(str24).appendPath("msg_media_raw").appendPath(t38Var.currentAccount + "").appendPath(file3.getName()).appendQueryParameter("final_path", file3.getAbsolutePath()).build();
                                                            }
                                                            c3 = null;
                                                        }
                                                        if (c3 != null) {
                                                            p28Var322.e = str2322;
                                                            p28Var322.f = c3;
                                                            ArrayList arrayList26 = q28Var.e;
                                                            arrayList26.add(p28Var322);
                                                            if (arrayList26.size() > 25) {
                                                                arrayList26.remove(0);
                                                            }
                                                            a.b.grantUriPermission("com.android.systemui", c3, 1);
                                                            cm.g3(new j18(c3, file4, (byte) 2), 20000L);
                                                            if (!TextUtils.isEmpty(ug7Var3.z)) {
                                                                p28 p28Var5 = new p28(ug7Var3.z, ug7Var3.k.date * 1000, km8Var6);
                                                                ArrayList arrayList27 = q28Var.e;
                                                                arrayList27.add(p28Var5);
                                                                if (arrayList27.size() > 25) {
                                                                    arrayList27.remove(0);
                                                                }
                                                            }
                                                            c2 = 0;
                                                            if (zArr[c2] && !z8 && ug7Var3.U4()) {
                                                                arrayList7 = q28Var.e;
                                                                if (!arrayList7.isEmpty()) {
                                                                    kj4 fileLoader6 = t38Var.getFileLoader();
                                                                    TLRPC.Message message3 = ug7Var3.k;
                                                                    fileLoader6.getClass();
                                                                    File N2 = kj4.N(message3);
                                                                    if (N2.exists()) {
                                                                        if (Build.VERSION.SDK_INT >= 24) {
                                                                            try {
                                                                                Context context2 = a.b;
                                                                                StringBuilder sb6 = new StringBuilder();
                                                                                a.d();
                                                                                sb6.append("org.telegram.messenger.beta");
                                                                                sb6.append(".provider");
                                                                                uri2 = FileProvider.c(context2, sb6.toString(), N2);
                                                                            } catch (Exception unused5) {
                                                                                uri2 = null;
                                                                            }
                                                                        } else {
                                                                            uri2 = Uri.fromFile(N2);
                                                                        }
                                                                        if (uri2 != null) {
                                                                            p28 p28Var6 = (p28) y40.g(1, arrayList7);
                                                                            p28Var6.e = "audio/ogg";
                                                                            p28Var6.f = uri2;
                                                                        }
                                                                    } else if (ug7Var3.F0() != null) {
                                                                        String t = kj4.t(ug7Var3.F0());
                                                                        if (!t38Var.s.contains(t)) {
                                                                            t38Var.s.add(t);
                                                                            t38Var.getFileLoader().Z(ug7Var3.F0(), ug7Var3, 3, 0);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    p28 p28Var422 = new p28(str21, ug7Var3.k.date * 1000, km8Var6);
                                                    arrayList6 = q28Var.e;
                                                    arrayList6.add(p28Var422);
                                                    if (arrayList6.size() > 25) {
                                                        c2 = 0;
                                                        arrayList6.remove(0);
                                                        if (zArr[c2]) {
                                                            arrayList7 = q28Var.e;
                                                            if (!arrayList7.isEmpty()) {
                                                            }
                                                        }
                                                    }
                                                    c2 = 0;
                                                    if (zArr[c2]) {
                                                    }
                                                }
                                                if (j11 == 777000) {
                                                    TLRPC.ReplyMarkup replyMarkup2 = ug7Var3.k.reply_markup;
                                                    if (replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) {
                                                        arrayList22 = ((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows;
                                                        i39 = ug7Var3.f1();
                                                        size6 = i40 - 1;
                                                        r38Var5 = r38Var3;
                                                        str17 = str14;
                                                        cu6Var2 = cu6Var8;
                                                        arrayList3 = arrayList24;
                                                        ug7Var = ug7Var10;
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
                                        size6 = i40 - 1;
                                        r38Var5 = r38Var3;
                                        str17 = str14;
                                        cu6Var2 = cu6Var8;
                                        arrayList3 = arrayList24;
                                        ug7Var = ug7Var10;
                                        str19 = str13;
                                        strArr22 = strArr;
                                        zArr22 = zArr;
                                        sb42 = sb2;
                                        j7 = j10;
                                        j5 = j11;
                                    }
                                    ug7Var2 = ug7Var;
                                    sb = sb42;
                                    r38Var2 = r38Var5;
                                    j8 = j7;
                                    str11 = str17;
                                    i17 = i39;
                                    bitmap3 = bitmap2;
                                    str12 = str8;
                                    arrayList5 = arrayList22;
                                }
                                ArrayList arrayList172 = arrayList3;
                                long j222 = j5;
                                cu6 cu6Var112 = cu6Var2;
                                Intent intent22 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                                intent22.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                                intent22.setFlags(67108864);
                                intent22.addCategory("android.intent.category.LAUNCHER");
                                ug7 ug7Var82 = ug7Var2;
                                if (ug7Var2 != null) {
                                    if (ug7Var82.O) {
                                        intent22.putExtra("oauth_url", ug7Var82.b);
                                    } else if (ug7Var82.J) {
                                        intent22.putExtra("storyId", Math.abs(ug7Var82.f1()));
                                    } else if (ug7Var82.N) {
                                        r38 r38Var6 = r38Var2;
                                        j12 = j222;
                                        if (j222 < 0) {
                                            intent22.putExtra("chatId", -j12);
                                        } else if (j222 > 0) {
                                            intent22.putExtra("userId", j12);
                                        }
                                        intent22.putExtra("storyId", Math.abs(ug7Var82.f1()));
                                        r38Var2 = r38Var6;
                                        j13 = j8;
                                        wz8.r(j13, wz8.o(j12, "show extra notifications chatId ", " topicId "));
                                        if (j13 != 0) {
                                            intent22.putExtra("topicId", j13);
                                        }
                                        String str182 = str11;
                                        intent22.putExtra(str182, t38Var.currentAccount);
                                        PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent22, 1140850688);
                                        zjd zjdVar2 = new zjd((byte) 11);
                                        x18 x18Var32 = x18Var;
                                        if (x18Var != null) {
                                            zjdVar2.a(x18Var32);
                                        }
                                        int i362 = i17;
                                        Intent intent32 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                        intent32.addFlags(i7);
                                        intent32.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                        intent32.putExtra("dialog_id", j12);
                                        int i372 = i15;
                                        intent32.putExtra(str10, i372);
                                        intent32.putExtra(str182, t38Var.currentAccount);
                                        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList182 = arrayList5;
                                        bitmap4 = bitmap3;
                                        w18 w18Var22 = new w18(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent32, 167772160), on6.L0(2131748363));
                                        w18Var22.g = (byte) 2;
                                        w18Var22.h = false;
                                        x18 b32 = w18Var22.b();
                                        if (gl3.B(j12)) {
                                            x18Var2 = x18Var32;
                                            str15 = j12 != r0 ? "tgenc" + gl3.h(j12) + "_" + i372 : null;
                                        } else if (gl3.D(j12)) {
                                            str15 = "tguser" + j12 + "_" + i372;
                                            x18Var2 = x18Var32;
                                        } else {
                                            StringBuilder sb7 = new StringBuilder("tgchat");
                                            x18Var2 = x18Var32;
                                            sb7.append(-j12);
                                            sb7.append("_");
                                            sb7.append(i372);
                                            str15 = sb7.toString();
                                        }
                                        if (str15 != null) {
                                            zjdVar2.d = str15;
                                            zjd zjdVar3 = new zjd((byte) 11);
                                            zjdVar3.d = "summary_".concat(str15);
                                            zjdVar3.i(i28Var);
                                        }
                                        long j232 = j6;
                                        zjdVar2.e = ny6.l(j232, "tgaccount");
                                        if (r38Var2.c) {
                                            j6 = j232;
                                            j14 = Long.MAX_VALUE;
                                            int i43 = 0;
                                            while (i43 < t38Var.H.size()) {
                                                j14 = Math.min(((s38) t38Var.H.get(i43)).e, j14);
                                                i43++;
                                                ug7Var82 = ug7Var82;
                                            }
                                            ug7Var4 = ug7Var82;
                                        } else {
                                            ug7Var4 = ug7Var82;
                                            j6 = j232;
                                            j14 = ((ug7) arrayList172.get(0)).k.date * 1000;
                                        }
                                        i28 i28Var22 = new i28(a.b);
                                        i28Var22.e(str12);
                                        i28Var22.F.icon = R.drawable.notification;
                                        i28Var22.d(sb.toString());
                                        i28Var22.f(16, true);
                                        i28Var22.i = r38Var2.c ? t38Var.H.size() : arrayList172.size();
                                        i28Var22.w = -15618822;
                                        i28Var22.r = false;
                                        i28Var22.F.when = j14;
                                        i28Var22.k = true;
                                        i28Var22.i(q28Var);
                                        i28Var22.g = activity2;
                                        zjdVar2.i(i28Var22);
                                        i28Var22.s = String.valueOf(Long.MAX_VALUE - j14);
                                        i28Var22.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                        i28Var22.u = "msg";
                                        Intent intent42 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                        intent42.putExtra("messageDate", i9);
                                        intent42.putExtra("dialogId", j12);
                                        intent42.putExtra(str182, t38Var.currentAccount);
                                        if (r38Var2.c) {
                                            intent42.putExtra("story", true);
                                        }
                                        if (ug7Var4 != null) {
                                            ug7Var5 = ug7Var4;
                                            try {
                                                if (ug7Var5.J) {
                                                    intent42.putExtra("storyReaction", true);
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                pj4.f(e);
                                                if (z9) {
                                                }
                                                if (ug7Var5 != null) {
                                                }
                                                keyboardInlineButton = null;
                                                tL_inlineButtonTypeCopy = null;
                                                if (keyboardInlineButton != null) {
                                                }
                                                j15 = r38Var2.a;
                                                if (j15 != 489000) {
                                                }
                                                if (arrayList13.size() == 1) {
                                                }
                                                if (gl3.B(j12)) {
                                                }
                                                if (bitmap4 != null) {
                                                }
                                                if (!cm.q2(false)) {
                                                }
                                                if (chat2 == null) {
                                                }
                                                user7 = user6;
                                                boolean z182 = z9;
                                                Notification notification42 = notification2;
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                }
                                                pj4.b("showExtraNotifications: holders.add " + j12);
                                                notification3 = notification42;
                                                z9 = z182;
                                                cu6Var7 = cu6Var112;
                                                long j242 = j12;
                                                q38 q38Var2 = new q38(t38Var, num2.intValue(), j242, r38Var2.c, str12, user7, chat2, i28Var22, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                                arrayList4 = arrayList;
                                                arrayList4.add(q38Var2);
                                                t38Var.h.k(j242, num2);
                                                i24 = i8 + 1;
                                                arrayList = arrayList4;
                                                arrayList10 = arrayList13;
                                                z5 = z9;
                                                z6 = z8;
                                                size = i6;
                                                cu6Var9 = cu6Var5;
                                                cu6Var10 = cu6Var6;
                                                d = sharedPreferences;
                                                e = j6;
                                                b2 = notification3;
                                                cu6Var2 = cu6Var7;
                                            }
                                        } else {
                                            ug7Var5 = ug7Var4;
                                        }
                                        i28Var22.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent42, 167772160);
                                        if (z9) {
                                            i28Var22.q = t38Var.i0;
                                            i28Var22.C = true;
                                        }
                                        if (ug7Var5 != null && (message = ug7Var5.k) != null) {
                                            replyMarkup = message.reply_markup;
                                            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                                TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = (TLRPC.TL_replyInlineMarkup) replyMarkup;
                                                tL_inlineButtonTypeCopy = null;
                                                TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = null;
                                                for (int i44 = 0; i44 < tL_replyInlineMarkup.rows.size(); i44++) {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 >= tL_replyInlineMarkup.rows.get(i44).buttons.size()) {
                                                            break;
                                                        }
                                                        TL_keyboard.KeyboardInlineButton keyboardInlineButton3 = tL_replyInlineMarkup.rows.get(i44).buttons.get(i45);
                                                        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy2 = (TL_keyboard.TL_inlineButtonTypeCopy) nzb.a(keyboardInlineButton3, TL_keyboard.TL_inlineButtonTypeCopy.class);
                                                        if (tL_inlineButtonTypeCopy2 != null) {
                                                            keyboardInlineButton2 = keyboardInlineButton3;
                                                            tL_inlineButtonTypeCopy = tL_inlineButtonTypeCopy2;
                                                            break;
                                                        } else {
                                                            i45++;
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
                                                    w18 w18Var3 = new w18(R.drawable.msg_copy, PendingIntent.getBroadcast(a.b, num2.intValue(), intent5, 167772160), keyboardInlineButton.text);
                                                    w18Var3.h = false;
                                                    i28Var22.b.add(w18Var3.b());
                                                }
                                                j15 = r38Var2.a;
                                                if (j15 != 489000 && j15 != 489001) {
                                                    if (x18Var2 != null) {
                                                        i28Var22.b.add(x18Var2);
                                                    }
                                                    if (!z8 && !r38Var2.c && (ug7Var5 == null || !ug7Var5.J)) {
                                                        i28Var22.b.add(b32);
                                                    }
                                                }
                                                if (arrayList13.size() == 1 && !TextUtils.isEmpty(str) && !r38Var2.c) {
                                                    i28Var22.j(str);
                                                }
                                                if (gl3.B(j12)) {
                                                    i28Var22.t = true;
                                                }
                                                if (bitmap4 != null) {
                                                    i28Var22.g(bitmap4);
                                                }
                                                if (!cm.q2(false) && !hwa.B && arrayList182 != null) {
                                                    size3 = arrayList182.size();
                                                    for (i22 = 0; i22 < size3; i22++) {
                                                        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList28 = arrayList182;
                                                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList28.get(i22);
                                                        int size7 = keyboardInlineButtonRow.buttons.size();
                                                        int i46 = 0;
                                                        while (i46 < size7) {
                                                            TL_keyboard.KeyboardInlineButton keyboardInlineButton4 = keyboardInlineButtonRow.buttons.get(i46);
                                                            int i47 = size3;
                                                            TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) nzb.a(keyboardInlineButton4, TL_keyboard.TL_inlineButtonTypeCallback.class);
                                                            int i48 = i46;
                                                            if (tL_inlineButtonTypeCallback != null) {
                                                                arrayList8 = arrayList28;
                                                                Intent intent6 = new Intent(a.b, (Class<?>) NotificationCallbackReceiver.class);
                                                                intent6.putExtra(str182, t38Var.currentAccount);
                                                                intent6.putExtra("did", j12);
                                                                byte[] bArr = tL_inlineButtonTypeCallback.data;
                                                                if (bArr != null) {
                                                                    intent6.putExtra("data", bArr);
                                                                }
                                                                intent6.putExtra("mid", i362);
                                                                String str25 = keyboardInlineButton4.text;
                                                                Context context3 = a.b;
                                                                int i49 = t38Var.L;
                                                                t38Var.L = i49 + 1;
                                                                i28Var22.a(0, PendingIntent.getBroadcast(context3, i49, intent6, 167772160), str25);
                                                            } else {
                                                                arrayList8 = arrayList28;
                                                            }
                                                            i46 = i48 + 1;
                                                            size3 = i47;
                                                            arrayList28 = arrayList8;
                                                        }
                                                        arrayList182 = arrayList28;
                                                    }
                                                }
                                                if (chat2 == null || user6 == null) {
                                                    user7 = user6;
                                                } else {
                                                    user7 = user6;
                                                    String str26 = user7.phone;
                                                    if (str26 != null && str26.length() > 0) {
                                                        String str27 = "tel:+" + user7.phone;
                                                        if (!str27.isEmpty()) {
                                                            i28Var22.G.add(str27);
                                                        }
                                                    }
                                                }
                                                boolean z1822 = z9;
                                                Notification notification422 = notification2;
                                                if (Build.VERSION.SDK_INT >= 26) {
                                                    W(notification422, i28Var22, z1822);
                                                }
                                                pj4.b("showExtraNotifications: holders.add " + j12);
                                                notification3 = notification422;
                                                z9 = z1822;
                                                cu6Var7 = cu6Var112;
                                                long j2422 = j12;
                                                q38 q38Var22 = new q38(t38Var, num2.intValue(), j2422, r38Var2.c, str12, user7, chat2, i28Var22, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                                arrayList4 = arrayList;
                                                arrayList4.add(q38Var22);
                                                t38Var.h.k(j2422, num2);
                                                i24 = i8 + 1;
                                                arrayList = arrayList4;
                                                arrayList10 = arrayList13;
                                                z5 = z9;
                                                z6 = z8;
                                                size = i6;
                                                cu6Var9 = cu6Var5;
                                                cu6Var10 = cu6Var6;
                                                d = sharedPreferences;
                                                e = j6;
                                                b2 = notification3;
                                                cu6Var2 = cu6Var7;
                                            }
                                        }
                                        keyboardInlineButton = null;
                                        tL_inlineButtonTypeCopy = null;
                                        if (keyboardInlineButton != null) {
                                        }
                                        j15 = r38Var2.a;
                                        if (j15 != 489000) {
                                            if (x18Var2 != null) {
                                            }
                                            if (!z8) {
                                                i28Var22.b.add(b32);
                                            }
                                        }
                                        if (arrayList13.size() == 1) {
                                            i28Var22.j(str);
                                        }
                                        if (gl3.B(j12)) {
                                        }
                                        if (bitmap4 != null) {
                                        }
                                        if (!cm.q2(false)) {
                                            size3 = arrayList182.size();
                                            while (i22 < size3) {
                                            }
                                        }
                                        if (chat2 == null) {
                                        }
                                        user7 = user6;
                                        boolean z18222 = z9;
                                        Notification notification4222 = notification2;
                                        if (Build.VERSION.SDK_INT >= 26) {
                                        }
                                        pj4.b("showExtraNotifications: holders.add " + j12);
                                        notification3 = notification4222;
                                        z9 = z18222;
                                        cu6Var7 = cu6Var112;
                                        long j24222 = j12;
                                        q38 q38Var222 = new q38(t38Var, num2.intValue(), j24222, r38Var2.c, str12, user7, chat2, i28Var22, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                        arrayList4 = arrayList;
                                        arrayList4.add(q38Var222);
                                        t38Var.h.k(j24222, num2);
                                        i24 = i8 + 1;
                                        arrayList = arrayList4;
                                        arrayList10 = arrayList13;
                                        z5 = z9;
                                        z6 = z8;
                                        size = i6;
                                        cu6Var9 = cu6Var5;
                                        cu6Var10 = cu6Var6;
                                        d = sharedPreferences;
                                        e = j6;
                                        b2 = notification3;
                                        cu6Var2 = cu6Var7;
                                    }
                                    j12 = j222;
                                    j13 = j8;
                                    wz8.r(j13, wz8.o(j12, "show extra notifications chatId ", " topicId "));
                                    if (j13 != 0) {
                                    }
                                    String str1822 = str11;
                                    intent22.putExtra(str1822, t38Var.currentAccount);
                                    PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent22, 1140850688);
                                    zjd zjdVar22 = new zjd((byte) 11);
                                    x18 x18Var322 = x18Var;
                                    if (x18Var != null) {
                                    }
                                    int i3622 = i17;
                                    Intent intent322 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                    intent322.addFlags(i7);
                                    intent322.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                    intent322.putExtra("dialog_id", j12);
                                    int i3722 = i15;
                                    intent322.putExtra(str10, i3722);
                                    intent322.putExtra(str1822, t38Var.currentAccount);
                                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList1822 = arrayList5;
                                    bitmap4 = bitmap3;
                                    w18 w18Var222 = new w18(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent322, 167772160), on6.L0(2131748363));
                                    w18Var222.g = (byte) 2;
                                    w18Var222.h = false;
                                    x18 b322 = w18Var222.b();
                                    if (gl3.B(j12)) {
                                    }
                                    if (str15 != null) {
                                    }
                                    long j2322 = j6;
                                    zjdVar22.e = ny6.l(j2322, "tgaccount");
                                    if (r38Var2.c) {
                                    }
                                    i28 i28Var222 = new i28(a.b);
                                    i28Var222.e(str12);
                                    i28Var222.F.icon = R.drawable.notification;
                                    i28Var222.d(sb.toString());
                                    i28Var222.f(16, true);
                                    i28Var222.i = r38Var2.c ? t38Var.H.size() : arrayList172.size();
                                    i28Var222.w = -15618822;
                                    i28Var222.r = false;
                                    i28Var222.F.when = j14;
                                    i28Var222.k = true;
                                    i28Var222.i(q28Var);
                                    i28Var222.g = activity22;
                                    zjdVar22.i(i28Var222);
                                    i28Var222.s = String.valueOf(Long.MAX_VALUE - j14);
                                    i28Var222.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                    i28Var222.u = "msg";
                                    Intent intent422 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent422.putExtra("messageDate", i9);
                                    intent422.putExtra("dialogId", j12);
                                    intent422.putExtra(str1822, t38Var.currentAccount);
                                    if (r38Var2.c) {
                                    }
                                    if (ug7Var4 != null) {
                                    }
                                    i28Var222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent422, 167772160);
                                    if (z9) {
                                    }
                                    if (ug7Var5 != null) {
                                        replyMarkup = message.reply_markup;
                                        if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                                        }
                                    }
                                    keyboardInlineButton = null;
                                    tL_inlineButtonTypeCopy = null;
                                    if (keyboardInlineButton != null) {
                                    }
                                    j15 = r38Var2.a;
                                    if (j15 != 489000) {
                                    }
                                    if (arrayList13.size() == 1) {
                                    }
                                    if (gl3.B(j12)) {
                                    }
                                    if (bitmap4 != null) {
                                    }
                                    if (!cm.q2(false)) {
                                    }
                                    if (chat2 == null) {
                                    }
                                    user7 = user6;
                                    boolean z182222 = z9;
                                    Notification notification42222 = notification2;
                                    if (Build.VERSION.SDK_INT >= 26) {
                                    }
                                    pj4.b("showExtraNotifications: holders.add " + j12);
                                    notification3 = notification42222;
                                    z9 = z182222;
                                    cu6Var7 = cu6Var112;
                                    long j242222 = j12;
                                    q38 q38Var2222 = new q38(t38Var, num2.intValue(), j242222, r38Var2.c, str12, user7, chat2, i28Var222, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                    arrayList4 = arrayList;
                                    arrayList4.add(q38Var2222);
                                    t38Var.h.k(j242222, num2);
                                    i24 = i8 + 1;
                                    arrayList = arrayList4;
                                    arrayList10 = arrayList13;
                                    z5 = z9;
                                    z6 = z8;
                                    size = i6;
                                    cu6Var9 = cu6Var5;
                                    cu6Var10 = cu6Var6;
                                    d = sharedPreferences;
                                    e = j6;
                                    b2 = notification3;
                                    cu6Var2 = cu6Var7;
                                }
                                j12 = j222;
                                if (r38Var2.c) {
                                    long[] jArr2 = new long[t38Var.H.size()];
                                    for (int i50 = 0; i50 < t38Var.H.size(); i50++) {
                                        jArr2[i50] = ((s38) t38Var.H.get(i50)).a;
                                    }
                                    intent22.putExtra("storyDialogIds", jArr2);
                                } else if (gl3.B(j12)) {
                                    intent22.putExtra("encId", gl3.h(j12));
                                } else if (gl3.D(j12)) {
                                    intent22.putExtra("userId", j12);
                                } else {
                                    intent22.putExtra("chatId", -j12);
                                }
                                j13 = j8;
                                wz8.r(j13, wz8.o(j12, "show extra notifications chatId ", " topicId "));
                                if (j13 != 0) {
                                }
                                String str18222 = str11;
                                intent22.putExtra(str18222, t38Var.currentAccount);
                                PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent22, 1140850688);
                                zjd zjdVar222 = new zjd((byte) 11);
                                x18 x18Var3222 = x18Var;
                                if (x18Var != null) {
                                }
                                int i36222 = i17;
                                Intent intent3222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                                intent3222.addFlags(i7);
                                intent3222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                                intent3222.putExtra("dialog_id", j12);
                                int i37222 = i15;
                                intent3222.putExtra(str10, i37222);
                                intent3222.putExtra(str18222, t38Var.currentAccount);
                                ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList18222 = arrayList5;
                                bitmap4 = bitmap3;
                                w18 w18Var2222 = new w18(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent3222, 167772160), on6.L0(2131748363));
                                w18Var2222.g = (byte) 2;
                                w18Var2222.h = false;
                                x18 b3222 = w18Var2222.b();
                                if (gl3.B(j12)) {
                                }
                                if (str15 != null) {
                                }
                                long j23222 = j6;
                                zjdVar222.e = ny6.l(j23222, "tgaccount");
                                if (r38Var2.c) {
                                }
                                i28 i28Var2222 = new i28(a.b);
                                i28Var2222.e(str12);
                                i28Var2222.F.icon = R.drawable.notification;
                                i28Var2222.d(sb.toString());
                                i28Var2222.f(16, true);
                                i28Var2222.i = r38Var2.c ? t38Var.H.size() : arrayList172.size();
                                i28Var2222.w = -15618822;
                                i28Var2222.r = false;
                                i28Var2222.F.when = j14;
                                i28Var2222.k = true;
                                i28Var2222.i(q28Var);
                                i28Var2222.g = activity222;
                                zjdVar222.i(i28Var2222);
                                i28Var2222.s = String.valueOf(Long.MAX_VALUE - j14);
                                i28Var2222.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                                i28Var2222.u = "msg";
                                Intent intent4222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                intent4222.putExtra("messageDate", i9);
                                intent4222.putExtra("dialogId", j12);
                                intent4222.putExtra(str18222, t38Var.currentAccount);
                                if (r38Var2.c) {
                                }
                                if (ug7Var4 != null) {
                                }
                                i28Var2222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent4222, 167772160);
                                if (z9) {
                                }
                                if (ug7Var5 != null) {
                                }
                                keyboardInlineButton = null;
                                tL_inlineButtonTypeCopy = null;
                                if (keyboardInlineButton != null) {
                                }
                                j15 = r38Var2.a;
                                if (j15 != 489000) {
                                }
                                if (arrayList13.size() == 1) {
                                }
                                if (gl3.B(j12)) {
                                }
                                if (bitmap4 != null) {
                                }
                                if (!cm.q2(false)) {
                                }
                                if (chat2 == null) {
                                }
                                user7 = user6;
                                boolean z1822222 = z9;
                                Notification notification422222 = notification2;
                                if (Build.VERSION.SDK_INT >= 26) {
                                }
                                pj4.b("showExtraNotifications: holders.add " + j12);
                                notification3 = notification422222;
                                z9 = z1822222;
                                cu6Var7 = cu6Var112;
                                long j2422222 = j12;
                                q38 q38Var22222 = new q38(t38Var, num2.intValue(), j2422222, r38Var2.c, str12, user7, chat2, i28Var2222, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                                arrayList4 = arrayList;
                                arrayList4.add(q38Var22222);
                                t38Var.h.k(j2422222, num2);
                                i24 = i8 + 1;
                                arrayList = arrayList4;
                                arrayList10 = arrayList13;
                                z5 = z9;
                                z6 = z8;
                                size = i6;
                                cu6Var9 = cu6Var5;
                                cu6Var10 = cu6Var6;
                                d = sharedPreferences;
                                e = j6;
                                b2 = notification3;
                                cu6Var2 = cu6Var7;
                            }
                        }
                    }
                    j7 = j4;
                    km8 km8Var422 = km8Var2;
                    if (km8Var422 == null) {
                    }
                    i16 = Build.VERSION.SDK_INT;
                    if (i16 >= 28) {
                    }
                    q28Var.h = format;
                    q28Var.i = Boolean.valueOf(i16 >= 28 || (!z12 && gl3.y(j5)) || muc.A(j5));
                    StringBuilder sb422 = new StringBuilder();
                    String[] strArr222 = new String[1];
                    boolean[] zArr222 = new boolean[1];
                    if (r38Var5.c) {
                    }
                    ArrayList arrayList1722 = arrayList3;
                    long j2222 = j5;
                    cu6 cu6Var1122 = cu6Var2;
                    Intent intent222 = new Intent(a.b, (Class<?>) LaunchActivity.class);
                    intent222.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                    intent222.setFlags(67108864);
                    intent222.addCategory("android.intent.category.LAUNCHER");
                    ug7 ug7Var822 = ug7Var2;
                    if (ug7Var2 != null) {
                    }
                    j12 = j2222;
                    if (r38Var2.c) {
                    }
                    j13 = j8;
                    wz8.r(j13, wz8.o(j12, "show extra notifications chatId ", " topicId "));
                    if (j13 != 0) {
                    }
                    String str182222 = str11;
                    intent222.putExtra(str182222, t38Var.currentAccount);
                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent222, 1140850688);
                    zjd zjdVar2222 = new zjd((byte) 11);
                    x18 x18Var32222 = x18Var;
                    if (x18Var != null) {
                    }
                    int i362222 = i17;
                    Intent intent32222 = new Intent(a.b, (Class<?>) AutoMessageHeardReceiver.class);
                    intent32222.addFlags(i7);
                    intent32222.setAction("org.telegram.messenger.ACTION_MESSAGE_HEARD");
                    intent32222.putExtra("dialog_id", j12);
                    int i372222 = i15;
                    intent32222.putExtra(str10, i372222);
                    intent32222.putExtra(str182222, t38Var.currentAccount);
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList182222 = arrayList5;
                    bitmap4 = bitmap3;
                    w18 w18Var22222 = new w18(R.drawable.msg_markread, PendingIntent.getBroadcast(a.b, num2.intValue(), intent32222, 167772160), on6.L0(2131748363));
                    w18Var22222.g = (byte) 2;
                    w18Var22222.h = false;
                    x18 b32222 = w18Var22222.b();
                    if (gl3.B(j12)) {
                    }
                    if (str15 != null) {
                    }
                    long j232222 = j6;
                    zjdVar2222.e = ny6.l(j232222, "tgaccount");
                    if (r38Var2.c) {
                    }
                    i28 i28Var22222 = new i28(a.b);
                    i28Var22222.e(str12);
                    i28Var22222.F.icon = R.drawable.notification;
                    i28Var22222.d(sb.toString());
                    i28Var22222.f(16, true);
                    i28Var22222.i = r38Var2.c ? t38Var.H.size() : arrayList1722.size();
                    i28Var22222.w = -15618822;
                    i28Var22222.r = false;
                    i28Var22222.F.when = j14;
                    i28Var22222.k = true;
                    i28Var22222.i(q28Var);
                    i28Var22222.g = activity2222;
                    zjdVar2222.i(i28Var22222);
                    i28Var22222.s = String.valueOf(Long.MAX_VALUE - j14);
                    i28Var22222.f(8, (z3 && j12 == j && j13 == j2) ? false : true);
                    i28Var22222.u = "msg";
                    Intent intent42222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                    intent42222.putExtra("messageDate", i9);
                    intent42222.putExtra("dialogId", j12);
                    intent42222.putExtra(str182222, t38Var.currentAccount);
                    if (r38Var2.c) {
                    }
                    if (ug7Var4 != null) {
                    }
                    i28Var22222.F.deleteIntent = PendingIntent.getBroadcast(a.b, num2.intValue(), intent42222, 167772160);
                    if (z9) {
                    }
                    if (ug7Var5 != null) {
                    }
                    keyboardInlineButton = null;
                    tL_inlineButtonTypeCopy = null;
                    if (keyboardInlineButton != null) {
                    }
                    j15 = r38Var2.a;
                    if (j15 != 489000) {
                    }
                    if (arrayList13.size() == 1) {
                    }
                    if (gl3.B(j12)) {
                    }
                    if (bitmap4 != null) {
                    }
                    if (!cm.q2(false)) {
                    }
                    if (chat2 == null) {
                    }
                    user7 = user6;
                    boolean z18222222 = z9;
                    Notification notification4222222 = notification2;
                    if (Build.VERSION.SDK_INT >= 26) {
                    }
                    pj4.b("showExtraNotifications: holders.add " + j12);
                    notification3 = notification4222222;
                    z9 = z18222222;
                    cu6Var7 = cu6Var1122;
                    long j24222222 = j12;
                    q38 q38Var222222 = new q38(t38Var, num2.intValue(), j24222222, r38Var2.c, str12, user7, chat2, i28Var22222, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                    arrayList4 = arrayList;
                    arrayList4.add(q38Var222222);
                    t38Var.h.k(j24222222, num2);
                    i24 = i8 + 1;
                    arrayList = arrayList4;
                    arrayList10 = arrayList13;
                    z5 = z9;
                    z6 = z8;
                    size = i6;
                    cu6Var9 = cu6Var5;
                    cu6Var10 = cu6Var6;
                    d = sharedPreferences;
                    e = j6;
                    b2 = notification3;
                    cu6Var2 = cu6Var7;
                }
                z7 = z5;
                Notification notification5 = b2;
                cu6Var3 = cu6Var10;
                cu6 cu6Var12 = cu6Var2;
                ArrayList arrayList29 = arrayList;
                if (z7) {
                    arrayList2 = arrayList29;
                    if (t38Var.y.isEmpty()) {
                        if (g31.a) {
                            y40.q(t38Var.h0, new StringBuilder("cancel summary with id "));
                        }
                        str3 = null;
                        p0.b(t38Var.h0, null);
                        i4 = 0;
                        while (i4 < cu6Var3.m()) {
                            cu6 cu6Var13 = cu6Var3;
                            if (!t38Var.y.contains(Long.valueOf(cu6Var13.j(i4)))) {
                                Integer num5 = (Integer) cu6Var13.n(i4);
                                if (g31.a) {
                                    pj4.b("cancel notification id " + num5);
                                }
                                p0.b(num5.intValue(), str3);
                            }
                            i4++;
                            cu6Var3 = cu6Var13;
                        }
                        ArrayList arrayList30 = new ArrayList(arrayList2.size());
                        pj4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
                        size2 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size2) {
                            ArrayList arrayList31 = arrayList2;
                            q38 q38Var3 = (q38) arrayList31.get(i5);
                            arrayList30.clear();
                            int i51 = Build.VERSION.SDK_INT;
                            if (i51 < 29 || gl3.B(q38Var3.b)) {
                                cu6Var4 = cu6Var12;
                            } else {
                                i28 i28Var3 = q38Var3.g;
                                long j27 = q38Var3.b;
                                cu6Var4 = cu6Var12;
                                String d3 = t38Var.d(i28Var3, j27, q38Var3.d, q38Var3.e, q38Var3.f, (km8) cu6Var4.f(j27), !q38Var3.c);
                                if (d3 != null) {
                                    arrayList30.add(d3);
                                }
                            }
                            pj4.b("showExtraNotifications: holders[" + i5 + "].call()");
                            q38Var3.a();
                            if (i51 >= 29 && hwa.m0 && !arrayList30.isEmpty()) {
                                s1b.p(a.b, arrayList30);
                            }
                            i5++;
                            t38Var = this;
                            arrayList2 = arrayList31;
                            cu6Var12 = cu6Var4;
                        }
                    }
                } else {
                    if (g31.a) {
                        y40.q(t38Var.h0, new StringBuilder("show summary with id "));
                    }
                    try {
                        p0.d(t38Var.h0, notification5);
                        arrayList2 = arrayList29;
                    } catch (SecurityException e7) {
                        pj4.f(e7);
                        arrayList2 = arrayList29;
                        t38Var.P(i28Var, j, j2, str2, jArr, i, uri, i2, z, z2, z3, i3);
                    }
                }
                str3 = null;
                i4 = 0;
                while (i4 < cu6Var3.m()) {
                }
                ArrayList arrayList302 = new ArrayList(arrayList2.size());
                pj4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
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
        e = t38Var.getUserConfig().e();
        if (cm.p2()) {
        }
        if (hwa.r.length() <= 0) {
        }
        pj4.b("showExtraNotifications: passcode=" + (hwa.r.length() <= 0) + " waitingForPasscode=" + z6 + " selfUserId=" + e + " useSummaryNotification=" + z5);
        cu6Var2 = new cu6();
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
            cu6Var9 = cu6Var5;
            cu6Var10 = cu6Var6;
            d = sharedPreferences;
            e = j6;
            b2 = notification3;
            cu6Var2 = cu6Var7;
        }
        z7 = z5;
        Notification notification52 = b2;
        cu6Var3 = cu6Var10;
        cu6 cu6Var122 = cu6Var2;
        ArrayList arrayList292 = arrayList;
        if (z7) {
        }
        str3 = null;
        i4 = 0;
        while (i4 < cu6Var3.m()) {
        }
        ArrayList arrayList3022 = new ArrayList(arrayList2.size());
        pj4.b("showExtraNotifications: holders.size()=" + arrayList2.size());
        size2 = arrayList2.size();
        i5 = 0;
        while (i5 < size2) {
        }
    }

    public final void Y() {
        o0.b(new h38(this, (byte) 4));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(57:589|(4:120|(2:122|(1:124)(1:584))(1:585)|125|(1:127)(3:579|580|(1:582)(1:583)))(1:586)|128|129|(3:558|(1:578)(1:562)|(4:(1:(2:572|(1:574)(1:575))(1:567))(1:576)|568|(1:570)|571)(1:577))(4:132|(5:134|(2:136|(7:143|(3:145|(1:151)(1:149)|150)|152|(1:163)(1:(1:156)(2:159|(1:161)(1:162)))|157|158|142))(1:164)|140|141|142)|165|166)|(3:169|(1:556)(1:174)|(50:178|(1:555)(5:183|(1:185)(1:554)|(2:187|(1:189)(2:190|(2:192|193)(2:549|(1:551)(1:552))))|553|193)|(2:195|(42:197|198|(5:200|(1:202)(1:545)|203|(1:205)(1:544)|206)(1:546)|207|208|(5:535|(1:537)(1:543)|538|(1:540)(1:542)|541)(1:(2:(3:214|(1:216)(1:511)|217)(3:512|(1:514)(1:516)|515)|218)(2:517|(6:(1:520)(1:533)|521|(1:523)(2:(1:530)(1:532)|531)|524|(1:526)(1:528)|527)(33:534|(1:221)(1:510)|222|(1:509)(1:226)|227|(1:508)(1:230)|(1:234)|(1:507)(1:239)|(6:241|(1:243)|244|(1:246)(1:505)|247|(1:249)(1:504))(1:506)|(3:253|254|(1:258))|(1:263)|264|(1:266)|267|268|(1:270)(3:442|443|(2:(2:446|447)(2:449|(1:451))|448)(2:452|(4:454|(2:457|455)|458|459)(17:460|(5:462|(1:(1:465)(2:466|(1:468)))|469|(21:(3:478|(1:486)|487)(3:488|(2:490|(1:498))|487)|274|(2:281|(1:283))|284|285|286|(1:288)|289|(1:291)(1:439)|292|(1:294)(1:(2:423|(1:425)(3:426|427|(4:429|(1:431)(1:436)|432|(1:434)))))|295|(2:419|420)(1:(4:300|301|(1:303)|399)(5:400|(2:402|(1:404)(3:405|(2:407|(1:409))(2:410|(2:412|(2:414|415)))|399))|416|(1:418)|399))|304|(1:398)(6:(3:393|(1:395)(1:397)|396)|(3:314|315|(5:317|(1:378)(1:(1:322)(1:377))|(1:324)(1:376)|325|(1:327)(2:365|(1:367)(1:(1:375)(2:371|(1:373)(1:374)))))(2:379|(1:381)(2:(2:383|(2:387|388))|391)))|392|(0)(0)|325|(0)(0))|328|(2:334|(7:336|(4:338|(3:340|(4:342|(1:344)|345|346)(2:348|349)|347)|350|351)|352|353|(1:361)|362|363))|364|(4:355|357|359|361)|362|363)|272)(2:499|(1:503))|273|274|(4:277|279|281|(0))|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(1:297)|419|420)))|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420)))|219|(0)(0)|222|(1:224)|509|227|(0)|508|(2:232|234)|(1:236)|507|(0)(0)|(4:251|253|254|(2:256|258))|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))(1:548)|547|198|(0)(0)|207|208|(1:210)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420))|557|(1:180)|555|(0)(0)|547|198|(0)(0)|207|208|(0)|535|(0)(0)|538|(0)(0)|541|219|(0)(0)|222|(0)|509|227|(0)|508|(0)|(0)|507|(0)(0)|(0)|(0)|264|(0)|267|268|(0)(0)|271|272|273|274|(0)|284|285|286|(0)|289|(0)(0)|292|(0)(0)|295|(0)|419|420) */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0baa, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 26) goto L522;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0b10, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0b11, code lost:
    
        pj4.f(r0);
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
    /* JADX WARN: Type inference failed for: r53v0, types: [kh0, t38] */
    /* JADX WARN: Type inference failed for: r5v82, types: [ug7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(boolean z) {
        long j;
        long j2;
        ug7 ug7Var;
        Bitmap bitmap;
        String str;
        long j3;
        long j4;
        String str2;
        String str3;
        long j5;
        TLRPC.Chat chat;
        boolean z2;
        long j6;
        long j7;
        long j8;
        long j9;
        TLRPC.Chat chat2;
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
        TLRPC.User user;
        TLRPC.Chat chat3;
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
        if (!getUserConfig().o() || ((this.a.isEmpty() && this.H.isEmpty()) || !(hwa.M0 || this.currentAccount == ztc.w0))) {
            j();
            return;
        }
        try {
            getConnectionsManager().resumeNetworkMaybe();
            long j16 = 0;
            s38 s38Var = null;
            for (int i25 = 0; i25 < this.a.size(); i25++) {
                ?? r5 = (ug7) this.a.get(i25);
                long j17 = r5.k.date;
                if (j16 < j17) {
                    s38Var = r5;
                    j16 = j17;
                }
            }
            for (int i26 = 0; i26 < this.H.size(); i26++) {
                s38 s38Var2 = (s38) this.H.get(i26);
                long j18 = s38Var2.e;
                if (j16 < j18 / 1000) {
                    s38Var = s38Var2;
                    j16 = j18 / 1000;
                }
            }
            if (s38Var == null) {
                return;
            }
            if (s38Var instanceof s38) {
                s38 s38Var3 = s38Var;
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                boolean z29 = false;
                int i27 = 0;
                j = 1000;
                for (int i28 = 0; i28 < this.H.size(); i28++) {
                    z29 |= ((s38) this.H.get(i28)).d;
                    tL_message.date = Math.min(tL_message.date, (int) (((s38) this.H.get(i28)).e / 1000));
                    i27 += ((s38) this.H.get(i28)).c.size();
                }
                j2 = 0;
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                long j19 = s38Var3.a;
                tL_peerUser.user_id = j19;
                tL_message.dialog_id = j19;
                tL_message.peer_id = tL_peerUser;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                I(arrayList, arrayList2);
                Bitmap F = hwa.o() >= 1 ? F(arrayList2) : null;
                String G2 = (z29 || this.H.size() >= 2 || arrayList.isEmpty()) ? on6.G(i27, "Stories", new Object[0]) : (String) arrayList.get(0);
                if (z29) {
                    G = on6.G(i27, "StoryNotificationHidden", new Object[0]);
                    tL_message.message = G;
                } else if (arrayList.isEmpty()) {
                    tL_message.message = "";
                    str17 = "";
                    ug7 ug7Var2 = new ug7(this.currentAccount, tL_message, str17, G2, G2, false, false, false, false);
                    ug7Var2.K = true;
                    ug7Var = ug7Var2;
                    bitmap = F;
                } else if (arrayList.size() == 1) {
                    if (i27 == 1) {
                        G = on6.N0("StoryNotificationSingle");
                        tL_message.message = G;
                    } else {
                        G = on6.G(i27, "StoryNotification1", arrayList.get(0));
                        tL_message.message = G;
                    }
                } else if (arrayList.size() == 2) {
                    G = on6.Z(2131744123, arrayList.get(0), arrayList.get(1));
                    tL_message.message = G;
                } else if (arrayList.size() == 3 && this.H.size() == 3) {
                    G = on6.Z(2131744122, e((String) arrayList.get(0)), e((String) arrayList.get(1)), e((String) arrayList.get(2)));
                    tL_message.message = G;
                } else {
                    G = on6.G(this.H.size() - 2, "StoryNotification4", e((String) arrayList.get(0)), e((String) arrayList.get(1)));
                    tL_message.message = G;
                }
                str17 = G;
                ug7 ug7Var22 = new ug7(this.currentAccount, tL_message, str17, G2, G2, false, false, false, false);
                ug7Var22.K = true;
                ug7Var = ug7Var22;
                bitmap = F;
            } else {
                j = 1000;
                j2 = 0;
                ug7Var = (ug7) this.a.get(0);
                bitmap = null;
            }
            SharedPreferences d = getAccountInstance().d();
            int i29 = d.getInt("dismissDate", 0);
            if (!ug7Var.K && ug7Var.k.date <= i29) {
                j();
                return;
            }
            long A0 = ug7Var.A0();
            long d2 = ug7.d2(this.currentAccount, ug7Var.k, getMessagesController().w2(ug7Var));
            boolean z30 = ug7Var.K;
            if (ug7Var.k.mentioned) {
                str = "";
                j3 = ug7Var.a1();
            } else {
                str = "";
                j3 = A0;
            }
            ug7Var.f1();
            TLRPC.Peer peer = ug7Var.k.peer_id;
            long j20 = peer.chat_id;
            if (j20 == j2) {
                j20 = peer.channel_id;
            }
            long j21 = j3;
            long j22 = peer.user_id;
            if (ug7Var.u3() && (j22 == j2 || j22 == getUserConfig().e())) {
                j22 = ug7Var.k.from_id.user_id;
            }
            if (ug7Var.A0() == 489000 && ug7Var.X0() != null) {
                if (ug7Var.X0().longValue() >= j2) {
                    j22 = ug7Var.X0().longValue();
                    j20 = j2;
                } else {
                    j20 = ug7Var.X0().longValue();
                    j22 = j2;
                }
            }
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j22));
            if (j20 != j2) {
                j4 = j20;
                chat = getMessagesController().M0(Long.valueOf(j4));
                z2 = (chat == null && ug7Var.n3()) ? ug7Var.f : dg2.T(chat) && !chat.megagroup;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
            } else {
                j4 = j20;
                str2 = "file://";
                str3 = "currentAccount";
                j5 = j21;
                chat = null;
                z2 = false;
            }
            int o = o(j5, d2);
            if (o == -1) {
                Boolean valueOf = Boolean.valueOf(z2);
                boolean z31 = ug7Var.I;
                j7 = j5;
                j6 = d2;
                j9 = j4;
                chat2 = chat;
                z3 = x(A0, valueOf, z31, z31);
                j8 = A0;
            } else {
                j6 = d2;
                j7 = j5;
                j8 = A0;
                j9 = j4;
                chat2 = chat;
                z3 = o != 2;
            }
            String s = (((j20 == j2 || chat2 != null) && X1 != null) || !ug7Var.n3()) ? chat2 != null ? s(chat2) : muc.r(X1) : ug7Var.b;
            boolean z32 = cm.p2() || hwa.B;
            String str18 = s;
            boolean equalsIgnoreCase = "samsung".equalsIgnoreCase(Build.MANUFACTURER);
            if (gl3.B(j8)) {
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
                    if (!ug7Var.I || ug7Var.J) {
                        str4 = L0;
                        if (!d.getBoolean("EnableReactionsPreview", true)) {
                            L02 = on6.L0(2131747624);
                            if (z4) {
                                z6 = z5;
                                z7 = z3;
                                bitmap2 = bitmap;
                                z8 = z30;
                                str5 = str;
                            } else {
                                z6 = z5;
                                if (ztc.c() <= 1) {
                                    str5 = str;
                                } else if (this.f.m() == 1) {
                                    str5 = muc.j(getUserConfig().f());
                                } else {
                                    str5 = muc.j(getUserConfig().f()) + "・";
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
                                        sb.append(on6.G(this.M, "NewMessages", new Object[0]));
                                        str5 = sb.toString();
                                    } else {
                                        bitmap2 = bitmap;
                                        str5 = str5 + on6.Z(2131747551, on6.G(this.M, "NewMessages", new Object[0]), on6.G(this.f.m(), "FromChats", new Object[0]));
                                    }
                                }
                            }
                            i28 i28Var = new i28(a.b);
                            TLRPC.Chat chat4 = chat2;
                            if (this.a.size() > 1 || z4) {
                                sharedPreferences = d;
                                j10 = j22;
                                String str19 = str;
                                boolean[] zArr2 = new boolean[1];
                                r = r(ug7Var, zArr2);
                                boolean z33 = !ug7Var.k.silent || ug7Var.I;
                                if (r == null) {
                                    return;
                                }
                                if (!z6) {
                                    str6 = r;
                                } else if (chat4 != null && !z4) {
                                    str6 = r.replace(" @ " + L02, str19);
                                } else if (zArr2[0]) {
                                    str6 = r.replace(L02 + ": ", str19);
                                } else {
                                    str6 = r.replace(L02 + " ", str19);
                                }
                                i28Var.d(str6);
                                if (z4) {
                                    str5 = str6;
                                }
                                d28 d28Var = new d28((byte) 0);
                                d28Var.e(str6);
                                i28Var.i(d28Var);
                                z9 = z33;
                                str7 = str19;
                            } else {
                                i28Var.d(str5);
                                d28 d28Var2 = new d28((byte) 1);
                                d28Var2.f(L02);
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
                                    ug7 ug7Var3 = (ug7) this.a.get(i30);
                                    int i32 = i30;
                                    String r2 = r(ug7Var3, zArr3);
                                    if (r2 != null) {
                                        zArr = zArr3;
                                        if (ug7Var3.K || ug7Var3.k.date > i29) {
                                            r12 = r12;
                                            if (r12 == 2) {
                                                r12 = ug7Var3.k.silent || ug7Var3.I;
                                                str20 = r2;
                                            }
                                            if (this.f.m() != 1 || !z6) {
                                                charSequence = str21;
                                            } else if (chat4 != null) {
                                                charSequence = str21;
                                                r2 = r2.replace(" @ " + L02, charSequence);
                                            } else {
                                                charSequence = str21;
                                                r2 = zArr[0] ? r2.replace(L02 + ": ", charSequence) : r2.replace(L02 + " ", charSequence);
                                            }
                                            d28Var2.d(r2);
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
                                d28Var2.g(str5);
                                i28Var.i(d28Var2);
                                r = str20;
                                z9 = r12;
                            }
                            if (z && z7) {
                                MediaController x = MediaController.x();
                                l40 l40Var = x.z1;
                                if (!(x.A1 != null || (l40Var != null && l40Var.g)) && !z9) {
                                    z10 = false;
                                    if (z10 && j8 == j7 && chat4 != null) {
                                        sharedPreferences2 = sharedPreferences;
                                        boolean z34 = sharedPreferences2.getBoolean("custom_" + j8, false);
                                        int i33 = v18.J2;
                                        if (z34) {
                                            i24 = sharedPreferences2.getInt("smart_max_count_" + j8, 2);
                                            i33 = sharedPreferences2.getInt("smart_delay_" + j8, v18.J2);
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
                                                long d3 = this.k0.d(j13, j24);
                                                if (d3 != j2) {
                                                    str11 = getMediaDataController().D0.e(d3);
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
                                            if (!ug7Var.I || ug7Var.J) {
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
                                                i3 = ug7Var.J ? 5 : 4;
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
                                                            pj4.f(e);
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
                                                    if (ug7Var.O) {
                                                        intent.putExtra("oauth_url", ug7Var.b);
                                                    }
                                                    if (ug7Var.J) {
                                                        str14 = str13;
                                                        if (ug7Var.N) {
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
                                                            intent.putExtra("storyId", Math.abs(ug7Var.f1()));
                                                            z23 = z15;
                                                            i12 = i13;
                                                        } else {
                                                            i11 = i10;
                                                            long j30 = j10;
                                                            long j31 = j9;
                                                            i12 = i4;
                                                            z23 = z15;
                                                            if (ug7Var.K) {
                                                                long[] jArr2 = new long[this.H.size()];
                                                                for (int i42 = 0; i42 < this.H.size(); i42++) {
                                                                    jArr2[i42] = ((s38) this.H.get(i42)).a;
                                                                }
                                                                intent.putExtra("storyDialogIds", jArr2);
                                                            } else {
                                                                boolean B = gl3.B(j14);
                                                                cu6 cu6Var = this.f;
                                                                if (B) {
                                                                    z24 = z36;
                                                                    user = X1;
                                                                    chat3 = chat4;
                                                                    if (cu6Var.m() == 1 && j14 != r0) {
                                                                        intent.putExtra("encId", gl3.h(j14));
                                                                    }
                                                                } else {
                                                                    z24 = z36;
                                                                    if (cu6Var.m() == 1) {
                                                                        if (j20 != j2) {
                                                                            intent.putExtra("chatId", j31);
                                                                        } else if (j30 != 0) {
                                                                            intent.putExtra("userId", j30);
                                                                        }
                                                                    }
                                                                    if (!cm.p2() && !hwa.B && this.f.m() == 1 && Build.VERSION.SDK_INT < 28) {
                                                                        if (chat4 != null) {
                                                                            chat3 = chat4;
                                                                            TLRPC.ChatPhoto chatPhoto = chat3.photo;
                                                                            if (chatPhoto != null && (fileLocation2 = chatPhoto.photo_small) != null && fileLocation2.volume_id != 0 && fileLocation2.local_id != 0) {
                                                                                fileLocation = fileLocation2;
                                                                                user = X1;
                                                                            }
                                                                            user = X1;
                                                                        } else {
                                                                            chat3 = chat4;
                                                                            if (X1 != null) {
                                                                                user = X1;
                                                                                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                                                                                if (userProfilePhoto != null && (fileLocation = userProfilePhoto.photo_small) != null && fileLocation.volume_id != 0 && fileLocation.local_id != 0) {
                                                                                }
                                                                            }
                                                                            user = X1;
                                                                        }
                                                                        String str24 = str3;
                                                                        intent.putExtra(str24, this.currentAccount);
                                                                        PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                        i28Var.e(str14);
                                                                        i28Var.F.icon = R.drawable.notification;
                                                                        i28Var.f(16, true);
                                                                        i28Var.i = this.M;
                                                                        i28Var.g = activity;
                                                                        i28Var.q = this.i0;
                                                                        i28Var.r = true;
                                                                        i28Var.k = true;
                                                                        i28Var.F.when = ug7Var.k.date * j;
                                                                        i28Var.w = -15618822;
                                                                        i28Var.u = "msg";
                                                                        if (chat3 == null && user != null && (str15 = user.phone) != null && str15.length() > 0) {
                                                                            str16 = "tel:+" + user.phone;
                                                                            if (!str16.isEmpty()) {
                                                                                i28Var.G.add(str16);
                                                                            }
                                                                        }
                                                                        Intent intent2 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                        intent2.putExtra("messageDate", ug7Var.k.date);
                                                                        intent2.putExtra(str24, this.currentAccount);
                                                                        if (ug7Var.K) {
                                                                            intent2.putExtra("story", true);
                                                                        }
                                                                        if (ug7Var.J) {
                                                                            i22 = 1;
                                                                        } else {
                                                                            i22 = 1;
                                                                            intent2.putExtra("storyReaction", true);
                                                                        }
                                                                        i28Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2, 167772160);
                                                                        if (bitmap2 == null) {
                                                                            i28Var.g(bitmap2);
                                                                        } else if (fileLocation != null) {
                                                                            BitmapDrawable y = py5.z().y(fileLocation);
                                                                            if (y != null) {
                                                                                i28Var.g(y.getBitmap());
                                                                            } else {
                                                                                try {
                                                                                    getFileLoader().getClass();
                                                                                    File M = kj4.M(fileLocation, true);
                                                                                    if (M.exists()) {
                                                                                        float M2 = 160.0f / cm.M(50.0f);
                                                                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                                                                        options.inSampleSize = M2 < 1.0f ? 1 : (int) M2;
                                                                                        Bitmap decodeFile = BitmapFactory.decodeFile(M.getAbsolutePath(), options);
                                                                                        if (decodeFile != null) {
                                                                                            i28Var.g(decodeFile);
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable unused) {
                                                                                }
                                                                            }
                                                                        }
                                                                        boolean z37 = z11;
                                                                        if (z || z37) {
                                                                            i28Var.j = -1;
                                                                        } else if (i9 == 0) {
                                                                            i28Var.j = 0;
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
                                                                                        i28Var.j = -2;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 1;
                                                                                        }
                                                                                    } else if (i9 == 5) {
                                                                                        i28Var.j = -1;
                                                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                                                            i14 = 2;
                                                                                        }
                                                                                    }
                                                                                    i14 = 0;
                                                                                }
                                                                            }
                                                                            i28Var.j = i43;
                                                                            if (Build.VERSION.SDK_INT >= 26) {
                                                                                i14 = 4;
                                                                            }
                                                                            i14 = 0;
                                                                        }
                                                                        if (z37 || z16) {
                                                                            i15 = i12;
                                                                            long[] jArr3 = {0, 0};
                                                                            i28Var.F.vibrate = jArr3;
                                                                            jArr = jArr3;
                                                                            uri = null;
                                                                        } else {
                                                                            if (z13 || (sharedPreferences2.getBoolean("EnableInAppPreview", true) && str9 != null)) {
                                                                                i28Var.k(str9.length() > 100 ? str9.substring(0, 100).replace('\n', ' ').trim() + "..." : str9);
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
                                                                                        Notification notification = i28Var.F;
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
                                                                                        i28Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 1) {
                                                                                        jArr = new long[]{0, 100, 0, 100};
                                                                                        i28Var.F.vibrate = jArr;
                                                                                    } else if (i21 == 0 || i21 == 4) {
                                                                                        i28Var.F.defaults = 2;
                                                                                        jArr = new long[0];
                                                                                    } else if (i21 == 3) {
                                                                                        jArr = new long[]{0, 1000};
                                                                                        i28Var.F.vibrate = jArr;
                                                                                    } else {
                                                                                        jArr = null;
                                                                                    }
                                                                                } else if (str11.equals(path)) {
                                                                                    i28Var.h(Settings.System.DEFAULT_NOTIFICATION_URI);
                                                                                } else {
                                                                                    if (i44 >= 24) {
                                                                                        String str25 = str2;
                                                                                        if (str11.startsWith(str25) && !cm.J1(Uri.parse(str11), 0)) {
                                                                                            try {
                                                                                                Context context2 = a.b;
                                                                                                StringBuilder sb5 = new StringBuilder();
                                                                                                a.d();
                                                                                                sb5.append("org.telegram.messenger.beta");
                                                                                                sb5.append(".provider");
                                                                                                Uri c4 = FileProvider.c(context2, sb5.toString(), new File(str11.replace(str25, str10)));
                                                                                                a.b.grantUriPermission("com.android.systemui", c4, 1);
                                                                                                i28Var.h(c4);
                                                                                            } catch (Exception unused2) {
                                                                                                i28Var.h(Uri.parse(str11));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    i28Var.h(Uri.parse(str11));
                                                                                }
                                                                            }
                                                                            uri = null;
                                                                            if (i12 == 0) {
                                                                            }
                                                                            i21 = i11;
                                                                            if (i21 != 2) {
                                                                            }
                                                                        }
                                                                        if (!cm.p2() && !hwa.B && ug7Var.A0() == 777000) {
                                                                            TLRPC.ReplyMarkup replyMarkup = ug7Var.k.reply_markup;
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
                                                                                        TL_keyboard.TL_inlineButtonTypeCallback tL_inlineButtonTypeCallback = (TL_keyboard.TL_inlineButtonTypeCallback) nzb.a(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class);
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
                                                                                            intent3.putExtra("mid", ug7Var.f1());
                                                                                            String str26 = keyboardInlineButton.text;
                                                                                            Context context3 = a.b;
                                                                                            int i47 = this.L;
                                                                                            j14 = j32;
                                                                                            this.L = i47 + 1;
                                                                                            i28Var.a(0, PendingIntent.getBroadcast(context3, i47, intent3, 167772160), str26);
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
                                                                                if (!z25 && Build.VERSION.SDK_INT < 24 && hwa.r.length() == 0 && u()) {
                                                                                    Intent intent4 = new Intent(a.b, (Class<?>) PopupReplyReceiver.class);
                                                                                    intent4.putExtra(str24, this.currentAccount);
                                                                                    i28Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent4, 167772160), on6.L0(2131745867));
                                                                                }
                                                                                X(i28Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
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
                                                                            i28Var.a(R.drawable.ic_ab_reply, PendingIntent.getBroadcast(a.b, 2, intent42, 167772160), on6.L0(2131745867));
                                                                        }
                                                                        X(i28Var, str22, j14, j12, str18, jArr, i17, uri2, i16, z24, z35, z16, i3);
                                                                        R();
                                                                        return;
                                                                    }
                                                                    user = X1;
                                                                    chat3 = chat4;
                                                                }
                                                                fileLocation = null;
                                                                String str242 = str3;
                                                                intent.putExtra(str242, this.currentAccount);
                                                                PendingIntent activity2 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                                i28Var.e(str14);
                                                                i28Var.F.icon = R.drawable.notification;
                                                                i28Var.f(16, true);
                                                                i28Var.i = this.M;
                                                                i28Var.g = activity2;
                                                                i28Var.q = this.i0;
                                                                i28Var.r = true;
                                                                i28Var.k = true;
                                                                i28Var.F.when = ug7Var.k.date * j;
                                                                i28Var.w = -15618822;
                                                                i28Var.u = "msg";
                                                                if (chat3 == null) {
                                                                    str16 = "tel:+" + user.phone;
                                                                    if (!str16.isEmpty()) {
                                                                    }
                                                                }
                                                                Intent intent22 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                                intent22.putExtra("messageDate", ug7Var.k.date);
                                                                intent22.putExtra(str242, this.currentAccount);
                                                                if (ug7Var.K) {
                                                                }
                                                                if (ug7Var.J) {
                                                                }
                                                                i28Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22, 167772160);
                                                                if (bitmap2 == null) {
                                                                }
                                                                boolean z372 = z11;
                                                                if (z) {
                                                                }
                                                                i28Var.j = -1;
                                                            }
                                                        }
                                                    } else {
                                                        intent.putExtra("storyId", Math.abs(ug7Var.f1()));
                                                        i11 = i10;
                                                        i12 = i4;
                                                        str14 = str13;
                                                        z23 = z15;
                                                    }
                                                    z24 = z36;
                                                    user = X1;
                                                    chat3 = chat4;
                                                    fileLocation = null;
                                                    String str2422 = str3;
                                                    intent.putExtra(str2422, this.currentAccount);
                                                    PendingIntent activity22 = PendingIntent.getActivity(a.b, 0, intent, 1140850688);
                                                    i28Var.e(str14);
                                                    i28Var.F.icon = R.drawable.notification;
                                                    i28Var.f(16, true);
                                                    i28Var.i = this.M;
                                                    i28Var.g = activity22;
                                                    i28Var.q = this.i0;
                                                    i28Var.r = true;
                                                    i28Var.k = true;
                                                    i28Var.F.when = ug7Var.k.date * j;
                                                    i28Var.w = -15618822;
                                                    i28Var.u = "msg";
                                                    if (chat3 == null) {
                                                    }
                                                    Intent intent222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                                    intent222.putExtra("messageDate", ug7Var.k.date);
                                                    intent222.putExtra(str2422, this.currentAccount);
                                                    if (ug7Var.K) {
                                                    }
                                                    if (ug7Var.J) {
                                                    }
                                                    i28Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222, 167772160);
                                                    if (bitmap2 == null) {
                                                    }
                                                    boolean z3722 = z11;
                                                    if (z) {
                                                    }
                                                    i28Var.j = -1;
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
                                            if (ug7Var.O) {
                                            }
                                            if (ug7Var.J) {
                                            }
                                            z24 = z362;
                                            user = X1;
                                            chat3 = chat4;
                                            fileLocation = null;
                                            String str24222 = str3;
                                            intent5.putExtra(str24222, this.currentAccount);
                                            PendingIntent activity222 = PendingIntent.getActivity(a.b, 0, intent5, 1140850688);
                                            i28Var.e(str14);
                                            i28Var.F.icon = R.drawable.notification;
                                            i28Var.f(16, true);
                                            i28Var.i = this.M;
                                            i28Var.g = activity222;
                                            i28Var.q = this.i0;
                                            i28Var.r = true;
                                            i28Var.k = true;
                                            i28Var.F.when = ug7Var.k.date * j;
                                            i28Var.w = -15618822;
                                            i28Var.u = "msg";
                                            if (chat3 == null) {
                                            }
                                            Intent intent2222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                            intent2222.putExtra("messageDate", ug7Var.k.date);
                                            intent2222.putExtra(str24222, this.currentAccount);
                                            if (ug7Var.K) {
                                            }
                                            if (ug7Var.J) {
                                            }
                                            i28Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent2222, 167772160);
                                            if (bitmap2 == null) {
                                            }
                                            boolean z37222 = z11;
                                            if (z) {
                                            }
                                            i28Var.j = -1;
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
                                    if (ug7Var.I) {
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
                                    i3 = ug7Var.J ? 5 : 4;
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
                                    if (ug7Var.O) {
                                    }
                                    if (ug7Var.J) {
                                    }
                                    z24 = z3622;
                                    user = X1;
                                    chat3 = chat4;
                                    fileLocation = null;
                                    String str242222 = str3;
                                    intent52.putExtra(str242222, this.currentAccount);
                                    PendingIntent activity2222 = PendingIntent.getActivity(a.b, 0, intent52, 1140850688);
                                    i28Var.e(str14);
                                    i28Var.F.icon = R.drawable.notification;
                                    i28Var.f(16, true);
                                    i28Var.i = this.M;
                                    i28Var.g = activity2222;
                                    i28Var.q = this.i0;
                                    i28Var.r = true;
                                    i28Var.k = true;
                                    i28Var.F.when = ug7Var.k.date * j;
                                    i28Var.w = -15618822;
                                    i28Var.u = "msg";
                                    if (chat3 == null) {
                                    }
                                    Intent intent22222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                                    intent22222.putExtra("messageDate", ug7Var.k.date);
                                    intent22222.putExtra(str242222, this.currentAccount);
                                    if (ug7Var.K) {
                                    }
                                    if (ug7Var.J) {
                                    }
                                    i28Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent22222, 167772160);
                                    if (bitmap2 == null) {
                                    }
                                    boolean z372222 = z11;
                                    if (z) {
                                    }
                                    i28Var.j = -1;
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
                            if (ug7Var.I) {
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
                            i3 = ug7Var.J ? 5 : 4;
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
                            if (ug7Var.O) {
                            }
                            if (ug7Var.J) {
                            }
                            z24 = z36222;
                            user = X1;
                            chat3 = chat4;
                            fileLocation = null;
                            String str2422222 = str3;
                            intent522.putExtra(str2422222, this.currentAccount);
                            PendingIntent activity22222 = PendingIntent.getActivity(a.b, 0, intent522, 1140850688);
                            i28Var.e(str14);
                            i28Var.F.icon = R.drawable.notification;
                            i28Var.f(16, true);
                            i28Var.i = this.M;
                            i28Var.g = activity22222;
                            i28Var.q = this.i0;
                            i28Var.r = true;
                            i28Var.k = true;
                            i28Var.F.when = ug7Var.k.date * j;
                            i28Var.w = -15618822;
                            i28Var.u = "msg";
                            if (chat3 == null) {
                            }
                            Intent intent222222 = new Intent(a.b, (Class<?>) NotificationDismissReceiver.class);
                            intent222222.putExtra("messageDate", ug7Var.k.date);
                            intent222222.putExtra(str2422222, this.currentAccount);
                            if (ug7Var.K) {
                            }
                            if (ug7Var.J) {
                            }
                            i28Var.F.deleteIntent = PendingIntent.getBroadcast(a.b, i22, intent222222, 167772160);
                            if (bitmap2 == null) {
                            }
                            boolean z3722222 = z11;
                            if (z) {
                            }
                            i28Var.j = -1;
                        }
                    } else {
                        str4 = L0;
                    }
                    L02 = str4;
                    if (z4) {
                    }
                    i28 i28Var2 = new i28(a.b);
                    TLRPC.Chat chat42 = chat2;
                    if (this.a.size() > 1) {
                    }
                    sharedPreferences = d;
                    j10 = j22;
                    String str192 = str;
                    boolean[] zArr22 = new boolean[1];
                    r = r(ug7Var, zArr22);
                    if (ug7Var.k.silent) {
                    }
                    if (r == null) {
                    }
                }
            }
            L0 = z32 ? j20 != j2 ? on6.L0(2131747627) : on6.L0(2131747624) : on6.L0(R.string.AppName);
            z5 = false;
            if (ug7Var.I) {
            }
            str4 = L0;
            if (!d.getBoolean("EnableReactionsPreview", true)) {
            }
            L02 = str4;
            if (z4) {
            }
            i28 i28Var22 = new i28(a.b);
            TLRPC.Chat chat422 = chat2;
            if (this.a.size() > 1) {
            }
            sharedPreferences = d;
            j10 = j22;
            String str1922 = str;
            boolean[] zArr222 = new boolean[1];
            r = r(ug7Var, zArr222);
            if (ug7Var.k.silent) {
            }
            if (r == null) {
            }
        } catch (Exception e2) {
            pj4.f(e2);
        }
    }

    public final void a0(long j, String str) {
        o0.b(new xn6((Object) this, (Object) str, j, (byte) 24));
    }

    public final void b(ug7 ug7Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                arrayList.add(0, ug7Var);
                return;
            } else if (((ug7) arrayList.get(i)).f1() == ug7Var.f1() && ug7.B0(((ug7) arrayList.get(i)).k) == ug7.B0(ug7Var.k) && ((ug7) arrayList.get(i)).K == ug7Var.K) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b0(int i) {
        SharedPreferences d = getAccountInstance().d();
        byte b = 0;
        if (i == 4 || i == 5) {
            TL_account.setReactionsNotifySettings setreactionsnotifysettings = new TL_account.setReactionsNotifySettings();
            setreactionsnotifysettings.settings = new TL_account.TL_reactionsNotifySettings();
            if (d.getBoolean("EnableReactionsMessages", true)) {
                setreactionsnotifysettings.settings.flags |= 1;
                boolean z = d.getBoolean("EnableReactionsMessagesContacts", false);
                TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = setreactionsnotifysettings.settings;
                if (z) {
                    tL_reactionsNotifySettings.messages_notify_from = new TL_account.TL_reactionNotificationsFromContacts();
                } else {
                    tL_reactionsNotifySettings.messages_notify_from = new TL_account.TL_reactionNotificationsFromAll();
                }
            }
            if (d.getBoolean("EnableReactionsStories", true)) {
                setreactionsnotifysettings.settings.flags |= 2;
                boolean z2 = d.getBoolean("EnableReactionsStoriesContacts", false);
                TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = setreactionsnotifysettings.settings;
                if (z2) {
                    tL_reactionsNotifySettings2.stories_notify_from = new TL_account.TL_reactionNotificationsFromContacts();
                } else {
                    tL_reactionsNotifySettings2.stories_notify_from = new TL_account.TL_reactionNotificationsFromAll();
                }
            }
            setreactionsnotifysettings.settings.show_previews = d.getBoolean("EnableReactionsPreview", true);
            setreactionsnotifysettings.settings.sound = m(d, "ReactionSound", "ReactionSoundDocId", "ReactionSoundPath");
            getConnectionsManager().sendRequest(setreactionsnotifysettings, new hi2(b));
            return;
        }
        TL_account.updateNotifySettings updatenotifysettings = new TL_account.updateNotifySettings();
        TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings = new TLRPC.TL_inputPeerNotifySettings();
        updatenotifysettings.settings = tL_inputPeerNotifySettings;
        tL_inputPeerNotifySettings.flags = 5;
        if (i == 0) {
            updatenotifysettings.peer = new TLRPC.TL_inputNotifyChats();
            updatenotifysettings.settings.mute_until = d.getInt("EnableGroup2", 0);
            updatenotifysettings.settings.show_previews = d.getBoolean("EnablePreviewGroup", true);
            TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings2 = updatenotifysettings.settings;
            tL_inputPeerNotifySettings2.flags |= 8;
            tL_inputPeerNotifySettings2.sound = m(d, "GroupSound", "GroupSoundDocId", "GroupSoundPath");
        } else if (i == 1 || i == 3) {
            updatenotifysettings.peer = new TLRPC.TL_inputNotifyUsers();
            updatenotifysettings.settings.mute_until = d.getInt("EnableAll2", 0);
            updatenotifysettings.settings.show_previews = d.getBoolean("EnablePreviewAll", true);
            TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings3 = updatenotifysettings.settings;
            tL_inputPeerNotifySettings3.flags |= 128;
            tL_inputPeerNotifySettings3.stories_hide_sender = d.getBoolean("EnableHideStoriesSenders", false);
            if (d.contains("EnableAllStories")) {
                TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings4 = updatenotifysettings.settings;
                tL_inputPeerNotifySettings4.flags |= 64;
                tL_inputPeerNotifySettings4.stories_muted = !d.getBoolean("EnableAllStories", true);
            }
            TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings5 = updatenotifysettings.settings;
            tL_inputPeerNotifySettings5.flags |= 8;
            tL_inputPeerNotifySettings5.sound = m(d, "GlobalSound", "GlobalSoundDocId", "GlobalSoundPath");
            TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings6 = updatenotifysettings.settings;
            tL_inputPeerNotifySettings6.flags |= 256;
            tL_inputPeerNotifySettings6.stories_sound = m(d, "StoriesSound", "StoriesSoundDocId", "StoriesSoundPath");
        } else {
            updatenotifysettings.peer = new TLRPC.TL_inputNotifyBroadcasts();
            updatenotifysettings.settings.mute_until = d.getInt("EnableChannel2", 0);
            updatenotifysettings.settings.show_previews = d.getBoolean("EnablePreviewChannel", true);
            TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings7 = updatenotifysettings.settings;
            tL_inputPeerNotifySettings7.flags |= 8;
            tL_inputPeerNotifySettings7.sound = m(d, "ChannelSound", "ChannelSoundDocId", "ChannelSoundPath");
        }
        getConnectionsManager().sendRequest(updatenotifysettings, new hi2(b));
    }

    public final void c0(long j, long j2, boolean z) {
        byte b = 0;
        if (z) {
            getNotificationCenter().k(v18.h0, new Object[0]);
        }
        if (gl3.B(j)) {
            return;
        }
        SharedPreferences d = getAccountInstance().d();
        TL_account.updateNotifySettings updatenotifysettings = new TL_account.updateNotifySettings();
        updatenotifysettings.settings = new TLRPC.TL_inputPeerNotifySettings();
        String p = p(j, j2, false);
        TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings = updatenotifysettings.settings;
        tL_inputPeerNotifySettings.flags |= 1;
        tL_inputPeerNotifySettings.show_previews = d.getBoolean("content_preview_" + p, true);
        TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings2 = updatenotifysettings.settings;
        tL_inputPeerNotifySettings2.flags = tL_inputPeerNotifySettings2.flags | 2;
        tL_inputPeerNotifySettings2.silent = d.getBoolean("silent_" + p, false);
        if (d.contains("stories_" + p)) {
            TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings3 = updatenotifysettings.settings;
            tL_inputPeerNotifySettings3.flags |= 64;
            tL_inputPeerNotifySettings3.stories_muted = !d.getBoolean("stories_" + p, true);
        }
        int i = d.getInt("notify2_" + p(j, j2, false), -1);
        if (i != -1) {
            TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings4 = updatenotifysettings.settings;
            tL_inputPeerNotifySettings4.flags |= 4;
            if (i == 3) {
                tL_inputPeerNotifySettings4.mute_until = d.getInt("notifyuntil_" + p(j, j2, false), 0);
            } else {
                tL_inputPeerNotifySettings4.mute_until = i != 2 ? 0 : ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
        }
        long j3 = d.getLong("sound_document_id_" + p(j, j2, false), 0L);
        String string = d.getString("sound_path_" + p(j, j2, false), null);
        TLRPC.TL_inputPeerNotifySettings tL_inputPeerNotifySettings5 = updatenotifysettings.settings;
        tL_inputPeerNotifySettings5.flags = tL_inputPeerNotifySettings5.flags | 8;
        if (j3 != 0) {
            TLRPC.TL_notificationSoundRingtone tL_notificationSoundRingtone = new TLRPC.TL_notificationSoundRingtone();
            tL_notificationSoundRingtone.id = j3;
            updatenotifysettings.settings.sound = tL_notificationSoundRingtone;
        } else if (string == null) {
            tL_inputPeerNotifySettings5.sound = new TLRPC.TL_notificationSoundDefault();
        } else if (string.equalsIgnoreCase("NoSound")) {
            updatenotifysettings.settings.sound = new TLRPC.TL_notificationSoundNone();
        } else {
            TLRPC.TL_notificationSoundLocal tL_notificationSoundLocal = new TLRPC.TL_notificationSoundLocal();
            tL_notificationSoundLocal.title = d.getString("sound_" + p(j, j2, false), null);
            tL_notificationSoundLocal.data = string;
            updatenotifysettings.settings.sound = tL_notificationSoundLocal;
        }
        if (j2 == 0 || j == getUserConfig().e()) {
            int i2 = this.currentAccount;
            if (j >= 0 || !dg2.Y(ep7.s1(i2).M0(Long.valueOf(-j)))) {
                TLRPC.TL_inputNotifyPeer tL_inputNotifyPeer = new TLRPC.TL_inputNotifyPeer();
                tL_inputNotifyPeer.peer = getMessagesController().j1(j);
                updatenotifysettings.peer = tL_inputNotifyPeer;
            } else {
                TLRPC.TL_inputNotifyCommunity tL_inputNotifyCommunity = new TLRPC.TL_inputNotifyCommunity();
                tL_inputNotifyCommunity.community = getMessagesController().h1(-j);
                updatenotifysettings.peer = tL_inputNotifyCommunity;
            }
        } else {
            TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
            tL_inputNotifyForumTopic.peer = getMessagesController().j1(j);
            tL_inputNotifyForumTopic.top_msg_id = (int) j2;
            updatenotifysettings.peer = tL_inputNotifyForumTopic;
        }
        getConnectionsManager().sendRequest(updatenotifysettings, new hi2(b));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b4 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0027, B:16:0x005f, B:17:0x0067, B:20:0x007b, B:22:0x009a, B:24:0x00a6, B:25:0x00ac, B:27:0x00b4, B:29:0x00b8, B:31:0x00bb, B:33:0x00c8, B:35:0x00cc, B:37:0x00d1, B:38:0x00d8, B:40:0x00dc, B:41:0x00e1, B:43:0x0106, B:44:0x010e, B:46:0x0117, B:48:0x013f, B:50:0x014a, B:55:0x0158, B:59:0x0175, B:60:0x017c, B:61:0x017d, B:64:0x0122, B:67:0x012f, B:69:0x0134, B:70:0x010a, B:71:0x0181, B:72:0x0188, B:73:0x0189, B:74:0x0190, B:76:0x0077, B:77:0x0063), top: B:12:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0189 A[Catch: Exception -> 0x0191, TryCatch #0 {Exception -> 0x0191, blocks: (B:13:0x0027, B:16:0x005f, B:17:0x0067, B:20:0x007b, B:22:0x009a, B:24:0x00a6, B:25:0x00ac, B:27:0x00b4, B:29:0x00b8, B:31:0x00bb, B:33:0x00c8, B:35:0x00cc, B:37:0x00d1, B:38:0x00d8, B:40:0x00dc, B:41:0x00e1, B:43:0x0106, B:44:0x010e, B:46:0x0117, B:48:0x013f, B:50:0x014a, B:55:0x0158, B:59:0x0175, B:60:0x017c, B:61:0x017d, B:64:0x0122, B:67:0x012f, B:69:0x0134, B:70:0x010a, B:71:0x0181, B:72:0x0188, B:73:0x0189, B:74:0x0190, B:76:0x0077, B:77:0x0063), top: B:12:0x0027 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String d(i28 i28Var, long j, String str, TLRPC.User user, TLRPC.Chat chat, km8 km8Var, boolean z) {
        Bitmap bitmap;
        IconCompat d;
        if (Build.VERSION.SDK_INT < 29 || !hwa.m0) {
            return null;
        }
        if (dg2.T(chat) && !chat.megagroup) {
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
            n1b n1bVar = new n1b();
            n1bVar.a = context;
            n1bVar.b = str2;
            n1bVar.e = chat != null ? str : muc.k(user, true);
            n1bVar.f = str;
            new Intent("android.intent.action.VIEW");
            n1bVar.c = new Intent[]{intent};
            n1bVar.l = true;
            n1bVar.k = new aq6(str2);
            if (km8Var != null) {
                n1bVar.i = new km8[]{km8Var};
                IconCompat iconCompat = km8Var.b;
                n1bVar.h = iconCompat;
                if (iconCompat != null) {
                    bitmap = iconCompat.f();
                    if (!TextUtils.isEmpty(n1bVar.e)) {
                        throw new IllegalArgumentException("Shortcut must have a non-empty label");
                    }
                    Intent[] intentArr = n1bVar.c;
                    if (intentArr == null || intentArr.length == 0) {
                        throw new IllegalArgumentException("Shortcut must have an intent");
                    }
                    s1b.n(a.b, n1bVar);
                    String str3 = n1bVar.b;
                    i28Var.z = str3;
                    if (i28Var.A == null) {
                        aq6 aq6Var = n1bVar.k;
                        if (aq6Var != null) {
                            i28Var.A = aq6Var;
                        } else if (str3 != null) {
                            i28Var.A = new aq6(str3);
                        }
                    }
                    if (i28Var.e == null) {
                        i28Var.e(n1bVar.e);
                    }
                    Intent intent2 = new Intent(a.b, (Class<?>) BubbleActivity.class);
                    intent2.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
                    if (gl3.D(j)) {
                        intent2.putExtra("userId", j);
                    } else {
                        intent2.putExtra("chatId", -j);
                    }
                    intent2.putExtra("currentAccount", this.currentAccount);
                    if (bitmap != null) {
                        d = new IconCompat(5);
                        d.b = bitmap;
                    } else if (user != null) {
                        d = IconCompat.d(a.b, user.bot ? R.drawable.book_bot : R.drawable.book_user);
                    } else {
                        d = IconCompat.d(a.b, R.drawable.book_group);
                    }
                    if (!z) {
                        i28Var.E = null;
                        return str2;
                    }
                    PendingIntent activity = PendingIntent.getActivity(a.b, 0, intent2, 167772160);
                    if (activity == null) {
                        throw new NullPointerException("Bubble requires non-null pending intent");
                    }
                    int i = (this.J > j ? 1 : (this.J == j ? 0 : -1)) == 0 ? 2 : 0;
                    int max = Math.max(cm.M(640.0f), 0);
                    g28 g28Var = new g28();
                    g28Var.a = activity;
                    g28Var.b = d;
                    g28Var.c = max;
                    g28Var.d = i & (-2);
                    i28Var.E = g28Var;
                    return str2;
                }
            }
            bitmap = null;
            if (!TextUtils.isEmpty(n1bVar.e)) {
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
            Iterator it = ((s38) arrayList.get(i)).c.values().iterator();
            while (it.hasNext()) {
                j = Math.min(j, ((Long) ((Pair) it.next()).second).longValue());
            }
            i++;
        }
        iu3 iu3Var = o0;
        h38 h38Var = this.m0;
        iu3Var.a(h38Var);
        long currentTimeMillis = j - System.currentTimeMillis();
        if (j != Long.MAX_VALUE) {
            iu3Var.c(h38Var, Math.max(0L, currentTimeMillis));
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.a2) {
            o0.b(new j18(this, (String) objArr[0], (byte) 3));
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
                    NotificationChannel e = tr7.e(notificationChannels.get(i11));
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
                                long longValue = Utilities.A(id.substring(9, id.indexOf(95, 9))).longValue();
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
                                        pj4.g(e, true);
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
                                        String m = ny6.m(str41, "_", a);
                                        string = d2.getString(m, null);
                                        String string2 = d2.getString(m.concat("_s"), null);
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
                                        pj4.g(e, true);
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
                                        String m2 = ny6.m(str412, "_", a);
                                        string = d22.getString(m2, null);
                                        String string22 = d22.getString(m2.concat("_s"), null);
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
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
                if (X1 == null) {
                    getUserConfig().f();
                    sb4 = "";
                    str6 = "reactions";
                } else {
                    StringBuilder sb8 = new StringBuilder(" (");
                    str6 = "reactions";
                    sb8.append(gz2.m(0, X1.first_name, X1.last_name));
                    sb8.append(")");
                    sb4 = sb8.toString();
                }
                ArrayList arrayList = new ArrayList();
                if (str51 != null) {
                    bl.f();
                    arrayList.add(new NotificationChannelGroup(str51, on6.M0(2131747527, null).concat(sb4)));
                }
                if (str50 != null) {
                    bl.f();
                    str37 = null;
                    arrayList.add(new NotificationChannelGroup(str50, on6.M0(2131747513, null).concat(sb4)));
                } else {
                    str37 = null;
                }
                if (str48 != null) {
                    bl.f();
                    arrayList.add(new NotificationChannelGroup(str48, on6.M0(2131747471, str37).concat(sb4)));
                }
                if (str49 != null) {
                    bl.f();
                    arrayList.add(new NotificationChannelGroup(str49, on6.M0(2131747483, str37).concat(sb4)));
                }
                if (str47 != null) {
                    bl.f();
                    arrayList.add(new NotificationChannelGroup(str47, on6.M0(2131747484, str37).concat(sb4)));
                }
                if (str52 != null) {
                    bl.f();
                    arrayList.add(new NotificationChannelGroup(str52, on6.M0(2131747497, str37).concat(sb4)));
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
        boolean z18 = z && gl3.B(j);
        z5 = z2 && str15 != null && d222.getBoolean(str15, false);
        a = Utilities.a(uri == null ? "NoSound2" : uri.toString());
        if (a != null && a.length() > 5) {
            a = a.substring(0, 5);
        }
        if (z3) {
            str4122 = "silent";
            str19 = on6.M0(2131747478, null);
        } else {
            if (z) {
                a0 = on6.M0(z2 ? 2131747511 : 2131747522, null);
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
                a0 = z2 ? on6.a0(null, null, 2131747525, str) : str;
                str4122 = (z2 ? "org.telegram.keyia" : "org.telegram.key") + j + "_" + j2;
            }
            str19 = a0;
        }
        String m22 = ny6.m(str4122, "_", a);
        string = d222.getString(m22, null);
        String string222 = d222.getString(m22.concat("_s"), null);
        StringBuilder sb522 = new StringBuilder();
        if (string != null) {
            NotificationChannel notificationChannel = q0.getNotificationChannel(string);
            if (g31.a) {
                str32 = "_";
                sharedPreferences = d222;
                pj4.b("current channel for " + string + " = " + notificationChannel);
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
                    if (g31.a) {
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
                if (g31.a) {
                    StringBuilder sb9 = new StringBuilder("current channel settings for ");
                    sb9.append(string);
                    sb9.append(" = ");
                    sb9.append((Object) sb522);
                    sb9.append(" old = ");
                    le9.s(string222, sb9);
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
                                    editor.putInt(ny6.l(j4, str3), z13 ? 0 : 2);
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
                    sharedPreferences.edit().putString(m22, str26).putString(m22.concat("_s"), str28).commit();
                    if (g31.a) {
                        pj4.b("change edited channel " + str26);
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
                            pj4.g(e5, true);
                        }
                        if (g31.a) {
                            pj4.b("delete channel by settings change ".concat(str26));
                        }
                        str29 = str28;
                        str30 = null;
                        if (str30 == null) {
                            int i15 = this.currentAccount;
                            str30 = z ? i15 + "channel_" + m22 + str22 + Utilities.b.nextLong() : i15 + "channel_" + j4 + str22 + Utilities.b.nextLong();
                            bl.g();
                            if (z6) {
                                uri2 = null;
                                str31 = on6.M0(2131745297, null);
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
                                if (g31.a) {
                                    pj4.b("create new channel ".concat(str30));
                                }
                                this.S = SystemClock.elapsedRealtime();
                                q0.createNotificationChannel(notificationChannel2);
                                sharedPreferences.edit().putString(m22, str30).putString(m22.concat("_s"), str29).commit();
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
                            if (g31.a) {
                            }
                            this.S = SystemClock.elapsedRealtime();
                            q0.createNotificationChannel(notificationChannel2);
                            sharedPreferences.edit().putString(m22, str30).putString(m22.concat("_s"), str29).commit();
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
        o0.b(new i38(this, j, j2, (byte) 1));
    }

    public final void g(int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        o0.b(new n38(this, i, (byte) 8));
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
                        pj4.g(e, true);
                    }
                    if (g31.a) {
                        pj4.b("delete channel global internal ".concat(string));
                    }
                }
                String str2 = i == 2 ? "channels_ia" : i == 0 ? "groups_ia" : i == 3 ? "stories_ia" : (i == 4 || i == 5) ? "reactions_ia" : "private_ia";
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                    if (g31.a) {
                        pj4.b("delete channel global internal ".concat(string2));
                    }
                }
                edit.remove(i == 2 ? "overwrite_channel" : i == 0 ? "overwrite_group" : i == 3 ? "overwrite_stories" : (i == 4 || i == 5) ? "overwrite_reactions" : "overwrite_private");
                edit.commit();
            } catch (Exception e3) {
                pj4.g(e3, true);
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
                        pj4.g(e, true);
                    }
                    if (g31.a) {
                        pj4.b("delete channel internal ".concat(string));
                    }
                }
                String str2 = "org.telegram.keyia" + j;
                String string2 = d.getString(str2, null);
                if (string2 != null) {
                    edit.remove(str2).remove(str2.concat("_s"));
                    try {
                        q0.deleteNotificationChannel(string2);
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                    if (g31.a) {
                        pj4.b("delete channel internal ".concat(string2));
                    }
                }
                edit.commit();
            } catch (Exception e3) {
                pj4.g(e3, true);
            }
        }
    }

    public final void j() {
        cu6 cu6Var = this.h;
        pj4.b("NotificationsController dismissNotification");
        try {
            p0.b(this.h0, null);
            this.a.clear();
            this.c.b();
            this.n.b();
            for (int i = 0; i < cu6Var.m(); i++) {
                if (!this.y.contains(Long.valueOf(cu6Var.j(i)))) {
                    p0.b(((Integer) cu6Var.n(i)).intValue(), null);
                }
            }
            cu6Var.b();
            cm.f3(new us6((byte) 8));
        } catch (Exception e) {
            pj4.g(e, true);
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
    
        if (ug7.P4(r3.document) != false) goto L738;
     */
    /* JADX WARN: Code restructure failed: missing block: B:714:0x1098, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:735:0x1096, code lost:
    
        if ((((org.telegram.tgnet.TLRPC.TL_messageExtendedMediaPreview) r7).flags & 4) != 0) goto L738;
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
    public final String q(ug7 ug7Var, String[] strArr, boolean[] zArr) {
        long j;
        String s;
        long j2;
        TLRPC.Chat chat;
        char c;
        String G;
        String s2;
        char c2;
        CharSequence charSequence;
        char c3;
        CharSequence charSequence2;
        char c4;
        CharSequence charSequence3;
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.MessageFwdHeader messageFwdHeader2;
        TLRPC.Peer peer2;
        if (cm.p2() || hwa.B) {
            return on6.L0(2131747625);
        }
        TLRPC.Message message = ug7Var.k;
        boolean z = ug7Var.f;
        String str = ug7Var.b;
        long j3 = message.dialog_id;
        TLRPC.Peer peer3 = message.peer_id;
        long j4 = peer3.chat_id;
        if (j4 == 0) {
            j4 = peer3.channel_id;
        }
        long j5 = peer3.user_id;
        zArr[0] = true;
        SharedPreferences d = getAccountInstance().d();
        boolean w = ny6.w("content_preview_", j3, d, true);
        boolean z2 = false;
        if (ug7Var.n3()) {
            if (j4 != 0) {
                if (ug7Var.k.peer_id.channel_id == 0 || ug7Var.E4()) {
                    strArr[0] = ug7Var.c;
                } else if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!w || (z ? !d.getBoolean("EnablePreviewChannel", true) : !d.getBoolean("EnablePreviewGroup", true))) {
                    zArr[0] = false;
                    return (ug7Var.k.peer_id.channel_id == 0 || ug7Var.E4()) ? on6.Z(2131747596, ug7Var.c, str) : on6.Z(2131752332, str);
                }
            } else if (j5 != 0) {
                if (Build.VERSION.SDK_INT > 27) {
                    strArr[0] = str;
                }
                if (!w || !d.getBoolean("EnablePreviewAll", true)) {
                    zArr[0] = false;
                    return on6.L0(2131748285);
                }
            }
            return O(ug7Var);
        }
        long e = getUserConfig().e();
        if (j5 == 0) {
            j5 = ug7Var.a1();
            if (j5 == 0) {
                j5 = -j4;
            }
        } else if (j5 == e) {
            j5 = ug7Var.a1();
        }
        if (j3 == 0) {
            if (j4 != 0) {
                j3 = -j4;
            } else if (j5 != 0) {
                j3 = j5;
            }
        }
        if (muc.A(j3) && (messageFwdHeader2 = ug7Var.k.fwd_from) != null && (peer2 = messageFwdHeader2.from_id) != null) {
            j5 = ug7.C1(peer2);
        }
        if (j5 > 0) {
            j = e;
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j5));
            if (X1 != null) {
                s = muc.r(X1);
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
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j5));
            if (M0 != null) {
                s = s(M0);
                strArr[0] = s;
            }
            s = null;
        }
        if (s != null && j5 > 0 && muc.A(j3) && (messageFwdHeader = ug7Var.k.fwd_from) != null && (peer = messageFwdHeader.saved_from_peer) != null) {
            long C1 = ug7.C1(peer);
            if (gl3.y(C1)) {
                j2 = j3;
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-C1));
                if (M02 != null) {
                    StringBuilder l = y40.l(s, " @ ");
                    l.append(s(M02));
                    s = l.toString();
                    if (strArr[0] != null) {
                        strArr[0] = s;
                    }
                }
                if (s != null) {
                    if (j4 != 0) {
                        chat = getMessagesController().M0(Long.valueOf(j4));
                        if (chat != null) {
                            if (dg2.T(chat) && !chat.megagroup && Build.VERSION.SDK_INT <= 27) {
                                strArr[0] = null;
                            }
                        }
                    } else {
                        chat = null;
                    }
                    if (gl3.B(j2)) {
                        strArr[0] = null;
                        return on6.L0(2131747625);
                    }
                    boolean z3 = dg2.T(chat) && !chat.megagroup;
                    TLRPC.Message message2 = ug7Var.k;
                    if (message2 != null && message2.rich_message != null) {
                        return ug7Var.v.toString();
                    }
                    if (w) {
                        boolean z4 = (j4 != 0 || j5 == 0) ? true : true;
                        if (j4 != 0) {
                            if (!z3) {
                            }
                            TLRPC.Message message3 = ug7Var.k;
                            if (!(message3 instanceof TLRPC.TL_messageService)) {
                                if (ug7Var.K3()) {
                                    return !TextUtils.isEmpty(ug7Var.k.message) ? O(ug7Var) : on6.L0(2131748285);
                                }
                                if (ug7Var.D == 29 && (ug7.n1(ug7Var) instanceof TLRPC.TL_messageMediaPaidMedia)) {
                                    TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) ug7.n1(ug7Var);
                                    int size = tL_messageMediaPaidMedia.extended_media.size();
                                    boolean z5 = false;
                                    for (int i = 0; i < size; i++) {
                                        TLRPC.MessageExtendedMedia messageExtendedMedia = tL_messageMediaPaidMedia.extended_media.get(i);
                                        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
                                            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
                                            if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                            }
                                            z5 = false;
                                        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
                                        }
                                        if (z5) {
                                            break;
                                        }
                                    }
                                    if (size == 1) {
                                        G = on6.L0(z5 ? 2131753918 : 2131753933);
                                        c = 0;
                                    } else {
                                        c = 0;
                                        G = on6.G(size, z5 ? "Media" : "Photos", new Object[0]);
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = G;
                                    return on6.Z(2131753934, objArr);
                                }
                                if (ug7Var.X4()) {
                                    return on6.L0(2131753936);
                                }
                                if (ug7Var.k4()) {
                                    return on6.L0(2131753935);
                                }
                                TLRPC.Message message4 = ug7Var.k;
                                if (message4.media instanceof TLRPC.TL_messageMediaPhoto) {
                                    if (TextUtils.isEmpty(message4.message)) {
                                        return ug7Var.k.media.ttl_seconds != 0 ? on6.L0(2131753962) : on6.L0(2131753933);
                                    }
                                    return "🖼 " + O(ug7Var);
                                }
                                boolean M4 = ug7Var.M4();
                                TLRPC.Message message5 = ug7Var.k;
                                if (M4) {
                                    if (TextUtils.isEmpty(message5.message)) {
                                        return ug7Var.k.media.ttl_seconds != 0 ? on6.L0(2131753961) : on6.L0(2131753918);
                                    }
                                    return "📹 " + O(ug7Var);
                                }
                                if (ug7.o1(message5) instanceof TLRPC.TL_messageMediaGame) {
                                    return on6.L0(2131753957);
                                }
                                if (ug7Var.U4()) {
                                    return on6.L0(2131753967);
                                }
                                if (ug7Var.l4()) {
                                    return on6.L0(2131753926);
                                }
                                if (ug7Var.N3()) {
                                    return on6.L0(2131753937);
                                }
                                TLRPC.Message message6 = ug7Var.k;
                                TLRPC.MessageMedia messageMedia2 = message6.media;
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaContact) {
                                    return on6.L0(2131753964);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                    return ((TLRPC.TL_messageMediaPoll) messageMedia2).poll.quiz ? on6.L0(2131746051) : on6.L0(2131746791);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                    return on6.L0(2131743629);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaWidget) {
                                    return TextUtils.isEmpty(message6.message) ? on6.L0(2131753911) : O(ug7Var);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveaway) {
                                    return on6.L0(2131753479);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                                    return on6.L0(2131753379);
                                }
                                if ((messageMedia2 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia2 instanceof TLRPC.TL_messageMediaVenue)) {
                                    return on6.L0(2131753946);
                                }
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaGeoLive) {
                                    return on6.L0(2131753951);
                                }
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaStory)) {
                                        return !TextUtils.isEmpty(ug7Var.v) ? O(ug7Var) : on6.L0(2131748285);
                                    }
                                    if (!((TLRPC.TL_messageMediaStory) messageMedia2).via_mention) {
                                        return on6.L0(2131744259);
                                    }
                                    String str2 = strArr[0];
                                    return on6.Z(2131744116, str2 != null ? str2 : "");
                                }
                                if (ug7Var.x4() || ug7Var.O2()) {
                                    String Y1 = ug7Var.Y1();
                                    if (Y1 == null) {
                                        return on6.L0(2131753921);
                                    }
                                    StringBuilder l2 = y40.l(Y1, " ");
                                    l2.append(on6.L0(2131753921));
                                    return l2.toString();
                                }
                                boolean v3 = ug7Var.v3();
                                TLRPC.Message message7 = ug7Var.k;
                                if (v3) {
                                    if (TextUtils.isEmpty(message7.message)) {
                                        return on6.L0(2131753956);
                                    }
                                    return "🎬 " + O(ug7Var);
                                }
                                if (TextUtils.isEmpty(message7.message)) {
                                    return on6.L0(2131753960);
                                }
                                return "📎 " + O(ug7Var);
                            }
                            strArr[0] = null;
                            TLRPC.MessageAction messageAction = message3.action;
                            if (messageAction instanceof TLRPC.TL_messageActionGramTransfer) {
                                return l(ug7Var, s);
                            }
                            if (messageAction instanceof TLRPC.TL_messageActionSetSameChatWallPaper) {
                                return on6.L0(2131742370);
                            }
                            if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                                return on6.L0(2131742372);
                            }
                            if (messageAction instanceof TLRPC.TL_messageActionGeoProximityReached) {
                                return ug7Var.v.toString();
                            }
                            if ((messageAction instanceof TLRPC.TL_messageActionUserJoined) || (messageAction instanceof TLRPC.TL_messageActionContactSignUp)) {
                                return on6.Z(2131747653, s);
                            }
                            if (messageAction instanceof TLRPC.TL_messageActionUserUpdatedPhoto) {
                                return on6.Z(2131747652, s);
                            }
                            if (messageAction instanceof TLRPC.TL_messageActionLoginUnknownLocation) {
                                String Z = on6.Z(2131742202, on6.D0().B0().format(ug7Var.k.date * 1000), on6.D0().o0().format(ug7Var.k.date * 1000));
                                String str3 = getUserConfig().f().first_name;
                                TLRPC.MessageAction messageAction2 = ug7Var.k.action;
                                return on6.Z(2131747533, str3, Z, messageAction2.title, messageAction2.address);
                            }
                            if (vbc.g(messageAction, TLRPC.TL_messageActionGameScore.class, TLRPC.TL_messageActionPaymentSent.class, TLRPC.TL_messageActionPaymentSentMe.class, TLRPC.TL_messageActionStarGift.class, TLRPC.TL_messageActionGiftPremium.class, TLRPC.TL_messageActionStarGiftUnique.class, TLRPC.TL_messageActionPaidMessagesPrice.class, TLRPC.TL_messageActionPaidMessagesRefunded.class, TLRPC.TL_messageActionGiftTon.class, TLRPC.TL_messageActionBotInvite.class, TLRPC.TL_messageActionStarGiftOnchainOffer.class)) {
                                return ug7Var.v.toString();
                            }
                            TLRPC.Message message8 = ug7Var.k;
                            TLRPC.MessageAction messageAction3 = message8.action;
                            if (messageAction3 instanceof TLRPC.TL_messageActionPhoneCall) {
                                return messageAction3.video ? on6.L0(2131752585) : on6.L0(2131752592);
                            }
                            if (messageAction3 instanceof TLRPC.TL_messageActionConferenceCall) {
                                return messageAction3.video ? on6.L0(2131752587) : on6.L0(2131752594);
                            }
                            if (messageAction3 instanceof TLRPC.TL_messageActionChatAddUser) {
                                long j6 = messageAction3.user_id;
                                if (j6 == 0 && messageAction3.users.size() == 1) {
                                    j6 = ug7Var.k.action.users.get(0).longValue();
                                }
                                if (j6 == 0) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i2 = 0; i2 < ug7Var.k.action.users.size(); i2++) {
                                        TLRPC.User X12 = getMessagesController().X1(ug7Var.k.action.users.get(i2));
                                        if (X12 != null) {
                                            String r = muc.r(X12);
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            sb.append(r);
                                        }
                                    }
                                    return on6.Z(2131747640, s, s(chat), sb.toString());
                                }
                                if (ug7Var.k.peer_id.channel_id != 0 && !chat.megagroup) {
                                    return on6.Z(2131752494, s, s(chat));
                                }
                                if (j6 == j) {
                                    return on6.Z(2131747623, s, s(chat));
                                }
                                TLRPC.User X13 = getMessagesController().X1(Long.valueOf(j6));
                                if (X13 != null) {
                                    return j5 == X13.id ? chat.megagroup ? on6.Z(2131747638, s, s(chat)) : on6.Z(2131747639, s, s(chat)) : on6.Z(2131747640, s, s(chat), muc.r(X13));
                                }
                            } else {
                                if (messageAction3 instanceof TLRPC.TL_messageActionGroupCall) {
                                    return messageAction3.duration != 0 ? on6.Z(2131747635, s, s(chat)) : on6.Z(2131747636, s, s(chat));
                                }
                                if (messageAction3 instanceof TLRPC.TL_messageActionGroupCallScheduled) {
                                    return ug7Var.v.toString();
                                }
                                if (messageAction3 instanceof TLRPC.TL_messageActionInviteToGroupCall) {
                                    long j7 = messageAction3.user_id;
                                    if (j7 == 0 && messageAction3.users.size() == 1) {
                                        j7 = ug7Var.k.action.users.get(0).longValue();
                                    }
                                    if (j7 == 0) {
                                        StringBuilder sb2 = new StringBuilder();
                                        for (int i3 = 0; i3 < ug7Var.k.action.users.size(); i3++) {
                                            TLRPC.User X14 = getMessagesController().X1(ug7Var.k.action.users.get(i3));
                                            if (X14 != null) {
                                                String r2 = muc.r(X14);
                                                if (sb2.length() != 0) {
                                                    sb2.append(", ");
                                                }
                                                sb2.append(r2);
                                            }
                                        }
                                        return on6.Z(2131747632, s, s(chat), sb2.toString());
                                    }
                                    if (j7 == j) {
                                        return on6.Z(2131747631, s, s(chat));
                                    }
                                    TLRPC.User X15 = getMessagesController().X1(Long.valueOf(j7));
                                    if (X15 != null) {
                                        return on6.Z(2131747632, s, s(chat), muc.r(X15));
                                    }
                                } else {
                                    if (messageAction3 instanceof TLRPC.TL_messageActionGiftCode) {
                                        return on6.L0(2131753297);
                                    }
                                    if (messageAction3 instanceof TLRPC.TL_messageActionChatJoinedByLink) {
                                        return on6.Z(2131747622, s, s(chat));
                                    }
                                    if (messageAction3 instanceof TLRPC.TL_messageActionChatEditTitle) {
                                        return on6.Z(2131747650, s, messageAction3.title);
                                    }
                                    if ((messageAction3 instanceof TLRPC.TL_messageActionChatEditPhoto) || (messageAction3 instanceof TLRPC.TL_messageActionChatDeletePhoto)) {
                                        return (message8.peer_id.channel_id == 0 || chat.megagroup) ? ug7Var.N4() ? on6.Z(2131747648, s, s(chat)) : on6.Z(2131747649, s, s(chat)) : ug7Var.N4() ? on6.Z(2131752224, s(chat)) : on6.Z(2131752295, s(chat));
                                    }
                                    if (messageAction3 instanceof TLRPC.TL_messageActionChatDeleteUser) {
                                        long j8 = messageAction3.user_id;
                                        if (j8 == j) {
                                            return on6.Z(2131747629, s, s(chat));
                                        }
                                        if (j8 == j5) {
                                            return on6.Z(2131747628, s, s(chat));
                                        }
                                        TLRPC.User X16 = getMessagesController().X1(Long.valueOf(ug7Var.k.action.user_id));
                                        if (X16 != null) {
                                            return on6.Z(2131747630, s, s(chat), muc.r(X16));
                                        }
                                    } else {
                                        if (messageAction3 instanceof TLRPC.TL_messageActionChatCreate) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionChannelCreate) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionChatMigrateTo) {
                                            return on6.Z(2131754595, s(chat));
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionChannelMigrateFrom) {
                                            return on6.Z(2131754595, messageAction3.title);
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionScreenshotTaken) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionGiveawayLaunch) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionGiveawayResults) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionSuggestBirthday) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionPinMessage) {
                                            if (chat == null) {
                                                ug7 ug7Var2 = ug7Var.C;
                                                if (ug7Var2 == null) {
                                                    return on6.Z(2131747693, s);
                                                }
                                                if (ug7Var2.N3()) {
                                                    return on6.Z(2131747696, s);
                                                }
                                                if (ug7Var2.M4()) {
                                                    if (TextUtils.isEmpty(ug7Var2.k.message)) {
                                                        return on6.Z(2131747666, s);
                                                    }
                                                    return on6.Z(2131747672, s, "📹 " + ug7Var2.k.message);
                                                }
                                                if (ug7Var2.v3()) {
                                                    if (TextUtils.isEmpty(ug7Var2.k.message)) {
                                                        return on6.Z(2131747702, s);
                                                    }
                                                    return on6.Z(2131747672, s, "🎬 " + ug7Var2.k.message);
                                                }
                                                if (ug7Var2.U4()) {
                                                    return on6.Z(2131747663, s);
                                                }
                                                if (ug7Var2.l4()) {
                                                    return on6.Z(2131747681, s);
                                                }
                                                if (ug7Var2.x4() || ug7Var2.O2()) {
                                                    String Y12 = ug7Var2.Y1();
                                                    return Y12 != null ? on6.Z(2131747676, s, Y12) : on6.Z(2131747675, s);
                                                }
                                                TLRPC.Message message9 = ug7Var2.k;
                                                TLRPC.MessageMedia messageMedia3 = message9.media;
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                                                    if (TextUtils.isEmpty(message9.message)) {
                                                        return on6.Z(2131747717, s);
                                                    }
                                                    return on6.Z(2131747672, s, "📎 " + ug7Var2.k.message);
                                                }
                                                if ((messageMedia3 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia3 instanceof TLRPC.TL_messageMediaVenue)) {
                                                    return on6.Z(2131747705, s);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaGeoLive) {
                                                    return on6.Z(2131747706, s);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaContact) {
                                                    TLRPC.TL_messageMediaContact tL_messageMediaContact = (TLRPC.TL_messageMediaContact) messageMedia3;
                                                    return on6.Z(2131747720, s, gz2.n(tL_messageMediaContact.first_name, tL_messageMediaContact.last_name));
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaPoll) {
                                                    TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) messageMedia3).poll;
                                                    boolean z6 = poll.quiz;
                                                    TLRPC.TL_textWithEntities tL_textWithEntities = poll.question;
                                                    return z6 ? on6.Z(2131747684, s, tL_textWithEntities.text) : on6.Z(2131747687, s, tL_textWithEntities.text);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                                                    return on6.Z(2131747669, s, ((TLRPC.TL_messageMediaToDo) messageMedia3).todo.title.text);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                                                    if (TextUtils.isEmpty(message9.message)) {
                                                        return on6.Z(2131747690, s);
                                                    }
                                                    return on6.Z(2131747672, s, "🖼 " + ug7Var2.k.message);
                                                }
                                                if (messageMedia3 instanceof TLRPC.TL_messageMediaGame) {
                                                    return on6.Z(2131747711, s);
                                                }
                                                CharSequence charSequence4 = ug7Var2.v;
                                                if (charSequence4 == null || charSequence4.length() <= 0) {
                                                    return on6.Z(2131747693, s);
                                                }
                                                CharSequence charSequence5 = ug7Var2.v;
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
                                                return on6.Z(2131747672, objArr2);
                                            }
                                            if (dg2.T(chat) && !chat.megagroup) {
                                                ug7 ug7Var3 = ug7Var.C;
                                                if (ug7Var3 == null) {
                                                    return on6.Z(2131747694, s(chat));
                                                }
                                                if (ug7Var3.N3()) {
                                                    return on6.Z(2131747697, s(chat));
                                                }
                                                if (ug7Var3.M4()) {
                                                    if (TextUtils.isEmpty(ug7Var3.k.message)) {
                                                        return on6.Z(2131747667, s(chat));
                                                    }
                                                    return on6.Z(2131747673, s(chat), "📹 " + ug7Var3.k.message);
                                                }
                                                if (ug7Var3.v3()) {
                                                    if (TextUtils.isEmpty(ug7Var3.k.message)) {
                                                        return on6.Z(2131747703, s(chat));
                                                    }
                                                    return on6.Z(2131747673, s(chat), "🎬 " + ug7Var3.k.message);
                                                }
                                                if (ug7Var3.U4()) {
                                                    return on6.Z(2131747664, s(chat));
                                                }
                                                if (ug7Var3.l4()) {
                                                    return on6.Z(2131747682, s(chat));
                                                }
                                                if (ug7Var3.x4() || ug7Var3.O2()) {
                                                    String Y13 = ug7Var3.Y1();
                                                    return Y13 != null ? on6.Z(2131747677, s(chat), Y13) : on6.Z(2131747679, s(chat));
                                                }
                                                TLRPC.Message message10 = ug7Var3.k;
                                                TLRPC.MessageMedia messageMedia4 = message10.media;
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaDocument) {
                                                    if (TextUtils.isEmpty(message10.message)) {
                                                        return on6.Z(2131747718, s(chat));
                                                    }
                                                    return on6.Z(2131747673, s(chat), "📎 " + ug7Var3.k.message);
                                                }
                                                if ((messageMedia4 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia4 instanceof TLRPC.TL_messageMediaVenue)) {
                                                    return on6.Z(2131747709, s(chat));
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaGeoLive) {
                                                    return on6.Z(2131747707, s(chat));
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaContact) {
                                                    TLRPC.TL_messageMediaContact tL_messageMediaContact2 = (TLRPC.TL_messageMediaContact) messageMedia4;
                                                    return on6.Z(2131747721, s(chat), gz2.n(tL_messageMediaContact2.first_name, tL_messageMediaContact2.last_name));
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaPoll) {
                                                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia4;
                                                    return tL_messageMediaPoll.poll.quiz ? on6.Z(2131747685, s(chat), tL_messageMediaPoll.poll.question.text) : on6.Z(2131747688, s(chat), tL_messageMediaPoll.poll.question.text);
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaToDo) {
                                                    return on6.Z(2131747670, s(chat), ((TLRPC.TL_messageMediaToDo) messageMedia4).todo.title.text);
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaPhoto) {
                                                    if (TextUtils.isEmpty(message10.message)) {
                                                        return on6.Z(2131747691, s(chat));
                                                    }
                                                    return on6.Z(2131747673, s(chat), "🖼 " + ug7Var3.k.message);
                                                }
                                                if (messageMedia4 instanceof TLRPC.TL_messageMediaGame) {
                                                    return on6.Z(2131747715, s(chat));
                                                }
                                                CharSequence charSequence6 = ug7Var3.v;
                                                if (charSequence6 == null || charSequence6.length() <= 0) {
                                                    return on6.Z(2131747694, s(chat));
                                                }
                                                CharSequence charSequence7 = ug7Var3.v;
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
                                                objArr3[c4] = s(chat);
                                                objArr3[1] = charSequence3;
                                                return on6.Z(2131747673, objArr3);
                                            }
                                            ug7 ug7Var4 = ug7Var.C;
                                            if (ug7Var4 == null) {
                                                return on6.Z(2131747695, s, s(chat));
                                            }
                                            if (ug7Var4.N3()) {
                                                return on6.Z(2131747698, s, s(chat));
                                            }
                                            if (ug7Var4.M4()) {
                                                if (TextUtils.isEmpty(ug7Var4.k.message)) {
                                                    return on6.Z(2131747668, s, s(chat));
                                                }
                                                return on6.Z(2131747674, s, "📹 " + ug7Var4.k.message, s(chat));
                                            }
                                            if (ug7Var4.v3()) {
                                                if (TextUtils.isEmpty(ug7Var4.k.message)) {
                                                    return on6.Z(2131747704, s, s(chat));
                                                }
                                                return on6.Z(2131747674, s, "🎬 " + ug7Var4.k.message, s(chat));
                                            }
                                            if (ug7Var4.U4()) {
                                                return on6.Z(2131747665, s, s(chat));
                                            }
                                            if (ug7Var4.l4()) {
                                                return on6.Z(2131747683, s, s(chat));
                                            }
                                            if (ug7Var4.x4() || ug7Var4.O2()) {
                                                String Y14 = ug7Var4.Y1();
                                                return Y14 != null ? on6.Z(2131747678, s, s(chat), Y14) : on6.Z(2131747680, s, s(chat));
                                            }
                                            TLRPC.Message message11 = ug7Var4.k;
                                            TLRPC.MessageMedia messageMedia5 = message11.media;
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaDocument) {
                                                if (TextUtils.isEmpty(message11.message)) {
                                                    return on6.Z(2131747719, s, s(chat));
                                                }
                                                return on6.Z(2131747674, s, "📎 " + ug7Var4.k.message, s(chat));
                                            }
                                            if ((messageMedia5 instanceof TLRPC.TL_messageMediaGeo) || (messageMedia5 instanceof TLRPC.TL_messageMediaVenue)) {
                                                return on6.Z(2131747710, s, s(chat));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaGeoLive) {
                                                return on6.Z(2131747708, s, s(chat));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaContact) {
                                                TLRPC.TL_messageMediaContact tL_messageMediaContact3 = (TLRPC.TL_messageMediaContact) messageMedia5;
                                                return on6.Z(2131747722, s, s(chat), gz2.n(tL_messageMediaContact3.first_name, tL_messageMediaContact3.last_name));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaPoll) {
                                                TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia5;
                                                return tL_messageMediaPoll2.poll.quiz ? on6.Z(2131747686, s, s(chat), tL_messageMediaPoll2.poll.question.text) : on6.Z(2131747689, s, s(chat), tL_messageMediaPoll2.poll.question.text);
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaToDo) {
                                                return on6.Z(2131747671, s, s(chat), ((TLRPC.TL_messageMediaToDo) messageMedia5).todo.title.text);
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaPhoto) {
                                                if (TextUtils.isEmpty(message11.message)) {
                                                    return on6.Z(2131747692, s, s(chat));
                                                }
                                                return on6.Z(2131747674, s, "🖼 " + ug7Var4.k.message, s(chat));
                                            }
                                            if (messageMedia5 instanceof TLRPC.TL_messageMediaGame) {
                                                return on6.Z(2131747716, s, s(chat));
                                            }
                                            CharSequence charSequence8 = ug7Var4.v;
                                            if (charSequence8 == null || charSequence8.length() <= 0) {
                                                return on6.Z(2131747695, s, s(chat));
                                            }
                                            CharSequence charSequence9 = ug7Var4.v;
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
                                            String s3 = s(chat);
                                            Object[] objArr4 = new Object[3];
                                            objArr4[c3] = s;
                                            objArr4[1] = charSequence2;
                                            objArr4[2] = s3;
                                            return on6.Z(2131747674, objArr4);
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionSetChatTheme) {
                                            String f = vbc.f(((TLRPC.TL_messageActionSetChatTheme) messageAction3).theme);
                                            return TextUtils.isEmpty(f) ? j2 == j ? on6.Z(2131752160, new Object[0]) : on6.Z(2131752161, s, f) : j2 == j ? on6.Z(2131752163, f) : on6.Z(2131752164, s, f);
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionChatJoinedByRequest) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionPrizeStars) {
                                            TLRPC.TL_messageActionPrizeStars tL_messageActionPrizeStars = (TLRPC.TL_messageActionPrizeStars) messageAction3;
                                            long n = gl3.n(tL_messageActionPrizeStars.boost_peer);
                                            if (n >= 0) {
                                                s2 = muc.l(getMessagesController().X1(Long.valueOf(n)));
                                            } else {
                                                TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(-n));
                                                s2 = M03 != null ? s(M03) : "";
                                            }
                                            return on6.J((int) tL_messageActionPrizeStars.stars, "BoostingReceivedStars", s2);
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionPaymentRefunded) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionTodoCompletions) {
                                            return ug7Var.v.toString();
                                        }
                                        if (messageAction3 instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                                            return ug7Var.v.toString();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z2 = false;
                    zArr[z2 ? 1 : 0] = z2;
                    return on6.L0(2131748285);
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
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v47 org.telegram.tgnet.TLRPC$Chat, still in use, count: 2, list:
          (r5v47 org.telegram.tgnet.TLRPC$Chat) from 0x018b: IF  (r5v47 org.telegram.tgnet.TLRPC$Chat) == (null org.telegram.tgnet.TLRPC$Chat)  -> B:964:0x1077 A[HIDDEN] (LINE:396)
          (r5v47 org.telegram.tgnet.TLRPC$Chat) from 0x0191: PHI (r5v2 org.telegram.tgnet.TLRPC$Chat) = (r5v1 org.telegram.tgnet.TLRPC$Chat), (r5v47 org.telegram.tgnet.TLRPC$Chat) binds: [B:963:0x018f, B:74:0x018b] A[DONT_GENERATE, DONT_INLINE]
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
    public final java.lang.String r(ug7 r30, boolean[] r31) {
        /*
            Method dump skipped, instructions count: 6082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t38.r(ug7, boolean[]):java.lang.String");
    }

    public final String s(TLRPC.Chat chat) {
        if (chat == null) {
            return null;
        }
        return chat.monoforum ? lw4.i(this.currentAccount, chat, false) : chat.title;
    }

    public final int t() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (ztc.h(i2).o() && (hwa.M0 || ztc.w0 == i2)) {
                t38 n = n(i2);
                if (n.V) {
                    boolean z = n.X;
                    boolean z2 = n.W;
                    if (z) {
                        if (z2) {
                            try {
                                ArrayList arrayList = new ArrayList(ep7.s1(i2).y);
                                int size = arrayList.size();
                                for (int i3 = 0; i3 < size; i3++) {
                                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i3);
                                    if (dialog != null && gl3.y(dialog.id)) {
                                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-dialog.id));
                                        if (!dg2.r0(M0)) {
                                            if (dg2.Y(M0)) {
                                            }
                                        }
                                    }
                                    if (dialog != null) {
                                        i += ep7.s1(i2).V0(dialog);
                                    }
                                }
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                        } else {
                            i += n.M;
                        }
                    } else if (z2) {
                        try {
                            int size2 = ep7.s1(i2).y.size();
                            for (int i4 = 0; i4 < size2; i4++) {
                                TLRPC.Dialog dialog2 = (TLRPC.Dialog) ep7.s1(i2).y.get(i4);
                                if (gl3.y(dialog2.id)) {
                                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-dialog2.id));
                                    if (!dg2.r0(M02)) {
                                        if (dg2.Y(M02)) {
                                        }
                                    }
                                }
                                if (ep7.s1(i2).V0(dialog2) != 0) {
                                    i++;
                                }
                            }
                        } catch (Exception e2) {
                            pj4.g(e2, false);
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
            ug7 ug7Var = (ug7) arrayList.get(i);
            long B0 = ug7.B0(ug7Var.k);
            if (!ug7Var.I) {
                TLRPC.Message message = ug7Var.k;
                if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !gl3.B(B0) && ((ug7Var.k.peer_id.channel_id == 0 || ug7Var.E4()) && B0 != 489000 && B0 != 489001)) {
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
        } else if (!gl3.y(j)) {
            i = 1;
        } else if (bool == null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
            if (dg2.T(M0)) {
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
            pj4.g(e, true);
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
                    String id = tr7.e(notificationChannels.get(i)).getId();
                    if (id.startsWith(str)) {
                        try {
                            q0.deleteNotificationChannel(id);
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                        }
                        if (g31.a) {
                            pj4.b("delete channel cleanup " + id);
                        }
                    }
                }
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
    }
}
