// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g30 b;
    public final /* synthetic */ dy5 c;

    public /* synthetic */ b20(g30 g30Var, dy5 dy5Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = dy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dy5 dy5Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                dy5Var.v();
                g30Var.E0(1);
                break;
            case 1:
                dy5Var.v();
                g30Var.E0(2);
                break;
            case 2:
                dy5Var.v();
                g30Var.E0(4);
                break;
            case 3:
                dy5Var.v();
                g30Var.E0(7);
                break;
            default:
                g30Var.J0(true);
                zt2.v(null, 2131753897, new c41((FrameLayout) g30Var.b, g30Var.H0), R.raw.saved_messages, 36);
                dy5Var.v();
                break;
        }
    }
}
