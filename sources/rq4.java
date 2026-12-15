// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class rq4 extends rz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ u37 c;
    public u37 d;
    public kq4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq4(u37 u37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = u37Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.g(null, this);
    }
}
