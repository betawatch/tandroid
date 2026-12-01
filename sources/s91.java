// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s91 extends FrameLayout {
    public final int a;
    public final tc0 b;
    public final ImageView c;
    public final tz8 d;
    public final qh2 e;
    public Drawable f;
    public Drawable h;

    public s91(Context context, int i) {
        super(context);
        this.a = i;
        tz8 tz8Var = new tz8(context, null);
        this.d = tz8Var;
        tz8Var.O0 = true;
        tz8Var.G0 = true;
        tz8Var.setPadding(ve6.a0 ? gl.M(32.0f) : 0, 0, ve6.a0 ? 0 : gl.M(32.0f), 0);
        int M = gl.M(ve6.a0 ? 2.0f : -2.0f);
        int i2 = -gl.M(7.0f);
        tz8Var.c0 = M;
        tz8Var.d0 = i2;
        addView(tz8Var, uxe.c(-1.0f, -1));
        tc0 tc0Var = new tc0(context, false);
        this.b = tc0Var;
        tc0Var.setAvatarsTextSize(gl.M(18.0f));
        tc0Var.setStepFactor(0.4f);
        tc0Var.setSize(gl.M(29.0f));
        tc0Var.setCentered(true);
        tc0Var.setVisibility(8);
        addView(tc0Var, uxe.d(72, -1.0f, ve6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        aub.s(imageView, ctb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.w0(null, i3, false), 1, -1);
        wtb M2 = aub.M(i3);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ve6.M0(2131752607, null));
        addView(imageView, uxe.d(48, 48.0f, (ve6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        qh2 qh2Var = new qh2(21, null, context);
        this.e = qh2Var;
        CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
        int w0 = ctb.w0(null, ctb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        qh2Var.b(-1, ctb.d6, ctb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        addView(qh2Var, uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
