// default package

import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class b93 extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b93(iea ieaVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.a = (byte) 2;
        this.b = ieaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        switch (this.a) {
            case 0:
                b93 b93Var = new b93(2, dy2Var, (byte) 0);
                b93Var.b = obj;
                return b93Var;
            case 1:
                b93 b93Var2 = new b93(2, dy2Var, (byte) 1);
                b93Var2.b = obj;
                return b93Var2;
            default:
                return new b93((iea) this.b, dy2Var);
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                return ((b93) create((g5b) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 1:
                ((b93) create((String) obj, (dy2) obj2)).invokeSuspend(jecVar);
                return jecVar;
            default:
                return ((b93) create((iea) obj, (dy2) obj2)).invokeSuspend(jecVar);
        }
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                l3f.b(obj);
                return Boolean.valueOf(!(((g5b) this.b) instanceof tj4));
            case 1:
                l3f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return jec.a;
            default:
                l3f.b(obj);
                return (iea) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b93(int i, dy2 dy2Var, byte b) {
        super(i, dy2Var);
        this.a = b;
    }
}
