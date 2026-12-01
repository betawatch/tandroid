// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
