// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dq7 extends x43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq7(x43 x43Var) {
        super((byte) 0);
        x43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) x43Var.a);
    }

    @Override // x43
    public final Object b(w43 w43Var) {
        return ((LinkedHashMap) this.a).get(w43Var);
    }

    public dq7() {
        this(v43.b);
    }
}
