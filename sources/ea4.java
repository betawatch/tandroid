// default package

import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ea4 extends ix9 {
    public final HashMap e = new HashMap();

    @Override // ix9
    public final fx9 h(Object obj) {
        return (fx9) this.e.get(obj);
    }

    @Override // ix9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
