// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bc1 extends FrameLayout {
    public final int a;
    public final bf0 b;
    public final ImageView c;
    public final qb9 d;
    public final vk2 e;
    public Drawable f;
    public Drawable h;

    public bc1(Context context, int i) {
        super(context);
        this.a = i;
        qb9 qb9Var = new qb9(context, null);
        this.d = qb9Var;
        qb9Var.Q0 = true;
        qb9Var.I0 = true;
        qb9Var.setPadding(oo6.a0 ? an.M(32.0f) : 0, 0, oo6.a0 ? 0 : an.M(32.0f), 0);
        int M = an.M(oo6.a0 ? 2.0f : -2.0f);
        int i2 = -an.M(7.0f);
        qb9Var.e0 = M;
        qb9Var.f0 = i2;
        addView(qb9Var, hyg.c(-1.0f, -1));
        bf0 bf0Var = new bf0(context, false);
        this.b = bf0Var;
        bf0Var.setAvatarsTextSize(an.M(18.0f));
        bf0Var.setStepFactor(0.4f);
        bf0Var.setSize(an.M(29.0f));
        bf0Var.setCentered(true);
        bf0Var.setVisibility(8);
        addView(bf0Var, hyg.d(72, -1.0f, oo6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        hrd.s(imageView, fqd.Rl, null, PorterDuff.Mode.SRC_IN);
        int i3 = fqd.c6;
        f3a d0 = fqd.d0(fqd.v0(null, i3, false), 1, -1);
        drd M2 = hrd.M(i3);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(oo6.M0(2131752577, null));
        addView(imageView, hyg.d(48, 48.0f, (oo6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        vk2 vk2Var = new vk2(21, null, context);
        this.e = vk2Var;
        CheckBoxBase checkBoxBase = vk2Var.getCheckBoxBase();
        int v0 = fqd.v0(null, fqd.Ql, false);
        if (checkBoxBase.x != v0) {
            checkBoxBase.x = v0;
            checkBoxBase.b();
        }
        vk2Var.b(-1, fqd.X5, fqd.e7);
        vk2Var.setDrawUnchecked(false);
        vk2Var.setDrawBackgroundAsArc(3);
        addView(vk2Var, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
