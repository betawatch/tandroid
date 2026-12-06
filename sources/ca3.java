// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ca3 extends cz2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ da3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca3(da3 da3Var, bz2 bz2Var) {
        super(bz2Var);
        this.c = da3Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
