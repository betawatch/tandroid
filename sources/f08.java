// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f08 extends tb9 {
    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        return e08.a().size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        uz7 uz7Var = (uz7) zc9Var.a;
        e08 e08Var = (e08) e08.a().get(i);
        uz7Var.getClass();
        uz7Var.setTypeface(e08Var.b());
        String str = e08Var.c;
        if (str == null) {
            str = ue6.N0(e08Var.b);
        }
        uz7Var.setText(str);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        uz7 uz7Var = new uz7(viewGroup.getContext());
        uz7Var.setLayoutParams(new lc9(-1, -2));
        return new eb9(uz7Var);
    }
}
