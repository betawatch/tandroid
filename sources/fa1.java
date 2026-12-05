// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fa1 extends FrameLayout {
    public final int a;
    public final hd0 b;
    public final ImageView c;
    public final t19 d;
    public final di2 e;
    public Drawable f;
    public Drawable h;

    public fa1(Context context, int i) {
        super(context);
        this.a = i;
        t19 t19Var = new t19(context, null);
        this.d = t19Var;
        t19Var.O0 = true;
        t19Var.G0 = true;
        t19Var.setPadding(ag6.a0 ? pl.M(32.0f) : 0, 0, ag6.a0 ? 0 : pl.M(32.0f), 0);
        int M = pl.M(ag6.a0 ? 2.0f : -2.0f);
        int i2 = -pl.M(7.0f);
        t19Var.c0 = M;
        t19Var.d0 = i2;
        addView(t19Var, j0f.c(-1.0f, -1));
        hd0 hd0Var = new hd0(context, false);
        this.b = hd0Var;
        hd0Var.setAvatarsTextSize(pl.M(18.0f));
        hd0Var.setStepFactor(0.4f);
        hd0Var.setSize(pl.M(29.0f));
        hd0Var.setCentered(true);
        hd0Var.setVisibility(8);
        addView(hd0Var, j0f.d(72, -1.0f, ag6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        jwb.s(imageView, lvb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.w0(null, i3, false), 1, -1);
        fwb M2 = jwb.M(i3);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ag6.M0(2131752607, null));
        addView(imageView, j0f.d(48, 48.0f, (ag6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        di2 di2Var = new di2(21, null, context);
        this.e = di2Var;
        CheckBoxBase checkBoxBase = di2Var.getCheckBoxBase();
        int w0 = lvb.w0(null, lvb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        di2Var.b(-1, lvb.d6, lvb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        addView(di2Var, j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
