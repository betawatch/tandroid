// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class da9 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia9 b;

    public /* synthetic */ da9(ia9 ia9Var, byte b) {
        this.a = b;
        this.b = ia9Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        ia9 ia9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = ia9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = bh3.n(messagePeerVote.peer);
                    TLObject b2 = fg7.s1(ia9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    xy xyVar = new xy(ia9Var, n, (byte) 5);
                    int i3 = fa9.b;
                    hdc L = hdc.L(fa9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = xyVar;
                    arrayList.add(L);
                }
                if (!ia9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = ha9.b;
                        arrayList.add(hdc.L(ha9.class));
                        break;
                    } else {
                        int i5 = ga9.b;
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        arrayList.add(hdc.L(ga9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = ia9Var.a;
                ia9Var.i = false;
                if (tL_messages_votesList == null) {
                    ia9Var.g = null;
                    ia9Var.h = true;
                    break;
                } else {
                    fg7.s1(i6).j4(tL_messages_votesList.users, false);
                    fg7.s1(i6).c4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    ia9Var.g = str;
                    ia9Var.h = str == null;
                    ia9Var.j.addAll(tL_messages_votesList.votes);
                    ia9Var.e.run();
                    break;
                }
        }
    }
}
