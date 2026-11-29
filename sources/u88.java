// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class u88 extends FrameLayout {
    public final mc0 a;
    public final fg0 b;
    public final TextView[] c;
    public v49 d;
    public final w88 e;
    public Paint f;
    public float h;
    public boolean n;
    public boolean r;
    public ValueAnimator s;

    public u88(Context context, w88 w88Var) {
        super(context);
        this.c = new TextView[2];
        this.e = w88Var;
        mc0 mc0Var = new mc0((byte) 8, context, this);
        this.a = mc0Var;
        mc0Var.setRoundRadius(hm.L(16.0f));
        addView(mc0Var, dve.d(32, 32.0f, 0, 12.0f, 2.0f, 0.0f, 0.0f));
        setClipChildren(false);
        fg0 fg0Var = new fg0(context, (byte) 3);
        this.b = fg0Var;
        fg0Var.setTextSize(14);
        fg0Var.setTypeface(hm.o());
        fg0Var.setMaxLines(1);
        fg0Var.setEllipsizeByGradient(hm.L(4.0f));
        fg0Var.setPivotX(0.0f);
        op7.i(fg0Var);
        addView(fg0Var, dve.d(-2, -2.0f, 0, 54.0f, 0.0f, 86.0f, 0.0f));
        for (int i = 0; i < 2; i++) {
            this.c[i] = new TextView(context);
            this.c[i].setTextSize(1, 12.0f);
            this.c[i].setMaxLines(1);
            this.c[i].setSingleLine(true);
            this.c[i].setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.c[i].setTextColor(-1);
            this.c[i].setPadding(hm.L(3.0f), 0, hm.L(3.0f), hm.L(1.0f));
            addView(this.c[i], dve.d(-2, -2.0f, 0, 51.0f, 18.0f, 83.0f, 0.0f));
        }
        this.b.setTextColor(-1);
    }

    public final void a(float f, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        float f2;
        y8b y8bVar;
        w88 w88Var = this.e;
        if ((w88Var == null || w88Var.b == null) && this.h == 0.0f) {
            return;
        }
        if (w88Var == null || (y8bVar = w88Var.b) == null || y8bVar.J) {
            if (this.n) {
                this.n = false;
                this.r = this.d.f < 0.2f;
            }
            if (!this.r) {
                this.h = Utilities.i(this.h - ((1000.0f / hm.r) / 300.0f), 1.0f, 0.0f);
            }
            z2 = true;
            f2 = 1.0f;
        } else {
            this.h = 1.0f;
            f2 = y8bVar.h;
            if (!this.n) {
                this.n = true;
            }
            z2 = false;
        }
        v49 v49Var = this.d;
        mc0 mc0Var = this.a;
        if (v49Var == null) {
            v49 v49Var2 = new v49(mc0Var);
            this.d = v49Var2;
            v49Var2.d(null, true, false);
        }
        this.d.q = 0;
        ImageReceiver imageReceiver = mc0Var.getImageReceiver();
        float B = ow6.B(1.0f, this.h, hm.L(6.0f), hm.L(3.0f));
        this.d.f((int) (rectF.left - B), (int) (rectF.top - B), (int) (rectF.right + B), (int) (rectF.bottom + B));
        this.d.e(true, z2 ? 1.0f : Utilities.i(f2, 1.0f, 0.0f));
        if (this.r && z2 && this.d.f >= 0.9f) {
            this.h = Utilities.i(this.h - ((1000.0f / hm.r) / 300.0f), 1.0f, 0.0f);
        }
        if (z) {
            if (f != 1.0f) {
                Paint t = q9b.t(imageReceiver, false);
                t.setAlpha((int) (this.h * 255.0f));
                v49 v49Var3 = this.d;
                v49Var3.r = t;
                v49Var3.a(canvas);
            }
            if (this.f == null) {
                Paint paint = new Paint(1);
                this.f = paint;
                paint.setColor(-1);
                this.f.setStrokeWidth(hm.L(2.0f));
                this.f.setStyle(Paint.Style.STROKE);
                this.f.setStrokeCap(Paint.Cap.ROUND);
            }
            this.f.setAlpha((int) (255.0f * f * this.h));
            v49 v49Var4 = this.d;
            v49Var4.r = this.f;
            v49Var4.a(canvas);
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s = null;
        }
        byte b = 0;
        TextView[] textViewArr = this.c;
        if (!z) {
            textViewArr[0].setVisibility(0);
            textViewArr[0].setAlpha(1.0f);
            textViewArr[0].setText(charSequence);
            textViewArr[1].setVisibility(8);
            textViewArr[1].setAlpha(0.0f);
            return;
        }
        textViewArr[1].setOnClickListener(null);
        textViewArr[1].setText(textViewArr[0].getText());
        textViewArr[1].setVisibility(0);
        textViewArr[1].setAlpha(1.0f);
        textViewArr[1].setTranslationY(0.0f);
        textViewArr[0].setText(charSequence);
        textViewArr[0].setVisibility(0);
        textViewArr[0].setAlpha(0.0f);
        textViewArr[0].setTranslationY(-hm.L(4.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new fx7(this, (byte) 4));
        this.s.addListener(new t88(this, b));
        this.s.setInterpolator(r53.h);
        this.s.setDuration(340L);
        this.s.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public void setOnSubtitleClick(View.OnClickListener onClickListener) {
        TextView[] textViewArr = this.c;
        textViewArr[0].setOnClickListener(onClickListener);
        textViewArr[0].setClickable(onClickListener != null);
        textViewArr[0].setBackground(onClickListener == null ? null : brb.f0(822083583, 7, -1));
    }

    public void setSubtitle(CharSequence charSequence) {
        b(charSequence, false);
    }
}
