// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class az9 extends cz2 {
    public zfa a;
    public qo7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ zfa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az9(zfa zfaVar, cz2 cz2Var) {
        super(cz2Var);
        this.d = zfaVar;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.F(this);
    }
}
