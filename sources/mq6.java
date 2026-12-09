// default package

import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mq6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ pq6 c;

    public mq6(Map.Entry entry, pq6 pq6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = pq6Var;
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
