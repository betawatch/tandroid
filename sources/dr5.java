// default package

import java.util.Set;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dr5 extends jp {
    public final ce9 D() {
        if (this.b == 0) {
            return ce9.r;
        }
        return new ce9(this.b, (Object[]) this.c);
    }

    public final void E(y6c y6cVar, String str) {
        super.x(y6cVar, str);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // jp
    public final sr5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // jp
    public final jp x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // jp
    public final jp y(Set set) {
        super.y(set);
        return this;
    }
}
