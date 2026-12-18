// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mjb extends yib {
    public ar1 H;
    public final int w;
    public final int x;
    public int y;

    public mjb(Context context, int i, int i2, hh0 hh0Var, int i3) {
        super(context, i2, hh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // yib
    public final void b(ajb ajbVar) {
        int i;
        if (ajbVar == null || (i = this.y) < 0) {
            return;
        }
        ajbVar.a(this.w, this.x, i, this.H);
    }
}
