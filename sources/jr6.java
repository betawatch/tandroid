// default package

import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jr6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ mr6 c;

    public jr6(Map.Entry entry, mr6 mr6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = mr6Var;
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
