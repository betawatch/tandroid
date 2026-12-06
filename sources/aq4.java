// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class aq4 extends cz2 {
    public bq4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ bq4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq4(bq4 bq4Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = bq4Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
