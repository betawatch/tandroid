// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class g8b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8b b;

    public /* synthetic */ g8b(z8b z8bVar, byte b) {
        this.a = b;
        this.b = z8bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        z8b z8bVar = this.b;
        switch (b) {
            case 0:
                if (z8bVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R.showAsSheet(new l9b(), ai0Var);
                    break;
                }
                break;
            default:
                if (z8bVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    ai0 ai0Var2 = new ai0();
                    ai0Var2.a = true;
                    R2.showAsSheet(new l9b(), ai0Var2);
                    break;
                }
                break;
        }
    }
}
