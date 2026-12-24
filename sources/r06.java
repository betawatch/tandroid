// default package

import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class r06 extends lr {
    public final yq9 D() {
        if (this.b == 0) {
            return yq9.r;
        }
        return new yq9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // lr
    public final f16 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // lr
    public final lr x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // lr
    public final lr y(Set set) {
        super.y(set);
        return this;
    }
}
