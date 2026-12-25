// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj2 implements ks7, we, jn9, kn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok2 b;

    public /* synthetic */ rj2(ok2 ok2Var, byte b) {
        this.a = b;
        this.b = ok2Var;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        ok2 ok2Var = this.b;
        if (ok2Var.getParentActivity() != null) {
            zn9 adapter = ok2Var.c.getAdapter();
            kk2 kk2Var = ok2Var.a;
            if (adapter == kk2Var) {
                return ok2Var.p0(kk2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // ks7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ok2 ok2Var = this.b;
        switch (b) {
            case 1:
                ok2Var.G0();
                break;
            default:
                ok2Var.finishFragment();
                break;
        }
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
