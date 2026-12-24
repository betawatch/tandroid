// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hf7 {
    public final /* synthetic */ e a;
    public final /* synthetic */ mf7 b;

    public hf7(mf7 mf7Var, e eVar) {
        this.b = mf7Var;
        this.a = eVar;
    }

    public final void a(boolean z) {
        mf7 mf7Var = this.b;
        cf7 cf7Var = mf7Var.f;
        if (mf7Var.getNeededLayoutManager() != mf7Var.getCurrentLayoutManager() && mf7Var.a()) {
            if (cf7Var.Q0 > 0) {
                mf7Var.S = true;
                mf7Var.o(false);
                return;
            }
            mf7Var.b.setLayoutManager(mf7Var.getNeededLayoutManager());
        }
        if (z && !mf7Var.a()) {
            z = false;
        }
        mf7Var.o((!z || cf7Var.K() > 0) ? z : false);
    }

    public final void b(boolean z) {
        this.b.l(z);
    }

    public final void c() {
        mf7 mf7Var = this.b;
        j57 j57Var = mf7Var.O;
        if (mf7Var.b.getLayoutManager() == mf7Var.d || !mf7Var.N) {
            return;
        }
        cn.r(j57Var);
        cn.h3(j57Var, this.a.getFragmentBeginToShow() ? 0L : 100L);
    }
}
