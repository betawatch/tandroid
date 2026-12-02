// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
