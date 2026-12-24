// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i58 extends gi9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ k58 d;

    public i58(k58 k58Var, Context context) {
        this.d = k58Var;
        this.c = context;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        j58 j58Var = (j58) cj9Var.a;
        ViewGroup.LayoutParams layoutParams = j58Var.getLayoutParams();
        k58 k58Var = this.d;
        layoutParams.height = ((k58Var.getHeight() - k58Var.getPaddingTop()) - k58Var.getPaddingBottom()) / 2;
        hh8 hh8Var = k58Var.i3;
        if (hh8Var != null) {
            j58Var.a = hh8Var.b(i);
            j58Var.invalidate();
            j58Var.b = k58Var.h3 == i ? 1.0f : 0.0f;
            j58Var.invalidate();
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new lh9(new j58(this.d, this.c));
    }
}
