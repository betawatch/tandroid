// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cc1 extends FrameLayout {
    public final int a;
    public final bf0 b;
    public final ImageView c;
    public final pc9 d;
    public final wk2 e;
    public Drawable f;
    public Drawable h;

    public cc1(Context context, int i) {
        super(context);
        this.a = i;
        pc9 pc9Var = new pc9(context, null);
        this.d = pc9Var;
        pc9Var.Q0 = true;
        pc9Var.I0 = true;
        pc9Var.setPadding(qo6.a0 ? an.M(32.0f) : 0, 0, qo6.a0 ? 0 : an.M(32.0f), 0);
        int M = an.M(qo6.a0 ? 2.0f : -2.0f);
        int i2 = -an.M(7.0f);
        pc9Var.e0 = M;
        pc9Var.f0 = i2;
        addView(pc9Var, tzg.c(-1.0f, -1));
        bf0 bf0Var = new bf0(context, false);
        this.b = bf0Var;
        bf0Var.setAvatarsTextSize(an.M(18.0f));
        bf0Var.setStepFactor(0.4f);
        bf0Var.setSize(an.M(29.0f));
        bf0Var.setCentered(true);
        bf0Var.setVisibility(8);
        addView(bf0Var, tzg.d(72, -1.0f, qo6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        qsd.s(imageView, ord.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = ord.c6;
        e4a d0 = ord.d0(ord.v0(null, i3, false), 1, -1);
        msd M2 = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(qo6.M0(2131752577, null));
        addView(imageView, tzg.d(48, 48.0f, (qo6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        wk2 wk2Var = new wk2(21, null, context);
        this.e = wk2Var;
        CheckBoxBase checkBoxBase = wk2Var.getCheckBoxBase();
        int v0 = ord.v0(null, ord.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(3);
        addView(wk2Var, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
