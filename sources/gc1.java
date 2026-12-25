// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gc1 extends FrameLayout {
    public final int a;
    public final df0 b;
    public final ImageView c;
    public final ub9 d;
    public final dl2 e;
    public Drawable f;
    public Drawable h;

    public gc1(Context context, int i) {
        super(context);
        this.a = i;
        ub9 ub9Var = new ub9(context, null);
        this.d = ub9Var;
        ub9Var.Q0 = true;
        ub9Var.I0 = true;
        ub9Var.setPadding(uo6.a0 ? cn.M(32.0f) : 0, 0, uo6.a0 ? 0 : cn.M(32.0f), 0);
        int M = cn.M(uo6.a0 ? 2.0f : -2.0f);
        int i2 = -cn.M(7.0f);
        ub9Var.e0 = M;
        ub9Var.f0 = i2;
        addView(ub9Var, eff.c(-1.0f, -1));
        df0 df0Var = new df0(context, false);
        this.b = df0Var;
        df0Var.setAvatarsTextSize(cn.M(18.0f));
        df0Var.setStepFactor(0.4f);
        df0Var.setSize(cn.M(29.0f));
        df0Var.setCentered(true);
        df0Var.setVisibility(8);
        addView(df0Var, eff.d(72, -1.0f, uo6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        f8c.s(imageView, d7c.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = d7c.c6;
        k3a d0 = d7c.d0(d7c.v0(null, i3, false), 1, -1);
        b8c M2 = f8c.M(i3);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(uo6.M0(2131752577, null));
        addView(imageView, eff.d(48, 48.0f, (uo6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        dl2 dl2Var = new dl2(21, null, context);
        this.e = dl2Var;
        CheckBoxBase checkBoxBase = dl2Var.getCheckBoxBase();
        int v0 = d7c.v0(null, d7c.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        addView(dl2Var, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
