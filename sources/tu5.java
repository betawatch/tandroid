// default package

import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tu5 extends wq {
    public final nh9 D() {
        if (this.b == 0) {
            return nh9.r;
        }
        return new nh9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // wq
    public final hv5 e() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // wq
    public final wq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // wq
    public final wq y(Set set) {
        super.y(set);
        return this;
    }
}
