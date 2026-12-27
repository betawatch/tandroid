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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cm8 extends FrameLayout {
    public final ee0 a;
    public final xh0 b;
    public final TextView[] c;
    public vi9 d;
    public final em8 e;
    public Paint f;
    public float h;
    public boolean n;
    public boolean r;
    public ValueAnimator s;

    public cm8(Context context, em8 em8Var) {
        super(context);
        this.c = new TextView[2];
        this.e = em8Var;
        ee0 ee0Var = new ee0((byte) 8, context, this);
        this.a = ee0Var;
        ee0Var.setRoundRadius(an.M(16.0f));
        addView(ee0Var, hyg.d(32, 32.0f, 0, 12.0f, 2.0f, 0.0f, 0.0f));
        setClipChildren(false);
        xh0 xh0Var = new xh0(context, (byte) 3);
        this.b = xh0Var;
        xh0Var.setTextSize(14);
        xh0Var.setTypeface(an.o());
        xh0Var.setMaxLines(1);
        xh0Var.setEllipsizeByGradient(an.M(4.0f));
        xh0Var.setPivotX(0.0f);
        q28.i(xh0Var);
        addView(xh0Var, hyg.d(-2, -2.0f, 0, 54.0f, 0.0f, 86.0f, 0.0f));
        for (int i = 0; i < 2; i++) {
            this.c[i] = new TextView(context);
            this.c[i].setTextSize(1, 12.0f);
            this.c[i].setMaxLines(1);
            this.c[i].setSingleLine(true);
            this.c[i].setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.c[i].setTextColor(-1);
            this.c[i].setPadding(an.M(3.0f), 0, an.M(3.0f), an.M(1.0f));
            addView(this.c[i], hyg.d(-2, -2.0f, 0, 51.0f, 18.0f, 83.0f, 0.0f));
        }
        this.b.setTextColor(-1);
    }

    public final void a(float f, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        float f2;
        mob mobVar;
        em8 em8Var = this.e;
        if ((em8Var == null || em8Var.b == null) && this.h == 0.0f) {
            return;
        }
        if (em8Var == null || (mobVar = em8Var.b) == null || mobVar.M) {
            if (this.n) {
                this.n = false;
                this.r = this.d.f < 0.2f;
            }
            if (!this.r) {
                this.h = Utilities.i(this.h - ((1000.0f / an.r) / 300.0f), 1.0f, 0.0f);
            }
            z2 = true;
            f2 = 1.0f;
        } else {
            this.h = 1.0f;
            f2 = mobVar.h;
            if (!this.n) {
                this.n = true;
            }
            z2 = false;
        }
        vi9 vi9Var = this.d;
        ee0 ee0Var = this.a;
        if (vi9Var == null) {
            vi9 vi9Var2 = new vi9(ee0Var);
            this.d = vi9Var2;
            vi9Var2.d(null, true, false);
        }
        this.d.q = 0;
        ImageReceiver imageReceiver = ee0Var.getImageReceiver();
        float d = dd9.d(1.0f, this.h, an.M(6.0f), an.M(3.0f));
        this.d.f((int) (rectF.left - d), (int) (rectF.top - d), (int) (rectF.right + d), (int) (rectF.bottom + d));
        this.d.e(true, z2 ? 1.0f : Utilities.i(f2, 1.0f, 0.0f));
        if (this.r && z2 && this.d.f >= 0.9f) {
            this.h = Utilities.i(this.h - ((1000.0f / an.r) / 300.0f), 1.0f, 0.0f);
        }
        if (z) {
            if (f != 1.0f) {
                Paint t = epb.t(imageReceiver, false);
                t.setAlpha((int) (this.h * 255.0f));
                vi9 vi9Var3 = this.d;
                vi9Var3.r = t;
                vi9Var3.a(canvas);
            }
            if (this.f == null) {
                Paint paint = new Paint(1);
                this.f = paint;
                paint.setColor(-1);
                this.f.setStrokeWidth(an.M(2.0f));
                this.f.setStyle(Paint.Style.STROKE);
                this.f.setStrokeCap(Paint.Cap.ROUND);
            }
            this.f.setAlpha((int) (255.0f * f * this.h));
            vi9 vi9Var4 = this.d;
            vi9Var4.r = this.f;
            vi9Var4.a(canvas);
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s = null;
        }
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
        textViewArr[0].setTranslationY(-an.M(4.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new jg6(this, (byte) 15));
        this.s.addListener(new v48(this, (byte) 9));
        this.s.setInterpolator(c93.h);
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
        textViewArr[0].setBackground(onClickListener == null ? null : fqd.d0(822083583, 7, -1));
    }

    public void setSubtitle(CharSequence charSequence) {
        b(charSequence, false);
    }
}
