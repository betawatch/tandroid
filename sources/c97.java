// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c97 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i97 b;

    public /* synthetic */ c97(i97 i97Var, byte b) {
        this.a = b;
        this.b = i97Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final i97 i97Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: b97
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i97 i97Var2 = i97Var;
                        switch (b3) {
                            case 0:
                                i97Var2.f0(tLObject2, tL_error2);
                                break;
                            case 1:
                                i97Var2.d0(tLObject2, tL_error2);
                                break;
                            default:
                                i97Var2.e0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: b97
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i97 i97Var2 = i97Var;
                        switch (b32) {
                            case 0:
                                i97Var2.f0(tLObject2, tL_error2);
                                break;
                            case 1:
                                i97Var2.d0(tLObject2, tL_error2);
                                break;
                            default:
                                i97Var2.e0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                hl.d3(new Runnable() { // from class: b97
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        i97 i97Var2 = i97Var;
                        switch (b32) {
                            case 0:
                                i97Var2.f0(tLObject2, tL_error2);
                                break;
                            case 1:
                                i97Var2.d0(tLObject2, tL_error2);
                                break;
                            default:
                                i97Var2.e0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
