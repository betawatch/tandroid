// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q32 b;

    public /* synthetic */ h32(q32 q32Var, byte b) {
        this.a = b;
        this.b = q32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dxb P0;
        ukc ukcVar;
        byte b = this.a;
        q32 q32Var = this.b;
        switch (b) {
            case 0:
                q32Var.M.O();
                break;
            case 1:
                q32Var.e0();
                break;
            case 2:
                if (!q32Var.j0) {
                    y3e y3eVar = new y3e();
                    y3eVar.bot = mk7.w1(q32Var.T).s1(q32Var.O);
                    y3eVar.peer = mk7.w1(q32Var.T).n1(q32Var.P);
                    y3eVar.query_id = q32Var.Q;
                    y3eVar.silent = false;
                    if (q32Var.R != 0) {
                        oha.B(q32Var.T);
                        int i = q32Var.R;
                        m9c m9cVar = new m9c();
                        m9cVar.reply_to_msg_id = i;
                        y3eVar.reply_to = m9cVar;
                        if (q32Var.S != 0) {
                            m9cVar.monoforum_peer_id = mk7.w1(q32Var.T).n1(q32Var.S);
                            y3eVar.reply_to.flags |= 32;
                        }
                    } else if (q32Var.S != 0) {
                        s9c s9cVar = new s9c();
                        y3eVar.reply_to = s9cVar;
                        s9cVar.monoforum_peer_id = mk7.w1(q32Var.T).n1(q32Var.S);
                    }
                    if (q32Var.P < 0 && (P0 = mk7.w1(q32Var.T).P0(-q32Var.P)) != null && (ukcVar = P0.default_send_as) != null) {
                        y3eVar.send_as = mk7.w1(q32Var.T).p1(ukcVar);
                    }
                    ConnectionsManager.getInstance(q32Var.T).sendRequest(y3eVar, new fg(q32Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                q32Var.d.q1(q32Var, 0);
                q32Var.M.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                q32Var.M.l(true, false);
                break;
        }
    }
}
