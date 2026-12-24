// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fr7 extends t43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr7(t43 t43Var) {
        super((byte) 0);
        t43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) t43Var.a);
    }

    @Override // t43
    public final Object b(s43 s43Var) {
        return ((LinkedHashMap) this.a).get(s43Var);
    }

    public fr7() {
        this(r43.b);
    }
}
