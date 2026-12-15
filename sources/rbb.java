// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rbb extends dbb {
    public eq1 E;
    public final int w;
    public final int x;
    public int y;

    public rbb(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // dbb
    public final void b(fbb fbbVar) {
        int i;
        if (fbbVar == null || (i = this.y) < 0) {
            return;
        }
        fbbVar.a(this.w, this.x, i, this.E);
    }
}
