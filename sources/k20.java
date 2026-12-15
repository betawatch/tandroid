// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ v06 c;

    public /* synthetic */ k20(p30 p30Var, v06 v06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = v06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v06 v06Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                v06Var.v();
                p30Var.E0(1);
                break;
            case 1:
                v06Var.v();
                p30Var.E0(2);
                break;
            case 2:
                v06Var.v();
                p30Var.E0(4);
                break;
            case 3:
                v06Var.v();
                p30Var.E0(7);
                break;
            default:
                p30Var.J0(true);
                zu2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
                v06Var.v();
                break;
        }
    }
}
