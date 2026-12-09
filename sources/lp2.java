// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp2 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qp2 b;

    public /* synthetic */ lp2(qp2 qp2Var, byte b) {
        this.a = b;
        this.b = qp2Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        qp2 qp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(sgc.l(0, qp2Var.h));
                sgc c = sgc.c(1, R.drawable.msg_groups_create, kh6.M0(2131751897, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(sgc.F(2, bm.M(14.0f)));
                ArrayList arrayList2 = qp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(sgc.u(3, kh6.M0(2131751927, null)));
                    ArrayList arrayList3 = qp2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = qp2Var.getMessagesController().N0(chat.id);
                        sgc x = sgc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = kh6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = kh6.M0(2131748514, null);
                        }
                        x.n = M0;
                        arrayList.add(x);
                    }
                    break;
                }
                break;
            default:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    gr2.d(0, qp2Var.b, qp2Var);
                    break;
                } else {
                    m41.b0(qp2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
