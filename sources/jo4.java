// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo4 b;

    public /* synthetic */ jo4(oo4 oo4Var, byte b) {
        this.a = b;
        this.b = oo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oo4 oo4Var = this.b;
        switch (b) {
            case 0:
                fma.J();
                Toast.makeText(oo4Var.getContext(), fg6.M0(fma.E0 ? 2131751576 : 2131751577, null), 0).show();
                break;
            case 1:
                ProfileActivity.w3((Activity) oo4Var.getContext(), false);
                break;
            default:
                oo4Var.n = true;
                try {
                    oo4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
