// default package

import android.view.Menu;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hwb implements u56, t56 {
    public final /* synthetic */ vw3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ hwb(vw3 vw3Var, Menu menu) {
        this.a = vw3Var;
        this.b = menu;
    }

    @Override // u56
    public final void a(String str) {
        vw3 vw3Var = this.a;
        vw3Var.b = str;
        vw3Var.b(this.b);
    }

    @Override // t56
    public final void k(Exception exc) {
        cg4.d("mlkit: failed to detect language in selection");
        cg4.g(exc, true);
        vw3 vw3Var = this.a;
        vw3Var.b = null;
        vw3Var.b(this.b);
    }
}
