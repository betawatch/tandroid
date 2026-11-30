// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pd9 implements tfa {
    public static final int g;
    public static final jc9 h;
    public final pvb a;
    public final vj4 b;
    public final sr c;
    public final rd9 d;
    public final qfa e;
    public final jm7 f;

    static {
        int i = ps3.d;
        g = (int) ps3.d(goe.c(24, ts3.f), ts3.d);
        h = new jc9("com/google/firebase/sessions//");
    }

    public pd9(pvb pvbVar, vj4 vj4Var, sr srVar, rd9 rd9Var, qfa qfaVar) {
        pvbVar.getClass();
        vj4Var.getClass();
        srVar.getClass();
        rd9Var.getClass();
        qfaVar.getClass();
        this.a = pvbVar;
        this.b = vj4Var;
        this.c = srVar;
        this.d = rd9Var;
        this.e = qfaVar;
        this.f = new jm7();
    }

    public static String e(String str) {
        jc9 jc9Var = h;
        jc9Var.getClass();
        String replaceAll = jc9Var.a.matcher(str).replaceAll("");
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
    @Override // tfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(kx2 kx2Var) {
        od9 od9Var;
        int i;
        qfa qfaVar;
        jm7 jm7Var;
        jm7 jm7Var2;
        jm7 jm7Var3;
        String str;
        if (kx2Var instanceof od9) {
            od9Var = (od9) kx2Var;
            int i2 = od9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                od9Var.d = i2 - TLObject.FLAG_31;
                Object obj = od9Var.b;
                i = od9Var.d;
                qfaVar = this.e;
                edc edcVar = edc.a;
                kx2 kx2Var2 = null;
                gy2 gy2Var = gy2.a;
                if (i != 0) {
                    e2f.b(obj);
                    jm7Var = this.f;
                    if (!jm7Var.c() && !qfaVar.b()) {
                        return edcVar;
                    }
                    od9Var.a = jm7Var;
                    od9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            jm7Var3 = od9Var.a;
                            try {
                                e2f.b(obj);
                                str = ((qs5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    jm7Var3.f(null);
                                    return edcVar;
                                }
                                v08 v08Var = new v08("X-Crashlytics-Installation-ID", str);
                                v08 v08Var2 = new v08("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                v08 v08Var3 = new v08("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                v08 v08Var4 = new v08("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = dn6.c(v08Var, v08Var2, v08Var3, v08Var4, new v08("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                rd9 rd9Var = this.d;
                                ki1 ki1Var = new ki1(this, kx2Var2, (byte) 7);
                                h83 h83Var = new h83(2, null, (byte) 1);
                                od9Var.a = jm7Var3;
                                od9Var.d = 3;
                                Object c2 = czd.c(rd9Var.b, new qd9(rd9Var, c, ki1Var, h83Var, null), od9Var);
                                if (c2 != gy2Var) {
                                    c2 = edcVar;
                                }
                                if (c2 != gy2Var) {
                                    jm7Var2 = jm7Var3;
                                    jm7Var2.f(null);
                                    return edcVar;
                                }
                                return gy2Var;
                            } catch (Throwable th) {
                                th = th;
                                jm7Var2 = jm7Var3;
                            }
                        } else {
                            if (i != 3) {
                                llb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jm7Var2 = od9Var.a;
                            try {
                                e2f.b(obj);
                                jm7Var2.f(null);
                                return edcVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        jm7Var2.f(null);
                        throw th;
                    }
                    jm7 jm7Var4 = od9Var.a;
                    e2f.b(obj);
                    jm7Var = jm7Var4;
                }
                if (qfaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    jm7Var.f(null);
                    return edcVar;
                }
                hof hofVar = qs5.c;
                vj4 vj4Var = this.b;
                od9Var.a = jm7Var;
                od9Var.d = 2;
                Object y = hofVar.y(vj4Var, od9Var);
                if (y != gy2Var) {
                    jm7Var3 = jm7Var;
                    obj = y;
                    str = ((qs5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return gy2Var;
            }
        }
        od9Var = new od9(this, (lx2) kx2Var);
        Object obj2 = od9Var.b;
        i = od9Var.d;
        qfaVar = this.e;
        edc edcVar2 = edc.a;
        kx2 kx2Var22 = null;
        gy2 gy2Var2 = gy2.a;
        if (i != 0) {
        }
        if (qfaVar.b()) {
        }
    }

    @Override // tfa
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // tfa
    public final ps3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = ps3.d;
        return new ps3(goe.c(num.intValue(), ts3.d));
    }

    @Override // tfa
    public final Double d() {
        return this.e.a().b;
    }
}
