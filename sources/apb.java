// default package

import android.view.Menu;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class apb implements b16, a16 {
    public final /* synthetic */ dv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ apb(dv3 dv3Var, Menu menu) {
        this.a = dv3Var;
        this.b = menu;
    }

    @Override // b16
    public final void a(String str) {
        dv3 dv3Var = this.a;
        dv3Var.b = str;
        dv3Var.b(this.b);
    }

    @Override // a16
    public final void n(Exception exc) {
        fd4.d("mlkit: failed to detect language in selection");
        fd4.g(exc, true);
        dv3 dv3Var = this.a;
        dv3Var.b = null;
        dv3Var.b(this.b);
    }
}
