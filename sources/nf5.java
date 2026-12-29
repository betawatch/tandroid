// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf5 implements re, y26 {
    public final /* synthetic */ tf5 a;

    public /* synthetic */ nf5(tf5 tf5Var) {
        this.a = tf5Var;
    }

    @Override // y26
    public final void a(g8c g8cVar, boolean z, boolean z2, boolean z3) {
        og5 og5Var = this.a.b;
        oe2 oe2Var = og5Var.S2;
        j5 j5Var = og5Var.m1;
        if (oe2Var != null) {
            boolean z4 = g8cVar instanceof q8c;
            TLObject b2 = z4 ? mk7.w1(j5Var.a).b2(Long.valueOf(g8cVar.user_id)) : g8cVar instanceof m8c ? mk7.w1(j5Var.a).O0(Long.valueOf(g8cVar.chat_id)) : mk7.w1(j5Var.a).O0(Long.valueOf(g8cVar.channel_id));
            if (!og5Var.S2.k()) {
                if (VoIPService.getSharedInstance() == null || !z) {
                    return;
                }
                VoIPService.getSharedInstance().setGroupCallPeer(g8cVar);
                og5Var.u2 = b2;
                return;
            }
            og5Var.Y0().k(0L, 37, b2, og5Var.R2, null, null);
            if (g8cVar instanceof i8c) {
                hlc hlcVar = new hlc();
                og5Var.t2 = hlcVar;
                hlcVar.channel_id = g8cVar.channel_id;
            } else if (z4) {
                llc llcVar = new llc();
                og5Var.t2 = llcVar;
                llcVar.user_id = g8cVar.user_id;
            } else if (g8cVar instanceof m8c) {
                jlc jlcVar = new jlc();
                og5Var.t2 = jlcVar;
                jlcVar.chat_id = g8cVar.chat_id;
            }
            og5Var.Q2 = g8cVar;
            dxb P0 = mk7.w1(j5Var.a).P0(og5Var.V0());
            if (P0 != null) {
                P0.groupcall_default_join_as = og5Var.t2;
                boolean z5 = P0 instanceof yxb;
                int i = P0.flags;
                if (z5) {
                    P0.flags = i | 32768;
                } else {
                    P0.flags = i | 67108864;
                }
            }
            mbe mbeVar = new mbe();
            mbeVar.peer = mk7.o1(og5Var.R2);
            mbeVar.join_as = g8cVar;
            ConnectionsManager.getInstance(j5Var.a).sendRequest(mbeVar, new bg1((byte) 2));
            og5Var.A1();
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        tf5 tf5Var = this.a;
        og5 og5Var = tf5Var.b;
        oe2 oe2Var = og5Var.S2;
        j5 j5Var = og5Var.m1;
        if (oe2Var.k()) {
            int i2 = j5Var.a;
            int i3 = j5Var.a;
            dxb P0 = mk7.w1(i2).P0(og5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                ex7.f(i3).k(ex7.x2, Long.valueOf(og5Var.V0()), Long.valueOf(og5Var.S2.b.id), Boolean.FALSE);
            }
            rae raeVar = new rae();
            oe2 oe2Var2 = og5Var.S2;
            raeVar.call = oe2Var2.h(oe2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(raeVar, new fg(tf5Var, (byte) 29));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        og5Var.dismiss();
        ex7.e().k(ex7.w2, new Object[0]);
    }
}
