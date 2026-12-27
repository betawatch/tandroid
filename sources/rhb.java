// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rhb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kib b;

    public /* synthetic */ rhb(kib kibVar, byte b) {
        this.a = b;
        this.b = kibVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        kib kibVar = this.b;
        switch (b) {
            case 0:
                if (kibVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    R.showAsSheet(new wib(), ti0Var);
                    break;
                }
                break;
            default:
                if (kibVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    ti0 ti0Var2 = new ti0();
                    ti0Var2.a = true;
                    R2.showAsSheet(new wib(), ti0Var2);
                    break;
                }
                break;
        }
    }
}
