// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jp7 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp7(np7 np7Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.b = np7Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        np7 np7Var = this.b;
        switch (b) {
            case 0:
                return new jp7(np7Var, qz2Var, (byte) 0);
            default:
                return new jp7(np7Var, qz2Var, (byte) 1);
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((jp7) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = ioa.b;
        np7 np7Var = this.b;
        c9f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((ioa) np7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((ioa) np7Var.i.getValue()).a));
        }
    }
}
