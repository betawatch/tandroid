// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class g48 extends zf9 {
    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // fg9
    public final int b() {
        return f48.a().size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        u38 u38Var = (u38) bh9Var.a;
        f48 f48Var = (f48) f48.a().get(i);
        u38Var.getClass();
        u38Var.setTypeface(f48Var.b());
        String str = f48Var.c;
        if (str == null) {
            str = fi6.N0(f48Var.b);
        }
        u38Var.setText(str);
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        u38 u38Var = new u38(viewGroup.getContext());
        u38Var.setLayoutParams(new ng9(-1, -2));
        return new kf9(u38Var);
    }
}
