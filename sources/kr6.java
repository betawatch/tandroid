// default package

import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kr6 implements gx4 {
    public final /* synthetic */ mr6 a;

    public kr6(mr6 mr6Var) {
        this.a = mr6Var;
    }

    @Override // gx4
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        mr6 mr6Var = this.a;
        mr6Var.getClass();
        entry.getClass();
        return new jr6(entry, mr6Var);
    }
}
