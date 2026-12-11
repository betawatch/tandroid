// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class dg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wh7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ dg7(wh7 wh7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = wh7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        wh7 wh7Var = this.b;
        switch (b) {
            case 0:
                wh7Var.b(tL_error);
                break;
            default:
                wh7Var.b(tL_error);
                break;
        }
    }
}
