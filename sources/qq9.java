// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qq9 implements yta {
    public static final int g;
    public static final kp9 h;
    public final cbc a;
    public final or4 b;
    public final tt c;
    public final sq9 d;
    public final vta e;
    public final ix7 f;

    static {
        int i = vy3.d;
        g = (int) vy3.d(d7f.c(24, zy3.f), zy3.d);
        h = new kp9("com/google/firebase/sessions//");
    }

    public qq9(cbc cbcVar, or4 or4Var, tt ttVar, sq9 sq9Var, vta vtaVar) {
        cbcVar.getClass();
        or4Var.getClass();
        ttVar.getClass();
        sq9Var.getClass();
        vtaVar.getClass();
        this.a = cbcVar;
        this.b = or4Var;
        this.c = ttVar;
        this.d = sq9Var;
        this.e = vtaVar;
        this.f = new ix7();
    }

    public static String e(String str) {
        kp9 kp9Var = h;
        kp9Var.getClass();
        String replaceAll = kp9Var.a.matcher(str).replaceAll("");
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
    @Override // yta
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(v13 v13Var) {
        pq9 pq9Var;
        int i;
        vta vtaVar;
        ix7 ix7Var;
        ix7 ix7Var2;
        ix7 ix7Var3;
        String str;
        if (v13Var instanceof pq9) {
            pq9Var = (pq9) v13Var;
            int i2 = pq9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pq9Var.d = i2 - TLObject.FLAG_31;
                Object obj = pq9Var.b;
                i = pq9Var.d;
                vtaVar = this.e;
                etc etcVar = etc.a;
                v13 v13Var2 = null;
                r23 r23Var = r23.a;
                if (i != 0) {
                    blf.b(obj);
                    ix7Var = this.f;
                    if (!ix7Var.c() && !vtaVar.b()) {
                        return etcVar;
                    }
                    pq9Var.a = ix7Var;
                    pq9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ix7Var3 = pq9Var.a;
                            try {
                                blf.b(obj);
                                str = ((z26) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    ix7Var3.f(null);
                                    return etcVar;
                                }
                                ld8 ld8Var = new ld8("X-Crashlytics-Installation-ID", str);
                                ld8 ld8Var2 = new ld8("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                ld8 ld8Var3 = new ld8("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                ld8 ld8Var4 = new ld8("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = fy6.c(ld8Var, ld8Var2, ld8Var3, ld8Var4, new ld8("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                sq9 sq9Var = this.d;
                                ll1 ll1Var = new ll1(this, v13Var2, (byte) 7);
                                yc3 yc3Var = new yc3(2, null, (byte) 1);
                                pq9Var.a = ix7Var3;
                                pq9Var.d = 3;
                                Object c2 = the.c(sq9Var.b, new rq9(sq9Var, c, ll1Var, yc3Var, null), pq9Var);
                                if (c2 != r23Var) {
                                    c2 = etcVar;
                                }
                                if (c2 != r23Var) {
                                    ix7Var2 = ix7Var3;
                                    ix7Var2.f(null);
                                    return etcVar;
                                }
                                return r23Var;
                            } catch (Throwable th) {
                                th = th;
                                ix7Var2 = ix7Var3;
                            }
                        } else {
                            if (i != 3) {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ix7Var2 = pq9Var.a;
                            try {
                                blf.b(obj);
                                ix7Var2.f(null);
                                return etcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        ix7Var2.f(null);
                        throw th;
                    }
                    ix7 ix7Var4 = pq9Var.a;
                    blf.b(obj);
                    ix7Var = ix7Var4;
                }
                if (vtaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    ix7Var.f(null);
                    return etcVar;
                }
                h5g h5gVar = z26.c;
                or4 or4Var = this.b;
                pq9Var.a = ix7Var;
                pq9Var.d = 2;
                Object d = h5gVar.d(or4Var, pq9Var);
                if (d != r23Var) {
                    ix7Var3 = ix7Var;
                    obj = d;
                    str = ((z26) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return r23Var;
            }
        }
        pq9Var = new pq9(this, (w13) v13Var);
        Object obj2 = pq9Var.b;
        i = pq9Var.d;
        vtaVar = this.e;
        etc etcVar2 = etc.a;
        v13 v13Var22 = null;
        r23 r23Var2 = r23.a;
        if (i != 0) {
        }
        if (vtaVar.b()) {
        }
    }

    @Override // yta
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // yta
    public final vy3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = vy3.d;
        return new vy3(d7f.c(num.intValue(), zy3.d));
    }

    @Override // yta
    public final Double d() {
        return this.e.a().b;
    }
}
