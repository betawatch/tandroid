// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d38 extends xe9 {
    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // df9
    public final int b() {
        return c38.a().size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        s28 s28Var = (s28) zf9Var.a;
        c38 c38Var = (c38) c38.a().get(i);
        s28Var.getClass();
        s28Var.setTypeface(c38Var.b());
        String str = c38Var.c;
        if (str == null) {
            str = jh6.N0(c38Var.b);
        }
        s28Var.setText(str);
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        s28 s28Var = new s28(viewGroup.getContext());
        s28Var.setLayoutParams(new lf9(-1, -2));
        return new ie9(s28Var);
    }
}
