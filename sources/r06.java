// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r06 extends LinearLayout {
    public final TextView a;
    public final q06 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final /* synthetic */ t06 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r06(t06 t06Var, Context context) {
        super(context);
        this.r = t06Var;
        setOrientation(0);
        int i = brb.i6;
        uz5 uz5Var = t06Var.G1;
        setBackground(brb.f0(brb.v0(i, uz5Var), 2, -1));
        q06 q06Var = new q06(this, context);
        this.b = q06Var;
        addView(q06Var, dve.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = brb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        asb.s(imageView2, i2, uz5Var, mode);
        q06Var.addView(this.c, dve.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        asb.s(this.d, i2, uz5Var, mode);
        this.d.setVisibility(8);
        q06Var.addView(this.d, dve.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, i2, uz5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, dve.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(R.drawable.msg_text_check);
        imageView4.setScaleType(scaleType);
        asb.s(imageView4, brb.h7, uz5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, dve.o(50, -1));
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
        ofFloat.addUpdateListener(new d30((byte) 4, this, z));
        this.h.addListener(new zb5(this, (byte) 10));
        this.h.setInterpolator(r53.h);
        this.h.setDuration(420L);
        this.h.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        t06 t06Var = this.r;
        m8 m8Var = t06Var.H1;
        if (m8Var != null && m8Var.isShowing()) {
            t06Var.H1.d(true);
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
