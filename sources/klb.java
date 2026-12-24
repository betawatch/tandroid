// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class klb extends wkb {
    public yr1 H;
    public final int w;
    public final int x;
    public int y;

    public klb(Context context, int i, int i2, ii0 ii0Var, int i3) {
        super(context, i2, ii0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // wkb
    public final void b(ykb ykbVar) {
        int i;
        if (ykbVar == null || (i = this.y) < 0) {
            return;
        }
        ykbVar.a(this.w, this.x, i, this.H);
    }
}
