// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class da7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja7 b;

    public /* synthetic */ da7(ja7 ja7Var, byte b) {
        this.a = b;
        this.b = ja7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ja7 ja7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: ca7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ja7 ja7Var2 = ja7Var;
                        switch (b3) {
                            case 0:
                                ja7Var2.f0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ja7Var2.d0(tLObject2, tL_error2);
                                break;
                            default:
                                ja7Var2.e0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: ca7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ja7 ja7Var2 = ja7Var;
                        switch (b32) {
                            case 0:
                                ja7Var2.f0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ja7Var2.d0(tLObject2, tL_error2);
                                break;
                            default:
                                ja7Var2.e0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: ca7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ja7 ja7Var2 = ja7Var;
                        switch (b32) {
                            case 0:
                                ja7Var2.f0(tLObject2, tL_error2);
                                break;
                            case 1:
                                ja7Var2.d0(tLObject2, tL_error2);
                                break;
                            default:
                                ja7Var2.e0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
