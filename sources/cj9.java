// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cj9 implements jla {
    public static final int g;
    public static final wh9 h;
    public final d2c a;
    public final sm4 b;
    public final rs c;
    public final ej9 d;
    public final gla e;
    public final mq7 f;

    static {
        int i = cv3.d;
        g = (int) cv3.d(eve.c(24, gv3.f), gv3.d);
        h = new wh9("com/google/firebase/sessions//");
    }

    public cj9(d2c d2cVar, sm4 sm4Var, rs rsVar, ej9 ej9Var, gla glaVar) {
        d2cVar.getClass();
        sm4Var.getClass();
        rsVar.getClass();
        ej9Var.getClass();
        glaVar.getClass();
        this.a = d2cVar;
        this.b = sm4Var;
        this.c = rsVar;
        this.d = ej9Var;
        this.e = glaVar;
        this.f = new mq7();
    }

    public static String e(String str) {
        wh9 wh9Var = h;
        wh9Var.getClass();
        String replaceAll = wh9Var.a.matcher(str).replaceAll("");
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
    @Override // jla
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(qz2 qz2Var) {
        bj9 bj9Var;
        int i;
        gla glaVar;
        mq7 mq7Var;
        mq7 mq7Var2;
        mq7 mq7Var3;
        String str;
        if (qz2Var instanceof bj9) {
            bj9Var = (bj9) qz2Var;
            int i2 = bj9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bj9Var.d = i2 - TLObject.FLAG_31;
                Object obj = bj9Var.b;
                i = bj9Var.d;
                glaVar = this.e;
                qjc qjcVar = qjc.a;
                qz2 qz2Var2 = null;
                m03 m03Var = m03.a;
                if (i != 0) {
                    e9f.b(obj);
                    mq7Var = this.f;
                    if (!mq7Var.c() && !glaVar.b()) {
                        return qjcVar;
                    }
                    bj9Var.a = mq7Var;
                    bj9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            mq7Var3 = bj9Var.a;
                            try {
                                e9f.b(obj);
                                str = ((zw5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    mq7Var3.f(null);
                                    return qjcVar;
                                }
                                i68 i68Var = new i68("X-Crashlytics-Installation-ID", str);
                                i68 i68Var2 = new i68("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                i68 i68Var3 = new i68("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                i68 i68Var4 = new i68("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = qr6.c(i68Var, i68Var2, i68Var3, i68Var4, new i68("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                ej9 ej9Var = this.d;
                                uj1 uj1Var = new uj1(this, qz2Var2, (byte) 7);
                                qa3 qa3Var = new qa3(2, null, (byte) 1);
                                bj9Var.a = mq7Var3;
                                bj9Var.d = 3;
                                Object c2 = w5e.c(ej9Var.b, new dj9(ej9Var, c, uj1Var, qa3Var, null), bj9Var);
                                if (c2 != m03Var) {
                                    c2 = qjcVar;
                                }
                                if (c2 != m03Var) {
                                    mq7Var2 = mq7Var3;
                                    mq7Var2.f(null);
                                    return qjcVar;
                                }
                                return m03Var;
                            } catch (Throwable th) {
                                th = th;
                                mq7Var2 = mq7Var3;
                            }
                        } else {
                            if (i != 3) {
                                vrb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mq7Var2 = bj9Var.a;
                            try {
                                e9f.b(obj);
                                mq7Var2.f(null);
                                return qjcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        mq7Var2.f(null);
                        throw th;
                    }
                    mq7 mq7Var4 = bj9Var.a;
                    e9f.b(obj);
                    mq7Var = mq7Var4;
                }
                if (glaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    mq7Var.f(null);
                    return qjcVar;
                }
                wuf wufVar = zw5.c;
                sm4 sm4Var = this.b;
                bj9Var.a = mq7Var;
                bj9Var.d = 2;
                Object B = wufVar.B(sm4Var, bj9Var);
                if (B != m03Var) {
                    mq7Var3 = mq7Var;
                    obj = B;
                    str = ((zw5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return m03Var;
            }
        }
        bj9Var = new bj9(this, (rz2) qz2Var);
        Object obj2 = bj9Var.b;
        i = bj9Var.d;
        glaVar = this.e;
        qjc qjcVar2 = qjc.a;
        qz2 qz2Var22 = null;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        if (glaVar.b()) {
        }
    }

    @Override // jla
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // jla
    public final cv3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = cv3.d;
        return new cv3(eve.c(num.intValue(), gv3.d));
    }

    @Override // jla
    public final Double d() {
        return this.e.a().b;
    }
}
