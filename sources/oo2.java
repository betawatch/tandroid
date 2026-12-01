// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo2 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ to2 b;

    public /* synthetic */ oo2(to2 to2Var, byte b) {
        this.a = b;
        this.b = to2Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        to2 to2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(hdc.l(0, to2Var.h));
                hdc c = hdc.c(1, R.drawable.msg_groups_create, ue6.M0(2131751896, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(hdc.F(2, gl.M(14.0f)));
                ArrayList arrayList2 = to2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(hdc.u(3, ue6.M0(2131751926, null)));
                    ArrayList arrayList3 = to2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = to2Var.getMessagesController().N0(chat.id);
                        hdc x = hdc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = ue6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = ue6.M0(2131748525, null);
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
                    jq2.d(0, to2Var.b, to2Var);
                    break;
                } else {
                    p31.b0(to2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
