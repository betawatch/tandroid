// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf6 b;

    public /* synthetic */ mf6(zf6 zf6Var, byte b) {
        this.a = b;
        this.b = zf6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zf6 zf6Var = this.b;
        switch (b) {
            case 0:
                zf6Var.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: gf6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zf6 zf6Var2 = zf6Var;
                        switch (b3) {
                            case 0:
                                zf6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        zf6Var2.finishFragment();
                                        break;
                                    } else {
                                        psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                        break;
                                    }
                                } else {
                                    p31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        zf6Var2.finishFragment();
                                        break;
                                    } else {
                                        zf6Var2.b.b(false);
                                        psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                        break;
                                    }
                                } else {
                                    zf6Var2.b.b(false);
                                    p31.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: gf6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        zf6 zf6Var2 = zf6Var;
                        switch (b32) {
                            case 0:
                                zf6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        zf6Var2.finishFragment();
                                        break;
                                    } else {
                                        psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                        break;
                                    }
                                } else {
                                    p31.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        zf6Var2.finishFragment();
                                        break;
                                    } else {
                                        zf6Var2.b.b(false);
                                        psb.y(null, 2131743521, p31.b0(zf6Var2), null);
                                        break;
                                    }
                                } else {
                                    zf6Var2.b.b(false);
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
