// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe7 b;

    public /* synthetic */ ie7(pe7 pe7Var, byte b) {
        this.a = b;
        this.b = pe7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pe7 pe7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: he7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pe7 pe7Var2 = pe7Var;
                        switch (b3) {
                            case 0:
                                pe7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                pe7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                pe7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: he7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pe7 pe7Var2 = pe7Var;
                        switch (b32) {
                            case 0:
                                pe7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                pe7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                pe7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                bm.g3(new Runnable() { // from class: he7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pe7 pe7Var2 = pe7Var;
                        switch (b32) {
                            case 0:
                                pe7Var2.g0(tLObject2, tL_error2);
                                break;
                            case 1:
                                pe7Var2.e0(tLObject2, tL_error2);
                                break;
                            default:
                                pe7Var2.f0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
