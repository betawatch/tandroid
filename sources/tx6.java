// default package

import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tx6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ wx6 c;

    public tx6(Map.Entry entry, wx6 wx6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = wx6Var;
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
