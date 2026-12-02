// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class qn7 extends b43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn7(b43 b43Var) {
        super((byte) 0);
        b43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) b43Var.a);
    }

    @Override // b43
    public final Object b(a43 a43Var) {
        return ((LinkedHashMap) this.a).get(a43Var);
    }

    public qn7() {
        this(z33.b);
    }
}
