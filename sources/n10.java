// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;
    public final /* synthetic */ hx5 c;

    public /* synthetic */ n10(s20 s20Var, hx5 hx5Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = hx5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hx5 hx5Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                hx5Var.v();
                s20Var.E0(1);
                break;
            case 1:
                hx5Var.v();
                s20Var.E0(2);
                break;
            case 2:
                hx5Var.v();
                s20Var.E0(4);
                break;
            case 3:
                hx5Var.v();
                s20Var.E0(7);
                break;
            default:
                s20Var.J0(true);
                et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.saved_messages, 36);
                hx5Var.v();
                break;
        }
    }
}
