// default package

import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
