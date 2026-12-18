// default package

import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jf4 extends a9a {
    public final HashMap e = new HashMap();

    @Override // a9a
    public final x8a f(Object obj) {
        return (x8a) this.e.get(obj);
    }

    @Override // a9a
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
