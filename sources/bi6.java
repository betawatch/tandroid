// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi6 b;

    public /* synthetic */ bi6(oi6 oi6Var, byte b) {
        this.a = b;
        this.b = oi6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final oi6 oi6Var = this.b;
        switch (b) {
            case 0:
                oi6Var.getClass();
                final byte b2 = 1;
                am.f3(new Runnable() { // from class: vh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oi6 oi6Var2 = oi6Var;
                        switch (b3) {
                            case 0:
                                oi6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        oi6Var2.finishFragment();
                                        break;
                                    } else {
                                        gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        oi6Var2.finishFragment();
                                        break;
                                    } else {
                                        oi6Var2.b.b(false);
                                        gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                        break;
                                    }
                                } else {
                                    oi6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                am.f3(new Runnable() { // from class: vh6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oi6 oi6Var2 = oi6Var;
                        switch (b32) {
                            case 0:
                                oi6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        oi6Var2.finishFragment();
                                        break;
                                    } else {
                                        gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                        break;
                                    }
                                } else {
                                    m41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        oi6Var2.finishFragment();
                                        break;
                                    } else {
                                        oi6Var2.b.b(false);
                                        gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                        break;
                                    }
                                } else {
                                    oi6Var2.b.b(false);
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
