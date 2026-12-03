// default package

import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class oo6 extends n3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ ro6 c;

    public oo6(Map.Entry entry, ro6 ro6Var) {
        super((byte) 0, false);
        this.b = entry;
        this.c = ro6Var;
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
