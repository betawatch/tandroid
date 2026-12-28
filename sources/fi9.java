// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fi9 implements gka {
    public static final int g;
    public static final zg9 h;
    public final tme a;
    public final mn4 b;
    public final dt c;
    public final hi9 d;
    public final dka e;
    public final oq7 f;

    static {
        int i = qv3.d;
        g = (int) qv3.d(rih.c(24, uv3.f), uv3.d);
        h = new zg9("com/google/firebase/sessions//");
    }

    public fi9(tme tmeVar, mn4 mn4Var, dt dtVar, hi9 hi9Var, dka dkaVar) {
        tmeVar.getClass();
        mn4Var.getClass();
        dtVar.getClass();
        hi9Var.getClass();
        dkaVar.getClass();
        this.a = tmeVar;
        this.b = mn4Var;
        this.c = dtVar;
        this.d = hi9Var;
        this.e = dkaVar;
        this.f = new oq7();
    }

    public static String e(String str) {
        zg9 zg9Var = h;
        zg9Var.getClass();
        String replaceAll = zg9Var.a.matcher(str).replaceAll("");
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
    @Override // gka
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(uy2 uy2Var) {
        ei9 ei9Var;
        int i;
        dka dkaVar;
        oq7 oq7Var;
        oq7 oq7Var2;
        oq7 oq7Var3;
        String str;
        if (uy2Var instanceof ei9) {
            ei9Var = (ei9) uy2Var;
            int i2 = ei9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ei9Var.d = i2 - TLObject.FLAG_31;
                Object obj = ei9Var.b;
                i = ei9Var.d;
                dkaVar = this.e;
                j4f j4fVar = j4f.a;
                uy2 uy2Var2 = null;
                qz2 qz2Var = qz2.a;
                if (i != 0) {
                    gwh.b(obj);
                    oq7Var = this.f;
                    if (!oq7Var.c() && !dkaVar.b()) {
                        return j4fVar;
                    }
                    ei9Var.a = oq7Var;
                    ei9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            oq7Var3 = ei9Var.a;
                            try {
                                gwh.b(obj);
                                str = ((fx5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    oq7Var3.f(null);
                                    return j4fVar;
                                }
                                m68 m68Var = new m68("X-Crashlytics-Installation-ID", str);
                                m68 m68Var2 = new m68("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                m68 m68Var3 = new m68("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                m68 m68Var4 = new m68("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = pr6.c(m68Var, m68Var2, m68Var3, m68Var4, new m68("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                hi9 hi9Var = this.d;
                                wj1 wj1Var = new wj1(this, uy2Var2, (byte) 7);
                                v93 v93Var = new v93(2, null, (byte) 1);
                                ei9Var.a = oq7Var3;
                                ei9Var.d = 3;
                                Object c2 = atg.c(hi9Var.b, new gi9(hi9Var, c, wj1Var, v93Var, null), ei9Var);
                                if (c2 != qz2Var) {
                                    c2 = j4fVar;
                                }
                                if (c2 != qz2Var) {
                                    oq7Var2 = oq7Var3;
                                    oq7Var2.f(null);
                                    return j4fVar;
                                }
                                return qz2Var;
                            } catch (Throwable th) {
                                th = th;
                                oq7Var2 = oq7Var3;
                            }
                        } else {
                            if (i != 3) {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            oq7Var2 = ei9Var.a;
                            try {
                                gwh.b(obj);
                                oq7Var2.f(null);
                                return j4fVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        oq7Var2.f(null);
                        throw th;
                    }
                    oq7 oq7Var4 = ei9Var.a;
                    gwh.b(obj);
                    oq7Var = oq7Var4;
                }
                if (dkaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    oq7Var.f(null);
                    return j4fVar;
                }
                dm5 dm5Var = fx5.c;
                mn4 mn4Var = this.b;
                ei9Var.a = oq7Var;
                ei9Var.d = 2;
                Object d = dm5Var.d(mn4Var, ei9Var);
                if (d != qz2Var) {
                    oq7Var3 = oq7Var;
                    obj = d;
                    str = ((fx5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return qz2Var;
            }
        }
        ei9Var = new ei9(this, (vy2) uy2Var);
        Object obj2 = ei9Var.b;
        i = ei9Var.d;
        dkaVar = this.e;
        j4f j4fVar2 = j4f.a;
        uy2 uy2Var22 = null;
        qz2 qz2Var2 = qz2.a;
        if (i != 0) {
        }
        if (dkaVar.b()) {
        }
    }

    @Override // gka
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // gka
    public final qv3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = qv3.d;
        return new qv3(rih.c(num.intValue(), uv3.d));
    }

    @Override // gka
    public final Double d() {
        return this.e.a().b;
    }
}
