// default package

import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kr6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ nr6 c;

    public kr6(Map.Entry entry, nr6 nr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = nr6Var;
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
