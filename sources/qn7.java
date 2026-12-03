// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
