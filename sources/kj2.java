// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj2 implements us7, ve, do9, eo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk2 b;

    public /* synthetic */ kj2(hk2 hk2Var, byte b) {
        this.a = b;
        this.b = hk2Var;
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        hk2 hk2Var = this.b;
        if (hk2Var.getParentActivity() != null) {
            to9 adapter = hk2Var.c.getAdapter();
            dk2 dk2Var = hk2Var.a;
            if (adapter == dk2Var) {
                return hk2Var.q0(dk2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        hk2 hk2Var = this.b;
        switch (b) {
            case 1:
                hk2Var.G0();
                break;
            default:
                hk2Var.finishFragment();
                break;
        }
    }

    @Override // us7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // do9
    public final boolean u(View view) {
        return false;
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
