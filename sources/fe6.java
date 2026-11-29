// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se6 b;

    public /* synthetic */ fe6(se6 se6Var, byte b) {
        this.a = b;
        this.b = se6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final se6 se6Var = this.b;
        switch (b) {
            case 0:
                se6Var.getClass();
                final byte b2 = 1;
                hm.c3(new Runnable() { // from class: zd6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        se6 se6Var2 = se6Var;
                        switch (b3) {
                            case 0:
                                se6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        se6Var2.finishFragment();
                                        break;
                                    } else {
                                        yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                        break;
                                    }
                                } else {
                                    d41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        se6Var2.finishFragment();
                                        break;
                                    } else {
                                        se6Var2.b.b(false);
                                        yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                        break;
                                    }
                                } else {
                                    se6Var2.b.b(false);
                                    d41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                hm.c3(new Runnable() { // from class: zd6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        se6 se6Var2 = se6Var;
                        switch (b32) {
                            case 0:
                                se6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        se6Var2.finishFragment();
                                        break;
                                    } else {
                                        yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                        break;
                                    }
                                } else {
                                    d41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        se6Var2.finishFragment();
                                        break;
                                    } else {
                                        se6Var2.b.b(false);
                                        yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                        break;
                                    }
                                } else {
                                    se6Var2.b.b(false);
                                    d41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
