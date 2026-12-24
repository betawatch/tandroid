// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es2 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js2 b;

    public /* synthetic */ es2(js2 js2Var, byte b) {
        this.a = b;
        this.b = js2Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        String M0;
        byte b = this.a;
        js2 js2Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.add(htc.l(0, js2Var.h));
                htc c = htc.c(1, R.drawable.msg_groups_create, xo6.M0(2131751862, null));
                c.r = true;
                arrayList.add(c);
                arrayList.add(htc.G(2, cn.M(14.0f)));
                ArrayList arrayList2 = js2Var.n;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList.add(htc.u(3, xo6.M0(2131751892, null)));
                    ArrayList arrayList3 = js2Var.n;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        TLRPC.Chat chat = (TLRPC.Chat) obj3;
                        TLRPC.ChatFull O0 = js2Var.getMessagesController().O0(chat.id);
                        htc x = htc.x(chat);
                        long j = chat.id;
                        x.d = (int) (j ^ (j >>> 32));
                        if (O0 != null) {
                            ArrayList<TL_communities.CommunityPeer> arrayList4 = O0.linked_peers;
                            M0 = xo6.G(arrayList4 != null ? arrayList4.size() : 0, "Chats", new Object[0]);
                        } else {
                            M0 = xo6.M0(2131748415, null);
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
                    zt2.d(0, js2Var.b, js2Var);
                    break;
                } else {
                    d61.b0(js2Var).g0(tL_error, false);
                    break;
                }
        }
    }
}
