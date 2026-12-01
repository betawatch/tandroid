// default package

import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
