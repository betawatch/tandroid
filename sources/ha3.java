// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ha3 extends hz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ ia3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha3(ia3 ia3Var, gz2 gz2Var) {
        super(gz2Var);
        this.c = ia3Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
