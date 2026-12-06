// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ho7 extends g43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho7(g43 g43Var) {
        super((byte) 0);
        g43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) g43Var.a);
    }

    @Override // g43
    public final Object b(f43 f43Var) {
        return ((LinkedHashMap) this.a).get(f43Var);
    }

    public ho7() {
        this(e43.b);
    }
}
