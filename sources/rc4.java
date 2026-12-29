// default package

import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rc4 extends k2a {
    public final HashMap e = new HashMap();

    @Override // k2a
    public final h2a c(Object obj) {
        return (h2a) this.e.get(obj);
    }

    @Override // k2a
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
