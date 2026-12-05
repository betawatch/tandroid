// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bo7 extends b43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo7(b43 b43Var) {
        super((byte) 0);
        b43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) b43Var.a);
    }

    @Override // b43
    public final Object b(a43 a43Var) {
        return ((LinkedHashMap) this.a).get(a43Var);
    }

    public bo7() {
        this(z33.b);
    }
}
