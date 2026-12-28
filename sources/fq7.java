// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fq7 extends z33 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq7(z33 z33Var) {
        super((byte) 0);
        z33Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) z33Var.a);
    }

    @Override // z33
    public final Object b(y33 y33Var) {
        return ((LinkedHashMap) this.a).get(y33Var);
    }

    public fq7() {
        this(x33.b);
    }
}
