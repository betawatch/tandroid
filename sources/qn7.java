// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qn7 extends c43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn7(c43 c43Var) {
        super((byte) 0);
        c43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) c43Var.a);
    }

    @Override // c43
    public final Object b(b43 b43Var) {
        return ((LinkedHashMap) this.a).get(b43Var);
    }

    public qn7() {
        this(a43.b);
    }
}
