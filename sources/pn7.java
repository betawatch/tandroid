// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pn7 extends b43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn7(b43 b43Var) {
        super((byte) 0);
        b43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) b43Var.a);
    }

    @Override // b43
    public final Object b(a43 a43Var) {
        return ((LinkedHashMap) this.a).get(a43Var);
    }

    public pn7() {
        this(z33.b);
    }
}
