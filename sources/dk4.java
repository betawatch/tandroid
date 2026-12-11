// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dk4 extends xe9 {
    public final /* synthetic */ kk4 c;

    public dk4(kk4 kk4Var) {
        this.c = kk4Var;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        kk4 kk4Var = this.c;
        ArrayList arrayList = kk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!kk4Var.O ? 1 : 0);
    }

    @Override // df9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        if (zf9Var.f == 0) {
            xh3 xh3Var = (xh3) zf9Var.a;
            kk4 kk4Var = this.c;
            ca7 ca7Var = (ca7) kk4Var.f.get(i);
            xh3Var.O = kk4Var.q0;
            xh3Var.d0(ca7.B0(ca7Var.k), ca7Var, ca7Var.k.date, false, false);
            xh3Var.s2 = i != b() - 1;
            xh3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, xh3Var, ca7Var, xh3Var.getMessage() != null && xh3Var.getMessage().f1() == ca7Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ab5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [ao4] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        sn3 sn3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            sn3Var = new sn3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new ab5(viewGroup.getContext(), null);
                r2.setText(jh6.M0(2131745412, null));
                return xz6.h(r2, r2, -1, -2);
            }
            ?? ao4Var = new ao4(viewGroup.getContext(), null);
            ao4Var.setIsSingleCell(true);
            ao4Var.setViewType(1);
            sn3Var = ao4Var;
        }
        r2 = sn3Var;
        return xz6.h(r2, r2, -1, -2);
    }
}
