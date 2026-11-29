// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e48 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ e48(p pVar, byte b) {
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
                hm.c3(new Runnable() { // from class: l48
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
                hm.c3(new k48(pVar, tL_error, tLObject, b2));
                break;
            case 2:
                hm.c3(new vn7(pVar, tL_error, (byte) 26));
                break;
            default:
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: l48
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
