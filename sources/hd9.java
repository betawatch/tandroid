// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hd9 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md9 b;

    public /* synthetic */ hd9(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.clear();
                ArrayList arrayList2 = md9Var.j;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    TLRPC.MessagePeerVote messagePeerVote = (TLRPC.MessagePeerVote) obj3;
                    long n = fi3.n(messagePeerVote.peer);
                    TLObject b2 = li7.s1(md9Var.a).b2(n);
                    int i2 = messagePeerVote.date;
                    vz vzVar = new vz(md9Var, n, (byte) 5);
                    int i3 = jd9.b;
                    ggc L = ggc.L(jd9.class);
                    L.H = b2;
                    L.C = n;
                    L.A = i2;
                    L.E = vzVar;
                    arrayList.add(L);
                }
                if (!md9Var.h) {
                    if (!arrayList2.isEmpty()) {
                        int i4 = ld9.b;
                        arrayList.add(ggc.L(ld9.class));
                        break;
                    } else {
                        int i5 = kd9.b;
                        arrayList.add(ggc.L(kd9.class));
                        arrayList.add(ggc.L(kd9.class));
                        arrayList.add(ggc.L(kd9.class));
                        arrayList.add(ggc.L(kd9.class));
                        arrayList.add(ggc.L(kd9.class));
                        break;
                    }
                }
                break;
            default:
                TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) obj;
                int i6 = md9Var.a;
                md9Var.i = false;
                if (tL_messages_votesList == null) {
                    md9Var.g = null;
                    md9Var.h = true;
                    break;
                } else {
                    li7.s1(i6).k4(tL_messages_votesList.users, false);
                    li7.s1(i6).d4(tL_messages_votesList.chats, false);
                    String str = tL_messages_votesList.next_offset;
                    md9Var.g = str;
                    md9Var.h = str == null;
                    md9Var.j.addAll(tL_messages_votesList.votes);
                    md9Var.e.run();
                    break;
                }
        }
    }
}
