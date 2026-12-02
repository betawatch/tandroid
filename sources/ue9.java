// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ue9 implements yga {
    public static final int g;
    public static final od9 h;
    public final wwb a;
    public final rk4 b;
    public final rr c;
    public final we9 d;
    public final vga e;
    public final jn7 f;

    static {
        int i = jt3.d;
        g = (int) jt3.d(npe.c(24, nt3.f), nt3.d);
        h = new od9("com/google/firebase/sessions//");
    }

    public ue9(wwb wwbVar, rk4 rk4Var, rr rrVar, we9 we9Var, vga vgaVar) {
        wwbVar.getClass();
        rk4Var.getClass();
        rrVar.getClass();
        we9Var.getClass();
        vgaVar.getClass();
        this.a = wwbVar;
        this.b = rk4Var;
        this.c = rrVar;
        this.d = we9Var;
        this.e = vgaVar;
        this.f = new jn7();
    }

    public static String e(String str) {
        od9 od9Var = h;
        od9Var.getClass();
        String replaceAll = od9Var.a.matcher(str).replaceAll("");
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
    @Override // yga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dy2 dy2Var) {
        te9 te9Var;
        int i;
        vga vgaVar;
        jn7 jn7Var;
        jn7 jn7Var2;
        jn7 jn7Var3;
        String str;
        if (dy2Var instanceof te9) {
            te9Var = (te9) dy2Var;
            int i2 = te9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                te9Var.d = i2 - TLObject.FLAG_31;
                Object obj = te9Var.b;
                i = te9Var.d;
                vgaVar = this.e;
                lec lecVar = lec.a;
                dy2 dy2Var2 = null;
                zy2 zy2Var = zy2.a;
                if (i != 0) {
                    m3f.b(obj);
                    jn7Var = this.f;
                    if (!jn7Var.c() && !vgaVar.b()) {
                        return lecVar;
                    }
                    te9Var.a = jn7Var;
                    te9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            jn7Var3 = te9Var.a;
                            try {
                                m3f.b(obj);
                                str = ((mt5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    jn7Var3.f(null);
                                    return lecVar;
                                }
                                a28 a28Var = new a28("X-Crashlytics-Installation-ID", str);
                                a28 a28Var2 = new a28("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                a28 a28Var3 = new a28("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                a28 a28Var4 = new a28("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = ao6.c(a28Var, a28Var2, a28Var3, a28Var4, new a28("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                we9 we9Var = this.d;
                                wi1 wi1Var = new wi1(this, dy2Var2, (byte) 7);
                                b93 b93Var = new b93(2, null, (byte) 1);
                                te9Var.a = jn7Var3;
                                te9Var.d = 3;
                                Object c2 = k0e.c(we9Var.b, new ve9(we9Var, c, wi1Var, b93Var, null), te9Var);
                                if (c2 != zy2Var) {
                                    c2 = lecVar;
                                }
                                if (c2 != zy2Var) {
                                    jn7Var2 = jn7Var3;
                                    jn7Var2.f(null);
                                    return lecVar;
                                }
                                return zy2Var;
                            } catch (Throwable th) {
                                th = th;
                                jn7Var2 = jn7Var3;
                            }
                        } else {
                            if (i != 3) {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jn7Var2 = te9Var.a;
                            try {
                                m3f.b(obj);
                                jn7Var2.f(null);
                                return lecVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        jn7Var2.f(null);
                        throw th;
                    }
                    jn7 jn7Var4 = te9Var.a;
                    m3f.b(obj);
                    jn7Var = jn7Var4;
                }
                if (vgaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    jn7Var.f(null);
                    return lecVar;
                }
                kpf kpfVar = mt5.c;
                rk4 rk4Var = this.b;
                te9Var.a = jn7Var;
                te9Var.d = 2;
                Object C = kpfVar.C(rk4Var, te9Var);
                if (C != zy2Var) {
                    jn7Var3 = jn7Var;
                    obj = C;
                    str = ((mt5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return zy2Var;
            }
        }
        te9Var = new te9(this, (ey2) dy2Var);
        Object obj2 = te9Var.b;
        i = te9Var.d;
        vgaVar = this.e;
        lec lecVar2 = lec.a;
        dy2 dy2Var22 = null;
        zy2 zy2Var2 = zy2.a;
        if (i != 0) {
        }
        if (vgaVar.b()) {
        }
    }

    @Override // yga
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // yga
    public final jt3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = jt3.d;
        return new jt3(npe.c(num.intValue(), nt3.d));
    }

    @Override // yga
    public final Double d() {
        return this.e.a().b;
    }
}
