// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fa1 extends FrameLayout {
    public final int a;
    public final hd0 b;
    public final ImageView c;
    public final m09 d;
    public final ei2 e;
    public Drawable f;
    public Drawable h;

    public fa1(Context context, int i) {
        super(context);
        this.a = i;
        m09 m09Var = new m09(context, null);
        this.d = m09Var;
        m09Var.O0 = true;
        m09Var.G0 = true;
        m09Var.setPadding(qf6.a0 ? pl.M(32.0f) : 0, 0, qf6.a0 ? 0 : pl.M(32.0f), 0);
        int M = pl.M(qf6.a0 ? 2.0f : -2.0f);
        int i2 = -pl.M(7.0f);
        m09Var.c0 = M;
        m09Var.d0 = i2;
        addView(m09Var, sye.c(-1.0f, -1));
        hd0 hd0Var = new hd0(context, false);
        this.b = hd0Var;
        hd0Var.setAvatarsTextSize(pl.M(18.0f));
        hd0Var.setStepFactor(0.4f);
        hd0Var.setSize(pl.M(29.0f));
        hd0Var.setCentered(true);
        hd0Var.setVisibility(8);
        addView(hd0Var, sye.d(72, -1.0f, qf6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        uub.s(imageView, wtb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
        qub M2 = uub.M(i3);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(qf6.M0(2131752607, null));
        addView(imageView, sye.d(48, 48.0f, (qf6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        ei2 ei2Var = new ei2(21, null, context);
        this.e = ei2Var;
        CheckBoxBase checkBoxBase = ei2Var.getCheckBoxBase();
        int w0 = wtb.w0(null, wtb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        ei2Var.b(-1, wtb.d6, wtb.k7);
        ei2Var.setDrawUnchecked(false);
        ei2Var.setDrawBackgroundAsArc(3);
        addView(ei2Var, sye.d(24, 24.0f, (qf6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
