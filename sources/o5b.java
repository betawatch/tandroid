// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o5b extends a5b {
    public xo1 E;
    public final int w;
    public final int x;
    public int y;

    public o5b(Context context, int i, int i2, of0 of0Var, int i3) {
        super(context, i2, of0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // a5b
    public final void b(c5b c5bVar) {
        int i;
        if (c5bVar == null || (i = this.y) < 0) {
            return;
        }
        c5bVar.a(this.w, this.x, i, this.E);
    }
}
