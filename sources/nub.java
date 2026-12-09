// default package

import android.view.Menu;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nub implements w46, v46 {
    public final /* synthetic */ gw3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ nub(gw3 gw3Var, Menu menu) {
        this.a = gw3Var;
        this.b = menu;
    }

    @Override // w46
    public final void a(String str) {
        gw3 gw3Var = this.a;
        gw3Var.b = str;
        gw3Var.b(this.b);
    }

    @Override // v46
    public final void l(Exception exc) {
        mf4.d("mlkit: failed to detect language in selection");
        mf4.g(exc, true);
        gw3 gw3Var = this.a;
        gw3Var.b = null;
        gw3Var.b(this.b);
    }
}
