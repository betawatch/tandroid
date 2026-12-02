// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
