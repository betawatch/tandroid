// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff5 implements rs4, ed, uv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf5 b;

    public /* synthetic */ ff5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override // rs4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        int i = gl.I0(e8dVar, false).d;
        sf5 sf5Var = this.b;
        sf5Var.n0 = i;
        o81 o81Var = sf5Var.G;
        if (o81Var != null) {
            o81Var.setPadding(0, 0, 0, i);
        }
        sf5Var.k0();
        sf5Var.i0();
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 1:
                sf5Var.r0();
                break;
            default:
                sf5Var.finishFragment();
                break;
        }
    }
}
