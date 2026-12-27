// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qc8 extends LinearLayout {
    public final TextView a;
    public final pc8 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final /* synthetic */ sc8 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc8(sc8 sc8Var, Context context) {
        super(context);
        this.r = sc8Var;
        setOrientation(0);
        int i = fqd.c6;
        uw5 uw5Var = sc8Var.m1;
        setBackground(fqd.d0(fqd.u0(i, uw5Var), 2, -1));
        pc8 pc8Var = new pc8(this, context);
        this.b = pc8Var;
        addView(pc8Var, hyg.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = fqd.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        hrd.s(imageView2, i2, uw5Var, mode);
        pc8Var.addView(this.c, hyg.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        hrd.s(this.d, i2, uw5Var, mode);
        this.d.setVisibility(8);
        pc8Var.addView(this.d, hyg.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        hrd.X(textView, i2, uw5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, hyg.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(R.drawable.msg_text_check);
        imageView4.setScaleType(scaleType);
        hrd.s(imageView4, fqd.b7, uw5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, hyg.o(50, -1));
    }

    public final void a(int i, boolean z, boolean z2) {
        if (!z2) {
            this.c.setImageResource(i);
            return;
        }
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h = null;
            a(i, false, false);
            return;
        }
        this.f = z;
        this.d.setImageResource(i);
        this.d.setVisibility(0);
        this.d.setAlpha(1.0f);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new t40((byte) 7, this, z));
        this.h.addListener(new v48(this, (byte) 3));
        this.h.setInterpolator(c93.h);
        this.h.setDuration(420L);
        this.h.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        sc8 sc8Var = this.r;
        o8 o8Var = sc8Var.n1;
        if (o8Var != null && o8Var.isShowing()) {
            sc8Var.n1.d(true);
        }
        return super.performClick();
    }

    public void setIcon(int i) {
        a(i, true, false);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        this.n.setVisibility(z ? 0 : 8);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
