// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jn7 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn7(nn7 nn7Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.b = nn7Var;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        nn7 nn7Var = this.b;
        switch (b) {
            case 0:
                return new jn7(nn7Var, wy2Var, (byte) 0);
            default:
                return new jn7(nn7Var, wy2Var, (byte) 1);
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((jn7) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = ula.b;
        nn7 nn7Var = this.b;
        e6f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((ula) nn7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((ula) nn7Var.i.getValue()).a));
        }
    }
}
