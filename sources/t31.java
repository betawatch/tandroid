// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t31 extends t21 {
    public final p39 a;
    public final x76 b;
    public final x76 c;
    public final LinearLayout d;
    public final int e;

    public t31(Context context, ave aveVar) {
        super(context, aveVar);
        int i = eve.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(eve.oj));
        p39 p39Var = new p39(context);
        this.a = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(p39Var, f2i.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = eve.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, f2i.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        x76 x76Var = new x76(context, null);
        this.b = x76Var;
        x76Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        fwe.X(x76Var, i, aveVar);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setTypeface(pm.o());
        linearLayout.addView(x76Var);
        x76 x76Var2 = new x76(context, null);
        this.c = x76Var2;
        x76Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        fwe.X(x76Var2, i, aveVar);
        fwe.G(x76Var2, i2, aveVar);
        x76Var2.setTypeface(Typeface.SANS_SERIF);
        x76Var2.setTextSize(1, 13.0f);
        linearLayout.addView(x76Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        p39 p39Var = this.a;
        p39Var.f(i, i2, i3, null);
        for (String str : strArr) {
            p39Var.h(this.e, str);
        }
    }

    @Override // c31
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // c31
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
