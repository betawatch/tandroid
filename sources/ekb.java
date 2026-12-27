// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ekb extends qjb {
    public rr1 H;
    public final int w;
    public final int x;
    public int y;

    public ekb(Context context, int i, int i2, fi0 fi0Var, int i3) {
        super(context, i2, fi0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // qjb
    public final void b(sjb sjbVar) {
        int i;
        if (sjbVar == null || (i = this.y) < 0) {
            return;
        }
        sjbVar.a(this.w, this.x, i, this.H);
    }
}
