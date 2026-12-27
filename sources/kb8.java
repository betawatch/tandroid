// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kb8 extends on9 {
    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // un9
    public final int b() {
        return jb8.a().size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        za8 za8Var = (za8) qo9Var.a;
        jb8 jb8Var = (jb8) jb8.a().get(i);
        za8Var.getClass();
        za8Var.setTypeface(jb8Var.b());
        String str = jb8Var.c;
        if (str == null) {
            str = oo6.N0(jb8Var.b);
        }
        za8Var.setText(str);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        za8 za8Var = new za8(viewGroup.getContext());
        za8Var.setLayoutParams(new co9(-1, -2));
        return new zm9(za8Var);
    }
}
