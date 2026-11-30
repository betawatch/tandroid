// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class nl9 {
    public final /* synthetic */ em9 a;

    public nl9(em9 em9Var) {
        this.a = em9Var;
    }

    public final void a(mk0 mk0Var) {
        em9 em9Var = this.a;
        ArrayList arrayList = em9Var.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf < 0 || !em9.w3(mk0Var)) {
            return;
        }
        int P3 = em9Var.P3(indexOf);
        if (P3 >= arrayList.size()) {
            P3 = arrayList.size() - 1;
        }
        rk9 rk9Var = em9Var.R3;
        if (rk9Var != null) {
            rk9Var.d();
        }
        while (P3 >= indexOf) {
            arrayList.remove(P3);
            P3--;
        }
        mk0 mk0Var2 = null;
        mk0 mk0Var3 = indexOf > 0 ? (mk0) arrayList.get(indexOf - 1) : null;
        if (mk0Var3 != null && !mk0Var3.i && !em9.w3(mk0Var3) && !em9.D3(mk0Var3.b)) {
            mk0Var2 = mk0Var3;
        }
        if (arrayList.isEmpty()) {
            mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(mk0Var2);
        }
        em9Var.g3.O(false);
        rk9 rk9Var2 = em9Var.R3;
        if (rk9Var2 != null) {
            rk9Var2.h();
        }
        if (mk0Var2 != null) {
            em9Var.post(new yk9(em9Var, mk0Var2, (byte) 23));
        }
    }
}
