// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kg4 extends cz2 {
    public lg4 a;
    public Object b;
    public Object c;
    public wg4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ lg4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg4(lg4 lg4Var, cz2 cz2Var) {
        super(cz2Var);
        this.f = lg4Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
