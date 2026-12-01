// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;
    public final /* synthetic */ ix5 c;

    public /* synthetic */ n10(s20 s20Var, ix5 ix5Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = ix5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ix5 ix5Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                ix5Var.v();
                s20Var.E0(1);
                break;
            case 1:
                ix5Var.v();
                s20Var.E0(2);
                break;
            case 2:
                ix5Var.v();
                s20Var.E0(4);
                break;
            case 3:
                ix5Var.v();
                s20Var.E0(7);
                break;
            default:
                s20Var.J0(true);
                et2.u(null, 2131753897, new p31((FrameLayout) s20Var.b, s20Var.H0), R.raw.saved_messages, 36);
                ix5Var.v();
                break;
        }
    }
}
