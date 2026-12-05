// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp2 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp2 b;

    public /* synthetic */ cp2(hp2 hp2Var, byte b) {
        this.a = b;
        this.b = hp2Var;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        hp2 hp2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(rfc.l(0, hp2Var.h));
                rfc c = rfc.c(1, R.drawable.msg_groups_create, ag6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(rfc.F(2, pl.M(14.0f)));
                ArrayList arrayList2 = hp2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(rfc.u(3, ag6.M0(2131751926, null)));
                    ArrayList arrayList3 = hp2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = hp2Var.getMessagesController().N0(chat.id);
                        rfc x = rfc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = ag6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = ag6.M0(2131748522, null);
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
                    xq2.d(0, hp2Var.b, hp2Var);
                    break;
                } else {
                    c41.b0(hp2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
