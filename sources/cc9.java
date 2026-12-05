// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cc9 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc9 b;

    public /* synthetic */ cc9(hc9 hc9Var, byte b) {
        this.a = b;
        this.b = hc9Var;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        hc9 hc9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = hc9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = uh3.n(messagePeerVote.peer);
                    TLObject b2 = kh7.s1(hc9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    lz lzVar = new lz(hc9Var, n, (byte) 5);
                    int i3 = ec9.b;
                    rfc L = rfc.L(ec9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = lzVar;
                    arrayList.add(L);
                }
                if (!hc9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = gc9.b;
                        arrayList.add(rfc.L(gc9.class));
                        break;
                    } else {
                        int i5 = fc9.b;
                        arrayList.add(rfc.L(fc9.class));
                        arrayList.add(rfc.L(fc9.class));
                        arrayList.add(rfc.L(fc9.class));
                        arrayList.add(rfc.L(fc9.class));
                        arrayList.add(rfc.L(fc9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = hc9Var.a;
                hc9Var.i = false;
                if (tL_messages_votesList == null) {
                    hc9Var.g = null;
                    hc9Var.h = true;
                    break;
                } else {
                    kh7.s1(i6).k4(tL_messages_votesList.users, false);
                    kh7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    hc9Var.g = str;
                    hc9Var.h = str == null;
                    hc9Var.j.addAll(tL_messages_votesList.votes);
                    hc9Var.e.run();
                    break;
                }
        }
    }
}
