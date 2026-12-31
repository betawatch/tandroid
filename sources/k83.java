// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class k83 extends ix2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ l83 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k83(l83 l83Var, hx2 hx2Var) {
        super(hx2Var);
        this.c = l83Var;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
