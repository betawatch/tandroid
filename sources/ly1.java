// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly1 implements rv7, sp3 {
    public final /* synthetic */ ChatActivityEnterView a;
    public final /* synthetic */ hh7 b;
    public final /* synthetic */ TL_keyboard.TL_buttonTypeRequestPeer c;

    public /* synthetic */ ly1(ChatActivityEnterView chatActivityEnterView, hh7 hh7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = hh7Var;
        this.c = tL_buttonTypeRequestPeer;
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // rv7
    public final void a(ArrayList arrayList) {
        float f = ChatActivityEnterView.s9;
        if (arrayList.isEmpty()) {
            return;
        }
        l9d l9dVar = new l9d();
        ChatActivityEnterView chatActivityEnterView = this.a;
        wp7 w1 = wp7.w1(chatActivityEnterView.U);
        hh7 hh7Var = this.b;
        l9dVar.peer = w1.q1(hh7Var.k.peer_id);
        l9dVar.flags |= 1;
        l9dVar.msg_id = hh7Var.i1();
        l9dVar.button_id = this.c.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l9dVar.requested_peers.add(wp7.w1(chatActivityEnterView.U).n1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(l9dVar, null);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            l9d l9dVar = new l9d();
            ChatActivityEnterView chatActivityEnterView = this.a;
            wp7 w1 = wp7.w1(chatActivityEnterView.U);
            hh7 hh7Var = this.b;
            l9dVar.peer = w1.q1(hh7Var.k.peer_id);
            l9dVar.flags |= 1;
            l9dVar.msg_id = hh7Var.i1();
            l9dVar.button_id = this.c.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((ls7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                l9dVar.requested_peers.add(wp7.w1(chatActivityEnterView.U).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(l9dVar, null);
        }
        yp3Var.finishFragment();
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }
}
