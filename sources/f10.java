// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i20 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ f10(i20 i20Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        trb trbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) i20Var.b;
                trbVar = i20Var.J0;
                break;
            case 1:
                frameLayout = (FrameLayout) i20Var.b;
                trbVar = i20Var.J0;
                break;
            case 2:
                frameLayout = (FrameLayout) i20Var.b;
                trbVar = i20Var.J0;
                break;
            default:
                frameLayout = (FrameLayout) i20Var.b;
                trbVar = i20Var.J0;
                break;
        }
        tn8.u(frameLayout, trbVar, tL_error, false);
    }
}
