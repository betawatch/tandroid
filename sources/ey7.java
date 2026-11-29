// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ey7 extends t99 {
    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override // aa9
    public final int b() {
        return dy7.a().size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        tx7 tx7Var = (tx7) xa9Var.a;
        dy7 dy7Var = (dy7) dy7.a().get(i);
        tx7Var.getClass();
        tx7Var.setTypeface(dy7Var.b());
        String str = dy7Var.c;
        if (str == null) {
            str = nd6.N0(dy7Var.b);
        }
        tx7Var.setText(str);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        tx7 tx7Var = new tx7(viewGroup.getContext());
        tx7Var.setLayoutParams(new ja9(-1, -2));
        return new e99(tx7Var);
    }
}
