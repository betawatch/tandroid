// default package

import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dp5 extends kp {
    public final qb9 D() {
        if (this.b == 0) {
            return qb9.r;
        }
        return new qb9(this.b, (Object[]) this.c);
    }

    public final void F(k4c k4cVar, String str) {
        super.x(k4cVar, str);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // kp
    public final sp5 e() {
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
