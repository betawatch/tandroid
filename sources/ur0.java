// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es0 b;

    public /* synthetic */ ur0(es0 es0Var, byte b) {
        this.a = b;
        this.b = es0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        es0 es0Var = this.b;
        switch (b) {
            case 0:
                zma zmaVar = es0Var.a0;
                zcb zcbVar = es0Var.a;
                zmaVar.a(zcbVar == null ? "" : zcbVar.E);
                break;
            default:
                es0Var.a0.b(es0Var.a.E);
                break;
        }
    }
}
