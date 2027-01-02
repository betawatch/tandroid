// default package

import android.view.Menu;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dte implements p06, o06 {
    public final /* synthetic */ lu3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ dte(lu3 lu3Var, Menu menu) {
        this.a = lu3Var;
        this.b = menu;
    }

    @Override // p06
    public final void a(String str) {
        lu3 lu3Var = this.a;
        lu3Var.b = str;
        lu3Var.b(this.b);
    }

    @Override // o06
    public final void k(Exception exc) {
        xc4.d("mlkit: failed to detect language in selection");
        xc4.g(exc, true);
        lu3 lu3Var = this.a;
        lu3Var.b = null;
        lu3Var.b(this.b);
    }
}
