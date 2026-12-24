// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq6 b;

    public /* synthetic */ qp6(dq6 dq6Var, byte b) {
        this.a = b;
        this.b = dq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dq6 dq6Var = this.b;
        switch (b) {
            case 0:
                dq6Var.getClass();
                final byte b2 = 1;
                cn.g3(new Runnable() { // from class: kp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dq6 dq6Var2 = dq6Var;
                        switch (b3) {
                            case 0:
                                dq6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        dq6Var2.finishFragment();
                                        break;
                                    } else {
                                        xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                        break;
                                    }
                                } else {
                                    d61.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        dq6Var2.finishFragment();
                                        break;
                                    } else {
                                        dq6Var2.b.b(false);
                                        xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                        break;
                                    }
                                } else {
                                    dq6Var2.b.b(false);
                                    d61.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cn.g3(new Runnable() { // from class: kp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dq6 dq6Var2 = dq6Var;
                        switch (b32) {
                            case 0:
                                dq6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        dq6Var2.finishFragment();
                                        break;
                                    } else {
                                        xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                        break;
                                    }
                                } else {
                                    d61.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        dq6Var2.finishFragment();
                                        break;
                                    } else {
                                        dq6Var2.b.b(false);
                                        xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                        break;
                                    }
                                } else {
                                    dq6Var2.b.b(false);
                                    d61.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
