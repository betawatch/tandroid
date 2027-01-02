// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z12 b;

    public /* synthetic */ q12(z12 z12Var, byte b) {
        this.a = b;
        this.b = z12Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nlb P0;
        ylc ylcVar;
        byte b = this.a;
        z12 z12Var = this.b;
        switch (b) {
            case 0:
                z12Var.M.O();
                break;
            case 1:
                z12Var.d0();
                break;
            case 2:
                if (!z12Var.j0) {
                    fde fdeVar = new fde();
                    fdeVar.bot = rd7.w1(z12Var.T).s1(z12Var.O);
                    fdeVar.peer = rd7.w1(z12Var.T).n1(z12Var.P);
                    fdeVar.query_id = z12Var.Q;
                    fdeVar.silent = false;
                    if (z12Var.R != 0) {
                        u6a.B(z12Var.T);
                        int i = z12Var.R;
                        x3c x3cVar = new x3c();
                        x3cVar.reply_to_msg_id = i;
                        fdeVar.reply_to = x3cVar;
                        if (z12Var.S != 0) {
                            x3cVar.monoforum_peer_id = rd7.w1(z12Var.T).n1(z12Var.S);
                        }
                    } else if (z12Var.S != 0) {
                        d4c d4cVar = new d4c();
                        fdeVar.reply_to = d4cVar;
                        d4cVar.monoforum_peer_id = rd7.w1(z12Var.T).n1(z12Var.S);
                    }
                    if (z12Var.P < 0 && (P0 = rd7.w1(z12Var.T).P0(-z12Var.P)) != null && (ylcVar = P0.default_send_as) != null) {
                        fdeVar.send_as = rd7.w1(z12Var.T).p1(ylcVar);
                    }
                    ConnectionsManager.getInstance(z12Var.T).sendRequest(fdeVar, new jg(z12Var, (byte) 11));
                    break;
                }
                break;
            case 3:
                z12Var.d.q1(z12Var, 0);
                z12Var.M.l(false, false);
                System.currentTimeMillis();
                break;
            default:
                z12Var.M.l(true, false);
                break;
        }
    }
}
