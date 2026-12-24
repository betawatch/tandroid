// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kz9 {
    public final /* synthetic */ b0a a;

    public kz9(b0a b0aVar) {
        this.a = b0aVar;
    }

    public final void a(nn0 nn0Var) {
        b0a b0aVar = this.a;
        ArrayList arrayList = b0aVar.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf < 0 || !b0a.B3(nn0Var)) {
            return;
        }
        int U3 = b0aVar.U3(indexOf);
        if (U3 >= arrayList.size()) {
            U3 = arrayList.size() - 1;
        }
        py9 py9Var = b0aVar.U3;
        if (py9Var != null) {
            py9Var.d();
        }
        while (U3 >= indexOf) {
            arrayList.remove(U3);
            U3--;
        }
        nn0 nn0Var2 = null;
        nn0 nn0Var3 = indexOf > 0 ? (nn0) arrayList.get(indexOf - 1) : null;
        if (nn0Var3 != null && !nn0Var3.i && !b0a.B3(nn0Var3) && !b0a.I3(nn0Var3.b)) {
            nn0Var2 = nn0Var3;
        }
        if (arrayList.isEmpty()) {
            nn0Var2 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(nn0Var2);
        }
        b0aVar.j3.O(false);
        py9 py9Var2 = b0aVar.U3;
        if (py9Var2 != null) {
            py9Var2.h();
        }
        if (nn0Var2 != null) {
            b0aVar.post(new wy9(b0aVar, nn0Var2, (byte) 23));
        }
    }
}
