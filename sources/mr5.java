// default package

import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mr5 extends yq {
    public final vd9 H() {
        if (this.b == 0) {
            return vd9.r;
        }
        return new vd9(this.b, (Object[]) this.c);
    }

    public final void J(Object obj, Object obj2) {
        super.y(obj, obj2);
    }

    public final void K(Set set) {
        super.z(set);
    }

    @Override // yq
    public final zr5 g() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // yq
    public final yq y(Object obj, Object obj2) {
        super.y(obj, obj2);
        return this;
    }

    @Override // yq
    public final yq z(Set set) {
        super.z(set);
        return this;
    }
}
