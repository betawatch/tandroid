// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j28 extends be9 {
    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override // ie9
    public final int b() {
        return i28.a().size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        y18 y18Var = (y18) ef9Var.a;
        i28 i28Var = (i28) i28.a().get(i);
        y18Var.getClass();
        y18Var.setTypeface(i28Var.b());
        String str = i28Var.c;
        if (str == null) {
            str = fg6.N0(i28Var.b);
        }
        y18Var.setText(str);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        y18 y18Var = new y18(viewGroup.getContext());
        y18Var.setLayoutParams(new qe9(-1, -2));
        return new md9(y18Var);
    }
}
