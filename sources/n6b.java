// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class n6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7b b;

    public /* synthetic */ n6b(g7b g7bVar, byte b) {
        this.a = b;
        this.b = g7bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        g7b g7bVar = this.b;
        switch (b) {
            case 0:
                if (g7bVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R.showAsSheet(new s7b(), ai0Var);
                    break;
                }
                break;
            default:
                if (g7bVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    ai0 ai0Var2 = new ai0();
                    ai0Var2.a = true;
                    R2.showAsSheet(new s7b(), ai0Var2);
                    break;
                }
                break;
        }
    }
}
