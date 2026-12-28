// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class lw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx2 b;

    public /* synthetic */ lw2(hx2 hx2Var, byte b) {
        this.a = b;
        this.b = hx2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final hx2 hx2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: ow2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hx2 hx2Var2 = hx2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    hx2Var2.L = ((kpb) tLObject2).days;
                                    hx2Var2.K = (byte) 2;
                                } else {
                                    hx2Var2.K = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    hx2Var2.b0 = (x0c) tLObject2;
                                    hx2Var2.J = (byte) 2;
                                } else {
                                    hx2Var2.J = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    y8d y8dVar = (y8d) tLObject;
                    if (y8dVar.message.length() != 0) {
                        nm.h3(new og2(hx2Var, y8dVar, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: ow2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hx2 hx2Var2 = hx2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    hx2Var2.L = ((kpb) tLObject2).days;
                                    hx2Var2.K = (byte) 2;
                                } else {
                                    hx2Var2.K = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    hx2Var2.b0 = (x0c) tLObject2;
                                    hx2Var2.J = (byte) 2;
                                } else {
                                    hx2Var2.J = (byte) 0;
                                }
                                hx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
