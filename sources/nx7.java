// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nx7 extends f73 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx7(f73 f73Var) {
        super((byte) 0);
        f73Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) f73Var.a);
    }

    @Override // f73
    public final Object b(e73 e73Var) {
        return ((LinkedHashMap) this.a).get(e73Var);
    }

    public nx7() {
        this(d73.b);
    }
}
