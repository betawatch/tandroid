// default package

import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lg4 extends o9a {
    public final HashMap e = new HashMap();

    @Override // o9a
    public final l9a c(Object obj) {
        return (l9a) this.e.get(obj);
    }

    @Override // o9a
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
