// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pl4 extends bh9 {
    public final /* synthetic */ vl4 c;

    public pl4(vl4 vl4Var) {
        this.c = vl4Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override // gh9
    public final int b() {
        vl4 vl4Var = this.c;
        ArrayList arrayList = vl4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vl4Var.R ? 1 : 0);
    }

    @Override // gh9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        if (ci9Var.f == 0) {
            yi3 yi3Var = (yi3) ci9Var.a;
            vl4 vl4Var = this.c;
            dc7 dc7Var = (dc7) vl4Var.f.get(i);
            yi3Var.R = vl4Var.t0;
            yi3Var.d0(dc7.E0(dc7Var.k), dc7Var, dc7Var.k.date, false, false);
            yi3Var.w2 = i != b() - 1;
            yi3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, yi3Var, dc7Var, yi3Var.getMessage() != null && yi3Var.getMessage().j1() == dc7Var.j1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [kd5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [lp4] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        so3 so3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            so3Var = new so3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new kd5(viewGroup.getContext(), null);
                r2.setText(fj6.M0(2131745285, null));
                return zt6.i(r2, r2, -1, -2);
            }
            ?? lp4Var = new lp4(viewGroup.getContext(), null);
            lp4Var.setIsSingleCell(true);
            lp4Var.setViewType(1);
            so3Var = lp4Var;
        }
        r2 = so3Var;
        return zt6.i(r2, r2, -1, -2);
    }
}
