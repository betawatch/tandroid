// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tp4 extends cz2 {
    public Throwable a;
    public /* synthetic */ Object b;
    public int c;

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= TLObject.FLAG_31;
        return eve.a(null, null, null, this);
    }
}
