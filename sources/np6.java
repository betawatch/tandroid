// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class np6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq6 b;

    public /* synthetic */ np6(aq6 aq6Var, byte b) {
        this.a = b;
        this.b = aq6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final aq6 aq6Var = this.b;
        switch (b) {
            case 0:
                aq6Var.getClass();
                final byte b2 = 1;
                cn.g3(new Runnable() { // from class: hp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        aq6 aq6Var2 = aq6Var;
                        switch (b3) {
                            case 0:
                                aq6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        aq6Var2.finishFragment();
                                        break;
                                    } else {
                                        bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                        break;
                                    }
                                } else {
                                    b61.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        aq6Var2.finishFragment();
                                        break;
                                    } else {
                                        aq6Var2.b.b(false);
                                        bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                        break;
                                    }
                                } else {
                                    aq6Var2.b.b(false);
                                    b61.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cn.g3(new Runnable() { // from class: hp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        aq6 aq6Var2 = aq6Var;
                        switch (b32) {
                            case 0:
                                aq6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        aq6Var2.finishFragment();
                                        break;
                                    } else {
                                        bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                        break;
                                    }
                                } else {
                                    b61.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        aq6Var2.finishFragment();
                                        break;
                                    } else {
                                        aq6Var2.b.b(false);
                                        bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                        break;
                                    }
                                } else {
                                    aq6Var2.b.b(false);
                                    b61.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
