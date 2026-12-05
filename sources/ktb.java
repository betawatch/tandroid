// default package

import android.view.Menu;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ktb implements l36, k36 {
    public final /* synthetic */ yv3 a;
    public final /* synthetic */ Menu b;

    public /* synthetic */ ktb(yv3 yv3Var, Menu menu) {
        this.a = yv3Var;
        this.b = menu;
    }

    @Override // l36
    public final void a(String str) {
        yv3 yv3Var = this.a;
        yv3Var.b = str;
        yv3Var.b(this.b);
    }

    @Override // k36
    public final void l(Exception exc) {
        ef4.d("mlkit: failed to detect language in selection");
        ef4.g(exc, true);
        yv3 yv3Var = this.a;
        yv3Var.b = null;
        yv3Var.b(this.b);
    }
}
