// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g6b b;

    public /* synthetic */ n5b(g6b g6bVar, byte b) {
        this.a = b;
        this.b = g6bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        g6b g6bVar = this.b;
        switch (b) {
            case 0:
                if (g6bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    Q.showAsSheet(new t6b(), zg0Var);
                    break;
                }
                break;
            default:
                if (g6bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    zg0 zg0Var2 = new zg0();
                    zg0Var2.a = true;
                    Q2.showAsSheet(new t6b(), zg0Var2);
                    break;
                }
                break;
        }
    }
}
