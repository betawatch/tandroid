// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ic9 implements nea {
    public static final int g;
    public static final cb9 h;
    public final iub a;
    public final oj4 b;
    public final sr c;
    public final kc9 d;
    public final kea e;
    public final hl7 f;

    static {
        int i = ls3.d;
        g = (int) ls3.d(jme.c(24, ps3.f), ps3.d);
        h = new cb9("com/google/firebase/sessions//");
    }

    public ic9(iub iubVar, oj4 oj4Var, sr srVar, kc9 kc9Var, kea keaVar) {
        iubVar.getClass();
        oj4Var.getClass();
        srVar.getClass();
        kc9Var.getClass();
        keaVar.getClass();
        this.a = iubVar;
        this.b = oj4Var;
        this.c = srVar;
        this.d = kc9Var;
        this.e = keaVar;
        this.f = new hl7();
    }

    public static String e(String str) {
        cb9 cb9Var = h;
        cb9Var.getClass();
        String replaceAll = cb9Var.a.matcher(str).replaceAll("");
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
    @Override // nea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ix2 ix2Var) {
        hc9 hc9Var;
        int i;
        kea keaVar;
        hl7 hl7Var;
        hl7 hl7Var2;
        hl7 hl7Var3;
        String str;
        if (ix2Var instanceof hc9) {
            hc9Var = (hc9) ix2Var;
            int i2 = hc9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hc9Var.d = i2 - TLObject.FLAG_31;
                Object obj = hc9Var.b;
                i = hc9Var.d;
                keaVar = this.e;
                xbc xbcVar = xbc.a;
                ix2 ix2Var2 = null;
                ey2 ey2Var = ey2.a;
                if (i != 0) {
                    k0f.b(obj);
                    hl7Var = this.f;
                    if (!hl7Var.c() && !keaVar.b()) {
                        return xbcVar;
                    }
                    hc9Var.a = hl7Var;
                    hc9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            hl7Var3 = hc9Var.a;
                            try {
                                k0f.b(obj);
                                str = ((nr5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    hl7Var3.f(null);
                                    return xbcVar;
                                }
                                oz7 oz7Var = new oz7("X-Crashlytics-Installation-ID", str);
                                oz7 oz7Var2 = new oz7("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                oz7 oz7Var3 = new oz7("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                oz7 oz7Var4 = new oz7("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = zl6.c(oz7Var, oz7Var2, oz7Var3, oz7Var4, new oz7("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                kc9 kc9Var = this.d;
                                ki1 ki1Var = new ki1(this, ix2Var2, (byte) 7);
                                e83 e83Var = new e83(2, null, (byte) 1);
                                hc9Var.a = hl7Var3;
                                hc9Var.d = 3;
                                Object c2 = cxd.c(kc9Var.b, new jc9(kc9Var, c, ki1Var, e83Var, null), hc9Var);
                                if (c2 != ey2Var) {
                                    c2 = xbcVar;
                                }
                                if (c2 != ey2Var) {
                                    hl7Var2 = hl7Var3;
                                    hl7Var2.f(null);
                                    return xbcVar;
                                }
                                return ey2Var;
                            } catch (Throwable th) {
                                th = th;
                                hl7Var2 = hl7Var3;
                            }
                        } else {
                            if (i != 3) {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            hl7Var2 = hc9Var.a;
                            try {
                                k0f.b(obj);
                                hl7Var2.f(null);
                                return xbcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        hl7Var2.f(null);
                        throw th;
                    }
                    hl7 hl7Var4 = hc9Var.a;
                    k0f.b(obj);
                    hl7Var = hl7Var4;
                }
                if (keaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    hl7Var.f(null);
                    return xbcVar;
                }
                pmf pmfVar = nr5.c;
                oj4 oj4Var = this.b;
                hc9Var.a = hl7Var;
                hc9Var.d = 2;
                Object B = pmfVar.B(oj4Var, hc9Var);
                if (B != ey2Var) {
                    hl7Var3 = hl7Var;
                    obj = B;
                    str = ((nr5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return ey2Var;
            }
        }
        hc9Var = new hc9(this, (jx2) ix2Var);
        Object obj2 = hc9Var.b;
        i = hc9Var.d;
        keaVar = this.e;
        xbc xbcVar2 = xbc.a;
        ix2 ix2Var22 = null;
        ey2 ey2Var2 = ey2.a;
        if (i != 0) {
        }
        if (keaVar.b()) {
        }
    }

    @Override // nea
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // nea
    public final ls3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = ls3.d;
        return new ls3(jme.c(num.intValue(), ps3.d));
    }

    @Override // nea
    public final Double d() {
        return this.e.a().b;
    }
}
