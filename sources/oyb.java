// default package

import android.view.Menu;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oyb implements g66, f66 {
    public final /* synthetic */ ww3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ oyb(ww3 ww3Var, Menu menu) {
        this.a = ww3Var;
        this.b = menu;
    }

    @Override // g66
    public final void a(String str) {
        ww3 ww3Var = this.a;
        ww3Var.b = str;
        ww3Var.b(this.b);
    }

    @Override // f66
    public final void l(Exception exc) {
        zf4.d("mlkit: failed to detect language in selection");
        zf4.g(exc, true);
        ww3 ww3Var = this.a;
        ww3Var.b = null;
        ww3Var.b(this.b);
    }
}
