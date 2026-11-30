// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q2e extends o23 {
    public final ui7 b;

    public q2e(ui7 ui7Var) {
        super((byte) 4);
        this.b = ui7Var;
    }

    @Override // o23
    public final Object a(Object obj) {
        oo5 oo5Var = (oo5) obj;
        Context b = this.b.b();
        a25.b.getClass();
        return new qle(oo5Var, u25.a(b) >= 204700000 ? new usc(b, oo5Var) : new r31(b, oo5Var), ref.c());
    }
}
