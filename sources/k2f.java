// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k2f implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2f b;

    public /* synthetic */ k2f(q2f q2fVar, byte b) {
        this.a = b;
        this.b = q2fVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final q2f q2fVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: n2f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        q2f q2fVar2 = q2fVar;
                        switch (b4) {
                            case 0:
                                q2fVar2.r0(tLObject2, tL_error2);
                                break;
                            default:
                                q2fVar2.s0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new m2f(q2fVar, tL_error, b3));
                break;
            case 2:
                nm.h3(new m2f(q2fVar, tL_error, b2));
                break;
            case 3:
                nm.h3(new m2f(q2fVar, tL_error, (byte) 3));
                break;
            default:
                q2fVar.getClass();
                nm.h3(new Runnable() { // from class: n2f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        q2f q2fVar2 = q2fVar;
                        switch (b4) {
                            case 0:
                                q2fVar2.r0(tLObject2, tL_error2);
                                break;
                            default:
                                q2fVar2.s0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
