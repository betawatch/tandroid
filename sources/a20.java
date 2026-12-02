// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ cy5 c;

    public /* synthetic */ a20(f30 f30Var, cy5 cy5Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = cy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cy5 cy5Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                cy5Var.v();
                f30Var.E0(1);
                break;
            case 1:
                cy5Var.v();
                f30Var.E0(2);
                break;
            case 2:
                cy5Var.v();
                f30Var.E0(4);
                break;
            case 3:
                cy5Var.v();
                f30Var.E0(7);
                break;
            default:
                f30Var.J0(true);
                wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, f30Var.H0), R.raw.saved_messages, 36);
                cy5Var.v();
                break;
        }
    }
}
