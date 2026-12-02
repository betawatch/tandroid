// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class im7 extends blb implements gu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im7(mm7 mm7Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.b = mm7Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        mm7 mm7Var = this.b;
        switch (b) {
            case 0:
                return new im7(mm7Var, dy2Var, (byte) 0);
            default:
                return new im7(mm7Var, dy2Var, (byte) 1);
        }
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((im7) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = xja.b;
        mm7 mm7Var = this.b;
        m3f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((xja) mm7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((xja) mm7Var.i.getValue()).a));
        }
    }
}
