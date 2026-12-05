// default package

import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class u93 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u93(fga fgaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.b = fgaVar;
    }

    @Override // og0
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
                return new u93((fga) this.b, wy2Var);
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return ((u93) create((o7b) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 1:
                ((u93) create((String) obj, (wy2) obj2)).invokeSuspend(vgcVar);
                return vgcVar;
            default:
                return ((u93) create((fga) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        }
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                e6f.b(obj);
                return Boolean.valueOf(!(((o7b) this.b) instanceof yk4));
            case 1:
                e6f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return vgc.a;
            default:
                e6f.b(obj);
                return (fga) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u93(int i, wy2 wy2Var, byte b) {
        super(i, wy2Var);
        this.a = b;
    }
}
