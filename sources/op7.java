// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class op7 extends m43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op7(m43 m43Var) {
        super((byte) 0);
        m43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) m43Var.a);
    }

    @Override // m43
    public final Object b(l43 l43Var) {
        return ((LinkedHashMap) this.a).get(l43Var);
    }

    public op7() {
        this(k43.b);
    }
}
