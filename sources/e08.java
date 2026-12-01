// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e08 extends sb9 {
    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        return d08.a().size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        tz7 tz7Var = (tz7) yc9Var.a;
        d08 d08Var = (d08) d08.a().get(i);
        tz7Var.getClass();
        tz7Var.setTypeface(d08Var.b());
        String str = d08Var.c;
        if (str == null) {
            str = ve6.N0(d08Var.b);
        }
        tz7Var.setText(str);
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        tz7 tz7Var = new tz7(viewGroup.getContext());
        tz7Var.setLayoutParams(new kc9(-1, -2));
        return new db9(tz7Var);
    }
}
