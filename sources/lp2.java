// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp2 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp2 b;

    public /* synthetic */ lp2(pp2 pp2Var, byte b) {
        this.a = b;
        this.b = pp2Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        pp2 pp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(ggc.l(0, pp2Var.h));
                ggc c = ggc.c(1, R.drawable.msg_groups_create, jh6.M0(2131751898, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(ggc.F(2, am.M(14.0f)));
                ArrayList arrayList2 = pp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(ggc.u(3, jh6.M0(2131751928, null)));
                    ArrayList arrayList3 = pp2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = pp2Var.getMessagesController().N0(chat.id);
                        ggc x = ggc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = jh6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = jh6.M0(2131748506, null);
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
                    fr2.d(0, pp2Var.b, pp2Var);
                    break;
                } else {
                    m41.b0(pp2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
