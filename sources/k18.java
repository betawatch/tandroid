// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class k18 extends LinearLayout {
    public final TextView a;
    public final j18 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final /* synthetic */ m18 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k18(m18 m18Var, Context context) {
        super(context);
        this.r = m18Var;
        setOrientation(0);
        int i = etb.i6;
        un5 un5Var = m18Var.w1;
        setBackground(etb.f0(etb.v0(i, un5Var), 2, -1));
        j18 j18Var = new j18(this, context);
        this.b = j18Var;
        addView(j18Var, vxe.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = etb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        cub.s(imageView2, i2, un5Var, mode);
        j18Var.addView(this.c, vxe.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        cub.s(this.d, i2, un5Var, mode);
        this.d.setVisibility(8);
        j18Var.addView(this.d, vxe.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        cub.X(textView, i2, un5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, vxe.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(R.drawable.msg_text_check);
        imageView4.setScaleType(scaleType);
        cub.s(imageView4, etb.h7, un5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, vxe.o(50, -1));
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
        ofFloat.addUpdateListener(new n20((byte) 7, this, z));
        this.h.addListener(new fd5((Object) this, (byte) 24));
        this.h.setInterpolator(q53.h);
        this.h.setDuration(420L);
        this.h.start();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        m18 m18Var = this.r;
        m8 m8Var = m18Var.x1;
        if (m8Var != null && m8Var.isShowing()) {
            m18Var.x1.d(true);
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
