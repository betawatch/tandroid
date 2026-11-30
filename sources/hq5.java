// default package

import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hq5 extends kp {
    public final xc9 E() {
        if (this.b == 0) {
            return xc9.r;
        }
        return new xc9(this.b, (Object[]) this.c);
    }

    public final void F(r5c r5cVar, String str) {
        super.x(r5cVar, str);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // kp
    public final wq5 e() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // kp
    public final kp x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // kp
    public final kp y(Set set) {
        super.y(set);
        return this;
    }
}
