// default package

import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gb4 extends l0a {
    public final HashMap e = new HashMap();

    @Override // l0a
    public final i0a h(Object obj) {
        return (i0a) this.e.get(obj);
    }

    @Override // l0a
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
