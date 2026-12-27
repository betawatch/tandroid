// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hp4 extends no9 {
    public final /* synthetic */ op4 c;

    public hp4(op4 op4Var) {
        this.c = op4Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override // to9
    public final int b() {
        op4 op4Var = this.c;
        ArrayList arrayList = op4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!op4Var.R ? 1 : 0);
    }

    @Override // to9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 0) {
            vl3 vl3Var = (vl3) pp9Var.a;
            op4 op4Var = this.c;
            vh7 vh7Var = (vh7) op4Var.f.get(i);
            vl3Var.R = op4Var.t0;
            vl3Var.b0(vh7.E0(vh7Var.k), vh7Var, vh7Var.k.date, false, false);
            vl3Var.w2 = i != b() - 1;
            vl3Var.getViewTreeObserver().addOnPreDrawListener(new x62(this, vl3Var, vh7Var, vl3Var.getMessage() != null && vl3Var.getMessage().i1() == vh7Var.i1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [mh5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [it4] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        sr3 sr3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            sr3Var = new sr3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new mh5(viewGroup.getContext(), null);
                r2.setText(qo6.M0(2131745318, null));
                return qz6.h(r2, r2, -1, -2);
            }
            ?? it4Var = new it4(viewGroup.getContext(), null);
            it4Var.setIsSingleCell(true);
            it4Var.setViewType(1);
            sr3Var = it4Var;
        }
        r2 = sr3Var;
        return qz6.h(r2, r2, -1, -2);
    }
}
