// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pa1 extends FrameLayout {
    public final int a;
    public final rd0 b;
    public final ImageView c;
    public final m39 d;
    public final mi2 e;
    public Drawable f;
    public Drawable h;

    public pa1(Context context, int i) {
        super(context);
        this.a = i;
        m39 m39Var = new m39(context, null);
        this.d = m39Var;
        m39Var.N0 = true;
        m39Var.F0 = true;
        m39Var.setPadding(kh6.a0 ? bm.M(32.0f) : 0, 0, kh6.a0 ? 0 : bm.M(32.0f), 0);
        int M = bm.M(kh6.a0 ? 2.0f : -2.0f);
        int i2 = -bm.M(7.0f);
        m39Var.b0 = M;
        m39Var.c0 = i2;
        addView(m39Var, k1f.c(-1.0f, -1));
        rd0 rd0Var = new rd0(context, false);
        this.b = rd0Var;
        rd0Var.setAvatarsTextSize(bm.M(18.0f));
        rd0Var.setStepFactor(0.4f);
        rd0Var.setSize(bm.M(29.0f));
        rd0Var.setCentered(true);
        rd0Var.setVisibility(8);
        addView(rd0Var, k1f.d(72, -1.0f, kh6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        lxb.s(imageView, nwb.Xl, null, PorterDuff.Mode.SRC_IN);
        int i3 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.x0(null, i3, false), 1, -1);
        hxb M2 = lxb.M(i3);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(kh6.M0(2131752608, null));
        addView(imageView, k1f.d(48, 48.0f, (kh6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        mi2 mi2Var = new mi2(21, null, context);
        this.e = mi2Var;
        CheckBoxBase checkBoxBase = mi2Var.getCheckBoxBase();
        int x0 = nwb.x0(null, nwb.Wl, false);
        if (checkBoxBase.x != x0) {
            checkBoxBase.x = x0;
            checkBoxBase.b();
        }
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        addView(mi2Var, k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
