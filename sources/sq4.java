// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class sq4 extends rz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ v37 c;
    public v37 d;
    public lq4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq4(v37 v37Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = v37Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.g(null, this);
    }
}
