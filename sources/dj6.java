// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;

    public /* synthetic */ dj6(pj6 pj6Var, byte b) {
        this.a = b;
        this.b = pj6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pj6 pj6Var = this.b;
        switch (b) {
            case 0:
                pj6Var.getClass();
                final byte b2 = 1;
                nm.h3(new Runnable() { // from class: xi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        hqb hqbVar = hqb.a;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pj6 pj6Var2 = pj6Var;
                        switch (b3) {
                            case 0:
                                pj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!emb.d(hqbVar, tLObject2)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    u41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!emb.d(hqbVar, tLObject2)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        pj6Var2.b.b(false);
                                        emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    pj6Var2.b.b(false);
                                    u41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: xi6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        hqb hqbVar = hqb.a;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pj6 pj6Var2 = pj6Var;
                        switch (b32) {
                            case 0:
                                pj6Var2.b.b(false);
                                if (tL_error2 == null) {
                                    if (!emb.d(hqbVar, tLObject2)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    u41.e0(tL_error2);
                                    break;
                                }
                            default:
                                if (tL_error2 == null) {
                                    if (!emb.d(hqbVar, tLObject2)) {
                                        pj6Var2.finishFragment();
                                        break;
                                    } else {
                                        pj6Var2.b.b(false);
                                        emb.w(null, 2131743328, u41.b0(pj6Var2), null);
                                        break;
                                    }
                                } else {
                                    pj6Var2.b.b(false);
                                    u41.e0(tL_error2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
