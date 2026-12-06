// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ah9 implements fja {
    public static final int g;
    public static final tf9 h;
    public final mzb a;
    public final xl4 b;
    public final ks c;
    public final ch9 d;
    public final cja e;
    public final qo7 f;

    static {
        int i = ju3.d;
        g = (int) ju3.d(gse.c(24, nu3.f), nu3.d);
        h = new tf9("com/google/firebase/sessions//");
    }

    public ah9(mzb mzbVar, xl4 xl4Var, ks ksVar, ch9 ch9Var, cja cjaVar) {
        mzbVar.getClass();
        xl4Var.getClass();
        ksVar.getClass();
        ch9Var.getClass();
        cjaVar.getClass();
        this.a = mzbVar;
        this.b = xl4Var;
        this.c = ksVar;
        this.d = ch9Var;
        this.e = cjaVar;
        this.f = new qo7();
    }

    public static String e(String str) {
        tf9 tf9Var = h;
        tf9Var.getClass();
        String replaceAll = tf9Var.a.matcher(str).replaceAll("");
        replaceAll.getClass();
        return replaceAll;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|(1:(3:(1:(5:11|12|13|14|15)(2:21|22))(5:23|24|25|26|(3:28|29|30)(4:31|(1:33)|(3:36|14|15)|35))|19|20)(1:39))(2:51|(1:56)(1:55))|40|41|(3:43|44|45)(3:46|(3:48|26|(0)(0))|35)))|58|6|(0)(0)|40|41|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0144, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0145, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x006d, code lost:
    
        if (r1.d(r2) != r11) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:25:0x0048, B:26:0x0091, B:28:0x009d, B:31:0x00a6), top: B:24:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6 A[Catch: all -> 0x0142, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:25:0x0048, B:26:0x0091, B:28:0x009d, B:31:0x00a6), top: B:24:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075 A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #1 {all -> 0x0144, blocks: (B:41:0x006f, B:43:0x0075, B:46:0x007e), top: B:40:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e A[Catch: all -> 0x0144, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0144, blocks: (B:41:0x006f, B:43:0x0075, B:46:0x007e), top: B:40:0x006f }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    @Override // fja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bz2 bz2Var) {
        zg9 zg9Var;
        int i;
        cja cjaVar;
        qo7 qo7Var;
        qo7 qo7Var2;
        qo7 qo7Var3;
        String str;
        if (bz2Var instanceof zg9) {
            zg9Var = (zg9) bz2Var;
            int i2 = zg9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zg9Var.d = i2 - TLObject.FLAG_31;
                Object obj = zg9Var.b;
                i = zg9Var.d;
                cjaVar = this.e;
                chc chcVar = chc.a;
                bz2 bz2Var2 = null;
                xz2 xz2Var = xz2.a;
                if (i != 0) {
                    i6f.b(obj);
                    qo7Var = this.f;
                    if (!qo7Var.c() && !cjaVar.b()) {
                        return chcVar;
                    }
                    zg9Var.a = qo7Var;
                    zg9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            qo7Var3 = zg9Var.a;
                            try {
                                i6f.b(obj);
                                str = ((wu5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    qo7Var3.f(null);
                                    return chcVar;
                                }
                                e48 e48Var = new e48("X-Crashlytics-Installation-ID", str);
                                e48 e48Var2 = new e48("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                e48 e48Var3 = new e48("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                e48 e48Var4 = new e48("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = lp6.c(e48Var, e48Var2, e48Var3, e48Var4, new e48("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                ch9 ch9Var = this.d;
                                pj1 pj1Var = new pj1(this, bz2Var2, (byte) 7);
                                z93 z93Var = new z93(2, null, (byte) 1);
                                zg9Var.a = qo7Var3;
                                zg9Var.d = 3;
                                Object c2 = e3e.c(ch9Var.b, new bh9(ch9Var, c, pj1Var, z93Var, null), zg9Var);
                                if (c2 != xz2Var) {
                                    c2 = chcVar;
                                }
                                if (c2 != xz2Var) {
                                    qo7Var2 = qo7Var3;
                                    qo7Var2.f(null);
                                    return chcVar;
                                }
                                return xz2Var;
                            } catch (Throwable th) {
                                th = th;
                                qo7Var2 = qo7Var3;
                            }
                        } else {
                            if (i != 3) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qo7Var2 = zg9Var.a;
                            try {
                                i6f.b(obj);
                                qo7Var2.f(null);
                                return chcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        qo7Var2.f(null);
                        throw th;
                    }
                    qo7 qo7Var4 = zg9Var.a;
                    i6f.b(obj);
                    qo7Var = qo7Var4;
                }
                if (cjaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    qo7Var.f(null);
                    return chcVar;
                }
                esf esfVar = wu5.c;
                xl4 xl4Var = this.b;
                zg9Var.a = qo7Var;
                zg9Var.d = 2;
                Object C = esfVar.C(xl4Var, zg9Var);
                if (C != xz2Var) {
                    qo7Var3 = qo7Var;
                    obj = C;
                    str = ((wu5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return xz2Var;
            }
        }
        zg9Var = new zg9(this, (cz2) bz2Var);
        Object obj2 = zg9Var.b;
        i = zg9Var.d;
        cjaVar = this.e;
        chc chcVar2 = chc.a;
        bz2 bz2Var22 = null;
        xz2 xz2Var2 = xz2.a;
        if (i != 0) {
        }
        if (cjaVar.b()) {
        }
    }

    @Override // fja
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // fja
    public final ju3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = ju3.d;
        return new ju3(gse.c(num.intValue(), nu3.d));
    }

    @Override // fja
    public final Double d() {
        return this.e.a().b;
    }
}
