// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk1 b;

    public /* synthetic */ ik1(zk1 zk1Var, byte b) {
        this.a = b;
        this.b = zk1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final zk1 zk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    if (tLObject instanceof y1d) {
                        nm.h3(new ek1(zk1Var, (byte) 3));
                        mk7.w1(zk1Var.r0).d4((y1d) tLObject, false);
                        break;
                    }
                } else {
                    nm.h3(new kk1(tL_error, b2));
                    break;
                }
                break;
            case 1:
                nm.h3(new Runnable() { // from class: lk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        zk1 zk1Var2 = zk1Var;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof yid) {
                                    yid yidVar = (yid) tLObject2;
                                    zk1Var2.o1 = sbb.o0(yidVar.top_hours_graph, fj6.M0(2131748003, null), 0, false);
                                    ytc ytcVar = yidVar.revenue_graph;
                                    if (ytcVar != null) {
                                        ytcVar.rate = (float) (1.0E7d / yidVar.usd_rate);
                                    }
                                    zk1Var2.p1 = sbb.o0(ytcVar, fj6.M0(2131748002, null), 2, false);
                                    fbb fbbVar = zk1Var2.o1;
                                    if (fbbVar != null) {
                                        fbbVar.n = true;
                                    }
                                    zk1Var2.j1 = yidVar.usd_rate;
                                    zk1Var2.M(true, yidVar.status);
                                    zk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(i63.h).withEndAction(new ek1(zk1Var2, (byte) 6)).start();
                                    zk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof yid) {
                                    zk1Var2.E((yid) tLObject2);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: lk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        zk1 zk1Var2 = zk1Var;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof yid) {
                                    yid yidVar = (yid) tLObject2;
                                    zk1Var2.o1 = sbb.o0(yidVar.top_hours_graph, fj6.M0(2131748003, null), 0, false);
                                    ytc ytcVar = yidVar.revenue_graph;
                                    if (ytcVar != null) {
                                        ytcVar.rate = (float) (1.0E7d / yidVar.usd_rate);
                                    }
                                    zk1Var2.p1 = sbb.o0(ytcVar, fj6.M0(2131748002, null), 2, false);
                                    fbb fbbVar = zk1Var2.o1;
                                    if (fbbVar != null) {
                                        fbbVar.n = true;
                                    }
                                    zk1Var2.j1 = yidVar.usd_rate;
                                    zk1Var2.M(true, yidVar.status);
                                    zk1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(i63.h).withEndAction(new ek1(zk1Var2, (byte) 6)).start();
                                    zk1Var2.F();
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof yid) {
                                    zk1Var2.E((yid) tLObject2);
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
