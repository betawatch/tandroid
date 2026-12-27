// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kr9 implements qua {
    public static final int g;
    public static final eq9 h;
    public final rvd a;
    public final hr4 b;
    public final rt c;
    public final mr9 d;
    public final nua e;
    public final sx7 f;

    static {
        int i = ry3.d;
        g = (int) ry3.d(srg.c(24, vy3.f), vy3.d);
        h = new eq9("com/google/firebase/sessions//");
    }

    public kr9(rvd rvdVar, hr4 hr4Var, rt rtVar, mr9 mr9Var, nua nuaVar) {
        rvdVar.getClass();
        hr4Var.getClass();
        rtVar.getClass();
        mr9Var.getClass();
        nuaVar.getClass();
        this.a = rvdVar;
        this.b = hr4Var;
        this.c = rtVar;
        this.d = mr9Var;
        this.e = nuaVar;
        this.f = new sx7();
    }

    public static String e(String str) {
        eq9 eq9Var = h;
        eq9Var.getClass();
        String replaceAll = eq9Var.a.matcher(str).replaceAll("");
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
    @Override // qua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(p13 p13Var) {
        jr9 jr9Var;
        int i;
        nua nuaVar;
        sx7 sx7Var;
        sx7 sx7Var2;
        sx7 sx7Var3;
        String str;
        if (p13Var instanceof jr9) {
            jr9Var = (jr9) p13Var;
            int i2 = jr9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jr9Var.d = i2 - TLObject.FLAG_31;
                Object obj = jr9Var.b;
                i = jr9Var.d;
                nuaVar = this.e;
                rde rdeVar = rde.a;
                p13 p13Var2 = null;
                l23 l23Var = l23.a;
                if (i != 0) {
                    q5h.b(obj);
                    sx7Var = this.f;
                    if (!sx7Var.c() && !nuaVar.b()) {
                        return rdeVar;
                    }
                    jr9Var.a = sx7Var;
                    jr9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            sx7Var3 = jr9Var.a;
                            try {
                                q5h.b(obj);
                                str = ((v26) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    sx7Var3.f(null);
                                    return rdeVar;
                                }
                                ge8 ge8Var = new ge8("X-Crashlytics-Installation-ID", str);
                                ge8 ge8Var2 = new ge8("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                ge8 ge8Var3 = new ge8("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                ge8 ge8Var4 = new ge8("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = ny6.c(ge8Var, ge8Var2, ge8Var3, ge8Var4, new ge8("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                mr9 mr9Var = this.d;
                                hl1 hl1Var = new hl1(this, p13Var2, (byte) 7);
                                sc3 sc3Var = new sc3(2, null, (byte) 1);
                                jr9Var.a = sx7Var3;
                                jr9Var.d = 3;
                                Object c2 = i2g.c(mr9Var.b, new lr9(mr9Var, c, hl1Var, sc3Var, null), jr9Var);
                                if (c2 != l23Var) {
                                    c2 = rdeVar;
                                }
                                if (c2 != l23Var) {
                                    sx7Var2 = sx7Var3;
                                    sx7Var2.f(null);
                                    return rdeVar;
                                }
                                return l23Var;
                            } catch (Throwable th) {
                                th = th;
                                sx7Var2 = sx7Var3;
                            }
                        } else {
                            if (i != 3) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            sx7Var2 = jr9Var.a;
                            try {
                                q5h.b(obj);
                                sx7Var2.f(null);
                                return rdeVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        sx7Var2.f(null);
                        throw th;
                    }
                    sx7 sx7Var4 = jr9Var.a;
                    q5h.b(obj);
                    sx7Var = sx7Var4;
                }
                if (nuaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    sx7Var.f(null);
                    return rdeVar;
                }
                wph wphVar = v26.c;
                hr4 hr4Var = this.b;
                jr9Var.a = sx7Var;
                jr9Var.d = 2;
                Object g2 = wphVar.g(hr4Var, jr9Var);
                if (g2 != l23Var) {
                    sx7Var3 = sx7Var;
                    obj = g2;
                    str = ((v26) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return l23Var;
            }
        }
        jr9Var = new jr9(this, (q13) p13Var);
        Object obj2 = jr9Var.b;
        i = jr9Var.d;
        nuaVar = this.e;
        rde rdeVar2 = rde.a;
        p13 p13Var22 = null;
        l23 l23Var2 = l23.a;
        if (i != 0) {
        }
        if (nuaVar.b()) {
        }
    }

    @Override // qua
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // qua
    public final ry3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = ry3.d;
        return new ry3(srg.c(num.intValue(), vy3.d));
    }

    @Override // qua
    public final Double d() {
        return this.e.a().b;
    }
}
