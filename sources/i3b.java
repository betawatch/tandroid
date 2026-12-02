// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i3b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b4b b;

    public /* synthetic */ i3b(b4b b4bVar, byte b) {
        this.a = b;
        this.b = b4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        b4b b4bVar = this.b;
        switch (b) {
            case 0:
                if (b4bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    Q.showAsSheet(new m4b(), lg0Var);
                    break;
                }
                break;
            default:
                if (b4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    lg0 lg0Var2 = new lg0();
                    lg0Var2.a = true;
                    Q2.showAsSheet(new m4b(), lg0Var2);
                    break;
                }
                break;
        }
    }
}
