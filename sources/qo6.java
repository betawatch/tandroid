// default package

import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qo6 implements xu4 {
    public final /* synthetic */ so6 a;

    public qo6(so6 so6Var) {
        this.a = so6Var;
    }

    @Override // xu4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        so6 so6Var = this.a;
        so6Var.getClass();
        entry.getClass();
        return new po6(entry, so6Var);
    }
}
