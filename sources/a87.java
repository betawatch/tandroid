// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a87 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g87 b;

    public /* synthetic */ a87(g87 g87Var, byte b) {
        this.a = b;
        this.b = g87Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final g87 g87Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: z77
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        g87 g87Var2 = g87Var;
                        switch (b3) {
                            case 0:
                                g87Var2.e0(tLObject2, tL_error2);
                                break;
                            case 1:
                                g87Var2.c0(tLObject2, tL_error2);
                                break;
                            default:
                                g87Var2.d0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: z77
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        g87 g87Var2 = g87Var;
                        switch (b32) {
                            case 0:
                                g87Var2.e0(tLObject2, tL_error2);
                                break;
                            case 1:
                                g87Var2.c0(tLObject2, tL_error2);
                                break;
                            default:
                                g87Var2.d0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: z77
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        g87 g87Var2 = g87Var;
                        switch (b32) {
                            case 0:
                                g87Var2.e0(tLObject2, tL_error2);
                                break;
                            case 1:
                                g87Var2.c0(tLObject2, tL_error2);
                                break;
                            default:
                                g87Var2.d0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
