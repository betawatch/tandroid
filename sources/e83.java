// default package

import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e83 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e83(yba ybaVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.a = (byte) 2;
        this.b = ybaVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        switch (this.a) {
            case 0:
                e83 e83Var = new e83(2, ix2Var, (byte) 0);
                e83Var.b = obj;
                return e83Var;
            case 1:
                e83 e83Var2 = new e83(2, ix2Var, (byte) 1);
                e83Var2.b = obj;
                return e83Var2;
            default:
                return new e83((yba) this.b, ix2Var);
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((e83) create((w2b) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 1:
                ((e83) create((String) obj, (ix2) obj2)).invokeSuspend(xbcVar);
                return xbcVar;
            default:
                return ((e83) create((yba) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        }
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                k0f.b(obj);
                return Boolean.valueOf(!(((w2b) this.b) instanceof pi4));
            case 1:
                k0f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return xbc.a;
            default:
                k0f.b(obj);
                return (yba) this.b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e83(int i, ix2 ix2Var, byte b) {
        super(i, ix2Var);
        this.a = b;
    }
}
