// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp6 b;

    public /* synthetic */ jp6(wp6 wp6Var, byte b) {
        this.a = b;
        this.b = wp6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wp6 wp6Var = this.b;
        switch (b) {
            case 0:
                wp6Var.getClass();
                final byte b2 = 1;
                an.h3(new Runnable() { // from class: dp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wp6 wp6Var2 = wp6Var;
                        switch (b3) {
                            case 0:
                                wp6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        wp6Var2.finishFragment();
                                        break;
                                    } else {
                                        ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                        break;
                                    }
                                } else {
                                    x51.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        wp6Var2.finishFragment();
                                        break;
                                    } else {
                                        wp6Var2.b.b(false);
                                        ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                        break;
                                    }
                                } else {
                                    wp6Var2.b.b(false);
                                    x51.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: dp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wp6 wp6Var2 = wp6Var;
                        switch (b32) {
                            case 0:
                                wp6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        wp6Var2.finishFragment();
                                        break;
                                    } else {
                                        ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                        break;
                                    }
                                } else {
                                    x51.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        wp6Var2.finishFragment();
                                        break;
                                    } else {
                                        wp6Var2.b.b(false);
                                        ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                        break;
                                    }
                                } else {
                                    wp6Var2.b.b(false);
                                    x51.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
