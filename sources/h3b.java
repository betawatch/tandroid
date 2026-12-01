// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h3b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4b b;

    public /* synthetic */ h3b(a4b a4bVar, byte b) {
        this.a = b;
        this.b = a4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        a4b a4bVar = this.b;
        switch (b) {
            case 0:
                if (a4bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    Q.showAsSheet(new l4b(), lg0Var);
                    break;
                }
                break;
            default:
                if (a4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    lg0 lg0Var2 = new lg0();
                    lg0Var2.a = true;
                    Q2.showAsSheet(new l4b(), lg0Var2);
                    break;
                }
                break;
        }
    }
}
