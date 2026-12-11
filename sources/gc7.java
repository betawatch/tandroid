// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc7 b;

    public /* synthetic */ gc7(nc7 nc7Var, byte b) {
        this.a = b;
        this.b = nc7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nc7 nc7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                am.f3(new Runnable() { // from class: fc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nc7 nc7Var2 = nc7Var;
                        switch (b3) {
                            case 0:
                                nc7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                nc7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                nc7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: fc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nc7 nc7Var2 = nc7Var;
                        switch (b32) {
                            case 0:
                                nc7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                nc7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                nc7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                am.f3(new Runnable() { // from class: fc7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nc7 nc7Var2 = nc7Var;
                        switch (b32) {
                            case 0:
                                nc7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                nc7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                nc7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
