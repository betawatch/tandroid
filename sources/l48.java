// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l48 extends dg9 {
    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        return k48.a().size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        z38 z38Var = (z38) fh9Var.a;
        k48 k48Var = (k48) k48.a().get(i);
        z38Var.getClass();
        z38Var.setTypeface(k48Var.b());
        String str = k48Var.c;
        if (str == null) {
            str = ii6.N0(k48Var.b);
        }
        z38Var.setText(str);
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        z38 z38Var = new z38(viewGroup.getContext());
        z38Var.setLayoutParams(new rg9(-1, -2));
        return new of9(z38Var);
    }
}
