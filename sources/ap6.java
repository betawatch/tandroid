// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ap6 implements fv4 {
    public final /* synthetic */ cp6 a;

    public ap6(cp6 cp6Var) {
        this.a = cp6Var;
    }

    @Override // fv4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        entry.getClass();
        return new zo6(entry, cp6Var);
    }
}
