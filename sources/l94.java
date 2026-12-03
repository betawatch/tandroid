// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l94 extends LinearLayout {
    public final ImageView a;
    public final na6 b;
    public final na6 c;

    public l94(int i, stb stbVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(ol.M(i == 1 ? 11.0f : 32.0f), 0, ol.M(i == 1 ? 11.0f : 32.0f), ol.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = xtb.G6;
        vub.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tye.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        na6 na6Var = new na6(context, null);
        this.b = na6Var;
        na6Var.setTypeface(ol.o());
        na6Var.setTextSize(1, 14.0f);
        vub.X(na6Var, i2, stbVar);
        int i3 = xtb.Xc;
        vub.G(na6Var, i3, stbVar);
        linearLayout.addView(na6Var, tye.t(-1, -2, 7, 0, 0, 0, 3));
        na6 na6Var2 = new na6(context, null);
        this.c = na6Var2;
        na6Var2.setTextSize(1, 14.0f);
        vub.X(na6Var2, xtb.z6, stbVar);
        vub.G(na6Var2, i3, stbVar);
        linearLayout.addView(na6Var2, tye.r(-1, -2, 7));
        addView(linearLayout, tye.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
