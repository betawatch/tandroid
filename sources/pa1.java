// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pa1 extends FrameLayout {
    public final int a;
    public final rd0 b;
    public final ImageView c;
    public final b39 d;
    public final mi2 e;
    public Drawable f;
    public Drawable h;

    public pa1(Context context, int i) {
        super(context);
        this.a = i;
        b39 b39Var = new b39(context, null);
        this.d = b39Var;
        b39Var.N0 = true;
        b39Var.F0 = true;
        b39Var.setPadding(jh6.a0 ? am.M(32.0f) : 0, 0, jh6.a0 ? 0 : am.M(32.0f), 0);
        int M = am.M(jh6.a0 ? 2.0f : -2.0f);
        int i2 = -am.M(7.0f);
        b39Var.b0 = M;
        b39Var.c0 = i2;
        addView(b39Var, b1f.c(-1.0f, -1));
        rd0 rd0Var = new rd0(context, false);
        this.b = rd0Var;
        rd0Var.setAvatarsTextSize(am.M(18.0f));
        rd0Var.setStepFactor(0.4f);
        rd0Var.setSize(am.M(29.0f));
        rd0Var.setCentered(true);
        rd0Var.setVisibility(8);
        addView(rd0Var, b1f.d(72, -1.0f, jh6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        hxb.s(imageView, jwb.Xl, null, PorterDuff.Mode.SRC_IN);
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.x0(null, i3, false), 1, -1);
        dxb M2 = hxb.M(i3);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(jh6.M0(2131752609, null));
        addView(imageView, b1f.d(48, 48.0f, (jh6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        mi2 mi2Var = new mi2(21, null, context);
        this.e = mi2Var;
        CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
        int x0 = jwb.x0(null, jwb.Wl, false);
        if (checkBoxBase.x != x0) {
            checkBoxBase.x = x0;
            checkBoxBase.b();
        }
        mi2Var.b(-1, jwb.d6, jwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
