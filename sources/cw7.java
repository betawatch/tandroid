// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cw7 extends b63 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw7(b63 b63Var) {
        super((byte) 0);
        b63Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) b63Var.a);
    }

    @Override // b63
    public final Object b(a63 a63Var) {
        return ((LinkedHashMap) this.a).get(a63Var);
    }

    public cw7() {
        this(z53.b);
    }
}
