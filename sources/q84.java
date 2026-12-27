// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q84 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ i94 b;

    public q84(i94 i94Var) {
        this.b = i94Var;
    }

    public final void a(String str, boolean z) {
        i94 i94Var = this.b;
        int i = i94Var.g1;
        String n = cz6.n("gif_search_", str, "_");
        if (z && i94Var.p0.containsKey(n)) {
            return;
        }
        String str2 = str;
        sl1 sl1Var = new sl1((Object) this, (Object) str2, z, (Object) n, (byte) 5);
        ArrayList arrayList = this.a;
        if (z) {
            arrayList.add(n);
            ms7.b0(i).O(n, sl1Var);
            return;
        }
        wp7 w1 = wp7.w1(i);
        TLObject g2 = w1.g2(w1.u3);
        if (g2 instanceof TLRPC.User) {
            arrayList.add(n);
            n5d n5dVar = new n5d();
            if (str2 == null) {
                str2 = "";
            }
            n5dVar.query = str2;
            n5dVar.bot = w1.u1((TLRPC.User) g2);
            n5dVar.offset = "";
            n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
            ConnectionsManager.getInstance(i).sendRequest(n5dVar, sl1Var, 2);
        }
    }
}
