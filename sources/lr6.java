// default package

import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lr6 implements fw4 {
    public final /* synthetic */ nr6 a;

    public lr6(nr6 nr6Var) {
        this.a = nr6Var;
    }

    @Override // fw4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        nr6 nr6Var = this.a;
        nr6Var.getClass();
        entry.getClass();
        return new kr6(entry, nr6Var);
    }
}
