// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dlb extends pkb {
    public sr1 H;
    public final int w;
    public final int x;
    public int y;

    public dlb(Context context, int i, int i2, fi0 fi0Var, int i3) {
        super(context, i2, fi0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // pkb
    public final void b(rkb rkbVar) {
        int i;
        if (rkbVar == null || (i = this.y) < 0) {
            return;
        }
        rkbVar.a(this.w, this.x, i, this.H);
    }
}
