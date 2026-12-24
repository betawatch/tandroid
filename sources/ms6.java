// default package

import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ms6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ ps6 c;

    public ms6(Map.Entry entry, ps6 ps6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ps6Var;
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
