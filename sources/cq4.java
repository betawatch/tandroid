// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cq4 extends cz2 {
    public dq4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ dq4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq4(dq4 dq4Var, bz2 bz2Var) {
        super(bz2Var);
        this.d = dq4Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
