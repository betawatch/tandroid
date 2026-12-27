// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements fw7, tp3 {
    public final /* synthetic */ hy0 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ String c;
    public final /* synthetic */ TL_keyboard.TL_buttonTypeRequestPeer d;
    public final /* synthetic */ ey0 e;

    public /* synthetic */ cx0(hy0 hy0Var, boolean[] zArr, String str, TL_keyboard.TL_buttonTypeRequestPeer tL_buttonTypeRequestPeer, ey0 ey0Var) {
        this.a = hy0Var;
        this.b = zArr;
        this.c = str;
        this.d = tL_buttonTypeRequestPeer;
        this.e = ey0Var;
    }

    @Override // tp3
    public final boolean I() {
        return false;
    }

    @Override // fw7
    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.b[0] = true;
        vad vadVar = new vad();
        hy0 hy0Var = this.a;
        kq7.w1(hy0Var.Q);
        vadVar.peer = kq7.r1(hy0Var.b0);
        String str = this.c;
        vadVar.webapp_req_id = str;
        vadVar.button_id = this.d.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vadVar.requested_peers.add(kq7.w1(hy0Var.Q).n1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(vadVar, new oc((byte) 0), new uw0(hy0Var, this.e, str, (byte) 2));
    }

    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        byte b = 1;
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            vad vadVar = new vad();
            hy0 hy0Var = this.a;
            kq7.w1(hy0Var.Q);
            vadVar.peer = kq7.r1(hy0Var.b0);
            String str = this.c;
            vadVar.webapp_req_id = str;
            vadVar.button_id = this.d.button_id;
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
                vadVar.requested_peers.add(kq7.w1(hy0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(vadVar, new oc((byte) 0), new uw0(hy0Var, this.e, str, b));
        }
        zp3Var.finishFragment();
        return true;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        return false;
    }
}
