// default package

import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class u93 extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u93(xea xeaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.b = xeaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                u93 u93Var = new u93(2, wy2Var, (byte) 0);
                u93Var.b = obj;
                return u93Var;
            case 1:
                u93 u93Var2 = new u93(2, wy2Var, (byte) 1);
                u93Var2.b = obj;
                return u93Var2;
            default:
                return new u93((xea) this.b, wy2Var);
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                return ((u93) create((z5b) obj, (wy2) obj2)).invokeSuspend(ffcVar);
            case 1:
                ((u93) create((String) obj, (wy2) obj2)).invokeSuspend(ffcVar);
                return ffcVar;
            default:
                return ((u93) create((xea) obj, (wy2) obj2)).invokeSuspend(ffcVar);
        }
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                j4f.b(obj);
                return Boolean.valueOf(!(((z5b) this.b) instanceof mk4));
            case 1:
                j4f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return ffc.a;
            default:
                j4f.b(obj);
                return (xea) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u93(int i, wy2 wy2Var, byte b) {
        super(i, wy2Var);
        this.a = b;
    }
}
