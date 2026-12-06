// default package

import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ns5 extends cq {
    public final hg9 E() {
        if (this.b == 0) {
            return hg9.r;
        }
        return new hg9(this.b, (Object[]) this.c);
    }

    public final void F(l9c l9cVar, String str) {
        super.x(l9cVar, str);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // cq
    public final ct5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // cq
    public final cq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // cq
    public final cq y(Set set) {
        super.y(set);
        return this;
    }
}
