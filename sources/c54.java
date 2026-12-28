// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c54 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ t54 b;

    public c54(t54 t54Var) {
        this.b = t54Var;
    }

    public final void a(String str, boolean z) {
        t54 t54Var = this.b;
        int i = t54Var.g1;
        String o = ss6.o("gif_search_", str, "_");
        if (z && t54Var.p0.containsKey(o)) {
            return;
        }
        String str2 = str;
        ik1 ik1Var = new ik1((Object) this, (Object) str2, z, (Object) o, (byte) 5);
        ArrayList arrayList = this.a;
        if (z) {
            arrayList.add(o);
            xl7.b0(i).O(o, ik1Var);
            return;
        }
        gj7 w1 = gj7.w1(i);
        TLObject g2 = w1.g2(w1.u3);
        if (g2 instanceof qzc) {
            arrayList.add(o);
            wyd wydVar = new wyd();
            if (str2 == null) {
                str2 = "";
            }
            wydVar.query = str2;
            wydVar.bot = w1.u1((qzc) g2);
            wydVar.offset = "";
            wydVar.peer = new x5c();
            ConnectionsManager.getInstance(i).sendRequest(wydVar, ik1Var, 2);
        }
    }
}
