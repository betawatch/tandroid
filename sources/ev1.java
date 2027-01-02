// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev1 implements lj7, xj3 {
    public final /* synthetic */ ChatActivityEnterView a;
    public final /* synthetic */ n57 b;
    public final /* synthetic */ mib c;

    public /* synthetic */ ev1(ChatActivityEnterView chatActivityEnterView, n57 n57Var, mib mibVar) {
        this.a = chatActivityEnterView;
        this.b = n57Var;
        this.c = mibVar;
    }

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // lj7
    public final void a(ArrayList arrayList) {
        float f = ChatActivityEnterView.s9;
        if (arrayList.isEmpty()) {
            return;
        }
        xee xeeVar = new xee();
        ChatActivityEnterView chatActivityEnterView = this.a;
        rd7 w1 = rd7.w1(chatActivityEnterView.U);
        n57 n57Var = this.b;
        xeeVar.peer = w1.p1(n57Var.k.peer_id);
        xeeVar.flags |= 1;
        xeeVar.msg_id = n57Var.j1();
        xeeVar.button_id = this.c.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xeeVar.requested_peers.add(rd7.w1(chatActivityEnterView.U).n1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(xeeVar, null);
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        float f = ChatActivityEnterView.s9;
        if (!arrayList.isEmpty()) {
            xee xeeVar = new xee();
            ChatActivityEnterView chatActivityEnterView = this.a;
            rd7 w1 = rd7.w1(chatActivityEnterView.U);
            n57 n57Var = this.b;
            xeeVar.peer = w1.p1(n57Var.k.peer_id);
            xeeVar.flags |= 1;
            xeeVar.msg_id = n57Var.j1();
            xeeVar.button_id = this.c.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((gg7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                xeeVar.requested_peers.add(rd7.w1(chatActivityEnterView.U).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(chatActivityEnterView.U).sendRequest(xeeVar, null);
        }
        dk3Var.finishFragment();
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }
}
