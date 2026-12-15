// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jr6 implements dw4 {
    public final /* synthetic */ lr6 a;

    public jr6(lr6 lr6Var) {
        this.a = lr6Var;
    }

    @Override // dw4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        lr6 lr6Var = this.a;
        lr6Var.getClass();
        entry.getClass();
        return new ir6(entry, lr6Var);
    }
}
