// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oq7 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oq7(sq7 sq7Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.b = sq7Var;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        sq7 sq7Var = this.b;
        switch (b) {
            case 0:
                return new oq7(sq7Var, wy2Var, (byte) 0);
            default:
                return new oq7(sq7Var, wy2Var, (byte) 1);
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((oq7) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = bpa.b;
        sq7 sq7Var = this.b;
        wzh.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((bpa) sq7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((bpa) sq7Var.i.getValue()).a));
        }
    }
}
