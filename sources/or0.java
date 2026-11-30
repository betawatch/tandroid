// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class or0 {
    public final /* synthetic */ rr0 a;

    public or0(rr0 rr0Var) {
        this.a = rr0Var;
    }

    public final void a() {
        n05 n05Var;
        rr0 rr0Var = this.a;
        lr0 lr0Var = rr0Var.n;
        n05Var = ((e) rr0Var).glassEngine;
        n05Var.g();
        st stVar = rr0Var.c;
        if (stVar != null) {
            stVar.invalidate();
        }
        if (rr0Var.s == null) {
            hl.r(lr0Var);
            hl.e3(lr0Var, 300L);
        }
    }
}
