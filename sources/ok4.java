// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ok4 extends ai9 {
    public final /* synthetic */ vk4 c;

    public ok4(vk4 vk4Var) {
        this.c = vk4Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // gi9
    public final int b() {
        vk4 vk4Var = this.c;
        ArrayList arrayList = vk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vk4Var.O ? 1 : 0);
    }

    @Override // gi9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        if (cj9Var.f == 0) {
            ii3 ii3Var = (ii3) cj9Var.a;
            vk4 vk4Var = this.c;
            fc7 fc7Var = (fc7) vk4Var.f.get(i);
            ii3Var.O = vk4Var.q0;
            ii3Var.c0(fc7.E0(fc7Var.k), fc7Var, fc7Var.k.date, false, false);
            ii3Var.s2 = i != b() - 1;
            ii3Var.getViewTreeObserver().addOnPreDrawListener(new z42(this, ii3Var, fc7Var, ii3Var.getMessage() != null && ii3Var.getMessage().i1() == fc7Var.i1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [ec5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [po4] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        go3 go3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            go3Var = new go3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new ec5(viewGroup.getContext(), null);
                r2.setText(wi6.M0(2131745346, null));
                return j47.h(r2, r2, -1, -2);
            }
            ?? po4Var = new po4(viewGroup.getContext(), null);
            po4Var.setIsSingleCell(true);
            po4Var.setViewType(1);
            go3Var = po4Var;
        }
        r2 = go3Var;
        return j47.h(r2, r2, -1, -2);
    }
}
