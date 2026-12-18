// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z30 b;
    public final /* synthetic */ y56 c;

    public /* synthetic */ u20(z30 z30Var, y56 y56Var, byte b) {
        this.a = b;
        this.b = z30Var;
        this.c = y56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y56 y56Var = this.c;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                y56Var.v();
                z30Var.E0(1);
                break;
            case 1:
                y56Var.v();
                z30Var.E0(2);
                break;
            case 2:
                y56Var.v();
                z30Var.E0(4);
                break;
            case 3:
                y56Var.v();
                z30Var.E0(7);
                break;
            default:
                z30Var.J0(true);
                xv2.v(null, 2131753898, new d51((FrameLayout) z30Var.b, z30Var.K0), R.raw.saved_messages, 36);
                y56Var.v();
                break;
        }
    }
}
