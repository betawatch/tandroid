// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lq6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ oq6 c;

    public lq6(Map.Entry entry, oq6 oq6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = oq6Var;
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
