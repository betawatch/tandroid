// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ip7 extends zpb implements gw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mp7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ip7(mp7 mp7Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.b = mp7Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        mp7 mp7Var = this.b;
        switch (b) {
            case 0:
                return new ip7(mp7Var, qz2Var, (byte) 0);
            default:
                return new ip7(mp7Var, qz2Var, (byte) 1);
        }
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((ip7) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = hoa.b;
        mp7 mp7Var = this.b;
        a9f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((hoa) mp7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((hoa) mp7Var.i.getValue()).a));
        }
    }
}
