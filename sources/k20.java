// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ s06 c;

    public /* synthetic */ k20(p30 p30Var, s06 s06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = s06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s06 s06Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                s06Var.v();
                p30Var.E0(1);
                break;
            case 1:
                s06Var.v();
                p30Var.E0(2);
                break;
            case 2:
                s06Var.v();
                p30Var.E0(4);
                break;
            case 3:
                s06Var.v();
                p30Var.E0(7);
                break;
            default:
                p30Var.J0(true);
                zu2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
                s06Var.v();
                break;
        }
    }
}
