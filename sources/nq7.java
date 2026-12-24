// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class nq7 extends lsb implements ow4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rq7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nq7(rq7 rq7Var, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.b = rq7Var;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                return new nq7(rq7Var, nz2Var, (byte) 0);
            default:
                return new nq7(rq7Var, nz2Var, (byte) 1);
        }
    }

    @Override // ow4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
        }
        return ((nq7) create(i03Var, nz2Var)).invokeSuspend(emcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = iqa.b;
        rq7 rq7Var = this.b;
        icf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((iqa) rq7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((iqa) rq7Var.i.getValue()).a));
        }
    }
}
