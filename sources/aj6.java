// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;

    public /* synthetic */ aj6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                nj6Var.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: ui6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nj6 nj6Var2 = nj6Var;
                        switch (b3) {
                            case 0:
                                nj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        nj6Var2.finishFragment();
                                        break;
                                    } else {
                                        l4c.x(null, 2131743437, m41.b0(nj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        nj6Var2.finishFragment();
                                        break;
                                    } else {
                                        nj6Var2.b.b(false);
                                        l4c.x(null, 2131743437, m41.b0(nj6Var2), null);
                                        break;
                                    }
                                } else {
                                    nj6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: ui6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        nj6 nj6Var2 = nj6Var;
                        switch (b32) {
                            case 0:
                                nj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        nj6Var2.finishFragment();
                                        break;
                                    } else {
                                        l4c.x(null, 2131743437, m41.b0(nj6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        nj6Var2.finishFragment();
                                        break;
                                    } else {
                                        nj6Var2.b.b(false);
                                        l4c.x(null, 2131743437, m41.b0(nj6Var2), null);
                                        break;
                                    }
                                } else {
                                    nj6Var2.b.b(false);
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
