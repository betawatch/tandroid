// default package

import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ng4 extends oaa {
    public final HashMap e = new HashMap();

    @Override // oaa
    public final laa c(Object obj) {
        return (laa) this.e.get(obj);
    }

    @Override // oaa
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
