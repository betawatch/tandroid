// default package

import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j94 extends fw9 {
    public final HashMap e = new HashMap();

    @Override // fw9
    public final cw9 h(Object obj) {
        return (cw9) this.e.get(obj);
    }

    @Override // fw9
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
