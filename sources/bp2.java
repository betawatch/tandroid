// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bp2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp2 b;

    public /* synthetic */ bp2(gp2 gp2Var, byte b) {
        this.a = b;
        this.b = gp2Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        gp2 gp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(cec.l(0, gp2Var.h));
                cec c = cec.c(1, R.drawable.msg_groups_create, pf6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(cec.F(2, ol.M(14.0f)));
                ArrayList arrayList2 = gp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(cec.u(3, pf6.M0(2131751926, null)));
                    ArrayList arrayList3 = gp2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = gp2Var.getMessagesController().N0(chat.id);
                        cec x = cec.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = pf6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = pf6.M0(2131748522, null);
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
                    wq2.d(0, gp2Var.b, gp2Var);
                    break;
                } else {
                    b41.b0(gp2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
