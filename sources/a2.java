// default package

import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class a2 implements qv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a2(bm5 bm5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override // qv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        fjc fjcVar = fjc.a;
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
                    return fjcVar;
                }
                by5.e("executor");
                throw null;
            case 2:
                i53 i53Var = (i53) obj2;
                mz4 mz4Var = (mz4) obj;
                mz4Var.getClass();
                i53Var.f().execute(new h53(i53Var, mz4Var, b2));
                return fjcVar;
            case 3:
                p53 p53Var = (p53) obj2;
                o33 o33Var2 = (o33) obj;
                o33Var2.getClass();
                Executor executor2 = p53Var.g;
                if (executor2 != null) {
                    executor2.execute(new o53(p53Var, o33Var2, b2));
                    return fjcVar;
                }
                by5.e("executor");
                throw null;
            case 4:
                q03 q03Var = (q03) obj;
                q03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", q03Var);
                return new qia(((ria) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                aq7 aq7Var = (aq7) obj;
                aq7Var.c(bm5.d, str);
                bm5.f(aq7Var, str);
                return null;
            case 6:
                ((gq7) obj2).f(null);
                return fjcVar;
            default:
                lp8 lp8Var = (lp8) obj2;
                int intValue = ((Integer) obj).intValue();
                return lp8Var.e[intValue] + ": " + lp8Var.i(intValue).a();
        }
    }

    public /* synthetic */ a2(gq7 gq7Var, fq7 fq7Var) {
        this.a = (byte) 6;
        this.b = gq7Var;
    }

    public /* synthetic */ a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
