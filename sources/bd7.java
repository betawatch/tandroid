// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id7 b;

    public /* synthetic */ bd7(id7 id7Var, byte b) {
        this.a = b;
        this.b = id7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final id7 id7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: ad7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        id7 id7Var2 = id7Var;
                        switch (b3) {
                            case 0:
                                id7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                id7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                id7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: ad7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        id7 id7Var2 = id7Var;
                        switch (b32) {
                            case 0:
                                id7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                id7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                id7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: ad7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        id7 id7Var2 = id7Var;
                        switch (b32) {
                            case 0:
                                id7Var2.h0(tLObject2, tL_error2);
                                break;
                            case 1:
                                id7Var2.f0(tLObject2, tL_error2);
                                break;
                            default:
                                id7Var2.g0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
