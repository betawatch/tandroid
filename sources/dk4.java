// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dk4 extends gf9 {
    public final /* synthetic */ kk4 c;

    public dk4(kk4 kk4Var) {
        this.c = kk4Var;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        kk4 kk4Var = this.c;
        ArrayList arrayList = kk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!kk4Var.O ? 1 : 0);
    }

    @Override // mf9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        if (ig9Var.f == 0) {
            yh3 yh3Var = (yh3) ig9Var.a;
            kk4 kk4Var = this.c;
            pa7 pa7Var = (pa7) kk4Var.f.get(i);
            yh3Var.O = kk4Var.q0;
            yh3Var.d0(pa7.B0(pa7Var.k), pa7Var, pa7Var.k.date, false, false);
            yh3Var.s2 = i != b() - 1;
            yh3Var.getViewTreeObserver().addOnPreDrawListener(new j52(this, yh3Var, pa7Var, yh3Var.getMessage() != null && yh3Var.getMessage().f1() == pa7Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [bb5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [bo4] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        tn3 tn3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            tn3Var = new tn3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new bb5(viewGroup.getContext(), null);
                r2.setText(kh6.M0(2131745420, null));
                return j07.h(r2, r2, -1, -2);
            }
            ?? bo4Var = new bo4(viewGroup.getContext(), null);
            bo4Var.setIsSingleCell(true);
            bo4Var.setViewType(1);
            tn3Var = bo4Var;
        }
        r2 = tn3Var;
        return j07.h(r2, r2, -1, -2);
    }
}
