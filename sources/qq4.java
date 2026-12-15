// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class qq4 extends rz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ rq4 c;
    public rq4 d;
    public lq4 e;
    public g1a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq4(rq4 rq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = rq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.g(null, this);
    }
}
