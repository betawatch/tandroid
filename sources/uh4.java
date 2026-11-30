// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uh4 extends qa9 {
    public final /* synthetic */ ci4 c;

    public uh4(ci4 ci4Var) {
        this.c = ci4Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        ci4 ci4Var = this.c;
        ArrayList arrayList = ci4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!ci4Var.O ? 1 : 0);
    }

    @Override // xa9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        if (ub9Var.f == 0) {
            ag3 ag3Var = (ag3) ub9Var.a;
            ci4 ci4Var = this.c;
            a77 a77Var = (a77) ci4Var.f.get(i);
            ag3Var.P = ci4Var.q0;
            ag3Var.f0(a77.B0(a77Var.k), a77Var, a77Var.k.date, false, false);
            ag3Var.t2 = i != b() - 1;
            ag3Var.getViewTreeObserver().addOnPreDrawListener(new x32(this, ag3Var, a77Var, ag3Var.getMessage() != null && ag3Var.getMessage().e1() == a77Var.e1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [p75] */
    /* JADX WARN: Type inference failed for: r4v4, types: [ul4] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        zl3 zl3Var;
        ?? r2;
        if (i == 0) {
            zl3Var = new zl3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new p75(viewGroup.getContext(), null);
                r2.setText(xd6.M0(2131745476, null));
                return uv6.h(r2, r2, -1, -2);
            }
            ?? ul4Var = new ul4(viewGroup.getContext(), null);
            ul4Var.setIsSingleCell(true);
            ul4Var.setViewType(1);
            zl3Var = ul4Var;
        }
        r2 = zl3Var;
        return uv6.h(r2, r2, -1, -2);
    }
}
