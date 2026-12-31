// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m22 b;

    public /* synthetic */ d22(m22 m22Var, byte b) {
        this.a = b;
        this.b = m22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lqb P0;
        bnc bncVar;
        byte b = this.a;
        m22 m22Var = this.b;
        switch (b) {
            case 0:
                m22Var.M.O();
                break;
            case 1:
                m22Var.d0();
                break;
            case 2:
                if (!m22Var.j0) {
                    zce zceVar = new zce();
                    zceVar.bot = gg7.w1(m22Var.T).s1(m22Var.O);
                    zceVar.peer = gg7.w1(m22Var.T).n1(m22Var.P);
                    zceVar.query_id = m22Var.Q;
                    zceVar.silent = false;
                    if (m22Var.R != 0) {
                        hba.B(m22Var.T);
                        int i = m22Var.R;
                        n5c n5cVar = new n5c();
                        n5cVar.reply_to_msg_id = i;
                        zceVar.reply_to = n5cVar;
                        if (m22Var.S != 0) {
                            n5cVar.monoforum_peer_id = gg7.w1(m22Var.T).n1(m22Var.S);
                            zceVar.reply_to.flags |= 32;
                        }
                    } else if (m22Var.S != 0) {
                        t5c t5cVar = new t5c();
                        zceVar.reply_to = t5cVar;
                        t5cVar.monoforum_peer_id = gg7.w1(m22Var.T).n1(m22Var.S);
                    }
                    if (m22Var.P < 0 && (P0 = gg7.w1(m22Var.T).P0(-m22Var.P)) != null && (bncVar = P0.default_send_as) != null) {
                        zceVar.send_as = gg7.w1(m22Var.T).p1(bncVar);
                    }
                    ConnectionsManager.getInstance(m22Var.T).sendRequest(zceVar, new hg(m22Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                m22Var.d.q1(m22Var, 0);
                m22Var.M.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                m22Var.M.l(true, false);
                break;
        }
    }
}
