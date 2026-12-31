// default package

import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qa4 extends mw9 {
    public final HashMap e = new HashMap();

    @Override // mw9
    public final jw9 c(Object obj) {
        return (jw9) this.e.get(obj);
    }

    @Override // mw9
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
