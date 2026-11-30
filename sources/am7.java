// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class am7 extends o23 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am7(o23 o23Var) {
        super((byte) 0);
        o23Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) o23Var.a);
    }

    @Override // o23
    public final Object b(n23 n23Var) {
        return ((LinkedHashMap) this.a).get(n23Var);
    }

    public am7() {
        this(m23.b);
    }
}
