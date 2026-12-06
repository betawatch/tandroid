// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gra extends cz2 {
    public String a;
    public era b;
    public /* synthetic */ Object c;
    public final /* synthetic */ hra d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gra(hra hraVar, bz2 bz2Var) {
        super(bz2Var);
        this.d = hraVar;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
