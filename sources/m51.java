// default package

import android.content.Context;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m51 extends k41 {
    public final ti9 a;
    public final nj6 b;
    public final nj6 c;
    public final LinearLayout d;
    public final int e;

    public m51(Context context, bqd bqdVar) {
        super(context, bqdVar);
        int i = fqd.qj;
        this.e = getThemedColor(i);
        setBackground(getThemedColor(fqd.oj));
        ti9 ti9Var = new ti9(context);
        this.a = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ti9Var, hyg.h(56.0f, 48.0f, 8388627));
        getThemedColor(i);
        int i2 = fqd.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        nj6 nj6Var = new nj6(context, null);
        this.b = nj6Var;
        nj6Var.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        hrd.X(nj6Var, i, bqdVar);
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setTypeface(an.o());
        linearLayout.addView(nj6Var);
        nj6 nj6Var2 = new nj6(context, null);
        this.c = nj6Var2;
        nj6Var2.setPadding(an.M(4.0f), 0, an.M(4.0f), 0);
        hrd.X(nj6Var2, i, bqdVar);
        hrd.G(nj6Var2, i2, bqdVar);
        nj6Var2.setTypeface(Typeface.SANS_SERIF);
        nj6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(nj6Var2);
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        ti9 ti9Var = this.a;
        ti9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            ti9Var.h(this.e, str);
        }
    }

    @Override // t41
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }

    @Override // t41
    public final void onShow() {
        super.onShow();
        this.a.d();
    }
}
