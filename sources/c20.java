// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i30 b;
    public final /* synthetic */ bw5 c;

    public /* synthetic */ c20(i30 i30Var, bw5 bw5Var, byte b) {
        this.a = b;
        this.b = i30Var;
        this.c = bw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bw5 bw5Var = this.c;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                bw5Var.u();
                i30Var.K0(1);
                break;
            case 1:
                bw5Var.u();
                i30Var.K0(2);
                break;
            case 2:
                bw5Var.u();
                i30Var.K0(4);
                break;
            case 3:
                bw5Var.u();
                i30Var.K0(7);
                break;
            default:
                i30Var.P0(true);
                ht2.v(null, 2131753873, new d41((FrameLayout) i30Var.b, i30Var.J0), R.raw.saved_messages, 36);
                bw5Var.u();
                break;
        }
    }
}
