// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t79 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y79 b;

    public /* synthetic */ t79(y79 y79Var, byte b) {
        this.a = b;
        this.b = y79Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        y79 y79Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = y79Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = fg3.n(messagePeerVote.peer);
                    TLObject b2 = ce7.s1(y79Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    ly lyVar = new ly(y79Var, n, (byte) 5);
                    int i3 = v79.b;
                    tac K = tac.K(v79.class);
                    K.H = b2;
                    K.C = n;
                    K.A = i2;
                    K.E = lyVar;
                    arrayList.add(K);
                }
                if (!y79Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = x79.b;
                        arrayList.add(tac.K(x79.class));
                        break;
                    } else {
                        int i5 = w79.b;
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        arrayList.add(tac.K(w79.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = y79Var.a;
                y79Var.i = false;
                if (tL_messages_votesList == null) {
                    y79Var.g = null;
                    y79Var.h = true;
                    break;
                } else {
                    ce7.s1(i6).j4(tL_messages_votesList.users, false);
                    ce7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    y79Var.g = str;
                    y79Var.h = str == null;
                    y79Var.j.addAll(tL_messages_votesList.votes);
                    y79Var.e.run();
                    break;
                }
        }
    }
}
