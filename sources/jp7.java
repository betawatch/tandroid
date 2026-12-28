// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jp7 extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp7(np7 np7Var, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.b = np7Var;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        np7 np7Var = this.b;
        switch (b) {
            case 0:
                return new jp7(np7Var, uy2Var, (byte) 0);
            default:
                return new jp7(np7Var, uy2Var, (byte) 1);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
        }
        return ((jp7) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = gna.b;
        np7 np7Var = this.b;
        gwh.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((gna) np7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((gna) np7Var.i.getValue()).a));
        }
    }
}
