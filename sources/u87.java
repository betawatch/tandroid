// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u87 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a97 b;

    public /* synthetic */ u87(a97 a97Var, byte b) {
        this.a = b;
        this.b = a97Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final a97 a97Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hm.c3(new Runnable() { // from class: t87
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a97 a97Var2 = a97Var;
                        switch (b3) {
                            case 0:
                                a97Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                a97Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                a97Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: t87
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a97 a97Var2 = a97Var;
                        switch (b32) {
                            case 0:
                                a97Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                a97Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                a97Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                hm.c3(new Runnable() { // from class: t87
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        a97 a97Var2 = a97Var;
                        switch (b32) {
                            case 0:
                                a97Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                a97Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                a97Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
