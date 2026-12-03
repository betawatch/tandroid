// default package

import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
