// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r56 extends LinearLayout {
    public final TextView a;
    public final q56 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final /* synthetic */ t56 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r56(t56 t56Var, Context context) {
        super(context);
        this.r = t56Var;
        setOrientation(0);
        int i = aje.c6;
        u46 u46Var = t56Var.v1;
        setBackground(aje.d0(aje.u0(i, u46Var), 2, -1));
        q56 q56Var = new q56(this, context);
        this.b = q56Var;
        addView(q56Var, nqh.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = aje.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        cke.s(imageView2, i2, u46Var, mode);
        q56Var.addView(this.c, nqh.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        cke.s(this.d, i2, u46Var, mode);
        this.d.setVisibility(8);
        q56Var.addView(this.d, nqh.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        cke.X(textView, i2, u46Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, nqh.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(R.drawable.msg_text_check);
        imageView4.setScaleType(scaleType);
        cke.s(imageView4, aje.b7, u46Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, nqh.o(50, -1));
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
        ofFloat.addUpdateListener(new e40(this, z, (byte) 4));
        this.h.addListener(new ti4((Object) this, (byte) 20));
        this.h.setInterpolator(h63.h);
        this.h.setDuration(420L);
        this.h.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        t56 t56Var = this.r;
        m8 m8Var = t56Var.w1;
        if (m8Var != null && m8Var.isShowing()) {
            t56Var.w1.d(true);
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
