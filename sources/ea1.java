// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ea1 extends FrameLayout {
    public final int a;
    public final gd0 b;
    public final ImageView c;
    public final l09 d;
    public final di2 e;
    public Drawable f;
    public Drawable h;

    public ea1(Context context, int i) {
        super(context);
        this.a = i;
        l09 l09Var = new l09(context, null);
        this.d = l09Var;
        l09Var.O0 = true;
        l09Var.G0 = true;
        l09Var.setPadding(pf6.a0 ? ol.M(32.0f) : 0, 0, pf6.a0 ? 0 : ol.M(32.0f), 0);
        int M = ol.M(pf6.a0 ? 2.0f : -2.0f);
        int i2 = -ol.M(7.0f);
        l09Var.c0 = M;
        l09Var.d0 = i2;
        addView(l09Var, tye.c(-1.0f, -1));
        gd0 gd0Var = new gd0(context, false);
        this.b = gd0Var;
        gd0Var.setAvatarsTextSize(ol.M(18.0f));
        gd0Var.setStepFactor(0.4f);
        gd0Var.setSize(ol.M(29.0f));
        gd0Var.setCentered(true);
        gd0Var.setVisibility(8);
        addView(gd0Var, tye.d(72, -1.0f, pf6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        vub.s(imageView, xtb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = xtb.i6;
        eg0 f0 = xtb.f0(xtb.w0(null, i3, false), 1, -1);
        rub M2 = vub.M(i3);
        imageView.setBackground(f0);
        vub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(pf6.M0(2131752607, null));
        addView(imageView, tye.d(48, 48.0f, (pf6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
        int w0 = xtb.w0(null, xtb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        di2Var.b(-1, xtb.d6, xtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, tye.d(24, 24.0f, (pf6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
