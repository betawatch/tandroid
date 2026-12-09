// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc7 b;

    public /* synthetic */ tc7(zc7 zc7Var, byte b) {
        this.a = b;
        this.b = zc7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zc7 zc7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: rc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zc7 zc7Var2 = zc7Var;
                        switch (b3) {
                            case 0:
                                zc7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                zc7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                zc7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: rc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zc7 zc7Var2 = zc7Var;
                        switch (b32) {
                            case 0:
                                zc7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                zc7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                zc7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: rc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zc7 zc7Var2 = zc7Var;
                        switch (b32) {
                            case 0:
                                zc7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                zc7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                zc7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
