// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ga4 extends LinearLayout {
    public final ImageView a;
    public final ud6 b;
    public final ud6 c;

    public ga4(int i, k0c k0cVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(bm.M(i == 1 ? 11.0f : 32.0f), 0, bm.M(i == 1 ? 11.0f : 32.0f), bm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = p0c.A6;
        r1c.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n6f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        ud6Var.setTypeface(bm.o());
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, i2, k0cVar);
        int i3 = p0c.Rc;
        r1c.G(ud6Var, i3, k0cVar);
        linearLayout.addView(ud6Var, n6f.t(-1, -2, 7, 0, 0, 0, 3));
        ud6 ud6Var2 = new ud6(context, null);
        this.c = ud6Var2;
        ud6Var2.setTextSize(1, 14.0f);
        r1c.X(ud6Var2, p0c.t6, k0cVar);
        r1c.G(ud6Var2, i3, k0cVar);
        linearLayout.addView(ud6Var2, n6f.r(-1, -2, 7));
        addView(linearLayout, n6f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
