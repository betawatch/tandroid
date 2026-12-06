// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u93 extends cz2 {
    public Object a;
    public Object b;
    public Object c;
    public of9 d;
    public sa3 e;
    public /* synthetic */ Object f;
    public final /* synthetic */ v93 h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u93(v93 v93Var, cz2 cz2Var) {
        super(cz2Var);
        this.h = v93Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        return this.h.a(null, this);
    }
}
