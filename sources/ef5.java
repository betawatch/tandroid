// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ef5 implements qs4, ed, vv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf5 b;

    public /* synthetic */ ef5(rf5 rf5Var, byte b) {
        this.a = b;
        this.b = rf5Var;
    }

    @Override // qs4
    public final void a(int i) {
        this.b.b.a(Math.min(i, r1.d0));
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        int i = gl.I0(f8dVar, false).d;
        rf5 rf5Var = this.b;
        rf5Var.n0 = i;
        o81 o81Var = rf5Var.G;
        if (o81Var != null) {
            o81Var.setPadding(0, 0, 0, i);
        }
        rf5Var.l0();
        rf5Var.j0();
        return f8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        rf5 rf5Var = this.b;
        switch (b) {
            case 1:
                rf5Var.s0();
                break;
            default:
                rf5Var.finishFragment();
                break;
        }
    }
}
