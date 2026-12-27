// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;
    public final /* synthetic */ y66 c;

    public /* synthetic */ t30(y40 y40Var, y66 y66Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = y66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y66 y66Var = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                y66Var.v();
                y40Var.F0(1);
                break;
            case 1:
                y66Var.v();
                y40Var.F0(2);
                break;
            case 2:
                y66Var.v();
                y40Var.F0(4);
                break;
            case 3:
                y66Var.v();
                y40Var.F0(7);
                break;
            default:
                y40Var.K0(true);
                sw2.v(null, 2131753866, new x51((FrameLayout) y40Var.b, y40Var.K0), R.raw.saved_messages, 36);
                y66Var.v();
                break;
        }
    }
}
