// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class te9 implements xga {
    public static final int g;
    public static final nd9 h;
    public final uwb a;
    public final rk4 b;
    public final rr c;
    public final ve9 d;
    public final uga e;
    public final jn7 f;

    static {
        int i = kt3.d;
        g = (int) kt3.d(mpe.c(24, ot3.f), ot3.d);
        h = new nd9("com/google/firebase/sessions//");
    }

    public te9(uwb uwbVar, rk4 rk4Var, rr rrVar, ve9 ve9Var, uga ugaVar) {
        uwbVar.getClass();
        rk4Var.getClass();
        rrVar.getClass();
        ve9Var.getClass();
        ugaVar.getClass();
        this.a = uwbVar;
        this.b = rk4Var;
        this.c = rrVar;
        this.d = ve9Var;
        this.e = ugaVar;
        this.f = new jn7();
    }

    public static String e(String str) {
        nd9 nd9Var = h;
        nd9Var.getClass();
        String replaceAll = nd9Var.a.matcher(str).replaceAll("");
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
    @Override // xga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dy2 dy2Var) {
        se9 se9Var;
        int i;
        uga ugaVar;
        jn7 jn7Var;
        jn7 jn7Var2;
        jn7 jn7Var3;
        String str;
        if (dy2Var instanceof se9) {
            se9Var = (se9) dy2Var;
            int i2 = se9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                se9Var.d = i2 - TLObject.FLAG_31;
                Object obj = se9Var.b;
                i = se9Var.d;
                ugaVar = this.e;
                jec jecVar = jec.a;
                dy2 dy2Var2 = null;
                zy2 zy2Var = zy2.a;
                if (i != 0) {
                    l3f.b(obj);
                    jn7Var = this.f;
                    if (!jn7Var.c() && !ugaVar.b()) {
                        return jecVar;
                    }
                    se9Var.a = jn7Var;
                    se9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            jn7Var3 = se9Var.a;
                            try {
                                l3f.b(obj);
                                str = ((nt5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    jn7Var3.f(null);
                                    return jecVar;
                                }
                                z18 z18Var = new z18("X-Crashlytics-Installation-ID", str);
                                z18 z18Var2 = new z18("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                z18 z18Var3 = new z18("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                z18 z18Var4 = new z18("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = bo6.c(z18Var, z18Var2, z18Var3, z18Var4, new z18("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                ve9 ve9Var = this.d;
                                wi1 wi1Var = new wi1(this, dy2Var2, (byte) 7);
                                b93 b93Var = new b93(2, null, (byte) 1);
                                se9Var.a = jn7Var3;
                                se9Var.d = 3;
                                Object c2 = j0e.c(ve9Var.b, new ue9(ve9Var, c, wi1Var, b93Var, null), se9Var);
                                if (c2 != zy2Var) {
                                    c2 = jecVar;
                                }
                                if (c2 != zy2Var) {
                                    jn7Var2 = jn7Var3;
                                    jn7Var2.f(null);
                                    return jecVar;
                                }
                                return zy2Var;
                            } catch (Throwable th) {
                                th = th;
                                jn7Var2 = jn7Var3;
                            }
                        } else {
                            if (i != 3) {
                                qmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jn7Var2 = se9Var.a;
                            try {
                                l3f.b(obj);
                                jn7Var2.f(null);
                                return jecVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        jn7Var2.f(null);
                        throw th;
                    }
                    jn7 jn7Var4 = se9Var.a;
                    l3f.b(obj);
                    jn7Var = jn7Var4;
                }
                if (ugaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    jn7Var.f(null);
                    return jecVar;
                }
                jpf jpfVar = nt5.c;
                rk4 rk4Var = this.b;
                se9Var.a = jn7Var;
                se9Var.d = 2;
                Object C = jpfVar.C(rk4Var, se9Var);
                if (C != zy2Var) {
                    jn7Var3 = jn7Var;
                    obj = C;
                    str = ((nt5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return zy2Var;
            }
        }
        se9Var = new se9(this, (ey2) dy2Var);
        Object obj2 = se9Var.b;
        i = se9Var.d;
        ugaVar = this.e;
        jec jecVar2 = jec.a;
        dy2 dy2Var22 = null;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
        if (ugaVar.b()) {
        }
    }

    @Override // xga
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // xga
    public final kt3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = kt3.d;
        return new kt3(mpe.c(num.intValue(), ot3.d));
    }

    @Override // xga
    public final Double d() {
        return this.e.a().b;
    }
}
