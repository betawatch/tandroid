// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ku0 {
    public final /* synthetic */ nu0 a;

    public ku0(nu0 nu0Var) {
        this.a = nu0Var;
    }

    public final void a() {
        ka5 ka5Var;
        nu0 nu0Var = this.a;
        iu0 iu0Var = nu0Var.n;
        ka5Var = ((e) nu0Var).glassEngine;
        ka5Var.g();
        wga wgaVar = nu0Var.c;
        if (wgaVar != null) {
            wgaVar.invalidate();
        }
        if (nu0Var.s == null) {
            cn.r(iu0Var);
            cn.h3(iu0Var, 300L);
        }
    }
}
