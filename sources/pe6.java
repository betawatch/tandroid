// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf6 b;

    public /* synthetic */ pe6(cf6 cf6Var, byte b) {
        this.a = b;
        this.b = cf6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cf6 cf6Var = this.b;
        switch (b) {
            case 0:
                cf6Var.getClass();
                final byte b2 = 1;
                hl.d3(new Runnable() { // from class: je6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cf6 cf6Var2 = cf6Var;
                        switch (b3) {
                            case 0:
                                cf6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        cf6Var2.finishFragment();
                                        break;
                                    } else {
                                        irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                        break;
                                    }
                                } else {
                                    e31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        cf6Var2.finishFragment();
                                        break;
                                    } else {
                                        cf6Var2.b.b(false);
                                        irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                        break;
                                    }
                                } else {
                                    cf6Var2.b.b(false);
                                    e31.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                hl.d3(new Runnable() { // from class: je6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cf6 cf6Var2 = cf6Var;
                        switch (b32) {
                            case 0:
                                cf6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        cf6Var2.finishFragment();
                                        break;
                                    } else {
                                        irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                        break;
                                    }
                                } else {
                                    e31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        cf6Var2.finishFragment();
                                        break;
                                    } else {
                                        cf6Var2.b.b(false);
                                        irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                        break;
                                    }
                                } else {
                                    cf6Var2.b.b(false);
                                    e31.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
