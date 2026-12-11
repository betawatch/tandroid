// default package

import android.view.Menu;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jub implements t46, s46 {
    public final /* synthetic */ ew3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ jub(ew3 ew3Var, Menu menu) {
        this.a = ew3Var;
        this.b = menu;
    }

    @Override // t46
    public final void a(String str) {
        ew3 ew3Var = this.a;
        ew3Var.b = str;
        ew3Var.b(this.b);
    }

    @Override // s46
    public final void r(Exception exc) {
        lf4.d("mlkit: failed to detect language in selection");
        lf4.g(exc, true);
        ew3 ew3Var = this.a;
        ew3Var.b = null;
        ew3Var.b(this.b);
    }
}
