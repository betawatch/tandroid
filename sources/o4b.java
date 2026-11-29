// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o4b extends a4b {
    public vp1 E;
    public final int w;
    public final int x;
    public int y;

    public o4b(Context context, int i, int i2, og0 og0Var, int i3) {
        super(context, i2, og0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // a4b
    public final void b(c4b c4bVar) {
        int i;
        if (c4bVar == null || (i = this.y) < 0) {
            return;
        }
        c4bVar.a(this.w, this.x, i, this.E);
    }
}
