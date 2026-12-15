// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;

    public /* synthetic */ cj6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                pj6Var.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: wi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pj6 pj6Var2 = pj6Var;
                        switch (b3) {
                            case 0:
                                pj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        n4c.x(null, 2131743437, m41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        pj6Var2.b.b(false);
                                        n4c.x(null, 2131743437, m41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    pj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: wi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pj6 pj6Var2 = pj6Var;
                        switch (b32) {
                            case 0:
                                pj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        n4c.x(null, 2131743437, m41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        pj6Var2.b.b(false);
                                        n4c.x(null, 2131743437, m41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    pj6Var2.b.b(false);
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
