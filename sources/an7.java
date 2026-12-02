// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
