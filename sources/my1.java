// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my1 implements fw7, tp3 {
    public final /* synthetic */ ChatActivityEnterView a;
    public final /* synthetic */ vh7 b;
    public final /* synthetic */ TL_keyboard.TL_buttonTypeRequestPeer c;

    public /* synthetic */ my1(ChatActivityEnterView chatActivityEnterView, vh7 vh7Var, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer) {
        this.a = chatActivityEnterView;
        this.b = vh7Var;
        this.c = tL_buttonTypeRequestPeer;
    }

    @Override // tp3
    public final boolean I() {
        return false;
    }

    @Override // fw7
    public final void a(ArrayList arrayList) {
        float f = ChatActivityEnterView.s9;
        if (arrayList.isEmpty()) {
            return;
        }
        vad vadVar = new vad();
        ChatActivityEnterView chatActivityEnterView = this.a;
        kq7 w1 = kq7.w1(chatActivityEnterView.U);
        vh7 vh7Var = this.b;
        vadVar.peer = w1.q1(vh7Var.k.peer_id);
        vadVar.flags |= 1;
        vadVar.msg_id = vh7Var.i1();
        vadVar.button_id = this.c.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vadVar.requested_peers.add(kq7.w1(chatActivityEnterView.U).n1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(vadVar, null);
    }

    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            vad vadVar = new vad();
            ChatActivityEnterView chatActivityEnterView = this.a;
            kq7 w1 = kq7.w1(chatActivityEnterView.U);
            vh7 vh7Var = this.b;
            vadVar.peer = w1.q1(vh7Var.k.peer_id);
            vadVar.flags |= 1;
            vadVar.msg_id = vh7Var.i1();
            vadVar.button_id = this.c.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((zs7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                vadVar.requested_peers.add(kq7.w1(chatActivityEnterView.U).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(vadVar, null);
        }
        zp3Var.finishFragment();
        return true;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        return false;
    }
}
