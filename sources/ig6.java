// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg6 b;

    public /* synthetic */ ig6(vg6 vg6Var, byte b) {
        this.a = b;
        this.b = vg6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final vg6 vg6Var = this.b;
        switch (b) {
            case 0:
                vg6Var.getClass();
                final byte b2 = 1;
                pl.e3(new Runnable() { // from class: cg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vg6 vg6Var2 = vg6Var;
                        switch (b3) {
                            case 0:
                                vg6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        vg6Var2.finishFragment();
                                        break;
                                    } else {
                                        zzb.x(null, 2131743518, c41.b0(vg6Var2), null);
                                        break;
                                    }
                                } else {
                                    c41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        vg6Var2.finishFragment();
                                        break;
                                    } else {
                                        vg6Var2.b.b(false);
                                        zzb.x(null, 2131743518, c41.b0(vg6Var2), null);
                                        break;
                                    }
                                } else {
                                    vg6Var2.b.b(false);
                                    c41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: cg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        vg6 vg6Var2 = vg6Var;
                        switch (b32) {
                            case 0:
                                vg6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        vg6Var2.finishFragment();
                                        break;
                                    } else {
                                        zzb.x(null, 2131743518, c41.b0(vg6Var2), null);
                                        break;
                                    }
                                } else {
                                    c41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!(tLObject2 instanceof TLRPC.TL_boolFalse)) {
                                        vg6Var2.finishFragment();
                                        break;
                                    } else {
                                        vg6Var2.b.b(false);
                                        zzb.x(null, 2131743518, c41.b0(vg6Var2), null);
                                        break;
                                    }
                                } else {
                                    vg6Var2.b.b(false);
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
