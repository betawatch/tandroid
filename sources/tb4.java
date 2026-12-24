// default package

import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
