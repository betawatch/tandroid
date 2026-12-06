// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements hn7, rl3 {
    public final /* synthetic */ uw0 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ String c;
    public final /* synthetic */ TL_keyboard.TL_buttonTypeRequestPeer d;
    public final /* synthetic */ sw0 e;

    public /* synthetic */ pv0(uw0 uw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, sw0 sw0Var) {
        this.a = uw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = sw0Var;
    }

    @Override // rl3
    public final boolean F() {
        return false;
    }

    @Override // hn7
    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.b[0] = true;
        TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
        uw0 uw0Var = this.a;
        qh7.s1(uw0Var.N);
        tL_messages_sendBotRequestedPeer.peer = qh7.n1(uw0Var.V);
        String str = this.c;
        tL_messages_sendBotRequestedPeer.webapp_req_id = str;
        tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tL_messages_sendBotRequestedPeer.requested_peers.add(qh7.s1(uw0Var.N).j1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(uw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc((byte) 0), new hv0(uw0Var, this.e, str, (byte) 2));
    }

    @Override // rl3
    public final boolean s(xl3 xl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l7c l7cVar) {
        byte b = 1;
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            uw0 uw0Var = this.a;
            qh7.s1(uw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = qh7.n1(uw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((fk7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(qh7.s1(uw0Var.N).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(uw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new sc((byte) 0), new hv0(uw0Var, this.e, str, b));
        }
        xl3Var.finishFragment();
        return true;
    }

    @Override // rl3
    public final boolean u(xl3 xl3Var) {
        return false;
    }
}
