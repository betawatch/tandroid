// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jf9 implements mha {
    public static final int g;
    public static final de9 h;
    public final oxb a;
    public final kl4 b;
    public final es c;
    public final lf9 d;
    public final jha e;
    public final yn7 f;

    static {
        int i = du3.d;
        g = (int) du3.d(lqe.c(24, hu3.f), hu3.d);
        h = new de9("com/google/firebase/sessions//");
    }

    public jf9(oxb oxbVar, kl4 kl4Var, es esVar, lf9 lf9Var, jha jhaVar) {
        oxbVar.getClass();
        kl4Var.getClass();
        esVar.getClass();
        lf9Var.getClass();
        jhaVar.getClass();
        this.a = oxbVar;
        this.b = kl4Var;
        this.c = esVar;
        this.d = lf9Var;
        this.e = jhaVar;
        this.f = new yn7();
    }

    public static String e(String str) {
        de9 de9Var = h;
        de9Var.getClass();
        String replaceAll = de9Var.a.matcher(str).replaceAll("");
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
    @Override // mha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(wy2 wy2Var) {
        if9 if9Var;
        int i;
        jha jhaVar;
        yn7 yn7Var;
        yn7 yn7Var2;
        yn7 yn7Var3;
        String str;
        if (wy2Var instanceof if9) {
            if9Var = (if9) wy2Var;
            int i2 = if9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                if9Var.d = i2 - TLObject.FLAG_31;
                Object obj = if9Var.b;
                i = if9Var.d;
                jhaVar = this.e;
                ffc ffcVar = ffc.a;
                wy2 wy2Var2 = null;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    j4f.b(obj);
                    yn7Var = this.f;
                    if (!yn7Var.c() && !jhaVar.b()) {
                        return ffcVar;
                    }
                    if9Var.a = yn7Var;
                    if9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            yn7Var3 = if9Var.a;
                            try {
                                j4f.b(obj);
                                str = ((gu5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    yn7Var3.f(null);
                                    return ffcVar;
                                }
                                p28 p28Var = new p28("X-Crashlytics-Installation-ID", str);
                                p28 p28Var2 = new p28("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                p28 p28Var3 = new p28("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                p28 p28Var4 = new p28("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = to6.c(p28Var, p28Var2, p28Var3, p28Var4, new p28("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                lf9 lf9Var = this.d;
                                jj1 jj1Var = new jj1(this, wy2Var2, (byte) 7);
                                u93 u93Var = new u93(2, null, (byte) 1);
                                if9Var.a = yn7Var3;
                                if9Var.d = 3;
                                Object c2 = j1e.c(lf9Var.b, new kf9(lf9Var, c, jj1Var, u93Var, null), if9Var);
                                if (c2 != sz2Var) {
                                    c2 = ffcVar;
                                }
                                if (c2 != sz2Var) {
                                    yn7Var2 = yn7Var3;
                                    yn7Var2.f(null);
                                    return ffcVar;
                                }
                                return sz2Var;
                            } catch (Throwable th) {
                                th = th;
                                yn7Var2 = yn7Var3;
                            }
                        } else {
                            if (i != 3) {
                                jnb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yn7Var2 = if9Var.a;
                            try {
                                j4f.b(obj);
                                yn7Var2.f(null);
                                return ffcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        yn7Var2.f(null);
                        throw th;
                    }
                    yn7 yn7Var4 = if9Var.a;
                    j4f.b(obj);
                    yn7Var = yn7Var4;
                }
                if (jhaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    yn7Var.f(null);
                    return ffcVar;
                }
                jqf jqfVar = gu5.c;
                kl4 kl4Var = this.b;
                if9Var.a = yn7Var;
                if9Var.d = 2;
                Object C = jqfVar.C(kl4Var, if9Var);
                if (C != sz2Var) {
                    yn7Var3 = yn7Var;
                    obj = C;
                    str = ((gu5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return sz2Var;
            }
        }
        if9Var = new if9(this, (xy2) wy2Var);
        Object obj2 = if9Var.b;
        i = if9Var.d;
        jhaVar = this.e;
        ffc ffcVar2 = ffc.a;
        wy2 wy2Var22 = null;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        if (jhaVar.b()) {
        }
    }

    @Override // mha
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // mha
    public final du3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = du3.d;
        return new du3(lqe.c(num.intValue(), hu3.d));
    }

    @Override // mha
    public final Double d() {
        return this.e.a().b;
    }
}
