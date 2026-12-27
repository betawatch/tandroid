// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj2 implements gs7, ve, en9, fn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk2 b;

    public /* synthetic */ jj2(gk2 gk2Var, byte b) {
        this.a = b;
        this.b = gk2Var;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        gk2 gk2Var = this.b;
        if (gk2Var.getParentActivity() != null) {
            un9 adapter = gk2Var.c.getAdapter();
            ck2 ck2Var = gk2Var.a;
            if (adapter == ck2Var) {
                return gk2Var.q0(ck2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        gk2 gk2Var = this.b;
        switch (b) {
            case 1:
                gk2Var.G0();
                break;
            default:
                gk2Var.finishFragment();
                break;
        }
    }

    @Override // gs7
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
