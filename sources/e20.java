// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ e20(g30 g30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        hvb hvbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) g30Var.b;
                hvbVar = g30Var.H0;
                break;
        }
        xq8.u(frameLayout, hvbVar, tL_error, false);
    }
}
