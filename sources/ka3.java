// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ka3 extends cz2 {
    public sa3 a;
    public x7b b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ sa3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(sa3 sa3Var, bz2 bz2Var) {
        super(bz2Var);
        this.e = sa3Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
