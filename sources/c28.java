// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c28 extends sd9 {
    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // yd9
    public final int b() {
        return b28.a().size();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        r18 r18Var = (r18) ue9Var.a;
        b28 b28Var = (b28) b28.a().get(i);
        r18Var.getClass();
        r18Var.setTypeface(b28Var.b());
        String str = b28Var.c;
        if (str == null) {
            str = ag6.N0(b28Var.b);
        }
        r18Var.setText(str);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        r18 r18Var = new r18(viewGroup.getContext());
        r18Var.setLayoutParams(new ge9(-1, -2));
        return new dd9(r18Var);
    }
}
