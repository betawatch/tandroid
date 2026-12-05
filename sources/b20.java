// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g30 b;
    public final /* synthetic */ ny5 c;

    public /* synthetic */ b20(g30 g30Var, ny5 ny5Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = ny5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ny5 ny5Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                ny5Var.v();
                g30Var.E0(1);
                break;
            case 1:
                ny5Var.v();
                g30Var.E0(2);
                break;
            case 2:
                ny5Var.v();
                g30Var.E0(4);
                break;
            case 3:
                ny5Var.v();
                g30Var.E0(7);
                break;
            default:
                g30Var.J0(true);
                zt2.u(null, 2131753897, new c41((FrameLayout) g30Var.b, g30Var.H0), R.raw.saved_messages, 36);
                ny5Var.v();
                break;
        }
    }
}
