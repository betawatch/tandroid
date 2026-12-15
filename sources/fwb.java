// default package

import android.view.Menu;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fwb implements s56, r56 {
    public final /* synthetic */ vw3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ fwb(vw3 vw3Var, Menu menu) {
        this.a = vw3Var;
        this.b = menu;
    }

    @Override // s56
    public final void a(String str) {
        vw3 vw3Var = this.a;
        vw3Var.b = str;
        vw3Var.b(this.b);
    }

    @Override // r56
    public final void k(Exception exc) {
        cg4.d("mlkit: failed to detect language in selection");
        cg4.g(exc, true);
        vw3 vw3Var = this.a;
        vw3Var.b = null;
        vw3Var.b(this.b);
    }
}
