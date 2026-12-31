// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class im7 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im7(mm7 mm7Var, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.b = mm7Var;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        mm7 mm7Var = this.b;
        switch (b) {
            case 0:
                return new im7(mm7Var, hx2Var, (byte) 0);
            default:
                return new im7(mm7Var, hx2Var, (byte) 1);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((im7) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = pia.b;
        mm7 mm7Var = this.b;
        x7i.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((pia) mm7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((pia) mm7Var.i.getValue()).a));
        }
    }
}
