// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class s91 extends FrameLayout {
    public final int a;
    public final tc0 b;
    public final ImageView c;
    public final uz8 d;
    public final qh2 e;
    public Drawable f;
    public Drawable h;

    public s91(Context context, int i) {
        super(context);
        this.a = i;
        uz8 uz8Var = new uz8(context, null);
        this.d = uz8Var;
        uz8Var.O0 = true;
        uz8Var.G0 = true;
        uz8Var.setPadding(ue6.a0 ? gl.M(32.0f) : 0, 0, ue6.a0 ? 0 : gl.M(32.0f), 0);
        int M = gl.M(ue6.a0 ? 2.0f : -2.0f);
        int i2 = -gl.M(7.0f);
        uz8Var.c0 = M;
        uz8Var.d0 = i2;
        addView(uz8Var, vxe.c(-1.0f, -1));
        tc0 tc0Var = new tc0(context, false);
        this.b = tc0Var;
        tc0Var.setAvatarsTextSize(gl.M(18.0f));
        tc0Var.setStepFactor(0.4f);
        tc0Var.setSize(gl.M(29.0f));
        tc0Var.setCentered(true);
        tc0Var.setVisibility(8);
        addView(tc0Var, vxe.d(72, -1.0f, ue6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        cub.s(imageView, etb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = etb.i6;
        rf0 f0 = etb.f0(etb.w0(null, i3, false), 1, -1);
        ytb M2 = cub.M(i3);
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ue6.M0(2131752607, null));
        addView(imageView, vxe.d(48, 48.0f, (ue6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        qh2 qh2Var = new qh2(21, null, context);
        this.e = qh2Var;
        CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
        int w0 = etb.w0(null, etb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        qh2Var.b(-1, etb.d6, etb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, vxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
