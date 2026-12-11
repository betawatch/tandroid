// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class aab extends m9b {
    public fq1 E;
    public final int w;
    public final int x;
    public int y;

    public aab(Context context, int i, int i2, wg0 wg0Var, int i3) {
        super(context, i2, wg0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // m9b
    public final void b(o9b o9bVar) {
        int i;
        if (o9bVar == null || (i = this.y) < 0) {
            return;
        }
        o9bVar.a(this.w, this.x, i, this.E);
    }
}
