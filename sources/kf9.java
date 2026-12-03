// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kf9 implements nha {
    public static final int g;
    public static final ee9 h;
    public final pxb a;
    public final ll4 b;
    public final es c;
    public final mf9 d;
    public final kha e;
    public final zn7 f;

    static {
        int i = du3.d;
        g = (int) du3.d(mqe.c(24, hu3.f), hu3.d);
        h = new ee9("com/google/firebase/sessions//");
    }

    public kf9(pxb pxbVar, ll4 ll4Var, es esVar, mf9 mf9Var, kha khaVar) {
        pxbVar.getClass();
        ll4Var.getClass();
        esVar.getClass();
        mf9Var.getClass();
        khaVar.getClass();
        this.a = pxbVar;
        this.b = ll4Var;
        this.c = esVar;
        this.d = mf9Var;
        this.e = khaVar;
        this.f = new zn7();
    }

    public static String e(String str) {
        ee9 ee9Var = h;
        ee9Var.getClass();
        String replaceAll = ee9Var.a.matcher(str).replaceAll("");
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
    @Override // nha
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(wy2 wy2Var) {
        jf9 jf9Var;
        int i;
        kha khaVar;
        zn7 zn7Var;
        zn7 zn7Var2;
        zn7 zn7Var3;
        String str;
        if (wy2Var instanceof jf9) {
            jf9Var = (jf9) wy2Var;
            int i2 = jf9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jf9Var.d = i2 - TLObject.FLAG_31;
                Object obj = jf9Var.b;
                i = jf9Var.d;
                khaVar = this.e;
                gfc gfcVar = gfc.a;
                wy2 wy2Var2 = null;
                sz2 sz2Var = sz2.a;
                if (i != 0) {
                    k4f.b(obj);
                    zn7Var = this.f;
                    if (!zn7Var.c() && !khaVar.b()) {
                        return gfcVar;
                    }
                    jf9Var.a = zn7Var;
                    jf9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            zn7Var3 = jf9Var.a;
                            try {
                                k4f.b(obj);
                                str = ((hu5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    zn7Var3.f(null);
                                    return gfcVar;
                                }
                                q28 q28Var = new q28("X-Crashlytics-Installation-ID", str);
                                q28 q28Var2 = new q28("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                q28 q28Var3 = new q28("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                q28 q28Var4 = new q28("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = uo6.c(q28Var, q28Var2, q28Var3, q28Var4, new q28("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                mf9 mf9Var = this.d;
                                jj1 jj1Var = new jj1(this, wy2Var2, (byte) 7);
                                u93 u93Var = new u93(2, null, (byte) 1);
                                jf9Var.a = zn7Var3;
                                jf9Var.d = 3;
                                Object c2 = k1e.c(mf9Var.b, new lf9(mf9Var, c, jj1Var, u93Var, null), jf9Var);
                                if (c2 != sz2Var) {
                                    c2 = gfcVar;
                                }
                                if (c2 != sz2Var) {
                                    zn7Var2 = zn7Var3;
                                    zn7Var2.f(null);
                                    return gfcVar;
                                }
                                return sz2Var;
                            } catch (Throwable th) {
                                th = th;
                                zn7Var2 = zn7Var3;
                            }
                        } else {
                            if (i != 3) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zn7Var2 = jf9Var.a;
                            try {
                                k4f.b(obj);
                                zn7Var2.f(null);
                                return gfcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        zn7Var2.f(null);
                        throw th;
                    }
                    zn7 zn7Var4 = jf9Var.a;
                    k4f.b(obj);
                    zn7Var = zn7Var4;
                }
                if (khaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    zn7Var.f(null);
                    return gfcVar;
                }
                kqf kqfVar = hu5.c;
                ll4 ll4Var = this.b;
                jf9Var.a = zn7Var;
                jf9Var.d = 2;
                Object C = kqfVar.C(ll4Var, jf9Var);
                if (C != sz2Var) {
                    zn7Var3 = zn7Var;
                    obj = C;
                    str = ((hu5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return sz2Var;
            }
        }
        jf9Var = new jf9(this, (xy2) wy2Var);
        Object obj2 = jf9Var.b;
        i = jf9Var.d;
        khaVar = this.e;
        gfc gfcVar2 = gfc.a;
        wy2 wy2Var22 = null;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
        if (khaVar.b()) {
        }
    }

    @Override // nha
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // nha
    public final du3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = du3.d;
        return new du3(mqe.c(num.intValue(), hu3.d));
    }

    @Override // nha
    public final Double d() {
        return this.e.a().b;
    }
}
