// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bp7 extends k43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp7(k43 k43Var) {
        super((byte) 0);
        k43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) k43Var.a);
    }

    @Override // k43
    public final Object b(j43 j43Var) {
        return ((LinkedHashMap) this.a).get(j43Var);
    }

    public bp7() {
        this(i43.b);
    }
}
