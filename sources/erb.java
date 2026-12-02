// default package

import android.view.Menu;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class erb implements g26, f26 {
    public final /* synthetic */ cv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ erb(cv3 cv3Var, Menu menu) {
        this.a = cv3Var;
        this.b = menu;
    }

    @Override // g26
    public final void a(String str) {
        cv3 cv3Var = this.a;
        cv3Var.b = str;
        cv3Var.b(this.b);
    }

    @Override // f26
    public final void l(Exception exc) {
        zd4.d("mlkit: failed to detect language in selection");
        zd4.g(exc, true);
        cv3 cv3Var = this.a;
        cv3Var.b = null;
        cv3Var.b(this.b);
    }
}
