// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sa1 extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final ImageView c;
    public final g49 d;
    public final yi2 e;
    public Drawable f;
    public Drawable h;

    public sa1(Context context, int i) {
        super(context);
        this.a = i;
        g49 g49Var = new g49(context, null);
        this.d = g49Var;
        g49Var.N0 = true;
        g49Var.F0 = true;
        g49Var.setPadding(hi6.a0 ? bm.M(32.0f) : 0, 0, hi6.a0 ? 0 : bm.M(32.0f), 0);
        int M = bm.M(hi6.a0 ? 2.0f : -2.0f);
        int i2 = -bm.M(7.0f);
        g49Var.b0 = M;
        g49Var.c0 = i2;
        addView(g49Var, h3f.c(-1.0f, -1));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        sd0Var.setStepFactor(0.4f);
        sd0Var.setSize(bm.M(29.0f));
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        addView(sd0Var, h3f.d(72, -1.0f, hi6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ezb.s(imageView, cyb.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.v0(null, i3, false), 1, -1);
        azb M2 = ezb.M(i3);
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(hi6.M0(2131752609, null));
        addView(imageView, h3f.d(48, 48.0f, (hi6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        yi2 yi2Var = new yi2(21, null, context);
        this.e = yi2Var;
        CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
        int v0 = cyb.v0(null, cyb.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        yi2Var.b(-1, cyb.X5, cyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, h3f.d(24, 24.0f, (hi6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
