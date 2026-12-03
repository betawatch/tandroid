// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q26 extends LinearLayout {
    public final TextView a;
    public final p26 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final /* synthetic */ s26 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q26(s26 s26Var, Context context) {
        super(context);
        this.r = s26Var;
        setOrientation(0);
        int i = wtb.i6;
        t16 t16Var = s26Var.K1;
        setBackground(wtb.f0(wtb.v0(i, t16Var), 2, -1));
        p26 p26Var = new p26(this, context);
        this.b = p26Var;
        addView(p26Var, sye.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = wtb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        uub.s(imageView2, i2, t16Var, mode);
        p26Var.addView(this.c, sye.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        uub.s(this.d, i2, t16Var, mode);
        this.d.setVisibility(8);
        p26Var.addView(this.d, sye.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        uub.X(textView, i2, t16Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, sye.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(R.drawable.msg_text_check);
        imageView4.setScaleType(scaleType);
        uub.s(imageView4, wtb.h7, t16Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, sye.o(50, -1));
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
        ofFloat.addUpdateListener(new a30((byte) 4, this, z));
        this.h.addListener(new zd5((Object) this, (byte) 10));
        this.h.setInterpolator(j63.h);
        this.h.setDuration(420L);
        this.h.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        s26 s26Var = this.r;
        m8 m8Var = s26Var.L1;
        if (m8Var != null && m8Var.isShowing()) {
            s26Var.L1.d(true);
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
