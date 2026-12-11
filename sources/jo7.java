// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jo7 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo7(no7 no7Var, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.b = no7Var;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        no7 no7Var = this.b;
        switch (b) {
            case 0:
                return new jo7(no7Var, dz2Var, (byte) 0);
            default:
                return new jo7(no7Var, dz2Var, (byte) 1);
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
        }
        return ((jo7) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = vma.b;
        no7 no7Var = this.b;
        w6f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((vma) no7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((vma) no7Var.i.getValue()).a));
        }
    }
}
