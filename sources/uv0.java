// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv0 implements dp7, im3 {
    public final /* synthetic */ zw0 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ String c;
    public final /* synthetic */ TL_keyboard.TL_buttonTypeRequestPeer d;
    public final /* synthetic */ ww0 e;

    public /* synthetic */ uv0(zw0 zw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, ww0 ww0Var) {
        this.a = zw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = ww0Var;
    }

    @Override // im3
    public final boolean G() {
        return false;
    }

    @Override // dp7
    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.b[0] = true;
        TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
        zw0 zw0Var = this.a;
        oj7.s1(zw0Var.N);
        tL_messages_sendBotRequestedPeer.peer = oj7.n1(zw0Var.V);
        String str = this.c;
        tL_messages_sendBotRequestedPeer.webapp_req_id = str;
        tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tL_messages_sendBotRequestedPeer.requested_peers.add(oj7.s1(zw0Var.N).j1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc((byte) 0), new mv0(zw0Var, this.e, str, (byte) 2));
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        byte b = 1;
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            zw0 zw0Var = this.a;
            oj7.s1(zw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = oj7.n1(zw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((bm7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(oj7.s1(zw0Var.N).j1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(zw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new tc((byte) 0), new mv0(zw0Var, this.e, str, b));
        }
        om3Var.finishFragment();
        return true;
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        return false;
    }
}
