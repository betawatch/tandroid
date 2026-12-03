// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oo6 implements vu4 {
    public final /* synthetic */ qo6 a;

    public oo6(qo6 qo6Var) {
        this.a = qo6Var;
    }

    @Override // vu4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        qo6 qo6Var = this.a;
        qo6Var.getClass();
        entry.getClass();
        return new no6(entry, qo6Var);
    }
}
