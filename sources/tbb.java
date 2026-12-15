// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tbb extends fbb {
    public eq1 E;
    public final int w;
    public final int x;
    public int y;

    public tbb(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // fbb
    public final void b(hbb hbbVar) {
        int i;
        if (hbbVar == null || (i = this.y) < 0) {
            return;
        }
        hbbVar.a(this.w, this.x, i, this.E);
    }
}
