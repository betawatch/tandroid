// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fab extends r9b {
    public iq1 E;
    public final int w;
    public final int x;
    public int y;

    public fab(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // r9b
    public final void b(t9b t9bVar) {
        int i;
        if (t9bVar == null || (i = this.y) < 0) {
            return;
        }
        t9bVar.a(this.w, this.x, i, this.E);
    }
}
