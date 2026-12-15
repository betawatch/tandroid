// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rk4 extends cg9 {
    public final /* synthetic */ yk4 c;

    public rk4(yk4 yk4Var) {
        this.c = yk4Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return true;
    }

    @Override // ig9
    public final int b() {
        yk4 yk4Var = this.c;
        ArrayList arrayList = yk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!yk4Var.O ? 1 : 0);
    }

    @Override // ig9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        if (eh9Var.f == 0) {
            ki3 ki3Var = (ki3) eh9Var.a;
            yk4 yk4Var = this.c;
            ab7 ab7Var = (ab7) yk4Var.f.get(i);
            ki3Var.O = yk4Var.q0;
            ki3Var.d0(ab7.B0(ab7Var.k), ab7Var, ab7Var.k.date, false, false);
            ki3Var.s2 = i != b() - 1;
            ki3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, ki3Var, ab7Var, ki3Var.getMessage() != null && ki3Var.getMessage().f1() == ab7Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ub5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [qo4] */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        fo3 fo3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            fo3Var = new fo3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new ub5(viewGroup.getContext(), null);
                r2.setText(hi6.M0(2131745396, null));
                return d37.h(r2, r2, -1, -2);
            }
            ?? qo4Var = new qo4(viewGroup.getContext(), null);
            qo4Var.setIsSingleCell(true);
            qo4Var.setViewType(1);
            fo3Var = qo4Var;
        }
        r2 = fo3Var;
        return d37.h(r2, r2, -1, -2);
    }
}
