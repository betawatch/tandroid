// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a4b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ a4b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                if (t4bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    Q.showAsSheet(new e5b(), yg0Var);
                    break;
                }
                break;
            default:
                if (t4bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    yg0 yg0Var2 = new yg0();
                    yg0Var2.a = true;
                    Q2.showAsSheet(new e5b(), yg0Var2);
                    break;
                }
                break;
        }
    }
}
