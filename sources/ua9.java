// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua9 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za9 b;

    public /* synthetic */ ua9(za9 za9Var, byte b) {
        this.a = b;
        this.b = za9Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        za9 za9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = za9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = uh3.n(messagePeerVote.peer);
                    TLObject b2 = yg7.s1(za9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    kz kzVar = new kz(za9Var, n, (byte) 5);
                    int i3 = wa9.b;
                    bec L = bec.L(wa9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = kzVar;
                    arrayList.add(L);
                }
                if (!za9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = ya9.b;
                        arrayList.add(bec.L(ya9.class));
                        break;
                    } else {
                        int i5 = xa9.b;
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        arrayList.add(bec.L(xa9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = za9Var.a;
                za9Var.i = false;
                if (tL_messages_votesList == null) {
                    za9Var.g = null;
                    za9Var.h = true;
                    break;
                } else {
                    yg7.s1(i6).i4(tL_messages_votesList.users, false);
                    yg7.s1(i6).b4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    za9Var.g = str;
                    za9Var.h = str == null;
                    za9Var.j.addAll(tL_messages_votesList.votes);
                    za9Var.e.run();
                    break;
                }
        }
    }
}
