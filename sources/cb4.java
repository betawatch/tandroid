// default package

import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cb4 extends qz9 {
    public final HashMap e = new HashMap();

    @Override // qz9
    public final nz9 h(Object obj) {
        return (nz9) this.e.get(obj);
    }

    @Override // qz9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
