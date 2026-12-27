// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fg4 extends h9a {
    public final HashMap e = new HashMap();

    @Override // h9a
    public final e9a c(Object obj) {
        return (e9a) this.e.get(obj);
    }

    @Override // h9a
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
