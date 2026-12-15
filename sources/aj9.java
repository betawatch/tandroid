// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class aj9 implements hla {
    public static final int g;
    public static final uh9 h;
    public final b2c a;
    public final sm4 b;
    public final rs c;
    public final cj9 d;
    public final ela e;
    public final kq7 f;

    static {
        int i = cv3.d;
        g = (int) cv3.d(cve.c(24, gv3.f), gv3.d);
        h = new uh9("com/google/firebase/sessions//");
    }

    public aj9(b2c b2cVar, sm4 sm4Var, rs rsVar, cj9 cj9Var, ela elaVar) {
        b2cVar.getClass();
        sm4Var.getClass();
        rsVar.getClass();
        cj9Var.getClass();
        elaVar.getClass();
        this.a = b2cVar;
        this.b = sm4Var;
        this.c = rsVar;
        this.d = cj9Var;
        this.e = elaVar;
        this.f = new kq7();
    }

    public static String e(String str) {
        uh9 uh9Var = h;
        uh9Var.getClass();
        String replaceAll = uh9Var.a.matcher(str).replaceAll("");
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
    @Override // hla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(qz2 qz2Var) {
        zi9 zi9Var;
        int i;
        ela elaVar;
        kq7 kq7Var;
        kq7 kq7Var2;
        kq7 kq7Var3;
        String str;
        if (qz2Var instanceof zi9) {
            zi9Var = (zi9) qz2Var;
            int i2 = zi9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zi9Var.d = i2 - TLObject.FLAG_31;
                Object obj = zi9Var.b;
                i = zi9Var.d;
                elaVar = this.e;
                ojc ojcVar = ojc.a;
                qz2 qz2Var2 = null;
                m03 m03Var = m03.a;
                if (i != 0) {
                    c9f.b(obj);
                    kq7Var = this.f;
                    if (!kq7Var.c() && !elaVar.b()) {
                        return ojcVar;
                    }
                    zi9Var.a = kq7Var;
                    zi9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            kq7Var3 = zi9Var.a;
                            try {
                                c9f.b(obj);
                                str = ((xw5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    kq7Var3.f(null);
                                    return ojcVar;
                                }
                                g68 g68Var = new g68("X-Crashlytics-Installation-ID", str);
                                g68 g68Var2 = new g68("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                g68 g68Var3 = new g68("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                g68 g68Var4 = new g68("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = or6.c(g68Var, g68Var2, g68Var3, g68Var4, new g68("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                cj9 cj9Var = this.d;
                                uj1 uj1Var = new uj1(this, qz2Var2, (byte) 7);
                                qa3 qa3Var = new qa3(2, null, (byte) 1);
                                zi9Var.a = kq7Var3;
                                zi9Var.d = 3;
                                Object c2 = u5e.c(cj9Var.b, new bj9(cj9Var, c, uj1Var, qa3Var, null), zi9Var);
                                if (c2 != m03Var) {
                                    c2 = ojcVar;
                                }
                                if (c2 != m03Var) {
                                    kq7Var2 = kq7Var3;
                                    kq7Var2.f(null);
                                    return ojcVar;
                                }
                                return m03Var;
                            } catch (Throwable th) {
                                th = th;
                                kq7Var2 = kq7Var3;
                            }
                        } else {
                            if (i != 3) {
                                trb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kq7Var2 = zi9Var.a;
                            try {
                                c9f.b(obj);
                                kq7Var2.f(null);
                                return ojcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        kq7Var2.f(null);
                        throw th;
                    }
                    kq7 kq7Var4 = zi9Var.a;
                    c9f.b(obj);
                    kq7Var = kq7Var4;
                }
                if (elaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    kq7Var.f(null);
                    return ojcVar;
                }
                uuf uufVar = xw5.c;
                sm4 sm4Var = this.b;
                zi9Var.a = kq7Var;
                zi9Var.d = 2;
                Object B = uufVar.B(sm4Var, zi9Var);
                if (B != m03Var) {
                    kq7Var3 = kq7Var;
                    obj = B;
                    str = ((xw5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return m03Var;
            }
        }
        zi9Var = new zi9(this, (rz2) qz2Var);
        Object obj2 = zi9Var.b;
        i = zi9Var.d;
        elaVar = this.e;
        ojc ojcVar2 = ojc.a;
        qz2 qz2Var22 = null;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        if (elaVar.b()) {
        }
    }

    @Override // hla
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // hla
    public final cv3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = cv3.d;
        return new cv3(cve.c(num.intValue(), gv3.d));
    }

    @Override // hla
    public final Double d() {
        return this.e.a().b;
    }
}
