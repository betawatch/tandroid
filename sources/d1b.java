// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w1b b;

    public /* synthetic */ d1b(w1b w1bVar, byte b) {
        this.a = b;
        this.b = w1bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        w1b w1bVar = this.b;
        switch (b) {
            case 0:
                if (w1bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    ch0 ch0Var = new ch0();
                    ch0Var.a = true;
                    Q.showAsSheet(new h2b(), ch0Var);
                    break;
                }
                break;
            default:
                if (w1bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    ch0 ch0Var2 = new ch0();
                    ch0Var2.a = true;
                    Q2.showAsSheet(new h2b(), ch0Var2);
                    break;
                }
                break;
        }
    }
}
