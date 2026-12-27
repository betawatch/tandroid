// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rbe implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ybe b;

    public /* synthetic */ rbe(ybe ybeVar, byte b) {
        this.a = b;
        this.b = ybeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final ybe ybeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: ube
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ybe ybeVar2 = ybeVar;
                        switch (b4) {
                            case 0:
                                ybeVar2.r0(tLObject2, tL_error2);
                                break;
                            default:
                                ybeVar2.s0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new tbe(ybeVar, tL_error, b3));
                break;
            case 2:
                an.h3(new tbe(ybeVar, tL_error, b2));
                break;
            case 3:
                an.h3(new tbe(ybeVar, tL_error, (byte) 3));
                break;
            default:
                ybeVar.getClass();
                an.h3(new Runnable() { // from class: ube
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ybe ybeVar2 = ybeVar;
                        switch (b4) {
                            case 0:
                                ybeVar2.r0(tLObject2, tL_error2);
                                break;
                            default:
                                ybeVar2.s0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
