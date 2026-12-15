// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe9 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue9 b;

    public /* synthetic */ pe9(ue9 ue9Var, byte b) {
        this.a = b;
        this.b = ue9Var;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        ue9 ue9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = ue9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = si3.n(messagePeerVote.peer);
                    TLObject b2 = oj7.s1(ue9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    wz wzVar = new wz(ue9Var, n, (byte) 5);
                    int i3 = re9.b;
                    kic M = kic.M(re9.class);
                    M.H = b2;
                    M.C = n;
                    M.A = i2;
                    M.E = wzVar;
                    arrayList.add(M);
                }
                if (!ue9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = te9.b;
                        arrayList.add(kic.M(te9.class));
                        break;
                    } else {
                        int i5 = se9.b;
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        arrayList.add(kic.M(se9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = ue9Var.a;
                ue9Var.i = false;
                if (tL_messages_votesList == null) {
                    ue9Var.g = null;
                    ue9Var.h = true;
                    break;
                } else {
                    oj7.s1(i6).k4(tL_messages_votesList.users, false);
                    oj7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    ue9Var.g = str;
                    ue9Var.h = str == null;
                    ue9Var.j.addAll(tL_messages_votesList.votes);
                    ue9Var.e.run();
                    break;
                }
        }
    }
}
