// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bq7 extends x43 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq7(x43 x43Var) {
        super((byte) 0);
        x43Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) x43Var.a);
    }

    @Override // x43
    public final Object b(w43 w43Var) {
        return ((LinkedHashMap) this.a).get(w43Var);
    }

    public bq7() {
        this(v43.b);
    }
}
