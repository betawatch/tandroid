// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lkb extends xjb {
    public wr1 H;
    public final int w;
    public final int x;
    public int y;

    public lkb(Context context, int i, int i2, ii0 ii0Var, int i3) {
        super(context, i2, ii0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // xjb
    public final void b(zjb zjbVar) {
        int i;
        if (zjbVar == null || (i = this.y) < 0) {
            return;
        }
        zjbVar.a(this.w, this.x, i, this.H);
    }
}
