// default package

import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class no6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ qo6 c;

    public no6(Map.Entry entry, qo6 qo6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = qo6Var;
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
