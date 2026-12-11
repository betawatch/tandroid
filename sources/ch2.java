// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch2 implements tk7, ud, ne9, oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh2 b;

    public /* synthetic */ ch2(zh2 zh2Var, byte b) {
        this.a = b;
        this.b = zh2Var;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        this.b.t0(i, view);
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        zh2 zh2Var = this.b;
        if (zh2Var.getParentActivity() != null) {
            df9 adapter = zh2Var.c.getAdapter();
            vh2 vh2Var = zh2Var.a;
            if (adapter == vh2Var) {
                return zh2Var.j0(vh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        zh2 zh2Var = this.b;
        switch (b) {
            case 1:
                zh2Var.z0();
                break;
            default:
                zh2Var.finishFragment();
                break;
        }
    }

    @Override // tk7
    public final void run(long j) {
        this.b.u0(j);
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
