// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7b b;

    public /* synthetic */ r6b(l7b l7bVar, byte b) {
        this.a = b;
        this.b = l7bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        l7b l7bVar = this.b;
        switch (b) {
            case 0:
                if (l7bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    Q.showAsSheet(new y7b(), jh0Var);
                    break;
                }
                break;
            default:
                if (l7bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    jh0 jh0Var2 = new jh0();
                    jh0Var2.a = true;
                    Q2.showAsSheet(new y7b(), jh0Var2);
                    break;
                }
                break;
        }
    }
}
