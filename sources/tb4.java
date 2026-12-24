// default package

import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tb4 extends h3a {
    public final HashMap e = new HashMap();

    @Override // h3a
    public final e3a c(Object obj) {
        return (e3a) this.e.get(obj);
    }

    @Override // h3a
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
