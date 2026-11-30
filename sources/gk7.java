// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gk7 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk7(kk7 kk7Var, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.b = kk7Var;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kk7 kk7Var = this.b;
        switch (b) {
            case 0:
                return new gk7(kk7Var, ix2Var, (byte) 0);
            default:
                return new gk7(kk7Var, ix2Var, (byte) 1);
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((gk7) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = lha.b;
        kk7 kk7Var = this.b;
        k0f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((lha) kk7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((lha) kk7Var.i.getValue()).a));
        }
    }
}
