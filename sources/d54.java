// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d54 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ u54 b;

    public d54(u54 u54Var) {
        this.b = u54Var;
    }

    public final void a(String str, boolean z) {
        u54 u54Var = this.b;
        int i = u54Var.g1;
        String o = zt6.o("gif_search_", str, "_");
        if (z && u54Var.p0.containsKey(o)) {
            return;
        }
        String str2 = str;
        jk1 jk1Var = new jk1((Object) this, (Object) str2, z, (Object) o, (byte) 5);
        ArrayList arrayList = this.a;
        if (z) {
            arrayList.add(o);
            cn7.c0(i).P(o, jk1Var);
            return;
        }
        mk7 w1 = mk7.w1(i);
        TLObject g2 = w1.g2(w1.u3);
        if (g2 instanceof k2d) {
            arrayList.add(o);
            r1e r1eVar = new r1e();
            if (str2 == null) {
                str2 = "";
            }
            r1eVar.query = str2;
            r1eVar.bot = w1.u1((k2d) g2);
            r1eVar.offset = "";
            r1eVar.peer = new o8c();
            ConnectionsManager.getInstance(i).sendRequest(r1eVar, jk1Var, 2);
        }
    }
}
