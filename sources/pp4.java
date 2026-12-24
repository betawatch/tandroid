// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pp4 extends to9 {
    public final /* synthetic */ xp4 c;

    public pp4(xp4 xp4Var) {
        this.c = xp4Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override // zo9
    public final int b() {
        xp4 xp4Var = this.c;
        ArrayList arrayList = xp4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!xp4Var.R ? 1 : 0);
    }

    @Override // zo9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        if (vp9Var.f == 0) {
            cm3 cm3Var = (cm3) vp9Var.a;
            xp4 xp4Var = this.c;
            fi7 fi7Var = (fi7) xp4Var.f.get(i);
            cm3Var.R = xp4Var.t0;
            cm3Var.b0(fi7.E0(fi7Var.k), fi7Var, fi7Var.k.date, false, false);
            cm3Var.v2 = i != b() - 1;
            cm3Var.getViewTreeObserver().addOnPreDrawListener(new e72(this, cm3Var, fi7Var, cm3Var.getMessage() != null && cm3Var.getMessage().i1() == fi7Var.i1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [vh5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [pt4] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        yr3 yr3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            yr3Var = new yr3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new vh5(viewGroup.getContext(), null);
                r2.setText(xo6.M0(2131745315, null));
                return yz6.g(r2, r2, -1, -2);
            }
            ?? pt4Var = new pt4(viewGroup.getContext(), null);
            pt4Var.setIsSingleCell(true);
            pt4Var.setViewType(1);
            yr3Var = pt4Var;
        }
        r2 = yr3Var;
        return yz6.g(r2, r2, -1, -2);
    }
}
