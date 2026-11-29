// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg2 implements ih7, fe, j99, k99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh2 b;

    public /* synthetic */ kg2(hh2 hh2Var, byte b) {
        this.a = b;
        this.b = hh2Var;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        hh2 hh2Var = this.b;
        if (hh2Var.getParentActivity() != null) {
            aa9 adapter = hh2Var.c.getAdapter();
            dh2 dh2Var = hh2Var.a;
            if (adapter == dh2Var) {
                return hh2Var.i0(dh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override // ih7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        hh2 hh2Var = this.b;
        switch (b) {
            case 1:
                hh2Var.y0();
                break;
            default:
                hh2Var.finishFragment();
                break;
        }
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
