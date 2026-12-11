// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class gp7 extends FrameLayout {
    public final FrameLayout a;
    public final View b;
    public final ImageView c;
    public final op0 d;
    public boolean e;
    public ValueAnimator f;
    public boolean h;
    public float n;
    public ValueAnimator r;

    public gp7(Context context, km0 km0Var) {
        super(context);
        n7f.a(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        bmb bmbVar = new bmb();
        bmbVar.a = km0Var;
        bmbVar.a();
        bmbVar.g.setColor(-14670806);
        bmbVar.invalidateSelf();
        bmbVar.f = am.M(1.0f);
        frameLayout.setBackground(bmbVar);
        addView(frameLayout, b1f.e(40, 40, 17));
        View view = new View(context);
        this.b = view;
        view.setBackground(jwb.K(am.M(40.0f), -13522392));
        frameLayout.addView(view, b1f.e(38, 38, 17));
        view.setAlpha(0.0f);
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        op0 op0Var = new op0(context);
        this.d = op0Var;
        addView(op0Var, b1f.e(42, 42, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.75f);
        imageView.setScaleY(0.75f);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, b1f.e(40, 40, 17));
        b(false, false);
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z && z2) {
            return;
        }
        this.e = z;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f = null;
        }
        boolean z3 = true;
        op0 op0Var = this.d;
        if (z2) {
            op0Var.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(op0Var.getAlpha(), z ? 0.0f : 1.0f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new fp7(this, (byte) 0));
            this.f.setDuration(320L);
            this.f.setInterpolator(r63.h);
            this.f.start();
        } else {
            op0Var.setAlpha(z ? 0.0f : 1.0f);
            op0Var.setVisibility(z ? 8 : 0);
        }
        if (!this.h && z) {
            z3 = false;
        }
        c(z3, z2);
    }

    public final void b(boolean z, boolean z2) {
        this.h = z;
        int i = R.drawable.msg_voice_unmuted;
        ImageView imageView = this.c;
        if (z2) {
            if (z) {
                i = R.drawable.msg_voice_muted;
            }
            imageView.setImageResource(i);
        } else {
            if (z) {
                i = R.drawable.msg_voice_muted;
            }
            am.O3(imageView, i);
        }
        c(z || !this.e, z2);
    }

    public final void c(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r = null;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
            this.r = ofFloat;
            ofFloat.addUpdateListener(new fp7(this, (byte) 1));
            this.r.setInterpolator(r63.h);
            this.r.setDuration(420L);
            this.r.start();
            return;
        }
        float f = z ? 1.0f : 0.0f;
        this.n = f;
        View view = this.b;
        view.setAlpha(1.0f - f);
        view.setScaleX(1.0f - this.n);
        view.setScaleY(1.0f - this.n);
        this.c.setColorFilter(new PorterDuffColorFilter(vo2.f(this.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
        this.a.invalidate();
    }
}
