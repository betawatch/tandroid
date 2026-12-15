// default package

import org.telegram.tgnet.TLObject;

/* loaded from: classes.dex */
public final class oq4 extends rz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ pq4 c;
    public Object d;
    public lq4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq4(pq4 pq4Var, qz2 qz2Var) {
        super(qz2Var);
        this.c = pq4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.g(null, this);
    }
}
