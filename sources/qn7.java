// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qn7 extends b43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn7(b43 b43Var) {
        super((byte) 0);
        b43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) b43Var.a);
    }

    @Override // b43
    public final Object b(a43 a43Var) {
        return ((LinkedHashMap) this.a).get(a43Var);
    }

    public qn7() {
        this(z33.b);
    }
}
