// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f8b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a9b b;

    public /* synthetic */ f8b(a9b a9bVar, byte b) {
        this.a = b;
        this.b = a9bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        a9b a9bVar = this.b;
        switch (b) {
            case 0:
                if (a9bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new m9b(), kh0Var);
                    break;
                }
                break;
            default:
                if (a9bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    kh0 kh0Var2 = new kh0();
                    kh0Var2.a = true;
                    Q2.showAsSheet(new m9b(), kh0Var2);
                    break;
                }
                break;
        }
    }
}
