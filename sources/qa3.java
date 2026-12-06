// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qa3 extends cz2 {
    public mf9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ sa3 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa3(sa3 sa3Var, cz2 cz2Var) {
        super(cz2Var);
        this.c = sa3Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.i(null, false, this);
    }
}
