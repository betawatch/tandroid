// default package

import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ir6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ lr6 c;

    public ir6(Map.Entry entry, lr6 lr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = lr6Var;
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
