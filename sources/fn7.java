// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fn7 extends m23 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn7(m23 m23Var) {
        super((byte) 0);
        m23Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) m23Var.a);
    }

    @Override // m23
    public final Object b(l23 l23Var) {
        return ((LinkedHashMap) this.a).get(l23Var);
    }

    public fn7() {
        this(k23.b);
    }
}
