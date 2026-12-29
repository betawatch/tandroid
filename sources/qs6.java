// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qs6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ ts6 c;

    public qs6(Map.Entry entry, ts6 ts6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ts6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.m(entry.getKey(), entry.getValue());
    }
}
