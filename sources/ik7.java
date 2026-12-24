// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk7 b;

    public /* synthetic */ ik7(qk7 qk7Var, byte b) {
        this.a = b;
        this.b = qk7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qk7 qk7Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: hk7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qk7 qk7Var2 = qk7Var;
                        switch (b3) {
                            case 0:
                                qk7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                qk7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                qk7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: hk7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qk7 qk7Var2 = qk7Var;
                        switch (b32) {
                            case 0:
                                qk7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                qk7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                qk7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                cn.g3(new Runnable() { // from class: hk7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        qk7 qk7Var2 = qk7Var;
                        switch (b32) {
                            case 0:
                                qk7Var2.n0(tLObject2, tL_error2);
                                break;
                            case 1:
                                qk7Var2.l0(tLObject2, tL_error2);
                                break;
                            default:
                                qk7Var2.m0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
