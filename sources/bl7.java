// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bl7 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bl7(fl7 fl7Var, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.b = fl7Var;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        fl7 fl7Var = this.b;
        switch (b) {
            case 0:
                return new bl7(fl7Var, fy2Var, (byte) 0);
            default:
                return new bl7(fl7Var, fy2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((bl7) create(az2Var, fy2Var)).invokeSuspend(iccVar);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = sha.b;
        fl7 fl7Var = this.b;
        w0f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((sha) fl7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((sha) fl7Var.i.getValue()).a));
        }
    }
}
