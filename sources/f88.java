// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f88 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ f88(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final p pVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() { // from class: m88
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b3) {
                            case 0:
                                pVar2.q0(tLObject2);
                                break;
                            default:
                                pVar2.s0(tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                pl.e3(new l88(pVar, tL_error, tLObject, b2));
                break;
            case 2:
                pl.e3(new s38(pVar, tL_error, (byte) 10));
                break;
            default:
                final byte b3 = 1;
                pl.e3(new Runnable() { // from class: m88
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b32) {
                            case 0:
                                pVar2.q0(tLObject2);
                                break;
                            default:
                                pVar2.s0(tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
