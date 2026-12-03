// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m7b extends y6b {
    public wp1 E;
    public final int w;
    public final int x;
    public int y;

    public m7b(Context context, int i, int i2, lg0 lg0Var, int i3) {
        super(context, i2, lg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // y6b
    public final void b(a7b a7bVar) {
        int i;
        if (a7bVar == null || (i = this.y) < 0) {
            return;
        }
        a7bVar.a(this.w, this.x, i, this.E);
    }
}
