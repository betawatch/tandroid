// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld7 b;

    public /* synthetic */ ed7(ld7 ld7Var, byte b) {
        this.a = b;
        this.b = ld7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ld7 ld7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: dd7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ld7 ld7Var2 = ld7Var;
                        switch (b3) {
                            case 0:
                                ld7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ld7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                ld7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: dd7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ld7 ld7Var2 = ld7Var;
                        switch (b32) {
                            case 0:
                                ld7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ld7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                ld7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: dd7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ld7 ld7Var2 = ld7Var;
                        switch (b32) {
                            case 0:
                                ld7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ld7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                ld7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
