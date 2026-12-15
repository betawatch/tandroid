// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        ayb aybVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) p30Var.b;
                aybVar = p30Var.H0;
                break;
        }
        dt8.v(frameLayout, aybVar, tL_error, false);
    }
}
