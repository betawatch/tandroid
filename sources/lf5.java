// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf5 implements re, x26 {
    public final /* synthetic */ rf5 a;

    public /* synthetic */ lf5(rf5 rf5Var) {
        this.a = rf5Var;
    }

    @Override // x26
    public final void a(p5c p5cVar, boolean z, boolean z2, boolean z3) {
        mg5 mg5Var = this.a.b;
        ne2 ne2Var = mg5Var.S2;
        j5 j5Var = mg5Var.m1;
        if (ne2Var != null) {
            boolean z4 = p5cVar instanceof z5c;
            TLObject b2 = z4 ? gj7.w1(j5Var.a).b2(Long.valueOf(p5cVar.user_id)) : p5cVar instanceof v5c ? gj7.w1(j5Var.a).O0(Long.valueOf(p5cVar.chat_id)) : gj7.w1(j5Var.a).O0(Long.valueOf(p5cVar.channel_id));
            if (!mg5Var.S2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(p5cVar);
                mg5Var.u2 = b2;
                return;
            }
            mg5Var.Y0().k(0L, 37, b2, mg5Var.R2, null, null);
            if (p5cVar instanceof r5c) {
                pic picVar = new pic();
                mg5Var.t2 = picVar;
                picVar.channel_id = p5cVar.channel_id;
            } else if (z4) {
                tic ticVar = new tic();
                mg5Var.t2 = ticVar;
                ticVar.user_id = p5cVar.user_id;
            } else if (p5cVar instanceof v5c) {
                ric ricVar = new ric();
                mg5Var.t2 = ricVar;
                ricVar.chat_id = p5cVar.chat_id;
            }
            mg5Var.Q2 = p5cVar;
            vub P0 = gj7.w1(j5Var.a).P0(mg5Var.V0());
            if (P0 != null) {
                P0.groupcall_default_join_as = mg5Var.t2;
                boolean z5 = P0 instanceof qvb;
                int i = P0.flags;
                if (z5) {
                    P0.flags = i | 32768;
                } else {
                    P0.flags = i | 67108864;
                }
            }
            p8e p8eVar = new p8e();
            p8eVar.peer = gj7.o1(mg5Var.R2);
            p8eVar.join_as = p5cVar;
            ConnectionsManager.getInstance(j5Var.a).sendRequest(p8eVar, new ag1((byte) 2));
            mg5Var.A1();
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        rf5 rf5Var = this.a;
        mg5 mg5Var = rf5Var.b;
        ne2 ne2Var = mg5Var.S2;
        j5 j5Var = mg5Var.m1;
        if (ne2Var.k()) {
            int i2 = j5Var.a;
            int i3 = j5Var.a;
            vub P0 = gj7.w1(i2).P0(mg5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                yv7.f(i3).k(yv7.x2, Long.valueOf(mg5Var.V0()), Long.valueOf(mg5Var.S2.b.id), Boolean.FALSE);
            }
            u7e u7eVar = new u7e();
            ne2 ne2Var2 = mg5Var.S2;
            u7eVar.call = ne2Var2.h(ne2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(u7eVar, new fg(rf5Var, (byte) 29));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        mg5Var.dismiss();
        yv7.e().k(yv7.w2, new Object[0]);
    }
}
