// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nj4 extends lc9 {
    public final /* synthetic */ uj4 c;

    public nj4(uj4 uj4Var) {
        this.c = uj4Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        uj4 uj4Var = this.c;
        ArrayList arrayList = uj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!uj4Var.O ? 1 : 0);
    }

    @Override // sc9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        if (pd9Var.f == 0) {
            mh3 mh3Var = (mh3) pd9Var.a;
            uj4 uj4Var = this.c;
            t87 t87Var = (t87) uj4Var.f.get(i);
            mh3Var.P = uj4Var.q0;
            mh3Var.f0(t87.B0(t87Var.k), t87Var, t87Var.k.date, false, false);
            mh3Var.t2 = i != b() - 1;
            mh3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, mh3Var, t87Var, mh3Var.getMessage() != null && mh3Var.getMessage().e1() == t87Var.e1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [h95] */
    /* JADX WARN: Type inference failed for: r4v4, types: [ln4] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var;
        ?? r2;
        if (i == 0) {
            kn3Var = new kn3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new h95(viewGroup.getContext(), null);
                r2.setText(pf6.M0(2131745471, null));
                return ny6.h(r2, r2, -1, -2);
            }
            ?? ln4Var = new ln4(viewGroup.getContext(), null);
            ln4Var.setIsSingleCell(true);
            ln4Var.setViewType(1);
            kn3Var = ln4Var;
        }
        r2 = kn3Var;
        return ny6.h(r2, r2, -1, -2);
    }
}
