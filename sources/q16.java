// default package

import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q16 extends e1f {
    public final /* synthetic */ hx4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q16(Iterator it, hx4 hx4Var) {
        super(it);
        this.b = hx4Var;
    }

    @Override // e1f
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
