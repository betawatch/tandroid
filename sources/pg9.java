// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pg9 implements uia {
    public static final int g;
    public static final jf9 h;
    public final fzb a;
    public final vl4 b;
    public final fs c;
    public final rg9 d;
    public final ria e;
    public final ko7 f;

    static {
        int i = fu3.d;
        g = (int) fu3.d(bse.c(24, ju3.f), ju3.d);
        h = new jf9("com/google/firebase/sessions//");
    }

    public pg9(fzb fzbVar, vl4 vl4Var, fs fsVar, rg9 rg9Var, ria riaVar) {
        fzbVar.getClass();
        vl4Var.getClass();
        fsVar.getClass();
        rg9Var.getClass();
        riaVar.getClass();
        this.a = fzbVar;
        this.b = vl4Var;
        this.c = fsVar;
        this.d = rg9Var;
        this.e = riaVar;
        this.f = new ko7();
    }

    public static String e(String str) {
        jf9 jf9Var = h;
        jf9Var.getClass();
        String replaceAll = jf9Var.a.matcher(str).replaceAll("");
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
    @Override // uia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(wy2 wy2Var) {
        og9 og9Var;
        int i;
        ria riaVar;
        ko7 ko7Var;
        ko7 ko7Var2;
        ko7 ko7Var3;
        String str;
        if (wy2Var instanceof og9) {
            og9Var = (og9) wy2Var;
            int i2 = og9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                og9Var.d = i2 - TLObject.FLAG_31;
                Object obj = og9Var.b;
                i = og9Var.d;
                riaVar = this.e;
                vgc vgcVar = vgc.a;
                wy2 wy2Var2 = null;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    e6f.b(obj);
                    ko7Var = this.f;
                    if (!ko7Var.c() && !riaVar.b()) {
                        return vgcVar;
                    }
                    og9Var.a = ko7Var;
                    og9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ko7Var3 = og9Var.a;
                            try {
                                e6f.b(obj);
                                str = ((pu5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    ko7Var3.f(null);
                                    return vgcVar;
                                }
                                y38 y38Var = new y38("X-Crashlytics-Installation-ID", str);
                                y38 y38Var2 = new y38("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                y38 y38Var3 = new y38("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                y38 y38Var4 = new y38("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = fp6.c(y38Var, y38Var2, y38Var3, y38Var4, new y38("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                rg9 rg9Var = this.d;
                                jj1 jj1Var = new jj1(this, wy2Var2, (byte) 7);
                                u93 u93Var = new u93(2, null, (byte) 1);
                                og9Var.a = ko7Var3;
                                og9Var.d = 3;
                                Object c2 = z2e.c(rg9Var.b, new qg9(rg9Var, c, jj1Var, u93Var, null), og9Var);
                                if (c2 != sz2Var) {
                                    c2 = vgcVar;
                                }
                                if (c2 != sz2Var) {
                                    ko7Var2 = ko7Var3;
                                    ko7Var2.f(null);
                                    return vgcVar;
                                }
                                return sz2Var;
                            } catch (Throwable th) {
                                th = th;
                                ko7Var2 = ko7Var3;
                            }
                        } else {
                            if (i != 3) {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ko7Var2 = og9Var.a;
                            try {
                                e6f.b(obj);
                                ko7Var2.f(null);
                                return vgcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        ko7Var2.f(null);
                        throw th;
                    }
                    ko7 ko7Var4 = og9Var.a;
                    e6f.b(obj);
                    ko7Var = ko7Var4;
                }
                if (riaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    ko7Var.f(null);
                    return vgcVar;
                }
                yrf yrfVar = pu5.c;
                vl4 vl4Var = this.b;
                og9Var.a = ko7Var;
                og9Var.d = 2;
                Object z = yrfVar.z(vl4Var, og9Var);
                if (z != sz2Var) {
                    ko7Var3 = ko7Var;
                    obj = z;
                    str = ((pu5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return sz2Var;
            }
        }
        og9Var = new og9(this, (xy2) wy2Var);
        Object obj2 = og9Var.b;
        i = og9Var.d;
        riaVar = this.e;
        vgc vgcVar2 = vgc.a;
        wy2 wy2Var22 = null;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        if (riaVar.b()) {
        }
    }

    @Override // uia
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // uia
    public final fu3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = fu3.d;
        return new fu3(bse.c(num.intValue(), ju3.d));
    }

    @Override // uia
    public final Double d() {
        return this.e.a().b;
    }
}
