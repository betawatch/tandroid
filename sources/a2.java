// default package

import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class a2 implements st4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a2(ti5 ti5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override // st4
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        lec lecVar = lec.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return obj == ((z2) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                v23 v23Var = (v23) obj2;
                z13 z13Var = (z13) obj;
                z13Var.getClass();
                Executor executor = v23Var.g;
                if (executor != null) {
                    executor.execute(new r23(v23Var, z13Var, (byte) 0));
                    return lecVar;
                }
                uu5.e("executor");
                throw null;
            case 2:
                t33 t33Var = (t33) obj2;
                mx4 mx4Var = (mx4) obj;
                mx4Var.getClass();
                t33Var.f().execute(new s33(t33Var, mx4Var, b2));
                return lecVar;
            case 3:
                a43 a43Var = (a43) obj2;
                z13 z13Var2 = (z13) obj;
                z13Var2.getClass();
                Executor executor2 = a43Var.g;
                if (executor2 != null) {
                    executor2.execute(new z33(a43Var, z13Var2, b2));
                    return lecVar;
                }
                uu5.e("executor");
                throw null;
            case 4:
                dz2 dz2Var = (dz2) obj;
                dz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", dz2Var);
                return new mea(((nea) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                dn7 dn7Var = (dn7) obj;
                dn7Var.c(ti5.d, str);
                ti5.f(dn7Var, str);
                return null;
            case 6:
                ((jn7) obj2).f(null);
                return lecVar;
            default:
                kl8 kl8Var = (kl8) obj2;
                int intValue = ((Integer) obj).intValue();
                return kl8Var.e[intValue] + ": " + kl8Var.i(intValue).a();
        }
    }

    public /* synthetic */ a2(jn7 jn7Var, in7 in7Var) {
        this.a = (byte) 6;
        this.b = jn7Var;
    }

    public /* synthetic */ a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
