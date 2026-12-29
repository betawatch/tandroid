// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kr7 extends a43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr7(a43 a43Var) {
        super((byte) 0);
        a43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) a43Var.a);
    }

    @Override // a43
    public final Object b(z33 z33Var) {
        return ((LinkedHashMap) this.a).get(z33Var);
    }

    public kr7() {
        this(y33.b);
    }
}
