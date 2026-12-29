// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class or9 {
    public final /* synthetic */ fs9 a;

    public or9(fs9 fs9Var) {
        this.a = fs9Var;
    }

    public final void a(nm0 nm0Var) {
        fs9 fs9Var = this.a;
        ArrayList arrayList = fs9Var.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf < 0 || !fs9.C3(nm0Var)) {
            return;
        }
        int V3 = fs9Var.V3(indexOf);
        if (V3 >= arrayList.size()) {
            V3 = arrayList.size() - 1;
        }
        uq9 uq9Var = fs9Var.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        while (V3 >= indexOf) {
            arrayList.remove(V3);
            V3--;
        }
        nm0 nm0Var2 = null;
        nm0 nm0Var3 = indexOf > 0 ? (nm0) arrayList.get(indexOf - 1) : null;
        if (nm0Var3 != null && !nm0Var3.i && !fs9.C3(nm0Var3) && !fs9.J3(nm0Var3.b)) {
            nm0Var2 = nm0Var3;
        }
        if (arrayList.isEmpty()) {
            nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(nm0Var2);
        }
        fs9Var.j3.O(false);
        uq9 uq9Var2 = fs9Var.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        if (nm0Var2 != null) {
            fs9Var.post(new br9(fs9Var, nm0Var2, (byte) 23));
        }
    }
}
