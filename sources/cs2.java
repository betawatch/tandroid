// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class cs2 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs2 b;

    public /* synthetic */ cs2(hs2 hs2Var, byte b) {
        this.a = b;
        this.b = hs2Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        hs2 hs2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(yrc.l(0, hs2Var.h));
                yrc c = yrc.c(1, R.drawable.msg_groups_create, uo6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(yrc.G(2, cn.M(14.0f)));
                ArrayList arrayList2 = hs2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(yrc.u(3, uo6.M0(2131751892, null)));
                    ArrayList arrayList3 = hs2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull P0 = hs2Var.getMessagesController().P0(chat.id);
                        yrc x = yrc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (P0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = P0.linked_peers;
                            M0 = uo6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = uo6.M0(2131748418, null);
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
                    xt2.d(0, hs2Var.b, hs2Var);
                    break;
                } else {
                    b61.b0(hs2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
