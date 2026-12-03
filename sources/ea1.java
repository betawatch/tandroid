// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ea1 extends FrameLayout {
    public final int a;
    public final gd0 b;
    public final ImageView c;
    public final k09 d;
    public final di2 e;
    public Drawable f;
    public Drawable h;

    public ea1(Context context, int i) {
        super(context);
        this.a = i;
        k09 k09Var = new k09(context, null);
        this.d = k09Var;
        k09Var.O0 = true;
        k09Var.G0 = true;
        k09Var.setPadding(of6.a0 ? ol.M(32.0f) : 0, 0, of6.a0 ? 0 : ol.M(32.0f), 0);
        int M = ol.M(of6.a0 ? 2.0f : -2.0f);
        int i2 = -ol.M(7.0f);
        k09Var.c0 = M;
        k09Var.d0 = i2;
        addView(k09Var, sye.c(-1.0f, -1));
        gd0 gd0Var = new gd0(context, false);
        this.b = gd0Var;
        gd0Var.setAvatarsTextSize(ol.M(18.0f));
        gd0Var.setStepFactor(0.4f);
        gd0Var.setSize(ol.M(29.0f));
        gd0Var.setCentered(true);
        gd0Var.setVisibility(8);
        addView(gd0Var, sye.d(72, -1.0f, of6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        uub.s(imageView, wtb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
        qub M2 = uub.M(i3);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(of6.M0(2131752607, null));
        addView(imageView, sye.d(48, 48.0f, (of6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
        int w0 = wtb.w0(null, wtb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        di2Var.b(-1, wtb.d6, wtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, sye.d(24, 24.0f, (of6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
