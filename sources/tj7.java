// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk7 b;

    public /* synthetic */ tj7(bk7 bk7Var, byte b) {
        this.a = b;
        this.b = bk7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bk7 bk7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: sj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk7 bk7Var2 = bk7Var;
                        switch (b3) {
                            case 0:
                                bk7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                bk7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                bk7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: sj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk7 bk7Var2 = bk7Var;
                        switch (b32) {
                            case 0:
                                bk7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                bk7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                bk7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                cn.g3(new Runnable() { // from class: sj7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk7 bk7Var2 = bk7Var;
                        switch (b32) {
                            case 0:
                                bk7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                bk7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                bk7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
