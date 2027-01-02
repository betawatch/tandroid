// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ba1 extends FrameLayout {
    public final int a;
    public final ce0 b;
    public final ImageView c;
    public final ww8 d;
    public final cg2 e;
    public Drawable f;
    public Drawable h;

    public ba1(Context context, int i) {
        super(context);
        this.a = i;
        ww8 ww8Var = new ww8(context, null);
        this.d = ww8Var;
        ww8Var.Q0 = true;
        ww8Var.I0 = true;
        ww8Var.setPadding(md6.a0 ? pm.M(32.0f) : 0, 0, md6.a0 ? 0 : pm.M(32.0f), 0);
        int M = pm.M(md6.a0 ? 2.0f : -2.0f);
        int i2 = -pm.M(7.0f);
        ww8Var.e0 = M;
        ww8Var.f0 = i2;
        addView(ww8Var, f2i.c(-1.0f, -1));
        ce0 ce0Var = new ce0(context, false);
        this.b = ce0Var;
        ce0Var.setAvatarsTextSize(pm.M(18.0f));
        ce0Var.setStepFactor(0.4f);
        ce0Var.setSize(pm.M(29.0f));
        ce0Var.setCentered(true);
        ce0Var.setVisibility(8);
        addView(ce0Var, f2i.d(72, -1.0f, md6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        fwe.s(imageView, eve.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.v0(null, i3, false), 1, -1);
        bwe M2 = fwe.M(i3);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(md6.M0(2131752577, null));
        addView(imageView, f2i.d(48, 48.0f, (md6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        cg2 cg2Var = new cg2(21, null, context);
        this.e = cg2Var;
        CheckBoxBase checkBoxBase = cg2Var.getCheckBoxBase();
        int v0 = eve.v0(null, eve.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        cg2Var.b(-1, eve.X5, eve.e7);
        cg2Var.setDrawUnchecked(false);
        cg2Var.setDrawBackgroundAsArc(3);
        addView(cg2Var, f2i.d(24, 24.0f, (md6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
