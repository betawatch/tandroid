// default package

import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kz5 extends lq {
    public final gp9 D() {
        if (this.b == 0) {
            return gp9.r;
        }
        return new gp9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // lq
    public final yz5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // lq
    public final lq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // lq
    public final lq y(Set set) {
        super.y(set);
        return this;
    }
}
