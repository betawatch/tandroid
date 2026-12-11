// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ jp6(zp6 zp6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = zp6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        zp6 zp6Var = this.b;
        switch (b) {
            case 0:
                zp6Var.h0(tLObject, tL_error);
                break;
            default:
                zp6Var.getNotificationCenter().d(new jp6(zp6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
