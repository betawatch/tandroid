// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ga1 extends FrameLayout {
    public final int a;
    public final jd0 b;
    public final ImageView c;
    public final rx8 d;
    public final vh2 e;
    public Drawable f;
    public Drawable h;

    public ga1(Context context, int i) {
        super(context);
        this.a = i;
        rx8 rx8Var = new rx8(context, null);
        this.d = rx8Var;
        rx8Var.O0 = true;
        rx8Var.G0 = true;
        rx8Var.setPadding(nd6.a0 ? hm.L(32.0f) : 0, 0, nd6.a0 ? 0 : hm.L(32.0f), 0);
        int L = hm.L(nd6.a0 ? 2.0f : -2.0f);
        int i2 = -hm.L(7.0f);
        rx8Var.c0 = L;
        rx8Var.d0 = i2;
        addView(rx8Var, dve.c(-1.0f, -1));
        jd0 jd0Var = new jd0(context, false);
        this.b = jd0Var;
        jd0Var.setAvatarsTextSize(hm.L(18.0f));
        jd0Var.setStepFactor(0.4f);
        jd0Var.setSize(hm.L(29.0f));
        jd0Var.setCentered(true);
        jd0Var.setVisibility(8);
        addView(jd0Var, dve.d(72, -1.0f, nd6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        asb.s(imageView, brb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = brb.i6;
        hg0 f0 = brb.f0(brb.w0(null, i3, false), 1, -1);
        wrb M = asb.M(i3);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(nd6.M0(2131752583, null));
        addView(imageView, dve.d(48, 48.0f, (nd6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        vh2 vh2Var = new vh2(21, null, context);
        this.e = vh2Var;
        CheckBoxBase checkBoxBase = vh2Var.getCheckBoxBase();
        int w0 = brb.w0(null, brb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        addView(vh2Var, dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
