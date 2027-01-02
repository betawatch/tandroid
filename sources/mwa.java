// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class mwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxa b;

    public /* synthetic */ mwa(cxa cxaVar, byte b) {
        this.a = b;
        this.b = cxaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e R;
        e R2;
        byte b = this.a;
        cxa cxaVar = this.b;
        switch (b) {
            case 0:
                if (cxaVar.e > 0 && (R = LaunchActivity.R()) != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    R.showAsSheet(new oxa(), th0Var);
                    break;
                }
                break;
            default:
                if (cxaVar.e > 0 && (R2 = LaunchActivity.R()) != null) {
                    th0 th0Var2 = new th0();
                    th0Var2.a = true;
                    R2.showAsSheet(new oxa(), th0Var2);
                    break;
                }
                break;
        }
    }
}
