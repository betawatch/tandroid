// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ f20(i30 i30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = i30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        wqb wqbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) i30Var.b;
                wqbVar = i30Var.J0;
                break;
            case 1:
                frameLayout = (FrameLayout) i30Var.b;
                wqbVar = i30Var.J0;
                break;
            case 2:
                frameLayout = (FrameLayout) i30Var.b;
                wqbVar = i30Var.J0;
                break;
            default:
                frameLayout = (FrameLayout) i30Var.b;
                wqbVar = i30Var.J0;
                break;
        }
        um8.u(frameLayout, wqbVar, tL_error, false);
    }
}
