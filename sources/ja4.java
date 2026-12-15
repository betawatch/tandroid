// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ja4 extends LinearLayout {
    public final ImageView a;
    public final gd6 b;
    public final gd6 c;

    public ja4(int i, ayb aybVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(bm.M(i == 1 ? 11.0f : 32.0f), 0, bm.M(i == 1 ? 11.0f : 32.0f), bm.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = eyb.A6;
        gzb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j3f.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        gd6 gd6Var = new gd6(context, null);
        this.b = gd6Var;
        gd6Var.setTypeface(bm.o());
        gd6Var.setTextSize(1, 14.0f);
        gzb.X(gd6Var, i2, aybVar);
        int i3 = eyb.Rc;
        gzb.G(gd6Var, i3, aybVar);
        linearLayout.addView(gd6Var, j3f.t(-1, -2, 7, 0, 0, 0, 3));
        gd6 gd6Var2 = new gd6(context, null);
        this.c = gd6Var2;
        gd6Var2.setTextSize(1, 14.0f);
        gzb.X(gd6Var2, eyb.t6, aybVar);
        gzb.G(gd6Var2, i3, aybVar);
        linearLayout.addView(gd6Var2, j3f.r(-1, -2, 7));
        addView(linearLayout, j3f.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
