// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ab8 extends an9 {
    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // gn9
    public final int b() {
        return za8.a().size();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        oa8 oa8Var = (oa8) co9Var.a;
        za8 za8Var = (za8) za8.a().get(i);
        oa8Var.getClass();
        oa8Var.setTypeface(za8Var.b());
        String str = za8Var.c;
        if (str == null) {
            str = on6.N0(za8Var.b);
        }
        oa8Var.setText(str);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        oa8 oa8Var = new oa8(viewGroup.getContext());
        oa8Var.setLayoutParams(new on9(-1, -2));
        return new lm9(oa8Var);
    }
}
