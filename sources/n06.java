// default package

import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n06 extends lr {
    public final yp9 D() {
        if (this.b == 0) {
            return yp9.r;
        }
        return new yp9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override // lr
    public final b16 f() {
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
