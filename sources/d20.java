// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ d20(f30 f30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        stb stbVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
            case 1:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
            case 2:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
            default:
                frameLayout = (FrameLayout) f30Var.b;
                stbVar = f30Var.H0;
                break;
        }
        op8.u(frameLayout, stbVar, tL_error, false);
    }
}
