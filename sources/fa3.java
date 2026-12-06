// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fa3 extends cz2 {
    public sa3 a;
    public qo7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ sa3 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa3(sa3 sa3Var, cz2 cz2Var) {
        super(cz2Var);
        this.d = sa3Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
