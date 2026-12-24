// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ic1 extends FrameLayout {
    public final int a;
    public final df0 b;
    public final ImageView c;
    public final tc9 d;
    public final fl2 e;
    public Drawable f;
    public Drawable h;

    public ic1(Context context, int i) {
        super(context);
        this.a = i;
        tc9 tc9Var = new tc9(context, null);
        this.d = tc9Var;
        tc9Var.Q0 = true;
        tc9Var.I0 = true;
        tc9Var.setPadding(xo6.a0 ? cn.M(32.0f) : 0, 0, xo6.a0 ? 0 : cn.M(32.0f), 0);
        int M = cn.M(xo6.a0 ? 2.0f : -2.0f);
        int i2 = -cn.M(7.0f);
        tc9Var.e0 = M;
        tc9Var.f0 = i2;
        addView(tc9Var, mgf.c(-1.0f, -1));
        df0 df0Var = new df0(context, false);
        this.b = df0Var;
        df0Var.setAvatarsTextSize(cn.M(18.0f));
        df0Var.setStepFactor(0.4f);
        df0Var.setSize(cn.M(29.0f));
        df0Var.setCentered(true);
        df0Var.setVisibility(8);
        addView(df0Var, mgf.d(72, -1.0f, xo6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        n9c.s(imageView, l8c.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = l8c.c6;
        l4a d0 = l8c.d0(l8c.v0(null, i3, false), 1, -1);
        j9c M2 = n9c.M(i3);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(xo6.M0(2131752577, null));
        addView(imageView, mgf.d(48, 48.0f, (xo6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        fl2 fl2Var = new fl2(21, null, context);
        this.e = fl2Var;
        CheckBoxBase checkBoxBase = fl2Var.getCheckBoxBase();
        int v0 = l8c.v0(null, l8c.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        fl2Var.b(-1, l8c.X5, l8c.e7);
        fl2Var.setDrawUnchecked(false);
        fl2Var.setDrawBackgroundAsArc(3);
        addView(fl2Var, mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
