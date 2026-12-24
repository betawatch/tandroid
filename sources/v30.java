// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;
    public final /* synthetic */ g76 c;

    public /* synthetic */ v30(a50 a50Var, g76 g76Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = g76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g76 g76Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                g76Var.v();
                a50Var.F0(1);
                break;
            case 1:
                g76Var.v();
                a50Var.F0(2);
                break;
            case 2:
                g76Var.v();
                a50Var.F0(4);
                break;
            case 3:
                g76Var.v();
                a50Var.F0(7);
                break;
            default:
                a50Var.K0(true);
                ax2.v(null, 2131753866, new d61((FrameLayout) a50Var.b, a50Var.K0), R.raw.saved_messages, 36);
                g76Var.v();
                break;
        }
    }
}
