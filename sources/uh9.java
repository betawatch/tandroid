// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uh9 implements tja {
    public static final int g;
    public static final og9 h;
    public final b0c a;
    public final bm4 b;
    public final qs c;
    public final wh9 d;
    public final qja e;
    public final kp7 f;

    static {
        int i = lu3.d;
        g = (int) lu3.d(rse.c(24, pu3.f), pu3.d);
        h = new og9("com/google/firebase/sessions//");
    }

    public uh9(b0c b0cVar, bm4 bm4Var, qs qsVar, wh9 wh9Var, qja qjaVar) {
        b0cVar.getClass();
        bm4Var.getClass();
        qsVar.getClass();
        wh9Var.getClass();
        qjaVar.getClass();
        this.a = b0cVar;
        this.b = bm4Var;
        this.c = qsVar;
        this.d = wh9Var;
        this.e = qjaVar;
        this.f = new kp7();
    }

    public static String e(String str) {
        og9 og9Var = h;
        og9Var.getClass();
        String replaceAll = og9Var.a.matcher(str).replaceAll("");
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
    @Override // tja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dz2 dz2Var) {
        th9 th9Var;
        int i;
        qja qjaVar;
        kp7 kp7Var;
        kp7 kp7Var2;
        kp7 kp7Var3;
        String str;
        if (dz2Var instanceof th9) {
            th9Var = (th9) dz2Var;
            int i2 = th9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                th9Var.d = i2 - TLObject.FLAG_31;
                Object obj = th9Var.b;
                i = th9Var.d;
                qjaVar = this.e;
                mhc mhcVar = mhc.a;
                dz2 dz2Var2 = null;
                zz2 zz2Var = zz2.a;
                if (i != 0) {
                    w6f.b(obj);
                    kp7Var = this.f;
                    if (!kp7Var.c() && !qjaVar.b()) {
                        return mhcVar;
                    }
                    th9Var.a = kp7Var;
                    th9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            kp7Var3 = th9Var.a;
                            try {
                                w6f.b(obj);
                                str = ((zv5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    kp7Var3.f(null);
                                    return mhcVar;
                                }
                                b58 b58Var = new b58("X-Crashlytics-Installation-ID", str);
                                b58 b58Var2 = new b58("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                b58 b58Var3 = new b58("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                b58 b58Var4 = new b58("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = rq6.c(b58Var, b58Var2, b58Var3, b58Var4, new b58("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                wh9 wh9Var = this.d;
                                rj1 rj1Var = new rj1(this, dz2Var2, (byte) 7);
                                ca3 ca3Var = new ca3(2, null, (byte) 1);
                                th9Var.a = kp7Var3;
                                th9Var.d = 3;
                                Object c2 = q3e.c(wh9Var.b, new vh9(wh9Var, c, rj1Var, ca3Var, null), th9Var);
                                if (c2 != zz2Var) {
                                    c2 = mhcVar;
                                }
                                if (c2 != zz2Var) {
                                    kp7Var2 = kp7Var3;
                                    kp7Var2.f(null);
                                    return mhcVar;
                                }
                                return zz2Var;
                            } catch (Throwable th) {
                                th = th;
                                kp7Var2 = kp7Var3;
                            }
                        } else {
                            if (i != 3) {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kp7Var2 = th9Var.a;
                            try {
                                w6f.b(obj);
                                kp7Var2.f(null);
                                return mhcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        kp7Var2.f(null);
                        throw th;
                    }
                    kp7 kp7Var4 = th9Var.a;
                    w6f.b(obj);
                    kp7Var = kp7Var4;
                }
                if (qjaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    kp7Var.f(null);
                    return mhcVar;
                }
                psf psfVar = zv5.c;
                bm4 bm4Var = this.b;
                th9Var.a = kp7Var;
                th9Var.d = 2;
                Object C = psfVar.C(bm4Var, th9Var);
                if (C != zz2Var) {
                    kp7Var3 = kp7Var;
                    obj = C;
                    str = ((zv5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return zz2Var;
            }
        }
        th9Var = new th9(this, (ez2) dz2Var);
        Object obj2 = th9Var.b;
        i = th9Var.d;
        qjaVar = this.e;
        mhc mhcVar2 = mhc.a;
        dz2 dz2Var22 = null;
        zz2 zz2Var2 = zz2.a;
        if (i != 0) {
        }
        if (qjaVar.b()) {
        }
    }

    @Override // tja
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // tja
    public final lu3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = lu3.d;
        return new lu3(rse.c(num.intValue(), pu3.d));
    }

    @Override // tja
    public final Double d() {
        return this.e.a().b;
    }
}
