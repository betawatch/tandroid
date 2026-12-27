// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fae implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mae b;

    public /* synthetic */ fae(mae maeVar, byte b) {
        this.a = b;
        this.b = maeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final mae maeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: iae
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mae maeVar2 = maeVar;
                        switch (b4) {
                            case 0:
                                maeVar2.r0(tLObject2, tL_error2);
                                break;
                            default:
                                maeVar2.s0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new hae(maeVar, tL_error, b3));
                break;
            case 2:
                an.h3(new hae(maeVar, tL_error, b2));
                break;
            case 3:
                an.h3(new hae(maeVar, tL_error, (byte) 3));
                break;
            default:
                maeVar.getClass();
                an.h3(new Runnable() { // from class: iae
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        mae maeVar2 = maeVar;
                        switch (b4) {
                            case 0:
                                maeVar2.r0(tLObject2, tL_error2);
                                break;
                            default:
                                maeVar2.s0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
