// default package

import android.util.Log;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class u93 extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u93(yea yeaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.b = yeaVar;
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
                return new u93((yea) this.b, wy2Var);
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((u93) create((a6b) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                ((u93) create((String) obj, (wy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            default:
                return ((u93) create((yea) obj, (wy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                k4f.b(obj);
                return Boolean.valueOf(!(((a6b) this.b) instanceof nk4));
            case 1:
                k4f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return gfc.a;
            default:
                k4f.b(obj);
                return (yea) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u93(int i, wy2 wy2Var, byte b) {
        super(i, wy2Var);
        this.a = b;
    }
}
