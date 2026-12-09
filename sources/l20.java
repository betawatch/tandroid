// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q30 b;
    public final /* synthetic */ wz5 c;

    public /* synthetic */ l20(q30 q30Var, wz5 wz5Var, byte b) {
        this.a = b;
        this.b = q30Var;
        this.c = wz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wz5 wz5Var = this.c;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                wz5Var.v();
                q30Var.E0(1);
                break;
            case 1:
                wz5Var.v();
                q30Var.E0(2);
                break;
            case 2:
                wz5Var.v();
                q30Var.E0(4);
                break;
            case 3:
                wz5Var.v();
                q30Var.E0(7);
                break;
            default:
                q30Var.J0(true);
                lu2.u(null, 2131753897, new m41((FrameLayout) q30Var.b, q30Var.H0), R.raw.saved_messages, 36);
                wz5Var.v();
                break;
        }
    }
}
