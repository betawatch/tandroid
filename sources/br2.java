// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class br2 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr2 b;

    public /* synthetic */ br2(gr2 gr2Var, byte b) {
        this.a = b;
        this.b = gr2Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(zqc.l(0, gr2Var.h));
                zqc c = zqc.c(1, R.drawable.msg_groups_create, on6.M0(2131751898, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(zqc.G(2, cm.M(14.0f)));
                ArrayList arrayList2 = gr2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(zqc.u(3, on6.M0(2131751928, null)));
                    ArrayList arrayList3 = gr2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull N0 = gr2Var.getMessagesController().N0(chat.id);
                        zqc x = zqc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (N0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = N0.linked_peers;
                            M0 = on6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = on6.M0(2131748461, null);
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
                    ws2.d(0, gr2Var.b, gr2Var);
                    break;
                } else {
                    d51.b0(gr2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
