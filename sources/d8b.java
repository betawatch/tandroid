// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d8b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8b b;

    public /* synthetic */ d8b(x8b x8bVar, byte b) {
        this.a = b;
        this.b = x8bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        x8b x8bVar = this.b;
        switch (b) {
            case 0:
                if (x8bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new k9b(), kh0Var);
                    break;
                }
                break;
            default:
                if (x8bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    kh0 kh0Var2 = new kh0();
                    kh0Var2.a = true;
                    Q2.showAsSheet(new k9b(), kh0Var2);
                    break;
                }
                break;
        }
    }
}
