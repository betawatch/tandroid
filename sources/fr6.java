// default package

import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fr6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ ir6 c;

    public fr6(Map.Entry entry, ir6 ir6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ir6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.e(entry.getKey(), entry.getValue());
    }
}
