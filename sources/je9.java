// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class je9 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe9 b;

    public /* synthetic */ je9(oe9 oe9Var, byte b) {
        this.a = b;
        this.b = oe9Var;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        oe9 oe9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = oe9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = ri3.n(messagePeerVote.peer);
                    TLObject b2 = ij7.s1(oe9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    wz wzVar = new wz(oe9Var, n, (byte) 5);
                    int i3 = le9.b;
                    zhc M = zhc.M(le9.class);
                    M.H = b2;
                    M.C = n;
                    M.A = i2;
                    M.E = wzVar;
                    arrayList.add(M);
                }
                if (!oe9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = ne9.b;
                        arrayList.add(zhc.M(ne9.class));
                        break;
                    } else {
                        int i5 = me9.b;
                        arrayList.add(zhc.M(me9.class));
                        arrayList.add(zhc.M(me9.class));
                        arrayList.add(zhc.M(me9.class));
                        arrayList.add(zhc.M(me9.class));
                        arrayList.add(zhc.M(me9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = oe9Var.a;
                oe9Var.i = false;
                if (tL_messages_votesList == null) {
                    oe9Var.g = null;
                    oe9Var.h = true;
                    break;
                } else {
                    ij7.s1(i6).k4(tL_messages_votesList.users, false);
                    ij7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    oe9Var.g = str;
                    oe9Var.h = str == null;
                    oe9Var.j.addAll(tL_messages_votesList.votes);
                    oe9Var.e.run();
                    break;
                }
        }
    }
}
