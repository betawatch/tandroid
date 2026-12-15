// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ t06 c;

    public /* synthetic */ k20(p30 p30Var, t06 t06Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = t06Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t06 t06Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                t06Var.v();
                p30Var.E0(1);
                break;
            case 1:
                t06Var.v();
                p30Var.E0(2);
                break;
            case 2:
                t06Var.v();
                p30Var.E0(4);
                break;
            case 3:
                t06Var.v();
                p30Var.E0(7);
                break;
            default:
                p30Var.J0(true);
                zu2.u(null, 2131753898, new m41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
                t06Var.v();
                break;
        }
    }
}
