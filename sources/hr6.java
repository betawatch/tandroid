// default package

import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hr6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ kr6 c;

    public hr6(Map.Entry entry, kr6 kr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = kr6Var;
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
