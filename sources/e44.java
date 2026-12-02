// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e44 extends n8b {
    public final /* synthetic */ byte H3;
    public final /* synthetic */ f44 I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e44(f44 f44Var, Context context, int i, stb stbVar, int i2) {
        super(i, stbVar, context);
        this.I3 = f44Var;
        this.H3 = i2;
    }

    @Override // n8b
    public final boolean I1() {
        return gc6.e(8200);
    }

    @Override // n8b
    public final void O1(int i) {
        e24 e24Var;
        w24 w24Var;
        super.O1(i);
        f44 f44Var = this.I3;
        r44 r44Var = f44Var.H;
        e44 e44Var = f44Var.r;
        boolean z = e44Var.getSelectedCategory() == null;
        int i2 = r44.U2;
        r44Var.M(z);
        byte b = this.H3;
        if (b == 1 && (w24Var = r44Var.J) != null) {
            w24Var.n(e44Var.getSelectedCategory() == null);
        } else if (b == 0 && (e24Var = r44Var.C0) != null) {
            e24Var.p0 = e44Var.getSelectedCategory() == null;
            e24Var.invalidate();
        }
        f44Var.g(false);
    }
}
