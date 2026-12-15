// default package

import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gr6 implements aw4 {
    public final /* synthetic */ ir6 a;

    public gr6(ir6 ir6Var) {
        this.a = ir6Var;
    }

    @Override // aw4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ir6 ir6Var = this.a;
        ir6Var.getClass();
        entry.getClass();
        return new fr6(entry, ir6Var);
    }
}
