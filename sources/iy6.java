// default package

import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class iy6 implements g15 {
    public final /* synthetic */ ky6 a;

    public iy6(ky6 ky6Var) {
        this.a = ky6Var;
    }

    @Override // g15
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        ky6 ky6Var = this.a;
        ky6Var.getClass();
        entry.getClass();
        return new hy6(entry, ky6Var);
    }
}
