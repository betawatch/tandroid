// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp4 b;

    public /* synthetic */ bp4(lp4 lp4Var, byte b) {
        this.a = b;
        this.b = lp4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lp4 lp4Var = this.b;
        switch (b) {
            case 0:
                lp4Var.f();
                break;
            case 1:
                lp4Var.f();
                break;
            default:
                lp4Var.f();
                break;
        }
    }
}
