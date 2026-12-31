// default package

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ne9 implements qfa {
    public static final int g;
    public static final hd9 h;
    public final qye a;
    public final al4 b;
    public final ft c;
    public final pe9 d;
    public final nfa e;
    public final on7 f;

    static {
        int i = bu3.d;
        g = (int) bu3.d(lvh.c(24, fu3.f), fu3.d);
        h = new hd9("com/google/firebase/sessions//");
    }

    public ne9(qye qyeVar, al4 al4Var, ft ftVar, pe9 pe9Var, nfa nfaVar) {
        qyeVar.getClass();
        al4Var.getClass();
        ftVar.getClass();
        pe9Var.getClass();
        nfaVar.getClass();
        this.a = qyeVar;
        this.b = al4Var;
        this.c = ftVar;
        this.d = pe9Var;
        this.e = nfaVar;
        this.f = new on7();
    }

    public static String e(String str) {
        hd9 hd9Var = h;
        hd9Var.getClass();
        String replaceAll = hd9Var.a.matcher(str).replaceAll("");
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
    @Override // qfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(hx2 hx2Var) {
        me9 me9Var;
        int i;
        nfa nfaVar;
        on7 on7Var;
        on7 on7Var2;
        on7 on7Var3;
        String str;
        if (hx2Var instanceof me9) {
            me9Var = (me9) hx2Var;
            int i2 = me9Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                me9Var.d = i2 - TLObject.FLAG_31;
                Object obj = me9Var.b;
                i = me9Var.d;
                nfaVar = this.e;
                fgf fgfVar = fgf.a;
                hx2 hx2Var2 = null;
                dy2 dy2Var = dy2.a;
                if (i != 0) {
                    x7i.b(obj);
                    on7Var = this.f;
                    if (!on7Var.c() && !nfaVar.b()) {
                        return fgfVar;
                    }
                    me9Var.a = on7Var;
                    me9Var.d = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            on7Var3 = me9Var.a;
                            try {
                                x7i.b(obj);
                                str = ((wt5) obj).a;
                                if (!str.equals("")) {
                                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                                    on7Var3.f(null);
                                    return fgfVar;
                                }
                                u38 u38Var = new u38("X-Crashlytics-Installation-ID", str);
                                u38 u38Var2 = new u38("X-Crashlytics-Device-Model", e(Build.MANUFACTURER + Build.MODEL));
                                String str2 = Build.VERSION.INCREMENTAL;
                                str2.getClass();
                                u38 u38Var3 = new u38("X-Crashlytics-OS-Build-Version", e(str2));
                                String str3 = Build.VERSION.RELEASE;
                                str3.getClass();
                                u38 u38Var4 = new u38("X-Crashlytics-OS-Display-Version", e(str3));
                                this.c.getClass();
                                Map c = bp6.c(u38Var, u38Var2, u38Var3, u38Var4, new u38("X-Crashlytics-API-Client-Version", "3.0.8"));
                                Log.d("FirebaseSessions", "Fetching settings from server.");
                                pe9 pe9Var = this.d;
                                gj1 gj1Var = new gj1(this, hx2Var2, (byte) 7);
                                h83 h83Var = new h83(2, null, (byte) 1);
                                me9Var.a = on7Var3;
                                me9Var.d = 3;
                                Object c2 = w4h.c(pe9Var.b, new oe9(pe9Var, c, gj1Var, h83Var, null), me9Var);
                                if (c2 != dy2Var) {
                                    c2 = fgfVar;
                                }
                                if (c2 != dy2Var) {
                                    on7Var2 = on7Var3;
                                    on7Var2.f(null);
                                    return fgfVar;
                                }
                                return dy2Var;
                            } catch (Throwable th) {
                                th = th;
                                on7Var2 = on7Var3;
                            }
                        } else {
                            if (i != 3) {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            on7Var2 = me9Var.a;
                            try {
                                x7i.b(obj);
                                on7Var2.f(null);
                                return fgfVar;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        on7Var2.f(null);
                        throw th;
                    }
                    on7 on7Var4 = me9Var.a;
                    x7i.b(obj);
                    on7Var = on7Var4;
                }
                if (nfaVar.b()) {
                    Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                    on7Var.f(null);
                    return fgfVar;
                }
                fk7 fk7Var = wt5.c;
                al4 al4Var = this.b;
                me9Var.a = on7Var;
                me9Var.d = 2;
                Object f = fk7Var.f(al4Var, me9Var);
                if (f != dy2Var) {
                    on7Var3 = on7Var;
                    obj = f;
                    str = ((wt5) obj).a;
                    if (!str.equals("")) {
                    }
                }
                return dy2Var;
            }
        }
        me9Var = new me9(this, (ix2) hx2Var);
        Object obj2 = me9Var.b;
        i = me9Var.d;
        nfaVar = this.e;
        fgf fgfVar2 = fgf.a;
        hx2 hx2Var22 = null;
        dy2 dy2Var2 = dy2.a;
        if (i != 0) {
        }
        if (nfaVar.b()) {
        }
    }

    @Override // qfa
    public final Boolean b() {
        return this.e.a().a;
    }

    @Override // qfa
    public final bu3 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        int i = bu3.d;
        return new bu3(lvh.c(num.intValue(), fu3.d));
    }

    @Override // qfa
    public final Double d() {
        return this.e.a().b;
    }
}
