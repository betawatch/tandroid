// default package

import android.view.Menu;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d5c implements ec6, dc6 {
    public final /* synthetic */ o04 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ d5c(o04 o04Var, Menu menu) {
        this.a = o04Var;
        this.b = menu;
    }

    @Override // ec6
    public final void a(String str) {
        o04 o04Var = this.a;
        o04Var.b = str;
        o04Var.b(this.b);
    }

    @Override // dc6
    public final void j(Exception exc) {
        rk4.d("mlkit: failed to detect language in selection");
        rk4.g(exc, true);
        o04 o04Var = this.a;
        o04Var.b = null;
        o04Var.b(this.b);
    }
}
