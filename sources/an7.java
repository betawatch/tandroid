// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class an7 extends i33 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an7(i33 i33Var) {
        super((byte) 0);
        i33Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) i33Var.a);
    }

    @Override // i33
    public final Object b(h33 h33Var) {
        return ((LinkedHashMap) this.a).get(h33Var);
    }

    public an7() {
        this(g33.b);
    }
}
