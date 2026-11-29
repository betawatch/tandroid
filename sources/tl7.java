// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tl7 extends k33 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl7(k33 k33Var) {
        super((byte) 0);
        k33Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) k33Var.a);
    }

    @Override // k33
    public final Object b(j33 j33Var) {
        return ((LinkedHashMap) this.a).get(j33Var);
    }

    public tl7() {
        this(i33.b);
    }
}
