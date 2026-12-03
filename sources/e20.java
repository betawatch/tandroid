// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ e20(g30 g30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        stb stbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) g30Var.b;
                stbVar = g30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) g30Var.b;
                stbVar = g30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) g30Var.b;
                stbVar = g30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) g30Var.b;
                stbVar = g30Var.H0;
                break;
        }
        op8.u(frameLayout, stbVar, tL_error, false);
    }
}
