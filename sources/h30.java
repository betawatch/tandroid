// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j40 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ h30(j40 j40Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        wie wieVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) j40Var.b;
                wieVar = j40Var.K0;
                break;
        }
        vs8.v(frameLayout, wieVar, tL_error, false);
    }
}
