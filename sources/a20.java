// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ by5 c;

    public /* synthetic */ a20(f30 f30Var, by5 by5Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = by5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        by5 by5Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                by5Var.v();
                f30Var.E0(1);
                break;
            case 1:
                by5Var.v();
                f30Var.E0(2);
                break;
            case 2:
                by5Var.v();
                f30Var.E0(4);
                break;
            case 3:
                by5Var.v();
                f30Var.E0(7);
                break;
            default:
                f30Var.J0(true);
                wt2.v(null, 2131753897, new b41((FrameLayout) f30Var.b, f30Var.H0), R.raw.saved_messages, 36);
                by5Var.v();
                break;
        }
    }
}
