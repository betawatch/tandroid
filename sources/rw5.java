// default package

import java.util.Iterator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rw5 extends v6c {
    public final /* synthetic */ gt4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw5(Iterator it, gt4 gt4Var) {
        super(it);
        this.b = gt4Var;
    }

    @Override // v6c
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
