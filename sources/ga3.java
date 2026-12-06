// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ga3 extends cz2 {
    public Object a;
    public sa3 b;
    public qr2 c;
    public /* synthetic */ Object d;
    public final /* synthetic */ sa3 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga3(sa3 sa3Var, cz2 cz2Var) {
        super(cz2Var);
        this.e = sa3Var;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.d(null, this);
    }
}
