// default package

import android.view.Menu;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fod implements xb6, wb6 {
    public final /* synthetic */ k04 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ fod(k04 k04Var, Menu menu) {
        this.a = k04Var;
        this.b = menu;
    }

    @Override // xb6
    public final void a(String str) {
        k04 k04Var = this.a;
        k04Var.b = str;
        k04Var.b(this.b);
    }

    @Override // wb6
    public final void n(Exception exc) {
        lk4.d("mlkit: failed to detect language in selection");
        lk4.g(exc, true);
        k04 k04Var = this.a;
        k04Var.b = null;
        k04Var.b(this.b);
    }
}
