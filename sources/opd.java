// default package

import android.view.Menu;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class opd implements zb6, yb6 {
    public final /* synthetic */ l04 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ opd(l04 l04Var, Menu menu) {
        this.a = l04Var;
        this.b = menu;
    }

    @Override // zb6
    public final void a(String str) {
        l04 l04Var = this.a;
        l04Var.b = str;
        l04Var.b(this.b);
    }

    @Override // yb6
    public final void n(Exception exc) {
        mk4.d("mlkit: failed to detect language in selection");
        mk4.g(exc, true);
        l04 l04Var = this.a;
        l04Var.b = null;
        l04Var.b(this.b);
    }
}
