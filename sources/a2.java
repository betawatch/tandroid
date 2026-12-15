// default package

import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a2 implements tv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a2(em5 em5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        ojc ojcVar = ojc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return obj == ((z2) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                k43 k43Var = (k43) obj2;
                o33 o33Var = (o33) obj;
                o33Var.getClass();
                Executor executor = k43Var.g;
                if (executor != null) {
                    executor.execute(new g43(k43Var, o33Var, (byte) 0));
                    return ojcVar;
                }
                ey5.e("executor");
                throw null;
            case 2:
                i53 i53Var = (i53) obj2;
                pz4 pz4Var = (pz4) obj;
                pz4Var.getClass();
                i53Var.f().execute(new h53(i53Var, pz4Var, b2));
                return ojcVar;
            case 3:
                p53 p53Var = (p53) obj2;
                o33 o33Var2 = (o33) obj;
                o33Var2.getClass();
                Executor executor2 = p53Var.g;
                if (executor2 != null) {
                    executor2.execute(new o53(p53Var, o33Var2, b2));
                    return ojcVar;
                }
                ey5.e("executor");
                throw null;
            case 4:
                q03 q03Var = (q03) obj;
                q03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", q03Var);
                return new uia(((via) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                eq7 eq7Var = (eq7) obj;
                eq7Var.c(em5.d, str);
                em5.f(eq7Var, str);
                return null;
            case 6:
                ((kq7) obj2).f(null);
                return ojcVar;
            default:
                pp8 pp8Var = (pp8) obj2;
                int intValue = ((Integer) obj).intValue();
                return pp8Var.e[intValue] + ": " + pp8Var.i(intValue).a();
        }
    }

    public /* synthetic */ a2(kq7 kq7Var, jq7 jq7Var) {
        this.a = (byte) 6;
        this.b = kq7Var;
    }

    public /* synthetic */ a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
