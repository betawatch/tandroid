// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lq9 implements qta {
    public static final int g;
    public static final fp9 h;
    public final eud a;
    public final gr4 b;
    public final rt c;
    public final nq9 d;
    public final nta e;
    public final ex7 f;

    static {
        int i = qy3.d;
        g = (int) qy3.d(eqg.c(24, uy3.f), uy3.d);
        h = new fp9("com/google/firebase/sessions//");
    }

    public lq9(eud eudVar, gr4 gr4Var, rt rtVar, nq9 nq9Var, nta ntaVar) {
        eudVar.getClass();
        gr4Var.getClass();
        rtVar.getClass();
        nq9Var.getClass();
        ntaVar.getClass();
        this.a = eudVar;
        this.b = gr4Var;
        this.c = rtVar;
        this.d = nq9Var;
        this.e = ntaVar;
        this.f = new ex7();
    }

    public static String e(String str) {
        fp9 fp9Var = h;
        fp9Var.getClass();
        String replaceAll = fp9Var.a.matcher(str).replaceAll("");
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
    @Override // qta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(o13 o13Var) {
        kq9 kq9Var;
        int i;
        nta ntaVar;
        ex7 ex7Var;
        ex7 ex7Var2;
        ex7 ex7Var3;
        String str;
        if (o13Var instanceof kq9) {
            kq9Var = (kq9) o13Var;
            int i2 = kq9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kq9Var.d = i2 - TLObject.FLAG_31;
                Object obj = kq9Var.b;
                i = kq9Var.d;
                ntaVar = this.e;
                fce fceVar = fce.a;
                o13 o13Var2 = null;
                k23 k23Var = k23.a;
                if (i != 0) {
                    c4h.b(obj);
                    ex7Var = this.f;
                    if (!ex7Var.c() && !ntaVar.b()) {
                        return fceVar;
                    }
                    kq9Var.a = ex7Var;
                    kq9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ex7Var3 = kq9Var.a;
                            try {
                                c4h.b(obj);
                                str = ((t26) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    ex7Var3.f(null);
                                    return fceVar;
                                }
                                gd8 gd8Var = new gd8("X-Crashlytics-Installation-ID", str);
                                gd8 gd8Var2 = new gd8("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                gd8 gd8Var3 = new gd8("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                gd8 gd8Var4 = new gd8("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = zx6.c(gd8Var, gd8Var2, gd8Var3, gd8Var4, new gd8("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                nq9 nq9Var = this.d;
                                gl1 gl1Var = new gl1(this, o13Var2, (byte) 7);
                                rc3 rc3Var = new rc3(2, null, (byte) 1);
                                kq9Var.a = ex7Var3;
                                kq9Var.d = 3;
                                Object c2 = z0g.c(nq9Var.b, new mq9(nq9Var, c, gl1Var, rc3Var, null), kq9Var);
                                if (c2 != k23Var) {
                                    c2 = fceVar;
                                }
                                if (c2 != k23Var) {
                                    ex7Var2 = ex7Var3;
                                    ex7Var2.f(null);
                                    return fceVar;
                                }
                                return k23Var;
                            } catch (Throwable th) {
                                th = th;
                                ex7Var2 = ex7Var3;
                            }
                        } else {
                            if (i != 3) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ex7Var2 = kq9Var.a;
                            try {
                                c4h.b(obj);
                                ex7Var2.f(null);
                                return fceVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        ex7Var2.f(null);
                        throw th;
                    }
                    ex7 ex7Var4 = kq9Var.a;
                    c4h.b(obj);
                    ex7Var = ex7Var4;
                }
                if (ntaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    ex7Var.f(null);
                    return fceVar;
                }
                hoh hohVar = t26.c;
                gr4 gr4Var = this.b;
                kq9Var.a = ex7Var;
                kq9Var.d = 2;
                Object g2 = hohVar.g(gr4Var, kq9Var);
                if (g2 != k23Var) {
                    ex7Var3 = ex7Var;
                    obj = g2;
                    str = ((t26) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return k23Var;
            }
        }
        kq9Var = new kq9(this, (p13) o13Var);
        Object obj2 = kq9Var.b;
        i = kq9Var.d;
        ntaVar = this.e;
        fce fceVar2 = fce.a;
        o13 o13Var22 = null;
        k23 k23Var2 = k23.a;
        if (i != 0) {
        }
        if (ntaVar.b()) {
        }
    }

    @Override // qta
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // qta
    public final qy3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = qy3.d;
        return new qy3(eqg.c(num.intValue(), uy3.d));
    }

    @Override // qta
    public final Double d() {
        return this.e.a().b;
    }
}
