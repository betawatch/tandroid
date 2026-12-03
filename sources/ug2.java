// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug2 implements jj7, md, bc9, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh2 b;

    public /* synthetic */ ug2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        rh2 rh2Var = this.b;
        if (rh2Var.getParentActivity() != null) {
            sc9 adapter = rh2Var.c.getAdapter();
            nh2 nh2Var = rh2Var.a;
            if (adapter == nh2Var) {
                return rh2Var.i0(nh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 1:
                rh2Var.y0();
                break;
            default:
                rh2Var.finishFragment();
                break;
        }
    }

    @Override // jj7
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
