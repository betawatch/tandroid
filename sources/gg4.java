// default package

import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gg4 extends gaa {
    public final HashMap e = new HashMap();

    @Override // gaa
    public final daa c(Object obj) {
        return (daa) this.e.get(obj);
    }

    @Override // gaa
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
