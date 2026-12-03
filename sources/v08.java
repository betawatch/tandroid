// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class v08 extends lc9 {
    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // sc9
    public final int b() {
        return u08.a().size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        k08 k08Var = (k08) pd9Var.a;
        u08 u08Var = (u08) u08.a().get(i);
        k08Var.getClass();
        k08Var.setTypeface(u08Var.b());
        String str = u08Var.c;
        if (str == null) {
            str = qf6.N0(u08Var.b);
        }
        k08Var.setText(str);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        k08 k08Var = new k08(viewGroup.getContext());
        k08Var.setLayoutParams(new bd9(-1, -2));
        return new wb9(k08Var);
    }
}
