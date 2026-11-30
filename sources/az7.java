// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class az7 extends qa9 {
    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // xa9
    public final int b() {
        return zy7.a().size();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        py7 py7Var = (py7) ub9Var.a;
        zy7 zy7Var = (zy7) zy7.a().get(i);
        py7Var.getClass();
        py7Var.setTypeface(zy7Var.b());
        String str = zy7Var.c;
        if (str == null) {
            str = xd6.N0(zy7Var.b);
        }
        py7Var.setText(str);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        py7 py7Var = new py7(viewGroup.getContext());
        py7Var.setLayoutParams(new gb9(-1, -2));
        return new ba9(py7Var);
    }
}
