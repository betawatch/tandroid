// default package

import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qc4 extends r0a {
    public final HashMap e = new HashMap();

    @Override // r0a
    public final o0a c(Object obj) {
        return (o0a) this.e.get(obj);
    }

    @Override // r0a
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
