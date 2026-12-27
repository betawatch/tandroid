// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class me4 extends LinearLayout {
    public final ImageView a;
    public final pj6 b;
    public final pj6 c;

    public me4(int i, krd krdVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(an.M(i == 1 ? 11.0f : 32.0f), 0, an.M(i == 1 ? 11.0f : 32.0f), an.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = ord.A6;
        qsd.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setTypeface(an.o());
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, i2, krdVar);
        int i3 = ord.Rc;
        qsd.G(pj6Var, i3, krdVar);
        linearLayout.addView(pj6Var, tzg.t(-1, -2, 7, 0, 0, 0, 3));
        pj6 pj6Var2 = new pj6(context, null);
        this.c = pj6Var2;
        pj6Var2.setTextSize(1, 14.0f);
        qsd.X(pj6Var2, ord.t6, krdVar);
        qsd.G(pj6Var2, i3, krdVar);
        linearLayout.addView(pj6Var2, tzg.r(-1, -2, 7));
        addView(linearLayout, tzg.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.a.setImageResource(i);
        this.b.setText(charSequence);
        this.c.setText(charSequence2);
    }

    public void setSubtitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
