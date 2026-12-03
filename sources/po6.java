// default package

import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class po6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ so6 c;

    public po6(Map.Entry entry, so6 so6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = so6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.d(entry.getKey(), entry.getValue());
    }
}
