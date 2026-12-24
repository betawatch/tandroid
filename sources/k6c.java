// default package

import android.view.Menu;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6c implements hc6, gc6 {
    public final /* synthetic */ q04 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ k6c(q04 q04Var, Menu menu) {
        this.a = q04Var;
        this.b = menu;
    }

    @Override // hc6
    public final void a(String str) {
        q04 q04Var = this.a;
        q04Var.b = str;
        q04Var.b(this.b);
    }

    @Override // gc6
    public final void j(Exception exc) {
        tk4.d("mlkit: failed to detect language in selection");
        tk4.g(exc, true);
        q04 q04Var = this.a;
        q04Var.b = null;
        q04Var.b(this.b);
    }
}
