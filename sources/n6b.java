// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h7b b;

    public /* synthetic */ n6b(h7b h7bVar, byte b) {
        this.a = b;
        this.b = h7bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        h7b h7bVar = this.b;
        switch (b) {
            case 0:
                if (h7bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new t7b(), kh0Var);
                    break;
                }
                break;
            default:
                if (h7bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    kh0 kh0Var2 = new kh0();
                    kh0Var2.a = true;
                    Q2.showAsSheet(new t7b(), kh0Var2);
                    break;
                }
                break;
        }
    }
}
