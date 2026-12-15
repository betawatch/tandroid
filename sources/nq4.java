// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class nq4 extends rz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ oq4 c;
    public oq4 d;
    public iq4 e;
    public a1a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq4(oq4 oq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = oq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.g(null, this);
    }
}
