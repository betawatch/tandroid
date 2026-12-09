// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ o20(q30 q30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = q30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        iwb iwbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) q30Var.b;
                iwbVar = q30Var.H0;
                break;
        }
        js8.u(frameLayout, iwbVar, tL_error, false);
    }
}
