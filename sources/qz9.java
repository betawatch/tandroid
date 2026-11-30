// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qz9 implements View.OnClickListener {
    public final /* synthetic */ ox0 a;

    public qz9(ox0 ox0Var) {
        this.a = ox0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        rz9 rz9Var = (rz9) this.a.d;
        for (int i = 0; i < rz9Var.e.size(); i++) {
            a77 a77Var = (a77) rz9Var.e.get(i);
            boolean z = rz9Var.I;
            int i2 = wec.t0;
            if (z) {
                zc4.H(k5.a(i2).a).g(a77Var.F0());
            } else {
                zc4.H(k5.a(i2).a).Y(a77Var.F0(), a77Var, 0, 0);
                yq3.q(rz9Var.d).y();
            }
        }
        rz9Var.d(true);
    }
}
