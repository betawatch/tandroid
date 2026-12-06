// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fp6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ ip6 c;

    public fp6(Map.Entry entry, ip6 ip6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ip6Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.i(entry.getKey(), entry.getValue());
    }
}
