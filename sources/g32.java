// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p32 b;

    public /* synthetic */ g32(p32 p32Var, byte b) {
        this.a = b;
        this.b = p32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vub P0;
        cic cicVar;
        byte b = this.a;
        p32 p32Var = this.b;
        switch (b) {
            case 0:
                p32Var.M.O();
                break;
            case 1:
                p32Var.e0();
                break;
            case 2:
                if (!p32Var.j0) {
                    b1e b1eVar = new b1e();
                    b1eVar.bot = gj7.w1(p32Var.T).s1(p32Var.O);
                    b1eVar.peer = gj7.w1(p32Var.T).n1(p32Var.P);
                    b1eVar.query_id = p32Var.Q;
                    b1eVar.silent = false;
                    if (p32Var.R != 0) {
                        vfa.B(p32Var.T);
                        int i = p32Var.R;
                        v6c v6cVar = new v6c();
                        v6cVar.reply_to_msg_id = i;
                        b1eVar.reply_to = v6cVar;
                        if (p32Var.S != 0) {
                            v6cVar.monoforum_peer_id = gj7.w1(p32Var.T).n1(p32Var.S);
                            b1eVar.reply_to.flags |= 32;
                        }
                    } else if (p32Var.S != 0) {
                        b7c b7cVar = new b7c();
                        b1eVar.reply_to = b7cVar;
                        b7cVar.monoforum_peer_id = gj7.w1(p32Var.T).n1(p32Var.S);
                    }
                    if (p32Var.P < 0 && (P0 = gj7.w1(p32Var.T).P0(-p32Var.P)) != null && (cicVar = P0.default_send_as) != null) {
                        b1eVar.send_as = gj7.w1(p32Var.T).p1(cicVar);
                    }
                    ConnectionsManager.getInstance(p32Var.T).sendRequest(b1eVar, new fg(p32Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                p32Var.d.q1(p32Var, 0);
                p32Var.M.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                p32Var.M.l(true, false);
                break;
        }
    }
}
