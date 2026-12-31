// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class k1b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b2b b;

    public /* synthetic */ k1b(b2b b2bVar, byte b) {
        this.a = b;
        this.b = b2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        b2b b2bVar = this.b;
        switch (b) {
            case 0:
                if (b2bVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    R.showAsSheet(new n2b(), uh0Var);
                    break;
                }
                break;
            default:
                if (b2bVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    uh0 uh0Var2 = new uh0();
                    uh0Var2.a = true;
                    R2.showAsSheet(new n2b(), uh0Var2);
                    break;
                }
                break;
        }
    }
}
