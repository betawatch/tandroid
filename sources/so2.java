// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class so2 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo2 b;

    public /* synthetic */ so2(wo2 wo2Var, byte b) {
        this.a = b;
        this.b = wo2Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(ebc.l(0, wo2Var.h));
                ebc c = ebc.c(1, R.drawable.msg_groups_create, nd6.M0(2131751872, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(ebc.E(2, hm.L(14.0f)));
                ArrayList arrayList2 = wo2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(ebc.t(3, nd6.M0(2131751902, null)));
                    ArrayList arrayList3 = wo2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull O0 = wo2Var.getMessagesController().O0(chat.id);
                        ebc w = ebc.w(chat);
                        long j = chat.id;
                        w.d = (int) (j ^ (j >>> 32));
                        if (O0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = O0.linked_peers;
                            M0 = nd6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = nd6.M0(2131748501, null);
                        }
                        w.n = M0;
                        arrayList.add(w);
                    }
                    break;
                }
                break;
            default:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    mq2.d(0, wo2Var.b, wo2Var);
                    break;
                } else {
                    d41.b0(wo2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
