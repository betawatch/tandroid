// default package

import android.view.Menu;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dwb implements r56, q56 {
    public final /* synthetic */ uw3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ dwb(uw3 uw3Var, Menu menu) {
        this.a = uw3Var;
        this.b = menu;
    }

    @Override // r56
    public final void a(String str) {
        uw3 uw3Var = this.a;
        uw3Var.b = str;
        uw3Var.b(this.b);
    }

    @Override // q56
    public final void k(Exception exc) {
        bg4.d("mlkit: failed to detect language in selection");
        bg4.g(exc, true);
        uw3 uw3Var = this.a;
        uw3Var.b = null;
        uw3Var.b(this.b);
    }
}
