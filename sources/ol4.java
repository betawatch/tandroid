// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ol4 extends jf9 {
    public final /* synthetic */ ul4 c;

    public ol4(ul4 ul4Var) {
        this.c = ul4Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // of9
    public final int b() {
        ul4 ul4Var = this.c;
        ArrayList arrayList = ul4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!ul4Var.R ? 1 : 0);
    }

    @Override // of9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (kg9Var.f == 0) {
            xi3 xi3Var = (xi3) kg9Var.a;
            ul4 ul4Var = this.c;
            xa7 xa7Var = (xa7) ul4Var.f.get(i);
            xi3Var.R = ul4Var.t0;
            xi3Var.d0(xa7.E0(xa7Var.k), xa7Var, xa7Var.k.date, false, false);
            xi3Var.w2 = i != b() - 1;
            xi3Var.getViewTreeObserver().addOnPreDrawListener(new z42(this, xi3Var, xa7Var, xi3Var.getMessage() != null && xi3Var.getMessage().j1() == xa7Var.j1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [id5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [kp4] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        ro3 ro3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            ro3Var = new ro3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new id5(viewGroup.getContext(), null);
                r2.setText(ki6.M0(2131745318, null));
                return ss6.i(r2, r2, -1, -2);
            }
            ?? kp4Var = new kp4(viewGroup.getContext(), null);
            kp4Var.setIsSingleCell(true);
            kp4Var.setViewType(1);
            ro3Var = kp4Var;
        }
        r2 = ro3Var;
        return ss6.i(r2, r2, -1, -2);
    }
}
