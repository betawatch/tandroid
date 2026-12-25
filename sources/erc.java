// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class erc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lrc b;

    public /* synthetic */ erc(lrc lrcVar, byte b) {
        this.a = b;
        this.b = lrcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final lrc lrcVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: hrc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lrc lrcVar2 = lrcVar;
                        switch (b4) {
                            case 0:
                                lrcVar2.q0(tLObject2, tL_error2);
                                break;
                            default:
                                lrcVar2.r0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                cn.g3(new grc(lrcVar, tL_error, b3));
                break;
            case 2:
                cn.g3(new grc(lrcVar, tL_error, b2));
                break;
            case 3:
                cn.g3(new grc(lrcVar, tL_error, (byte) 3));
                break;
            default:
                lrcVar.getClass();
                cn.g3(new Runnable() { // from class: hrc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lrc lrcVar2 = lrcVar;
                        switch (b4) {
                            case 0:
                                lrcVar2.q0(tLObject2, tL_error2);
                                break;
                            default:
                                lrcVar2.r0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
