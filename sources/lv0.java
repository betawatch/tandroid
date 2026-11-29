// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv0 implements tk7, vk3 {
    public final /* synthetic */ qw0 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ String c;
    public final /* synthetic */ TL_keyboard.TL_buttonTypeRequestPeer d;
    public final /* synthetic */ ow0 e;

    public /* synthetic */ lv0(qw0 qw0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, ow0 ow0Var) {
        this.a = qw0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = ow0Var;
    }

    @Override // vk3
    public final boolean E() {
        return false;
    }

    @Override // tk7
    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.b[0] = true;
        TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
        qw0 qw0Var = this.a;
        ye7.t1(qw0Var.N);
        tL_messages_sendBotRequestedPeer.peer = ye7.o1(qw0Var.V);
        String str = this.c;
        tL_messages_sendBotRequestedPeer.webapp_req_id = str;
        tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tL_messages_sendBotRequestedPeer.requested_peers.add(ye7.t1(qw0Var.N).k1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(qw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new lc((byte) 0), new dv0(qw0Var, this.e, str, (byte) 2));
    }

    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        byte b = 1;
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            TLRPC.TL_messages_sendBotRequestedPeer tL_messages_sendBotRequestedPeer = new TLRPC.TL_messages_sendBotRequestedPeer();
            qw0 qw0Var = this.a;
            ye7.t1(qw0Var.N);
            tL_messages_sendBotRequestedPeer.peer = ye7.o1(qw0Var.V);
            String str = this.c;
            tL_messages_sendBotRequestedPeer.webapp_req_id = str;
            tL_messages_sendBotRequestedPeer.button_id = this.d.button_id;
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                hashSet.add(Long.valueOf(((mh7) obj).a));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                tL_messages_sendBotRequestedPeer.requested_peers.add(ye7.t1(qw0Var.N).k1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(qw0Var.N).sendRequestTyped(tL_messages_sendBotRequestedPeer, new lc((byte) 0), new dv0(qw0Var, this.e, str, b));
        }
        bl3Var.finishFragment();
        return true;
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        return false;
    }
}
