// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;
    public final /* synthetic */ w66 c;

    public /* synthetic */ t30(y40 y40Var, w66 w66Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = w66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w66 w66Var = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                w66Var.v();
                y40Var.F0(1);
                break;
            case 1:
                w66Var.v();
                y40Var.F0(2);
                break;
            case 2:
                w66Var.v();
                y40Var.F0(4);
                break;
            case 3:
                w66Var.v();
                y40Var.F0(7);
                break;
            default:
                y40Var.K0(true);
                rw2.v(null, 2131753866, new w51((FrameLayout) y40Var.b, y40Var.K0), R.raw.saved_messages, 36);
                w66Var.v();
                break;
        }
    }
}
