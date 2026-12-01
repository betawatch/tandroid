// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        ysb ysbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) s20Var.b;
                ysbVar = s20Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) s20Var.b;
                ysbVar = s20Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) s20Var.b;
                ysbVar = s20Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) s20Var.b;
                ysbVar = s20Var.H0;
                break;
        }
        yo8.u(frameLayout, ysbVar, tL_error, false);
    }
}
