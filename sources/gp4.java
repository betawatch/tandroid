// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gp4 extends on9 {
    public final /* synthetic */ np4 c;

    public gp4(np4 np4Var) {
        this.c = np4Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        np4 np4Var = this.c;
        ArrayList arrayList = np4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!np4Var.R ? 1 : 0);
    }

    @Override // un9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (qo9Var.f == 0) {
            ul3 ul3Var = (ul3) qo9Var.a;
            np4 np4Var = this.c;
            hh7 hh7Var = (hh7) np4Var.f.get(i);
            ul3Var.R = np4Var.t0;
            ul3Var.b0(hh7.E0(hh7Var.k), hh7Var, hh7Var.k.date, false, false);
            ul3Var.w2 = i != b() - 1;
            ul3Var.getViewTreeObserver().addOnPreDrawListener(new w62(this, ul3Var, hh7Var, ul3Var.getMessage() != null && ul3Var.getMessage().i1() == hh7Var.i1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [kh5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [ht4] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        rr3 rr3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            rr3Var = new rr3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new kh5(viewGroup.getContext(), null);
                r2.setText(oo6.M0(2131745318, null));
                return cz6.h(r2, r2, -1, -2);
            }
            ?? ht4Var = new ht4(viewGroup.getContext(), null);
            ht4Var.setIsSingleCell(true);
            ht4Var.setViewType(1);
            rr3Var = ht4Var;
        }
        r2 = rr3Var;
        return cz6.h(r2, r2, -1, -2);
    }
}
