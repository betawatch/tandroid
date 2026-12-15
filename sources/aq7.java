// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class aq7 extends x43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq7(x43 x43Var) {
        super((byte) 0);
        x43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) x43Var.a);
    }

    @Override // x43
    public final Object b(w43 w43Var) {
        return ((LinkedHashMap) this.a).get(w43Var);
    }

    public aq7() {
        this(v43.b);
    }
}
