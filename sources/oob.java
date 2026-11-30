// default package

import android.view.Menu;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oob implements g06, f06 {
    public final /* synthetic */ eu3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ oob(eu3 eu3Var, Menu menu) {
        this.a = eu3Var;
        this.b = menu;
    }

    @Override // g06
    public final void a(String str) {
        eu3 eu3Var = this.a;
        eu3Var.b = str;
        eu3Var.b(this.b);
    }

    @Override // f06
    public final void l(Exception exc) {
        yc4.d("mlkit: failed to detect language in selection");
        yc4.g(exc, true);
        eu3 eu3Var = this.a;
        eu3Var.b = null;
        eu3Var.b(this.b);
    }
}
