// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pb8 extends tn9 {
    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override // zn9
    public final int b() {
        return ob8.a().size();
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        eb8 eb8Var = (eb8) vo9Var.a;
        ob8 ob8Var = (ob8) ob8.a().get(i);
        eb8Var.getClass();
        eb8Var.setTypeface(ob8Var.b());
        String str = ob8Var.c;
        if (str == null) {
            str = uo6.N0(ob8Var.b);
        }
        eb8Var.setText(str);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        eb8 eb8Var = new eb8(viewGroup.getContext());
        eb8Var.setLayoutParams(new ho9(-1, -2));
        return new en9(eb8Var);
    }
}
