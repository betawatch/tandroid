// default package

import android.view.Menu;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class crb implements h26, g26 {
    public final /* synthetic */ dv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ crb(dv3 dv3Var, Menu menu) {
        this.a = dv3Var;
        this.b = menu;
    }

    @Override // h26
    public final void a(String str) {
        dv3 dv3Var = this.a;
        dv3Var.b = str;
        dv3Var.b(this.b);
    }

    @Override // g26
    public final void o(Exception exc) {
        ae4.d("mlkit: failed to detect language in selection");
        ae4.g(exc, true);
        dv3 dv3Var = this.a;
        dv3Var.b = null;
        dv3Var.b(this.b);
    }
}
