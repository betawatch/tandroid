// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ua9 implements eba {
    public static final int g;
    public static final o99 h;
    public final uye a;
    public final gj4 b;
    public final ft c;
    public final wa9 d;
    public final bba e;
    public final zk7 f;

    static {
        int i = rs3.d;
        g = (int) rs3.d(qvh.c(24, vs3.f), vs3.d);
        h = new o99("com/google/firebase/sessions//");
    }

    public ua9(uye uyeVar, gj4 gj4Var, ft ftVar, wa9 wa9Var, bba bbaVar) {
        uyeVar.getClass();
        gj4Var.getClass();
        ftVar.getClass();
        wa9Var.getClass();
        bbaVar.getClass();
        this.a = uyeVar;
        this.b = gj4Var;
        this.c = ftVar;
        this.d = wa9Var;
        this.e = bbaVar;
        this.f = new zk7();
    }

    public static String e(String str) {
        o99 o99Var = h;
        o99Var.getClass();
        String replaceAll = o99Var.a.matcher(str).replaceAll("");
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
    @Override // eba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(iw2 iw2Var) {
        ta9 ta9Var;
        int i;
        bba bbaVar;
        zk7 zk7Var;
        zk7 zk7Var2;
        zk7 zk7Var3;
        String str;
        if (iw2Var instanceof ta9) {
            ta9Var = (ta9) iw2Var;
            int i2 = ta9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ta9Var.d = i2 - TLObject.FLAG_31;
                Object obj = ta9Var.b;
                i = ta9Var.d;
                bbaVar = this.e;
                egf egfVar = egf.a;
                iw2 iw2Var2 = null;
                dx2 dx2Var = dx2.a;
                if (i != 0) {
                    d8i.b(obj);
                    zk7Var = this.f;
                    if (!zk7Var.c() && !bbaVar.b()) {
                        return egfVar;
                    }
                    ta9Var.a = zk7Var;
                    ta9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            zk7Var3 = ta9Var.a;
                            try {
                                d8i.b(obj);
                                str = ((yr5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    zk7Var3.f(null);
                                    return egfVar;
                                }
                                e18 e18Var = new e18("X-Crashlytics-Installation-ID", str);
                                e18 e18Var2 = new e18("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                e18 e18Var3 = new e18("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                e18 e18Var4 = new e18("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = vm6.c(e18Var, e18Var2, e18Var3, e18Var4, new e18("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                wa9 wa9Var = this.d;
                                zi1 zi1Var = new zi1(this, iw2Var2, (byte) 7);
                                d73 d73Var = new d73(2, null, (byte) 1);
                                ta9Var.a = zk7Var3;
                                ta9Var.d = 3;
                                Object c2 = v4h.c(wa9Var.b, new va9(wa9Var, c, zi1Var, d73Var, null), ta9Var);
                                if (c2 != dx2Var) {
                                    c2 = egfVar;
                                }
                                if (c2 != dx2Var) {
                                    zk7Var2 = zk7Var3;
                                    zk7Var2.f(null);
                                    return egfVar;
                                }
                                return dx2Var;
                            } catch (Throwable th) {
                                th = th;
                                zk7Var2 = zk7Var3;
                            }
                        } else {
                            if (i != 3) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zk7Var2 = ta9Var.a;
                            try {
                                d8i.b(obj);
                                zk7Var2.f(null);
                                return egfVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        zk7Var2.f(null);
                        throw th;
                    }
                    zk7 zk7Var4 = ta9Var.a;
                    d8i.b(obj);
                    zk7Var = zk7Var4;
                }
                if (bbaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    zk7Var.f(null);
                    return egfVar;
                }
                qh7 qh7Var = yr5.c;
                gj4 gj4Var = this.b;
                ta9Var.a = zk7Var;
                ta9Var.d = 2;
                Object f = qh7Var.f(gj4Var, ta9Var);
                if (f != dx2Var) {
                    zk7Var3 = zk7Var;
                    obj = f;
                    str = ((yr5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return dx2Var;
            }
        }
        ta9Var = new ta9(this, (jw2) iw2Var);
        Object obj2 = ta9Var.b;
        i = ta9Var.d;
        bbaVar = this.e;
        egf egfVar2 = egf.a;
        iw2 iw2Var22 = null;
        dx2 dx2Var2 = dx2.a;
        if (i != 0) {
        }
        if (bbaVar.b()) {
        }
    }

    @Override // eba
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // eba
    public final rs3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = rs3.d;
        return new rs3(qvh.c(num.intValue(), vs3.d));
    }

    @Override // eba
    public final Double d() {
        return this.e.a().b;
    }
}
