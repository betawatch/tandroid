// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ q10(s20 s20Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        atb atbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) s20Var.b;
                atbVar = s20Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) s20Var.b;
                atbVar = s20Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) s20Var.b;
                atbVar = s20Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) s20Var.b;
                atbVar = s20Var.H0;
                break;
        }
        zo8.u(frameLayout, atbVar, tL_error, false);
    }
}
