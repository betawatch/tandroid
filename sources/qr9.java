// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qr9 implements yua {
    public static final int g;
    public static final kq9 h;
    public final ncc a;
    public final qr4 b;
    public final tt c;
    public final sr9 d;
    public final vua e;
    public final wx7 f;

    static {
        int i = xy3.d;
        g = (int) xy3.d(i8f.c(24, bz3.f), bz3.d);
        h = new kq9("com/google/firebase/sessions//");
    }

    public qr9(ncc nccVar, qr4 qr4Var, tt ttVar, sr9 sr9Var, vua vuaVar) {
        nccVar.getClass();
        qr4Var.getClass();
        ttVar.getClass();
        sr9Var.getClass();
        vuaVar.getClass();
        this.a = nccVar;
        this.b = qr4Var;
        this.c = ttVar;
        this.d = sr9Var;
        this.e = vuaVar;
        this.f = new wx7();
    }

    public static String e(String str) {
        kq9 kq9Var = h;
        kq9Var.getClass();
        String replaceAll = kq9Var.a.matcher(str).replaceAll("");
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
    @Override // yua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(x13 x13Var) {
        pr9 pr9Var;
        int i;
        vua vuaVar;
        wx7 wx7Var;
        wx7 wx7Var2;
        wx7 wx7Var3;
        String str;
        if (x13Var instanceof pr9) {
            pr9Var = (pr9) x13Var;
            int i2 = pr9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pr9Var.d = i2 - TLObject.FLAG_31;
                Object obj = pr9Var.b;
                i = pr9Var.d;
                vuaVar = this.e;
                nuc nucVar = nuc.a;
                x13 x13Var2 = null;
                t23 t23Var = t23.a;
                if (i != 0) {
                    jmf.b(obj);
                    wx7Var = this.f;
                    if (!wx7Var.c() && !vuaVar.b()) {
                        return nucVar;
                    }
                    pr9Var.a = wx7Var;
                    pr9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            wx7Var3 = pr9Var.a;
                            try {
                                jmf.b(obj);
                                str = ((d36) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    wx7Var3.f(null);
                                    return nucVar;
                                }
                                le8 le8Var = new le8("X-Crashlytics-Installation-ID", str);
                                le8 le8Var2 = new le8("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                le8 le8Var3 = new le8("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                le8 le8Var4 = new le8("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = uy6.c(le8Var, le8Var2, le8Var3, le8Var4, new le8("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                sr9 sr9Var = this.d;
                                nl1 nl1Var = new nl1(this, x13Var2, (byte) 7);
                                ad3 ad3Var = new ad3(2, null, (byte) 1);
                                pr9Var.a = wx7Var3;
                                pr9Var.d = 3;
                                Object c2 = bje.c(sr9Var.b, new rr9(sr9Var, c, nl1Var, ad3Var, null), pr9Var);
                                if (c2 != t23Var) {
                                    c2 = nucVar;
                                }
                                if (c2 != t23Var) {
                                    wx7Var2 = wx7Var3;
                                    wx7Var2.f(null);
                                    return nucVar;
                                }
                                return t23Var;
                            } catch (Throwable th) {
                                th = th;
                                wx7Var2 = wx7Var3;
                            }
                        } else {
                            if (i != 3) {
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            wx7Var2 = pr9Var.a;
                            try {
                                jmf.b(obj);
                                wx7Var2.f(null);
                                return nucVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        wx7Var2.f(null);
                        throw th;
                    }
                    wx7 wx7Var4 = pr9Var.a;
                    jmf.b(obj);
                    wx7Var = wx7Var4;
                }
                if (vuaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    wx7Var.f(null);
                    return nucVar;
                }
                q6g q6gVar = d36.c;
                qr4 qr4Var = this.b;
                pr9Var.a = wx7Var;
                pr9Var.d = 2;
                Object d = q6gVar.d(qr4Var, pr9Var);
                if (d != t23Var) {
                    wx7Var3 = wx7Var;
                    obj = d;
                    str = ((d36) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return t23Var;
            }
        }
        pr9Var = new pr9(this, (y13) x13Var);
        Object obj2 = pr9Var.b;
        i = pr9Var.d;
        vuaVar = this.e;
        nuc nucVar2 = nuc.a;
        x13 x13Var22 = null;
        t23 t23Var2 = t23.a;
        if (i != 0) {
        }
        if (vuaVar.b()) {
        }
    }

    @Override // yua
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // yua
    public final xy3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = xy3.d;
        return new xy3(i8f.c(num.intValue(), bz3.d));
    }

    @Override // yua
    public final Double d() {
        return this.e.a().b;
    }
}
