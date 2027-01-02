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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class c98 extends FrameLayout {
    public final id0 a;
    public final xg0 b;
    public final TextView[] c;
    public r39 d;
    public final e98 e;
    public Paint f;
    public float h;
    public boolean n;
    public boolean r;
    public ValueAnimator s;

    public c98(Context context, e98 e98Var) {
        super(context);
        this.c = new TextView[2];
        this.e = e98Var;
        id0 id0Var = new id0((byte) 8, context, this);
        this.a = id0Var;
        id0Var.setRoundRadius(pm.M(16.0f));
        addView(id0Var, f2i.d(32, 32.0f, 0, 12.0f, 2.0f, 0.0f, 0.0f));
        setClipChildren(false);
        xg0 xg0Var = new xg0(context, (byte) 3);
        this.b = xg0Var;
        xg0Var.setTextSize(14);
        xg0Var.setTypeface(pm.o());
        xg0Var.setMaxLines(1);
        xg0Var.setEllipsizeByGradient(pm.M(4.0f));
        xg0Var.setPivotX(0.0f);
        jq7.i(xg0Var);
        addView(xg0Var, f2i.d(-2, -2.0f, 0, 54.0f, 0.0f, 86.0f, 0.0f));
        for (int i = 0; i < 2; i++) {
            this.c[i] = new TextView(context);
            this.c[i].setTextSize(1, 12.0f);
            this.c[i].setMaxLines(1);
            this.c[i].setSingleLine(true);
            this.c[i].setEllipsize(TextUtils.TruncateAt.MIDDLE);
            this.c[i].setTextColor(-1);
            this.c[i].setPadding(pm.M(3.0f), 0, pm.M(3.0f), pm.M(1.0f));
            addView(this.c[i], f2i.d(-2, -2.0f, 0, 51.0f, 18.0f, 83.0f, 0.0f));
        }
        this.b.setTextColor(-1);
    }

    public final void a(float f, Canvas canvas, RectF rectF, boolean z) {
        boolean z2;
        float f2;
        n3b n3bVar;
        e98 e98Var = this.e;
        if ((e98Var == null || e98Var.b == null) && this.h == 0.0f) {
            return;
        }
        if (e98Var == null || (n3bVar = e98Var.b) == null || n3bVar.M) {
            if (this.n) {
                this.n = false;
                this.r = this.d.f < 0.2f;
            }
            if (!this.r) {
                this.h = Utilities.i(this.h - ((1000.0f / pm.r) / 300.0f), 1.0f, 0.0f);
            }
            z2 = true;
            f2 = 1.0f;
        } else {
            this.h = 1.0f;
            f2 = n3bVar.h;
            if (!this.n) {
                this.n = true;
            }
            z2 = false;
        }
        r39 r39Var = this.d;
        id0 id0Var = this.a;
        if (r39Var == null) {
            r39 r39Var2 = new r39(id0Var);
            this.d = r39Var2;
            r39Var2.d(null, true, false);
        }
        this.d.q = 0;
        ImageReceiver imageReceiver = id0Var.getImageReceiver();
        float t = s98.t(1.0f, this.h, pm.M(6.0f), pm.M(3.0f));
        this.d.f((int) (rectF.left - t), (int) (rectF.top - t), (int) (rectF.right + t), (int) (rectF.bottom + t));
        this.d.e(true, z2 ? 1.0f : Utilities.i(f2, 1.0f, 0.0f));
        if (this.r && z2 && this.d.f >= 0.9f) {
            this.h = Utilities.i(this.h - ((1000.0f / pm.r) / 300.0f), 1.0f, 0.0f);
        }
        if (z) {
            if (f != 1.0f) {
                Paint t2 = c4b.t(imageReceiver, false);
                t2.setAlpha((int) (this.h * 255.0f));
                r39 r39Var3 = this.d;
                r39Var3.r = t2;
                r39Var3.a(canvas);
            }
            if (this.f == null) {
                Paint paint = new Paint(1);
                this.f = paint;
                paint.setColor(-1);
                this.f.setStrokeWidth(pm.M(2.0f));
                this.f.setStyle(Paint.Style.STROKE);
                this.f.setStrokeCap(Paint.Cap.ROUND);
            }
            this.f.setAlpha((int) (255.0f * f * this.h));
            r39 r39Var4 = this.d;
            r39Var4.r = this.f;
            r39Var4.a(canvas);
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
        textViewArr[0].setTranslationY(-pm.M(4.0f));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.s = ofFloat;
        ofFloat.addUpdateListener(new x46(this, (byte) 15));
        this.s.addListener(new rr7(this, (byte) 10));
        this.s.setInterpolator(q33.h);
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
        textViewArr[0].setBackground(onClickListener == null ? null : eve.d0(822083583, 7, -1));
    }

    public void setSubtitle(CharSequence charSequence) {
        b(charSequence, false);
    }
}
