// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ux6 implements f15 {
    public final /* synthetic */ wx6 a;

    public ux6(wx6 wx6Var) {
        this.a = wx6Var;
    }

    @Override // f15
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        wx6 wx6Var = this.a;
        wx6Var.getClass();
        entry.getClass();
        return new tx6(entry, wx6Var);
    }
}
