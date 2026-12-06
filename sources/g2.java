// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class g2 extends cz2 {
    public iz9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ he9 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(he9 he9Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = he9Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.j(null, this);
    }
}
