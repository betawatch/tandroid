// default package

import java.util.Set;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rt5 extends jq {
    public final lh9 D() {
        if (this.b == 0) {
            return lh9.r;
        }
        return new lh9(this.b, (Object[]) this.c);
    }

    public final void E(fac facVar, String str) {
        super.x(facVar, str);
    }

    public final void G(Set set) {
        super.y(set);
    }

    @Override // jq
    public final gu5 f() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // jq
    public final jq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override // jq
    public final jq y(Set set) {
        super.y(set);
        return this;
    }
}
