// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iq4 extends hz2 {
    public jq4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jq4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq4(jq4 jq4Var, gz2 gz2Var) {
        super(gz2Var);
        this.d = jq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
