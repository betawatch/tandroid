// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en9 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn9 b;

    public /* synthetic */ en9(jn9 jn9Var, byte b) {
        this.a = b;
        this.b = jn9Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        jn9 jn9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = jn9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = km3.n(messagePeerVote.peer);
                    TLObject e2 = pq7.v1(jn9Var.a).e2(n);
                    int i2 = messagePeerVote.date;
                    c10 c10Var = new c10(jn9Var, n, (byte) 5);
                    int i3 = gn9.b;
                    htc M = htc.M(gn9.class);
                    M.H = e2;
                    M.C = n;
                    M.A = i2;
                    M.E = c10Var;
                    arrayList.add(M);
                }
                if (!jn9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = in9.b;
                        arrayList.add(htc.M(in9.class));
                        break;
                    } else {
                        int i5 = hn9.b;
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        arrayList.add(htc.M(hn9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = jn9Var.a;
                jn9Var.i = false;
                if (tL_messages_votesList == null) {
                    jn9Var.g = null;
                    jn9Var.h = true;
                    break;
                } else {
                    pq7.v1(i6).o4(tL_messages_votesList.users, false);
                    pq7.v1(i6).h4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    jn9Var.g = str;
                    jn9Var.h = str == null;
                    jn9Var.j.addAll(tL_messages_votesList.votes);
                    jn9Var.e.run();
                    break;
                }
        }
    }
}
