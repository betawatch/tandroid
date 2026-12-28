// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;

    public /* synthetic */ hk1(yk1 yk1Var, byte b) {
        this.a = b;
        this.b = yk1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof ezc) {
                        nm.h3(new dk1(yk1Var, (byte) 3));
                        gj7.w1(yk1Var.r0).f4((ezc) tLObject, false);
                        break;
                    }
                } else {
                    nm.h3(new jk1(tL_error, b2));
                    break;
                }
                break;
            case 1:
                nm.h3(new Runnable() { // from class: kk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        yk1 yk1Var2 = yk1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof egd) {
                                    egd egdVar = (egd) tLObject2;
                                    yk1Var2.o1 = z9b.o0(egdVar.top_hours_graph, ki6.M0(2131748036, null), 0, false);
                                    grc grcVar = egdVar.revenue_graph;
                                    if (grcVar != null) {
                                        grcVar.rate = (float) (1.0E7d / egdVar.usd_rate);
                                    }
                                    yk1Var2.p1 = z9b.o0(grcVar, ki6.M0(2131748035, null), 2, false);
                                    m9b m9bVar = yk1Var2.o1;
                                    if (m9bVar != null) {
                                        m9bVar.n = true;
                                    }
                                    yk1Var2.j1 = egdVar.usd_rate;
                                    yk1Var2.M(true, egdVar.status);
                                    yk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(h63.h).withEndAction(new dk1(yk1Var2, (byte) 6)).start();
                                    yk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof egd) {
                                    yk1Var2.E((egd) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: kk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        yk1 yk1Var2 = yk1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof egd) {
                                    egd egdVar = (egd) tLObject2;
                                    yk1Var2.o1 = z9b.o0(egdVar.top_hours_graph, ki6.M0(2131748036, null), 0, false);
                                    grc grcVar = egdVar.revenue_graph;
                                    if (grcVar != null) {
                                        grcVar.rate = (float) (1.0E7d / egdVar.usd_rate);
                                    }
                                    yk1Var2.p1 = z9b.o0(grcVar, ki6.M0(2131748035, null), 2, false);
                                    m9b m9bVar = yk1Var2.o1;
                                    if (m9bVar != null) {
                                        m9bVar.n = true;
                                    }
                                    yk1Var2.j1 = egdVar.usd_rate;
                                    yk1Var2.M(true, egdVar.status);
                                    yk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(h63.h).withEndAction(new dk1(yk1Var2, (byte) 6)).start();
                                    yk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof egd) {
                                    yk1Var2.E((egd) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
