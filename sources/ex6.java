// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ex6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ hx6 c;

    public ex6(Map.Entry entry, hx6 hx6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = hx6Var;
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
