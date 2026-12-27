// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj7 b;

    public /* synthetic */ kj7(sj7 sj7Var, byte b) {
        this.a = b;
        this.b = sj7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sj7 sj7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: jj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sj7 sj7Var2 = sj7Var;
                        switch (b3) {
                            case 0:
                                sj7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                sj7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                sj7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: jj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sj7 sj7Var2 = sj7Var;
                        switch (b32) {
                            case 0:
                                sj7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                sj7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                sj7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                an.h3(new Runnable() { // from class: jj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sj7 sj7Var2 = sj7Var;
                        switch (b32) {
                            case 0:
                                sj7Var2.o0(tLObject2, tL_error2);
                                break;
                            case 1:
                                sj7Var2.m0(tLObject2, tL_error2);
                                break;
                            default:
                                sj7Var2.n0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
