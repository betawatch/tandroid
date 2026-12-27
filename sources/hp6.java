// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up6 b;

    public /* synthetic */ hp6(up6 up6Var, byte b) {
        this.a = b;
        this.b = up6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final up6 up6Var = this.b;
        switch (b) {
            case 0:
                up6Var.getClass();
                final byte b2 = 1;
                an.h3(new Runnable() { // from class: bp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        up6 up6Var2 = up6Var;
                        switch (b3) {
                            case 0:
                                up6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        up6Var2.finishFragment();
                                        break;
                                    } else {
                                        uwb.v(null, 2131743328, w51.b0(up6Var2), null);
                                        break;
                                    }
                                } else {
                                    w51.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        up6Var2.finishFragment();
                                        break;
                                    } else {
                                        up6Var2.b.b(false);
                                        uwb.v(null, 2131743328, w51.b0(up6Var2), null);
                                        break;
                                    }
                                } else {
                                    up6Var2.b.b(false);
                                    w51.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: bp6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        up6 up6Var2 = up6Var;
                        switch (b32) {
                            case 0:
                                up6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        up6Var2.finishFragment();
                                        break;
                                    } else {
                                        uwb.v(null, 2131743328, w51.b0(up6Var2), null);
                                        break;
                                    }
                                } else {
                                    w51.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        up6Var2.finishFragment();
                                        break;
                                    } else {
                                        up6Var2.b.b(false);
                                        uwb.v(null, 2131743328, w51.b0(up6Var2), null);
                                        break;
                                    }
                                } else {
                                    up6Var2.b.b(false);
                                    w51.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
