// default package

import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h06 extends jr {
    public final tp9 E() {
        if (this.b == 0) {
            return tp9.r;
        }
        return new tp9(this.b, (Object[]) this.c);
    }

    public final void F(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // jr
    public final v06 f() {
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
