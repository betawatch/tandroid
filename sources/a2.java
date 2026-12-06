// default package

import android.util.Log;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class a2 implements av4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a2(dk5 dk5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override // av4
    public final Object invoke(Object obj) {
        byte b = this.a;
        byte b2 = 2;
        chc chcVar = chc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return obj == ((z2) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                t33 t33Var = (t33) obj2;
                x23 x23Var = (x23) obj;
                x23Var.getClass();
                Executor executor = t33Var.g;
                if (executor != null) {
                    executor.execute(new p33(t33Var, x23Var, (byte) 0));
                    return chcVar;
                }
                dw5.e("executor");
                throw null;
            case 2:
                q43 q43Var = (q43) obj2;
                wy4 wy4Var = (wy4) obj;
                wy4Var.getClass();
                q43Var.f().execute(new p43(q43Var, wy4Var, b2));
                return chcVar;
            case 3:
                x43 x43Var = (x43) obj2;
                x23 x23Var2 = (x23) obj;
                x23Var2.getClass();
                Executor executor2 = x43Var.g;
                if (executor2 != null) {
                    executor2.execute(new w43(x43Var, x23Var2, b2));
                    return chcVar;
                }
                dw5.e("executor");
                throw null;
            case 4:
                b03 b03Var = (b03) obj;
                b03Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", b03Var);
                return new tga(((uga) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                ko7 ko7Var = (ko7) obj;
                ko7Var.c(dk5.d, str);
                dk5.f(ko7Var, str);
                return null;
            case 6:
                ((qo7) obj2).f(null);
                return chcVar;
            default:
                on8 on8Var = (on8) obj2;
                int intValue = ((Integer) obj).intValue();
                return on8Var.e[intValue] + ": " + on8Var.i(intValue).a();
        }
    }

    public /* synthetic */ a2(qo7 qo7Var, po7 po7Var) {
        this.a = (byte) 6;
        this.b = qo7Var;
    }

    public /* synthetic */ a2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
