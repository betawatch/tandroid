// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c8b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8b b;

    public /* synthetic */ c8b(w8b w8bVar, byte b) {
        this.a = b;
        this.b = w8bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e Q;
        e Q2;
        byte b = this.a;
        w8b w8bVar = this.b;
        switch (b) {
            case 0:
                if (w8bVar.e > 0 && (Q = LaunchActivity.Q()) != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q.showAsSheet(new j9b(), kh0Var);
                    break;
                }
                break;
            default:
                if (w8bVar.e > 0 && (Q2 = LaunchActivity.Q()) != null) {
                    kh0 kh0Var2 = new kh0();
                    kh0Var2.a = true;
                    Q2.showAsSheet(new j9b(), kh0Var2);
                    break;
                }
                break;
        }
    }
}
