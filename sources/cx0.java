// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements rv7, sp3 {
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

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // rv7
    public final void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.b[0] = true;
        l9d l9dVar = new l9d();
        hy0 hy0Var = this.a;
        wp7.w1(hy0Var.Q);
        l9dVar.peer = wp7.r1(hy0Var.b0);
        String str = this.c;
        l9dVar.webapp_req_id = str;
        l9dVar.button_id = this.d.button_id;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l9dVar.requested_peers.add(wp7.w1(hy0Var.Q).n1(((Long) obj).longValue()));
        }
        ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(l9dVar, new oc((byte) 0), new uw0(hy0Var, this.e, str, (byte) 2));
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        byte b = 1;
        if (!arrayList.isEmpty()) {
            this.b[0] = true;
            l9d l9dVar = new l9d();
            hy0 hy0Var = this.a;
            wp7.w1(hy0Var.Q);
            l9dVar.peer = wp7.r1(hy0Var.b0);
            String str = this.c;
            l9dVar.webapp_req_id = str;
            l9dVar.button_id = this.d.button_id;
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
                l9dVar.requested_peers.add(wp7.w1(hy0Var.Q).n1(((Long) it.next()).longValue()));
            }
            ConnectionsManager.getInstance(hy0Var.Q).sendRequestTyped(l9dVar, new oc((byte) 0), new uw0(hy0Var, this.e, str, b));
        }
        yp3Var.finishFragment();
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }
}
