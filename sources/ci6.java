// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;

    public /* synthetic */ ci6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                pi6Var.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: wh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pi6 pi6Var2 = pi6Var;
                        switch (b3) {
                            case 0:
                                pi6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pi6Var2.finishFragment();
                                        break;
                                    } else {
                                        kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pi6Var2.finishFragment();
                                        break;
                                    } else {
                                        pi6Var2.b.b(false);
                                        kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                        break;
                                    }
                                } else {
                                    pi6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: wh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pi6 pi6Var2 = pi6Var;
                        switch (b32) {
                            case 0:
                                pi6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pi6Var2.finishFragment();
                                        break;
                                    } else {
                                        kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pi6Var2.finishFragment();
                                        break;
                                    } else {
                                        pi6Var2.b.b(false);
                                        kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                        break;
                                    }
                                } else {
                                    pi6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
