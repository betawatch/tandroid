// default package

import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class az5 extends pac {
    public final /* synthetic */ kv4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az5(Iterator it, kv4 kv4Var) {
        super(it);
        this.b = kv4Var;
    }

    @Override // pac
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
