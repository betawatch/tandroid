// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class di9 implements aka {
    public static final int g;
    public static final xg9 h;
    public final g0c a;
    public final bm4 b;
    public final qs c;
    public final fi9 d;
    public final xja e;
    public final xp7 f;

    static {
        int i = nu3.d;
        g = (int) nu3.d(zse.c(24, ru3.f), ru3.d);
        h = new xg9("com/google/firebase/sessions//");
    }

    public di9(g0c g0cVar, bm4 bm4Var, qs qsVar, fi9 fi9Var, xja xjaVar) {
        g0cVar.getClass();
        bm4Var.getClass();
        qsVar.getClass();
        fi9Var.getClass();
        xjaVar.getClass();
        this.a = g0cVar;
        this.b = bm4Var;
        this.c = qsVar;
        this.d = fi9Var;
        this.e = xjaVar;
        this.f = new xp7();
    }

    public static String e(String str) {
        xg9 xg9Var = h;
        xg9Var.getClass();
        String replaceAll = xg9Var.a.matcher(str).replaceAll("");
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
    @Override // aka
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(gz2 gz2Var) {
        ci9 ci9Var;
        int i;
        xja xjaVar;
        xp7 xp7Var;
        xp7 xp7Var2;
        xp7 xp7Var3;
        String str;
        if (gz2Var instanceof ci9) {
            ci9Var = (ci9) gz2Var;
            int i2 = ci9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ci9Var.d = i2 - TLObject.FLAG_31;
                Object obj = ci9Var.b;
                i = ci9Var.d;
                xjaVar = this.e;
                whc whcVar = whc.a;
                gz2 gz2Var2 = null;
                c03 c03Var = c03.a;
                if (i != 0) {
                    f7f.b(obj);
                    xp7Var = this.f;
                    if (!xp7Var.c() && !xjaVar.b()) {
                        return whcVar;
                    }
                    ci9Var.a = xp7Var;
                    ci9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            xp7Var3 = ci9Var.a;
                            try {
                                f7f.b(obj);
                                str = ((aw5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    xp7Var3.f(null);
                                    return whcVar;
                                }
                                m58 m58Var = new m58("X-Crashlytics-Installation-ID", str);
                                m58 m58Var2 = new m58("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                m58 m58Var3 = new m58("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                m58 m58Var4 = new m58("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = sq6.c(m58Var, m58Var2, m58Var3, m58Var4, new m58("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                fi9 fi9Var = this.d;
                                tj1 tj1Var = new tj1(this, gz2Var2, (byte) 7);
                                ea3 ea3Var = new ea3(2, null, (byte) 1);
                                ci9Var.a = xp7Var3;
                                ci9Var.d = 3;
                                Object c2 = x3e.c(fi9Var.b, new ei9(fi9Var, c, tj1Var, ea3Var, null), ci9Var);
                                if (c2 != c03Var) {
                                    c2 = whcVar;
                                }
                                if (c2 != c03Var) {
                                    xp7Var2 = xp7Var3;
                                    xp7Var2.f(null);
                                    return whcVar;
                                }
                                return c03Var;
                            } catch (Throwable th) {
                                th = th;
                                xp7Var2 = xp7Var3;
                            }
                        } else {
                            if (i != 3) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xp7Var2 = ci9Var.a;
                            try {
                                f7f.b(obj);
                                xp7Var2.f(null);
                                return whcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        xp7Var2.f(null);
                        throw th;
                    }
                    xp7 xp7Var4 = ci9Var.a;
                    f7f.b(obj);
                    xp7Var = xp7Var4;
                }
                if (xjaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    xp7Var.f(null);
                    return whcVar;
                }
                xsf xsfVar = aw5.c;
                bm4 bm4Var = this.b;
                ci9Var.a = xp7Var;
                ci9Var.d = 2;
                Object z = xsfVar.z(bm4Var, ci9Var);
                if (z != c03Var) {
                    xp7Var3 = xp7Var;
                    obj = z;
                    str = ((aw5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return c03Var;
            }
        }
        ci9Var = new ci9(this, (hz2) gz2Var);
        Object obj2 = ci9Var.b;
        i = ci9Var.d;
        xjaVar = this.e;
        whc whcVar2 = whc.a;
        gz2 gz2Var22 = null;
        c03 c03Var2 = c03.a;
        if (i != 0) {
        }
        if (xjaVar.b()) {
        }
    }

    @Override // aka
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // aka
    public final nu3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = nu3.d;
        return new nu3(zse.c(num.intValue(), ru3.d));
    }

    @Override // aka
    public final Double d() {
        return this.e.a().b;
    }
}
