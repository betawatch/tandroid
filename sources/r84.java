// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r84 extends LinearLayout {
    public final ImageView a;
    public final t96 b;
    public final t96 c;

    public r84(int i, ysb ysbVar, Context context) {
        super(context);
        setOrientation(0);
        setPadding(gl.M(i == 1 ? 11.0f : 32.0f), 0, gl.M(i == 1 ? 11.0f : 32.0f), gl.M(i == 1 ? 8.0f : 12.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        int i2 = ctb.G6;
        aub.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, uxe.t(24, 24, 51, 0, 6, 16, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setTypeface(gl.o());
        t96Var.setTextSize(1, 14.0f);
        aub.X(t96Var, i2, ysbVar);
        int i3 = ctb.Xc;
        aub.G(t96Var, i3, ysbVar);
        linearLayout.addView(t96Var, uxe.t(-1, -2, 7, 0, 0, 0, 3));
        t96 t96Var2 = new t96(context, null);
        this.c = t96Var2;
        t96Var2.setTextSize(1, 14.0f);
        aub.X(t96Var2, ctb.z6, ysbVar);
        aub.G(t96Var2, i3, ysbVar);
        linearLayout.addView(t96Var2, uxe.r(-1, -2, 7));
        addView(linearLayout, uxe.q(-1, -2, 1.0f, 55, 0, 0, 0, 0));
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
