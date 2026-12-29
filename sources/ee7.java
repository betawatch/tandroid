// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je7 b;

    public /* synthetic */ ee7(je7 je7Var, byte b) {
        this.a = b;
        this.b = je7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final je7 je7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: de7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        je7 je7Var2 = je7Var;
                        switch (b3) {
                            case 0:
                                je7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                je7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                je7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: de7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        je7 je7Var2 = je7Var;
                        switch (b32) {
                            case 0:
                                je7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                je7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                je7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: de7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        je7 je7Var2 = je7Var;
                        switch (b32) {
                            case 0:
                                je7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                je7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                je7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
