// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag6 b;

    public /* synthetic */ nf6(ag6 ag6Var, byte b) {
        this.a = b;
        this.b = ag6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ag6 ag6Var = this.b;
        switch (b) {
            case 0:
                ag6Var.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: hf6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ag6 ag6Var2 = ag6Var;
                        switch (b3) {
                            case 0:
                                ag6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ag6Var2.finishFragment();
                                        break;
                                    } else {
                                        nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                        break;
                                    }
                                } else {
                                    p31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ag6Var2.finishFragment();
                                        break;
                                    } else {
                                        ag6Var2.b.b(false);
                                        nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                        break;
                                    }
                                } else {
                                    ag6Var2.b.b(false);
                                    p31.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: hf6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ag6 ag6Var2 = ag6Var;
                        switch (b32) {
                            case 0:
                                ag6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ag6Var2.finishFragment();
                                        break;
                                    } else {
                                        nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                        break;
                                    }
                                } else {
                                    p31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ag6Var2.finishFragment();
                                        break;
                                    } else {
                                        ag6Var2.b.b(false);
                                        nsb.y(null, 2131743526, p31.b0(ag6Var2), null);
                                        break;
                                    }
                                } else {
                                    ag6Var2.b.b(false);
                                    p31.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
