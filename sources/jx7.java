// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jx7 extends x63 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx7(x63 x63Var) {
        super((byte) 0);
        x63Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) x63Var.a);
    }

    @Override // x63
    public final Object b(w63 w63Var) {
        return ((LinkedHashMap) this.a).get(w63Var);
    }

    public jx7() {
        this(v63.b);
    }
}
