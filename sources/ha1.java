// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ha1 extends FrameLayout {
    public final int a;
    public final de0 b;
    public final ImageView c;
    public final f09 d;
    public final xg2 e;
    public Drawable f;
    public Drawable h;

    public ha1(Context context, int i) {
        super(context);
        this.a = i;
        f09 f09Var = new f09(context, null);
        this.d = f09Var;
        f09Var.Q0 = true;
        f09Var.I0 = true;
        f09Var.setPadding(rf6.a0 ? pm.M(32.0f) : 0, 0, rf6.a0 ? 0 : pm.M(32.0f), 0);
        int M = pm.M(rf6.a0 ? 2.0f : -2.0f);
        int i2 = -pm.M(7.0f);
        f09Var.e0 = M;
        f09Var.f0 = i2;
        addView(f09Var, g2i.c(-1.0f, -1));
        de0 de0Var = new de0(context, false);
        this.b = de0Var;
        de0Var.setAvatarsTextSize(pm.M(18.0f));
        de0Var.setStepFactor(0.4f);
        de0Var.setSize(pm.M(29.0f));
        de0Var.setCentered(true);
        de0Var.setVisibility(8);
        addView(de0Var, g2i.d(72, -1.0f, rf6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        bwe.s(imageView, ave.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = ave.c6;
        rq9 d0 = ave.d0(ave.v0(null, i3, false), 1, -1);
        xve M2 = bwe.M(i3);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(rf6.M0(2131752577, null));
        addView(imageView, g2i.d(48, 48.0f, (rf6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        xg2 xg2Var = new xg2(21, null, context);
        this.e = xg2Var;
        CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
        int v0 = ave.v0(null, ave.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, g2i.d(24, 24.0f, (rf6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
