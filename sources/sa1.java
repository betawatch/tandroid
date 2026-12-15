// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sa1 extends FrameLayout {
    public final int a;
    public final sd0 b;
    public final ImageView c;
    public final k49 d;
    public final yi2 e;
    public Drawable f;
    public Drawable h;

    public sa1(Context context, int i) {
        super(context);
        this.a = i;
        k49 k49Var = new k49(context, null);
        this.d = k49Var;
        k49Var.N0 = true;
        k49Var.F0 = true;
        k49Var.setPadding(ki6.a0 ? bm.M(32.0f) : 0, 0, ki6.a0 ? 0 : bm.M(32.0f), 0);
        int M = bm.M(ki6.a0 ? 2.0f : -2.0f);
        int i2 = -bm.M(7.0f);
        k49Var.b0 = M;
        k49Var.c0 = i2;
        addView(k49Var, l3f.c(-1.0f, -1));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.setAvatarsTextSize(bm.M(18.0f));
        sd0Var.setStepFactor(0.4f);
        sd0Var.setSize(bm.M(29.0f));
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        addView(sd0Var, l3f.d(72, -1.0f, ki6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        izb.s(imageView, gyb.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.v0(null, i3, false), 1, -1);
        ezb M2 = izb.M(i3);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(ki6.M0(2131752609, null));
        addView(imageView, l3f.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        yi2 yi2Var = new yi2(21, null, context);
        this.e = yi2Var;
        CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
        int v0 = gyb.v0(null, gyb.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        yi2Var.b(-1, gyb.X5, gyb.e7);
        yi2Var.setDrawUnchecked(false);
        yi2Var.setDrawBackgroundAsArc(3);
        addView(yi2Var, l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
