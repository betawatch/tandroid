// default package

import android.view.Menu;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i4c implements za6, ya6 {
    public final /* synthetic */ iz3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ i4c(iz3 iz3Var, Menu menu) {
        this.a = iz3Var;
        this.b = menu;
    }

    @Override // za6
    public final void a(String str) {
        iz3 iz3Var = this.a;
        iz3Var.b = str;
        iz3Var.b(this.b);
    }

    @Override // ya6
    public final void j(Exception exc) {
        pj4.d("mlkit: failed to detect language in selection");
        pj4.g(exc, true);
        iz3 iz3Var = this.a;
        iz3Var.b = null;
        iz3Var.b(this.b);
    }
}
