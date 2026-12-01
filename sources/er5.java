// default package

import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class er5 extends jp {
    public final be9 D() {
        if (this.b == 0) {
            return be9.r;
        }
        return new be9(this.b, (Object[]) this.c);
    }

    public final void E(w6c w6cVar, String str) {
        super.x(w6cVar, str);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // jp
    public final tr5 f() {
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
