// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t21 extends r11 {
    public final s59 a;
    public final v86 b;
    public final v86 c;
    public final LinearLayout d;
    public final int e;

    public t21(Context context, trb trbVar) {
        super(context, trbVar);
        int i = xrb.yj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(xrb.wj));
        s59 s59Var = new s59(context);
        this.a = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(s59Var, rwe.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = xrb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        v86 v86Var = new v86(context, null);
        this.b = v86Var;
        v86Var.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        vsb.X(v86Var, i, trbVar);
        v86Var.setTextSize(1, 14.0f);
        v86Var.setTypeface(hl.o());
        linearLayout.addView(v86Var);
        v86 v86Var2 = new v86(context, null);
        this.c = v86Var2;
        v86Var2.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        vsb.X(v86Var2, i, trbVar);
        vsb.G(v86Var2, i2, trbVar);
        v86Var2.setTypeface(Typeface.SANS_SERIF);
        v86Var2.setTextSize(1, 13.0f);
        linearLayout.addView(v86Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        s59 s59Var = this.a;
        s59Var.f(i, i2, i3, null);
        for (String str : strArr) {
            s59Var.h(this.e, str);
        }
    }

    @Override // a21
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // a21
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
