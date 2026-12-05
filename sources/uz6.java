// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uz6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e07 b;

    public /* synthetic */ uz6(e07 e07Var, byte b) {
        this.a = b;
        this.b = e07Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e07 e07Var = this.b;
        switch (b) {
            case 0:
                e07Var.dismiss();
                break;
            default:
                if (e07Var.r.g()) {
                    e07Var.f.getClass();
                    t07.j(2);
                }
                e07Var.dismiss();
                break;
        }
    }
}
