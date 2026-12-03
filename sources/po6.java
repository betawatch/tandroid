// default package

import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class po6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ so6 c;

    public po6(Map.Entry entry, so6 so6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = so6Var;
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
