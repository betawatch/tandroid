// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sc9 implements tea {
    public static final int g;
    public static final mb9 h;
    public final uub a;
    public final xj4 b;
    public final ss c;
    public final uc9 d;
    public final qea e;
    public final cm7 f;

    static {
        int i = kt3.d;
        g = (int) kt3.d(wme.c(24, ot3.f), ot3.d);
        h = new mb9("com/google/firebase/sessions//");
    }

    public sc9(uub uubVar, xj4 xj4Var, ss ssVar, uc9 uc9Var, qea qeaVar) {
        uubVar.getClass();
        xj4Var.getClass();
        ssVar.getClass();
        uc9Var.getClass();
        qeaVar.getClass();
        this.a = uubVar;
        this.b = xj4Var;
        this.c = ssVar;
        this.d = uc9Var;
        this.e = qeaVar;
        this.f = new cm7();
    }

    public static String e(String str) {
        mb9 mb9Var = h;
        mb9Var.getClass();
        String replaceAll = mb9Var.a.matcher(str).replaceAll("");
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
    @Override // tea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fy2 fy2Var) {
        rc9 rc9Var;
        int i;
        qea qeaVar;
        cm7 cm7Var;
        cm7 cm7Var2;
        cm7 cm7Var3;
        String str;
        if (fy2Var instanceof rc9) {
            rc9Var = (rc9) fy2Var;
            int i2 = rc9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rc9Var.d = i2 - TLObject.FLAG_31;
                Object obj = rc9Var.b;
                i = rc9Var.d;
                qeaVar = this.e;
                icc iccVar = icc.a;
                fy2 fy2Var2 = null;
                bz2 bz2Var = bz2.a;
                if (i != 0) {
                    w0f.b(obj);
                    cm7Var = this.f;
                    if (!cm7Var.c() && !qeaVar.b()) {
                        return iccVar;
                    }
                    rc9Var.a = cm7Var;
                    rc9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            cm7Var3 = rc9Var.a;
                            try {
                                w0f.b(obj);
                                str = ((is5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    cm7Var3.f(null);
                                    return iccVar;
                                }
                                a08 a08Var = new a08("X-Crashlytics-Installation-ID", str);
                                a08 a08Var2 = new a08("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                a08 a08Var3 = new a08("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                a08 a08Var4 = new a08("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = um6.c(a08Var, a08Var2, a08Var3, a08Var4, new a08("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                uc9 uc9Var = this.d;
                                ij1 ij1Var = new ij1(this, fy2Var2, (byte) 7);
                                d93 d93Var = new d93(2, null, (byte) 1);
                                rc9Var.a = cm7Var3;
                                rc9Var.d = 3;
                                Object c2 = vxd.c(uc9Var.b, new tc9(uc9Var, c, ij1Var, d93Var, null), rc9Var);
                                if (c2 != bz2Var) {
                                    c2 = iccVar;
                                }
                                if (c2 != bz2Var) {
                                    cm7Var2 = cm7Var3;
                                    cm7Var2.f(null);
                                    return iccVar;
                                }
                                return bz2Var;
                            } catch (Throwable th) {
                                th = th;
                                cm7Var2 = cm7Var3;
                            }
                        } else {
                            if (i != 3) {
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            cm7Var2 = rc9Var.a;
                            try {
                                w0f.b(obj);
                                cm7Var2.f(null);
                                return iccVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        cm7Var2.f(null);
                        throw th;
                    }
                    cm7 cm7Var4 = rc9Var.a;
                    w0f.b(obj);
                    cm7Var = cm7Var4;
                }
                if (qeaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    cm7Var.f(null);
                    return iccVar;
                }
                bnf bnfVar = is5.c;
                xj4 xj4Var = this.b;
                rc9Var.a = cm7Var;
                rc9Var.d = 2;
                Object A = bnfVar.A(xj4Var, rc9Var);
                if (A != bz2Var) {
                    cm7Var3 = cm7Var;
                    obj = A;
                    str = ((is5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return bz2Var;
            }
        }
        rc9Var = new rc9(this, (gy2) fy2Var);
        Object obj2 = rc9Var.b;
        i = rc9Var.d;
        qeaVar = this.e;
        icc iccVar2 = icc.a;
        fy2 fy2Var22 = null;
        bz2 bz2Var2 = bz2.a;
        if (i != 0) {
        }
        if (qeaVar.b()) {
        }
    }

    @Override // tea
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // tea
    public final kt3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = kt3.d;
        return new kt3(wme.c(num.intValue(), ot3.d));
    }

    @Override // tea
    public final Double d() {
        return this.e.a().b;
    }
}
