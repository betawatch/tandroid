// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;

    public /* synthetic */ hg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.getClass();
                final byte b2 = 1;
                ol.d3(new Runnable() { // from class: bg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ug6 ug6Var2 = ug6Var;
                        switch (b3) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    b41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        ug6Var2.b.b(false);
                                        utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    ug6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ol.d3(new Runnable() { // from class: bg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ug6 ug6Var2 = ug6Var;
                        switch (b32) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    b41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        ug6Var2.b.b(false);
                                        utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    ug6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
