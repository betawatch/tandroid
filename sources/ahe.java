// default package

import android.view.Menu;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ahe implements b66, a66 {
    public final /* synthetic */ kx3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ ahe(kx3 kx3Var, Menu menu) {
        this.a = kx3Var;
        this.b = menu;
    }

    @Override // b66
    public final void a(String str) {
        kx3 kx3Var = this.a;
        kx3Var.b = str;
        kx3Var.b(this.b);
    }

    @Override // a66
    public final void o(Exception exc) {
        tg4.d("mlkit: failed to detect language in selection");
        tg4.g(exc, true);
        kx3 kx3Var = this.a;
        kx3Var.b = null;
        kx3Var.b(this.b);
    }
}
