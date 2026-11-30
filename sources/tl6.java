// default package

import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tl6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ wl6 c;

    public tl6(Map.Entry entry, wl6 wl6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = wl6Var;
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
