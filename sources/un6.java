// default package

import java.util.Map;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class un6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ xn6 c;

    public un6(Map.Entry entry, xn6 xn6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = xn6Var;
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
