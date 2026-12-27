// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ ni8(p pVar, byte b) {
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
                an.h3(new Runnable() { // from class: vi8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b3) {
                            case 0:
                                pVar2.y0(tLObject2);
                                break;
                            default:
                                pVar2.A0(tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new ti8(pVar, tL_error, tLObject, b2));
                break;
            case 2:
                an.h3(new y18(pVar, tL_error, (byte) 28));
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: vi8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        p pVar2 = pVar;
                        switch (b32) {
                            case 0:
                                pVar2.y0(tLObject2);
                                break;
                            default:
                                pVar2.A0(tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
