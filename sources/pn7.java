// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pn7 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn7(tn7 tn7Var, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.b = tn7Var;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        tn7 tn7Var = this.b;
        switch (b) {
            case 0:
                return new pn7(tn7Var, bz2Var, (byte) 0);
            default:
                return new pn7(tn7Var, bz2Var, (byte) 1);
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((pn7) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = gma.b;
        tn7 tn7Var = this.b;
        i6f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((gma) tn7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((gma) tn7Var.i.getValue()).a));
        }
    }
}
