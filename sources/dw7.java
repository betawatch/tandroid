// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dw7 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dw7(hw7 hw7Var, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.b = hw7Var;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        hw7 hw7Var = this.b;
        switch (b) {
            case 0:
                return new dw7(hw7Var, v13Var, (byte) 0);
            default:
                return new dw7(hw7Var, v13Var, (byte) 1);
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((dw7) create(q23Var, v13Var)).invokeSuspend(etcVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = ywa.b;
        hw7 hw7Var = this.b;
        blf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((ywa) hw7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((ywa) hw7Var.i.getValue()).a));
        }
    }
}
