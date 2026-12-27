// default package

import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hy6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ ky6 c;

    public hy6(Map.Entry entry, ky6 ky6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ky6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.c(entry.getKey(), entry.getValue());
    }
}
