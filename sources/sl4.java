// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl4 b;

    public /* synthetic */ sl4(xl4 xl4Var, byte b) {
        this.a = b;
        this.b = xl4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xl4 xl4Var = this.b;
        switch (b) {
            case 0:
                yda.L();
                Toast.makeText(xl4Var.getContext(), md6.M0(yda.F0 ? 2131751541 : 2131751542, null), 0).show();
                break;
            case 1:
                ProfileActivity.J3((Activity) xl4Var.getContext(), false);
                break;
            default:
                xl4Var.n = true;
                try {
                    xl4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
