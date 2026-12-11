// default package

import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qt5 extends jq {
    public final ch9 E() {
        if (this.b == 0) {
            return ch9.r;
        }
        return new ch9(this.b, (Object[]) this.c);
    }

    public final void F(z9c z9cVar, String str) {
        super.w(z9cVar, str);
    }

    public final void G(Set set) {
        super.x(set);
    }

    @Override // jq
    public final fu5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // jq
    public final jq w(Object obj, Object obj2) {
        super.w(obj, obj2);
        return this;
    }

    @Override // jq
    public final jq x(Set set) {
        super.x(set);
        return this;
    }
}
