// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r31 extends p21 {
    public final x89 a;
    public final ya6 b;
    public final ya6 c;
    public final LinearLayout d;
    public final int e;

    public r31(Context context, hvb hvbVar) {
        super(context, hvbVar);
        int i = lvb.yj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(lvb.wj));
        x89 x89Var = new x89(context);
        this.a = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(x89Var, j0f.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = lvb.xj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ya6 ya6Var = new ya6(context, null);
        this.b = ya6Var;
        ya6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        jwb.X(ya6Var, i, hvbVar);
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setTypeface(pl.o());
        linearLayout.addView(ya6Var);
        ya6 ya6Var2 = new ya6(context, null);
        this.c = ya6Var2;
        ya6Var2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
        jwb.X(ya6Var2, i, hvbVar);
        jwb.G(ya6Var2, i2, hvbVar);
        ya6Var2.setTypeface(Typeface.SANS_SERIF);
        ya6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ya6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        x89 x89Var = this.a;
        x89Var.f(i, i2, i3, null);
        for (String str : strArr) {
            x89Var.h(this.e, str);
        }
    }

    @Override // y21
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // y21
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
