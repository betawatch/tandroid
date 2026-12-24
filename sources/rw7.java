// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rw7 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rw7(vw7 vw7Var, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.b = vw7Var;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        vw7 vw7Var = this.b;
        switch (b) {
            case 0:
                return new rw7(vw7Var, x13Var, (byte) 0);
            default:
                return new rw7(vw7Var, x13Var, (byte) 1);
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((rw7) create(s23Var, x13Var)).invokeSuspend(nucVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = zxa.b;
        vw7 vw7Var = this.b;
        jmf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((zxa) vw7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((zxa) vw7Var.i.getValue()).a));
        }
    }
}
