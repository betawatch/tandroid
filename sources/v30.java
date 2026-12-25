// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;
    public final /* synthetic */ d76 c;

    public /* synthetic */ v30(a50 a50Var, d76 d76Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = d76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d76 d76Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                d76Var.v();
                a50Var.F0(1);
                break;
            case 1:
                d76Var.v();
                a50Var.F0(2);
                break;
            case 2:
                d76Var.v();
                a50Var.F0(4);
                break;
            case 3:
                d76Var.v();
                a50Var.F0(7);
                break;
            default:
                a50Var.K0(true);
                yw2.v(null, 2131753866, new b61((FrameLayout) a50Var.b, a50Var.K0), R.raw.saved_messages, 36);
                d76Var.v();
                break;
        }
    }
}
