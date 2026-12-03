// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg6 b;

    public /* synthetic */ gg6(tg6 tg6Var, byte b) {
        this.a = b;
        this.b = tg6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tg6 tg6Var = this.b;
        switch (b) {
            case 0:
                tg6Var.getClass();
                final byte b2 = 1;
                ol.d3(new Runnable() { // from class: ag6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tg6 tg6Var2 = tg6Var;
                        switch (b3) {
                            case 0:
                                tg6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        tg6Var2.finishFragment();
                                        break;
                                    } else {
                                        ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                        break;
                                    }
                                } else {
                                    b41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        tg6Var2.finishFragment();
                                        break;
                                    } else {
                                        tg6Var2.b.b(false);
                                        ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                        break;
                                    }
                                } else {
                                    tg6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ol.d3(new Runnable() { // from class: ag6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tg6 tg6Var2 = tg6Var;
                        switch (b32) {
                            case 0:
                                tg6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        tg6Var2.finishFragment();
                                        break;
                                    } else {
                                        ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                        break;
                                    }
                                } else {
                                    b41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        tg6Var2.finishFragment();
                                        break;
                                    } else {
                                        tg6Var2.b.b(false);
                                        ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                        break;
                                    }
                                } else {
                                    tg6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
