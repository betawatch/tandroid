// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tj7 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj7(xj7 xj7Var, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.b = xj7Var;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        xj7 xj7Var = this.b;
        switch (b) {
            case 0:
                return new tj7(xj7Var, iw2Var, (byte) 0);
            default:
                return new tj7(xj7Var, iw2Var, (byte) 1);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        cx2 cx2Var = (cx2) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((tj7) create(cx2Var, iw2Var)).invokeSuspend(egfVar);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = zda.b;
        xj7 xj7Var = this.b;
        d8i.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((zda) xj7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((zda) xj7Var.i.getValue()).a));
        }
    }
}
