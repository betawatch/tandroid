// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nw7 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nw7(rw7 rw7Var, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.b = rw7Var;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        rw7 rw7Var = this.b;
        switch (b) {
            case 0:
                return new nw7(rw7Var, p13Var, (byte) 0);
            default:
                return new nw7(rw7Var, p13Var, (byte) 1);
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
        }
        return ((nw7) create(k23Var, p13Var)).invokeSuspend(rdeVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = qxa.b;
        rw7 rw7Var = this.b;
        q5h.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((qxa) rw7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((qxa) rw7Var.i.getValue()).a));
        }
    }
}
