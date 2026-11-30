// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g91 extends FrameLayout {
    public final int a;
    public final jc0 b;
    public final ImageView c;
    public final hx8 d;
    public final xg2 e;
    public Drawable f;
    public Drawable h;

    public g91(Context context, int i) {
        super(context);
        this.a = i;
        hx8 hx8Var = new hx8(context, null);
        this.d = hx8Var;
        hx8Var.O0 = true;
        hx8Var.G0 = true;
        hx8Var.setPadding(sc6.a0 ? gl.M(32.0f) : 0, 0, sc6.a0 ? 0 : gl.M(32.0f), 0);
        int M = gl.M(sc6.a0 ? 2.0f : -2.0f);
        int i2 = -gl.M(7.0f);
        hx8Var.c0 = M;
        hx8Var.d0 = i2;
        addView(hx8Var, que.c(-1.0f, -1));
        jc0 jc0Var = new jc0(context, false);
        this.b = jc0Var;
        jc0Var.setAvatarsTextSize(gl.M(18.0f));
        jc0Var.setStepFactor(0.4f);
        jc0Var.setSize(gl.M(29.0f));
        jc0Var.setCentered(true);
        jc0Var.setVisibility(8);
        addView(jc0Var, que.d(72, -1.0f, sc6.a0 ? 5 : 3, -2.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        nrb.s(imageView, pqb.Zl, null, PorterDuff.Mode.SRC_IN);
        int i3 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.w0(null, i3, false), 1, -1);
        jrb M2 = nrb.M(i3);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M2, null);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setContentDescription(sc6.M0(2131752607, null));
        addView(imageView, que.d(48, 48.0f, (sc6.a0 ? 3 : 5) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        xg2 xg2Var = new xg2(21, null, context);
        this.e = xg2Var;
        CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
        int w0 = pqb.w0(null, pqb.Yl, false);
        if (checkBoxBase.x != w0) {
            checkBoxBase.x = w0;
            checkBoxBase.b();
        }
        xg2Var.b(-1, pqb.d6, pqb.k7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        addView(xg2Var, que.d(24, 24.0f, (sc6.a0 ? 5 : 3) | 48, 42.0f, 32.0f, 42.0f, 0.0f));
    }
}
