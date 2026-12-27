// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class le4 extends LinearLayout {
    public final ImageView a;
    public final nj6 b;
    public final nj6 c;

    public le4(int i, bqd bqdVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(an.M(i == 1 ? 11.0f : 32.0f), 0, an.M(i == 1 ? 11.0f : 32.0f), an.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = fqd.A6;
        hrd.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, hyg.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        nj6 nj6Var = new nj6(context, null);
        this.b = nj6Var;
        nj6Var.setTypeface(an.o());
        nj6Var.setTextSize(1, 14.0f);
        hrd.X(nj6Var, i2, bqdVar);
        int i3 = fqd.Rc;
        hrd.G(nj6Var, i3, bqdVar);
        linearLayout.addView(nj6Var, hyg.t(-1, -2, 7, 0, 0, 0, 3));
        nj6 nj6Var2 = new nj6(context, null);
        this.c = nj6Var2;
        nj6Var2.setTextSize(1, 14.0f);
        hrd.X(nj6Var2, fqd.t6, bqdVar);
        hrd.G(nj6Var2, i3, bqdVar);
        linearLayout.addView(nj6Var2, hyg.r(-1, -2, 7));
        addView(linearLayout, hyg.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
