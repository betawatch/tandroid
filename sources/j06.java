// default package

import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j06 extends jr {
    public final sq9 E() {
        if (this.b == 0) {
            return sq9.r;
        }
        return new sq9(this.b, (Object[]) this.c);
    }

    public final void F(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // jr
    public final x06 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // jr
    public final jr x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // jr
    public final jr y(Set set) {
        super.y(set);
        return this;
    }
}
