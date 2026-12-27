// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r84 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ j94 b;

    public r84(j94 j94Var) {
        this.b = j94Var;
    }

    public final void a(String str, boolean z) {
        j94 j94Var = this.b;
        int i = j94Var.g1;
        String n = qz6.n("gif_search_", str, "_");
        if (z && j94Var.p0.containsKey(n)) {
            return;
        }
        String str2 = str;
        tl1 tl1Var = new tl1((Object) this, (Object) str2, z, (Object) n, (byte) 5);
        ArrayList arrayList = this.a;
        if (z) {
            arrayList.add(n);
            at7.b0(i).O(n, tl1Var);
            return;
        }
        kq7 w1 = kq7.w1(i);
        TLObject g2 = w1.g2(w1.u3);
        if (g2 instanceof TLRPC.User) {
            arrayList.add(n);
            v6d v6dVar = new v6d();
            if (str2 == null) {
                str2 = "";
            }
            v6dVar.query = str2;
            v6dVar.bot = w1.u1((TLRPC.User) g2);
            v6dVar.offset = "";
            v6dVar.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(v6dVar, tl1Var, 2);
        }
    }
}
