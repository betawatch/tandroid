// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ d20(f30 f30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        rtb rtbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) f30Var.b;
                rtbVar = f30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) f30Var.b;
                rtbVar = f30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) f30Var.b;
                rtbVar = f30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) f30Var.b;
                rtbVar = f30Var.H0;
                break;
        }
        np8.u(frameLayout, rtbVar, tL_error, false);
    }
}
