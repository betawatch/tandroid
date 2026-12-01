// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ea4 extends ix9 {
    public final HashMap e = new HashMap();

    @Override // ix9
    public final fx9 h(Object obj) {
        return (fx9) this.e.get(obj);
    }

    @Override // ix9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
