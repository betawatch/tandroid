// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pk4 extends zf9 {
    public final /* synthetic */ wk4 c;

    public pk4(wk4 wk4Var) {
        this.c = wk4Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        wk4 wk4Var = this.c;
        ArrayList arrayList = wk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!wk4Var.O ? 1 : 0);
    }

    @Override // fg9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        if (bh9Var.f == 0) {
            ji3 ji3Var = (ji3) bh9Var.a;
            wk4 wk4Var = this.c;
            xa7 xa7Var = (xa7) wk4Var.f.get(i);
            ji3Var.O = wk4Var.q0;
            ji3Var.d0(xa7.B0(xa7Var.k), xa7Var, xa7Var.k.date, false, false);
            ji3Var.s2 = i != b() - 1;
            ji3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, ji3Var, xa7Var, ji3Var.getMessage() != null && ji3Var.getMessage().f1() == xa7Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [sb5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [oo4] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        fo3 fo3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            fo3Var = new fo3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new sb5(viewGroup.getContext(), null);
                r2.setText(fi6.M0(2131745396, null));
                return a37.h(r2, r2, -1, -2);
            }
            ?? oo4Var = new oo4(viewGroup.getContext(), null);
            oo4Var.setIsSingleCell(true);
            oo4Var.setViewType(1);
            fo3Var = oo4Var;
        }
        r2 = fo3Var;
        return a37.h(r2, r2, -1, -2);
    }
}
