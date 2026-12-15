// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od7 b;

    public /* synthetic */ hd7(od7 od7Var, byte b) {
        this.a = b;
        this.b = od7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final od7 od7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: gd7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        od7 od7Var2 = od7Var;
                        switch (b3) {
                            case 0:
                                od7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                od7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                od7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: gd7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        od7 od7Var2 = od7Var;
                        switch (b32) {
                            case 0:
                                od7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                od7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                od7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: gd7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        od7 od7Var2 = od7Var;
                        switch (b32) {
                            case 0:
                                od7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                od7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                od7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
