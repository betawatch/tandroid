// default package

import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oy6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ ry6 c;

    public oy6(Map.Entry entry, ry6 ry6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ry6Var;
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
