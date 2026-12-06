// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp2 b;

    public /* synthetic */ gp2(lp2 lp2Var, byte b) {
        this.a = b;
        this.b = lp2Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        lp2 lp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(yfc.l(0, lp2Var.h));
                yfc c = yfc.c(1, R.drawable.msg_groups_create, fg6.M0(2131751897, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(yfc.F(2, ul.M(14.0f)));
                ArrayList arrayList2 = lp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(yfc.u(3, fg6.M0(2131751927, null)));
                    ArrayList arrayList3 = lp2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = lp2Var.getMessagesController().N0(chat.id);
                        yfc x = yfc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = fg6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = fg6.M0(2131748523, null);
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
                    br2.d(0, lp2Var.b, lp2Var);
                    break;
                } else {
                    h41.b0(lp2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
