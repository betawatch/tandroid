// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl9 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl9 b;

    public /* synthetic */ kl9(pl9 pl9Var, byte b) {
        this.a = b;
        this.b = pl9Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        pl9 pl9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = pl9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = gl3.n(messagePeerVote.peer);
                    TLObject b2 = ep7.s1(pl9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    c00 c00Var = new c00(pl9Var, n, (byte) 5);
                    int i3 = ml9.b;
                    zqc M = zqc.M(ml9.class);
                    M.H = b2;
                    M.C = n;
                    M.A = i2;
                    M.E = c00Var;
                    arrayList.add(M);
                }
                if (!pl9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = ol9.b;
                        arrayList.add(zqc.M(ol9.class));
                        break;
                    } else {
                        int i5 = nl9.b;
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        arrayList.add(zqc.M(nl9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = pl9Var.a;
                pl9Var.i = false;
                if (tL_messages_votesList == null) {
                    pl9Var.g = null;
                    pl9Var.h = true;
                    break;
                } else {
                    ep7.s1(i6).k4(tL_messages_votesList.users, false);
                    ep7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    pl9Var.g = str;
                    pl9Var.h = str == null;
                    pl9Var.j.addAll(tL_messages_votesList.votes);
                    pl9Var.e.run();
                    break;
                }
        }
    }
}
