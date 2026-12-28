// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j40 b;
    public final /* synthetic */ g16 c;

    public /* synthetic */ e30(j40 j40Var, g16 g16Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = g16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                g16Var.v();
                j40Var.F0(1);
                break;
            case 1:
                g16Var.v();
                j40Var.F0(2);
                break;
            case 2:
                g16Var.v();
                j40Var.F0(4);
                break;
            case 3:
                g16Var.v();
                j40Var.F0(7);
                break;
            default:
                j40Var.K0(true);
                du2.v(null, 2131753866, new u41((FrameLayout) j40Var.b, j40Var.K0), R.raw.saved_messages, 36);
                g16Var.v();
                break;
        }
    }
}
