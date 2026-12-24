// default package

import java.util.Set;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class av5 extends kq {
    public final fk9 D() {
        if (this.b == 0) {
            return fk9.r;
        }
        return new fk9(this.b, (Object[]) this.c);
    }

    public final void E(sec secVar, String str) {
        super.x(secVar, str);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // kq
    public final pv5 e() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // kq
    public final kq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // kq
    public final kq y(Set set) {
        super.y(set);
        return this;
    }
}
