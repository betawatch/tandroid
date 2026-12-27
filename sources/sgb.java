// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sgb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhb b;

    public /* synthetic */ sgb(lhb lhbVar, byte b) {
        this.a = b;
        this.b = lhbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        lhb lhbVar = this.b;
        switch (b) {
            case 0:
                if (lhbVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    R.showAsSheet(new xhb(), ti0Var);
                    break;
                }
                break;
            default:
                if (lhbVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    ti0 ti0Var2 = new ti0();
                    ti0Var2.a = true;
                    R2.showAsSheet(new xhb(), ti0Var2);
                    break;
                }
                break;
        }
    }
}
