// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd6 b;

    public /* synthetic */ kd6(xd6 xd6Var, byte b) {
        this.a = b;
        this.b = xd6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                xd6Var.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: ed6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xd6 xd6Var2 = xd6Var;
                        switch (b3) {
                            case 0:
                                xd6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        xd6Var2.finishFragment();
                                        break;
                                    } else {
                                        mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                        break;
                                    }
                                } else {
                                    e31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        xd6Var2.finishFragment();
                                        break;
                                    } else {
                                        xd6Var2.b.b(false);
                                        mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                        break;
                                    }
                                } else {
                                    xd6Var2.b.b(false);
                                    e31.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: ed6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xd6 xd6Var2 = xd6Var;
                        switch (b32) {
                            case 0:
                                xd6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        xd6Var2.finishFragment();
                                        break;
                                    } else {
                                        mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                        break;
                                    }
                                } else {
                                    e31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        xd6Var2.finishFragment();
                                        break;
                                    } else {
                                        xd6Var2.b.b(false);
                                        mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                        break;
                                    }
                                } else {
                                    xd6Var2.b.b(false);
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
