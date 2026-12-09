// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p38 extends gf9 {
    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        return o38.a().size();
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        e38 e38Var = (e38) ig9Var.a;
        o38 o38Var = (o38) o38.a().get(i);
        e38Var.getClass();
        e38Var.setTypeface(o38Var.b());
        String str = o38Var.c;
        if (str == null) {
            str = kh6.N0(o38Var.b);
        }
        e38Var.setText(str);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        e38 e38Var = new e38(viewGroup.getContext());
        e38Var.setLayoutParams(new uf9(-1, -2));
        return new re9(e38Var);
    }
}
