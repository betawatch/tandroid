// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f44 extends n8b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ g44 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f44(g44 g44Var, Context context, int i, stb stbVar, int i2) {
        super(i, stbVar, context);
        this.I3 = g44Var;
        this.H3 = i2;
    }

    @Override // n8b
    public final boolean I1() {
        return hc6.e(8200);
    }

    @Override // n8b
    public final void O1(int i) {
        f24 f24Var;
        x24 x24Var;
        super.O1(i);
        g44 g44Var = this.I3;
        s44 s44Var = g44Var.H;
        f44 f44Var = g44Var.r;
        boolean z = f44Var.getSelectedCategory() == null;
        int i2 = s44.U2;
        s44Var.M(z);
        byte b = this.H3;
        if (b == 1 && (x24Var = s44Var.J) != null) {
            x24Var.n(f44Var.getSelectedCategory() == null);
        } else if (b == 0 && (f24Var = s44Var.C0) != null) {
            f24Var.p0 = f44Var.getSelectedCategory() == null;
            f24Var.invalidate();
        }
        g44Var.g(false);
    }
}
