// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ n20(p30 p30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        rxb rxbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) p30Var.b;
                rxbVar = p30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) p30Var.b;
                rxbVar = p30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) p30Var.b;
                rxbVar = p30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) p30Var.b;
                rxbVar = p30Var.H0;
                break;
        }
        zs8.v(frameLayout, rxbVar, tL_error, false);
    }
}
