// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ uz5 c;

    public /* synthetic */ k20(p30 p30Var, uz5 uz5Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = uz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uz5 uz5Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                uz5Var.v();
                p30Var.E0(1);
                break;
            case 1:
                uz5Var.v();
                p30Var.E0(2);
                break;
            case 2:
                uz5Var.v();
                p30Var.E0(4);
                break;
            case 3:
                uz5Var.v();
                p30Var.E0(7);
                break;
            default:
                p30Var.J0(true);
                ku2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
                uz5Var.v();
                break;
        }
    }
}
