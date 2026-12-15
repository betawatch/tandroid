// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class p58 extends LinearLayout {
    public final TextView a;
    public final o58 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final /* synthetic */ r58 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p58(r58 r58Var, Context context) {
        super(context);
        this.r = r58Var;
        setOrientation(0);
        int i = cyb.c6;
        dr5 dr5Var = r58Var.h1;
        setBackground(cyb.c0(cyb.u0(i, dr5Var), 2, -1));
        o58 o58Var = new o58(this, context);
        this.b = o58Var;
        addView(o58Var, h3f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = cyb.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ezb.s(imageView2, i2, dr5Var, mode);
        o58Var.addView(this.c, h3f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        ezb.s(this.d, i2, dr5Var, mode);
        this.d.setVisibility(8);
        o58Var.addView(this.d, h3f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        ezb.X(textView, i2, dr5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, h3f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(R.drawable.msg_text_check);
        imageView4.setScaleType(scaleType);
        ezb.s(imageView4, cyb.b7, dr5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, h3f.o(50, -1));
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
        ofFloat.addUpdateListener(new k30((byte) 7, this, z));
        this.h.addListener(new b48(this, (byte) 1));
        this.h.setInterpolator(f73.h);
        this.h.setDuration(420L);
        this.h.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        r58 r58Var = this.r;
        o8 o8Var = r58Var.i1;
        if (o8Var != null && o8Var.isShowing()) {
            r58Var.i1.d(true);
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
