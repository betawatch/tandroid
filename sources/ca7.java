// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia7 b;

    public /* synthetic */ ca7(ia7 ia7Var, byte b) {
        this.a = b;
        this.b = ia7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ia7 ia7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: ba7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ia7 ia7Var2 = ia7Var;
                        switch (b3) {
                            case 0:
                                ia7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ia7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                ia7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: ba7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ia7 ia7Var2 = ia7Var;
                        switch (b32) {
                            case 0:
                                ia7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ia7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                ia7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: ba7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ia7 ia7Var2 = ia7Var;
                        switch (b32) {
                            case 0:
                                ia7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ia7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                ia7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
