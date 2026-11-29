// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class om6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ rm6 c;

    public om6(Map.Entry entry, rm6 rm6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = rm6Var;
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
