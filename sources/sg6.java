// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh6 b;

    public /* synthetic */ sg6(fh6 fh6Var, byte b) {
        this.a = b;
        this.b = fh6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final fh6 fh6Var = this.b;
        switch (b) {
            case 0:
                fh6Var.getClass();
                final byte b2 = 1;
                pl.e3(new Runnable() { // from class: mg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fh6 fh6Var2 = fh6Var;
                        switch (b3) {
                            case 0:
                                fh6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        fh6Var2.finishFragment();
                                        break;
                                    } else {
                                        wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                        break;
                                    }
                                } else {
                                    c41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        fh6Var2.finishFragment();
                                        break;
                                    } else {
                                        fh6Var2.b.b(false);
                                        wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                        break;
                                    }
                                } else {
                                    fh6Var2.b.b(false);
                                    c41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: mg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fh6 fh6Var2 = fh6Var;
                        switch (b32) {
                            case 0:
                                fh6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        fh6Var2.finishFragment();
                                        break;
                                    } else {
                                        wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                        break;
                                    }
                                } else {
                                    c41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        fh6Var2.finishFragment();
                                        break;
                                    } else {
                                        fh6Var2.b.b(false);
                                        wub.y(null, 2131743475, c41.b0(fh6Var2), null);
                                        break;
                                    }
                                } else {
                                    fh6Var2.b.b(false);
                                    c41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
