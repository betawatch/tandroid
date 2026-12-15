// default package

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lp7 extends fqb implements jw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lp7(pp7 pp7Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.b = pp7Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        pp7 pp7Var = this.b;
        switch (b) {
            case 0:
                return new lp7(pp7Var, qz2Var, (byte) 0);
            default:
                return new lp7(pp7Var, qz2Var, (byte) 1);
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((lp7) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = koa.b;
        pp7 pp7Var = this.b;
        e9f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((koa) pp7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((koa) pp7Var.i.getValue()).a));
        }
    }
}
