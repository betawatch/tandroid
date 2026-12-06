// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m88 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ m88(p pVar, byte b) {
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
                ul.e3(new Runnable() { // from class: t88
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
                ul.e3(new s88(pVar, tL_error, tLObject, b2));
                break;
            case 2:
                ul.e3(new b58(pVar, tL_error, (byte) 9));
                break;
            default:
                final byte b3 = 1;
                ul.e3(new Runnable() { // from class: t88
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
