// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc9 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc9 b;

    public /* synthetic */ lc9(qc9 qc9Var, byte b) {
        this.a = b;
        this.b = qc9Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        qc9 qc9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = qc9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = ai3.n(messagePeerVote.peer);
                    TLObject b2 = qh7.s1(qc9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    qz qzVar = new qz(qc9Var, n, (byte) 5);
                    int i3 = nc9.b;
                    yfc L = yfc.L(nc9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = qzVar;
                    arrayList.add(L);
                }
                if (!qc9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = pc9.b;
                        arrayList.add(yfc.L(pc9.class));
                        break;
                    } else {
                        int i5 = oc9.b;
                        arrayList.add(yfc.L(oc9.class));
                        arrayList.add(yfc.L(oc9.class));
                        arrayList.add(yfc.L(oc9.class));
                        arrayList.add(yfc.L(oc9.class));
                        arrayList.add(yfc.L(oc9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = qc9Var.a;
                qc9Var.i = false;
                if (tL_messages_votesList == null) {
                    qc9Var.g = null;
                    qc9Var.h = true;
                    break;
                } else {
                    qh7.s1(i6).k4(tL_messages_votesList.users, false);
                    qh7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    qc9Var.g = str;
                    qc9Var.h = str == null;
                    qc9Var.j.addAll(tL_messages_votesList.votes);
                    qc9Var.e.run();
                    break;
                }
        }
    }
}
