// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me9 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re9 b;

    public /* synthetic */ me9(re9 re9Var, byte b) {
        this.a = b;
        this.b = re9Var;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        re9 re9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = re9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = si3.n(messagePeerVote.peer);
                    TLObject b2 = lj7.s1(re9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    wz wzVar = new wz(re9Var, n, (byte) 5);
                    int i3 = oe9.b;
                    gic M = gic.M(oe9.class);
                    M.H = b2;
                    M.C = n;
                    M.A = i2;
                    M.E = wzVar;
                    arrayList.add(M);
                }
                if (!re9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = qe9.b;
                        arrayList.add(gic.M(qe9.class));
                        break;
                    } else {
                        int i5 = pe9.b;
                        arrayList.add(gic.M(pe9.class));
                        arrayList.add(gic.M(pe9.class));
                        arrayList.add(gic.M(pe9.class));
                        arrayList.add(gic.M(pe9.class));
                        arrayList.add(gic.M(pe9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = re9Var.a;
                re9Var.i = false;
                if (tL_messages_votesList == null) {
                    re9Var.g = null;
                    re9Var.h = true;
                    break;
                } else {
                    lj7.s1(i6).k4(tL_messages_votesList.users, false);
                    lj7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    re9Var.g = str;
                    re9Var.h = str == null;
                    re9Var.j.addAll(tL_messages_votesList.votes);
                    re9Var.e.run();
                    break;
                }
        }
    }
}
