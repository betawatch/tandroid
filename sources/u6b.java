// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class u6b extends g6b {
    public jp1 E;
    public final int w;
    public final int x;
    public int y;

    public u6b(Context context, int i, int i2, yf0 yf0Var, int i3) {
        super(context, i2, yf0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // g6b
    public final void b(i6b i6bVar) {
        int i;
        if (i6bVar == null || (i = this.y) < 0) {
            return;
        }
        i6bVar.a(this.w, this.x, i, this.E);
    }
}
