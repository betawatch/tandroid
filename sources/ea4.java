// default package

import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
