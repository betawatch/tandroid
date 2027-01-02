// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e06 extends LinearLayout {
    public final TextView a;
    public final d06 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final /* synthetic */ g06 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e06(g06 g06Var, Context context) {
        super(context);
        this.r = g06Var;
        setOrientation(0);
        int i = eve.c6;
        iz5 iz5Var = g06Var.v1;
        setBackground(eve.d0(eve.u0(i, iz5Var), 2, -1));
        d06 d06Var = new d06(this, context);
        this.b = d06Var;
        addView(d06Var, f2i.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = eve.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        fwe.s(imageView2, i2, iz5Var, mode);
        d06Var.addView(this.c, f2i.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        fwe.s(this.d, i2, iz5Var, mode);
        this.d.setVisibility(8);
        d06Var.addView(this.d, f2i.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        fwe.X(textView, i2, iz5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, f2i.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(R.drawable.msg_text_check);
        imageView4.setScaleType(scaleType);
        fwe.s(imageView4, eve.b7, iz5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, f2i.o(50, -1));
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
        ofFloat.addUpdateListener(new y30(this, z, (byte) 4));
        this.h.addListener(new xe4((Object) this, (byte) 20));
        this.h.setInterpolator(q33.h);
        this.h.setDuration(420L);
        this.h.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        g06 g06Var = this.r;
        o8 o8Var = g06Var.w1;
        if (o8Var != null && o8Var.isShowing()) {
            g06Var.w1.d(true);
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
