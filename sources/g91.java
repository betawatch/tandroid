// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g91 extends FrameLayout {
    public final int a;
    public final jc0 b;
    public final ImageView c;
    public final qy8 d;
    public final yg2 e;
    public Drawable f;
    public Drawable h;

    public g91(Context context, int i) {
        super(context);
        this.a = i;
        qy8 qy8Var = new qy8(context, null);
        this.d = qy8Var;
        qy8Var.O0 = true;
        qy8Var.G0 = true;
        qy8Var.setPadding(xd6.a0 ? hl.M(32.0f) : 0, 0, xd6.a0 ? 0 : hl.M(32.0f), 0);
        int M = hl.M(xd6.a0 ? 2.0f : -2.0f);
        int i2 = -hl.M(7.0f);
        qy8Var.c0 = M;
        qy8Var.d0 = i2;
        addView(qy8Var, rwe.c(-1.0f, -1));
        jc0 jc0Var = new jc0(context, false);
        this.b = jc0Var;
        jc0Var.setAvatarsTextSize(hl.M(18.0f));
        jc0Var.setStepFactor(0.4f);
        jc0Var.setSize(hl.M(29.0f));
        jc0Var.setCentered(true);
        jc0Var.setVisibility(8);
        addView(jc0Var, rwe.d(72, -1.0f, xd6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        vsb.s(imageView, xrb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.w0(null, i3, false), 1, -1);
        rsb M2 = vsb.M(i3);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(xd6.M0(2131752607, null));
        addView(imageView, rwe.d(48, 48.0f, (xd6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        yg2 yg2Var = new yg2(21, null, context);
        this.e = yg2Var;
        CheckBoxBase checkBoxBase = yg2Var.getCheckBoxBase();
        int w0 = xrb.w0(null, xrb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        yg2Var.b(-1, xrb.d6, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(3);
        addView(yg2Var, rwe.d(24, 24.0f, (xd6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
