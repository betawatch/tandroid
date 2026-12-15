// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sa1 extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final ImageView c;
    public final d49 d;
    public final yi2 e;
    public Drawable f;
    public Drawable h;

    public sa1(Context context, int i) {
        super(context);
        this.a = i;
        d49 d49Var = new d49(context, null);
        this.d = d49Var;
        d49Var.N0 = true;
        d49Var.F0 = true;
        d49Var.setPadding(fi6.a0 ? bm.M(32.0f) : 0, 0, fi6.a0 ? 0 : bm.M(32.0f), 0);
        int M = bm.M(fi6.a0 ? 2.0f : -2.0f);
        int i2 = -bm.M(7.0f);
        d49Var.b0 = M;
        d49Var.c0 = i2;
        addView(d49Var, x2f.c(-1.0f, -1));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        sd0Var.setStepFactor(0.4f);
        sd0Var.setSize(bm.M(29.0f));
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        addView(sd0Var, x2f.d(72, -1.0f, fi6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        xyb.s(imageView, vxb.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.v0(null, i3, false), 1, -1);
        tyb M2 = xyb.M(i3);
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(fi6.M0(2131752609, null));
        addView(imageView, x2f.d(48, 48.0f, (fi6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        yi2 yi2Var = new yi2(21, null, context);
        this.e = yi2Var;
        CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
        int v0 = vxb.v0(null, vxb.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        yi2Var.b(-1, vxb.X5, vxb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, x2f.d(24, 24.0f, (fi6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
