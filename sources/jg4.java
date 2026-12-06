// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jg4 extends cz2 {
    public lg4 a;
    public sf4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ lg4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg4(lg4 lg4Var, cz2 cz2Var) {
        super(cz2Var);
        this.e = lg4Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
