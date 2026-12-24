// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;

    public /* synthetic */ oj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6Var.getClass();
                final byte b2 = 1;
                bm.g3(new Runnable() { // from class: ij6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk6 bk6Var2 = bk6Var;
                        switch (b3) {
                            case 0:
                                bk6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        bk6Var2.finishFragment();
                                        break;
                                    } else {
                                        m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                        break;
                                    }
                                } else {
                                    j41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        bk6Var2.finishFragment();
                                        break;
                                    } else {
                                        bk6Var2.b.b(false);
                                        m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                        break;
                                    }
                                } else {
                                    bk6Var2.b.b(false);
                                    j41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.g3(new Runnable() { // from class: ij6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk6 bk6Var2 = bk6Var;
                        switch (b32) {
                            case 0:
                                bk6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        bk6Var2.finishFragment();
                                        break;
                                    } else {
                                        m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                        break;
                                    }
                                } else {
                                    j41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        bk6Var2.finishFragment();
                                        break;
                                    } else {
                                        bk6Var2.b.b(false);
                                        m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                        break;
                                    }
                                } else {
                                    bk6Var2.b.b(false);
                                    j41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
