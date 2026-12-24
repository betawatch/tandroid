// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q91 extends FrameLayout implements e8c {
    public float[] H;
    public final /* synthetic */ da1 I;
    public final kp a;
    public final TextView[] b;
    public final RectF c;
    public final do6 d;
    public Float e;
    public Float f;
    public final io h;
    public final io n;
    public final io r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q91(da1 da1Var, Context context) {
        super(context);
        this.I = da1Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new do6();
        m93 m93Var = m93.h;
        this.h = new io(450L, this, m93Var);
        this.n = new io(450L, this, m93Var);
        this.r = new io(450L, this, m93Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        kp kpVar = new kp(context, false, false, false);
        this.a = kpVar;
        kpVar.b(0.35f, 350L, m93Var);
        kpVar.setTypeface(cn.o());
        kpVar.setTextSize(cn.M(20.0f));
        kpVar.setText(xo6.M0(2131744266, null));
        kpVar.setGravity(17);
        n9c.U(kpVar, l8c.A6, null);
        addView(kpVar, mgf.e(-2, 26, 49));
        int i = 0;
        while (i < 3) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(xo6.M0(2131744265, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(xo6.M0(2131744263, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(xo6.M0(2131744271, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            n9c.X(this.b[i], l8c.v6, null);
            addView(this.b[i], mgf.d(-2, -2.0f, 17, 0.0f, i == 2 ? 12.0f : -6.0f, 0.0f, 0.0f));
            i++;
        }
        this.d.g(l8c.v0(null, l8c.t8, false), l8c.q1(0.2f, l8c.v0(null, l8c.v6, false)));
        this.d.k(4.0f);
        this.d.setCallback(this);
    }

    public final void a(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        Path path = this.y;
        if (path == null) {
            this.y = new Path();
        } else {
            path.rewind();
        }
        float[] fArr = this.H;
        if (fArr == null) {
            fArr = new float[8];
            this.H = fArr;
        }
        fArr[7] = f;
        fArr[6] = f;
        fArr[1] = f;
        fArr[0] = f;
        fArr[5] = f2;
        fArr[4] = f2;
        fArr[3] = f2;
        fArr[2] = f2;
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t8));
    }

    public final void b(float f, float f2, boolean z) {
        this.a.setText(z ? xo6.M0(2131744266, null) : xo6.M0(2131744272, null));
        if (z) {
            TextView[] textViewArr = this.b;
            if (f < 0.01f) {
                textViewArr[1].setText(xo6.a0(null, null, 2131744262, da1.s0(f)));
            } else {
                textViewArr[1].setText(xo6.a0(null, null, 2131744263, da1.s0(f)));
            }
            c(1);
        } else {
            c(2);
        }
        this.e = Float.valueOf(f);
        this.f = Float.valueOf(f2);
        invalidate();
    }

    public final void c(int i) {
        boolean z = System.currentTimeMillis() - this.I.e0 > 40;
        TextView[] textViewArr = this.b;
        d(textViewArr[0], i == 0, z);
        d(textViewArr[1], i == 1, z);
        d(textViewArr[2], i == 2, z);
    }

    public final void d(TextView textView, boolean z, boolean z2) {
        if (textView == null) {
            return;
        }
        if (textView.getParent() == null) {
            z2 = false;
        }
        textView.animate().setListener(null).cancel();
        final byte b = 1;
        if (!z2) {
            textView.setVisibility(z ? (byte) 0 : (byte) 4);
            textView.setTag(z ? 1 : null);
            textView.setAlpha(z ? 1.0f : 0.0f);
            textView.setTranslationY(z ? 0.0f : cn.M(8.0f));
            invalidate();
            return;
        }
        if (!z) {
            textView.animate().alpha(0.0f).translationY(cn.M(8.0f)).setListener(new yp4(textView)).setInterpolator(m93.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: p91
                public final /* synthetic */ q91 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    q91 q91Var = this.b;
                    switch (b2) {
                        case 0:
                            q91Var.invalidate();
                            break;
                        default:
                            q91Var.invalidate();
                            break;
                    }
                }
            }).start();
            return;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
            textView.setTranslationY(cn.M(8.0f));
        }
        textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(m93.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: p91
            public final /* synthetic */ q91 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                q91 q91Var = this.b;
                switch (b2) {
                    case 0:
                        q91Var.invalidate();
                        break;
                    default:
                        q91Var.invalidate();
                        break;
                }
            }
        }).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        int i;
        float alpha = 1.0f - this.b[2].getAlpha();
        float f = this.r.f(false, this.e == null ? 1.0f : 0.0f);
        Float f2 = this.e;
        float floatValue = f2 == null ? 0.0f : f2.floatValue();
        io ioVar = this.h;
        float f3 = ioVar.f(false, floatValue);
        Float f4 = this.f;
        float f5 = this.n.f(false, f4 == null ? 0.0f : f4.floatValue());
        int i2 = l8c.t8;
        int v0 = l8c.v0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(v0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = cn.P;
        RectF rectF3 = this.c;
        float f6 = 1.0f - f;
        rectF2.set(Math.max((Math.max(cn.M(4.0f), rectF3.width() * f5) * f6) + rectF3.left, (Math.max(cn.M(4.0f), rectF3.width() * f3) * f6) + rectF3.left) + cn.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left >= rectF2.right || rectF2.width() <= cn.M(3.0f)) {
            rectF = rectF3;
        } else {
            rectF = rectF3;
            a(cn.M(cn.Y1(f, 1, 2)), cn.M(2.0f), canvas, paint, rectF2);
        }
        do6 do6Var = this.d;
        do6Var.f(rectF);
        do6Var.setAlpha((int) (255.0f * alpha * f));
        do6Var.draw(canvas);
        int i3 = l8c.b7;
        int f7 = or2.f(0.75f, l8c.v0(null, i3, false), l8c.v0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f7);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(cn.M(4.0f), rectF.width() * f3) * f6) + rectF.left + cn.M(1.0f), rectF.top, (Math.max(cn.M(4.0f), rectF.width() * f5) * f6) + rectF.left, rectF.bottom);
        if (rectF2.width() > cn.M(3.0f)) {
            i = i3;
            a(cn.M(1.0f), cn.M(f5 > 0.97f ? 2.0f : 1.0f), canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int v02 = l8c.v0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(v02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f8 = rectF.left;
        rectF2.set(f8, rectF.top, (Math.max(cn.M(4.0f), rectF.width() * f3) * f6) + f8, rectF.bottom);
        a(cn.M(2.0f), cn.M(f3 > 0.97f ? 2.0f : 1.0f), canvas, paint3, rectF2);
        if (f > 0.0f || ioVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(cn.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        int M = cn.M(72.0f);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i3 >= textViewArr.length) {
                setMeasuredDimension(size, M + i4);
                this.c.set((size - min) / 2.0f, r8 - cn.M(30.0f), (size + min) / 2.0f, r8 - cn.M(26.0f));
                return;
            }
            i4 = Math.max(i4, textViewArr[i3].getMeasuredHeight() - (i3 == 2 ? cn.M(16.0f) : 0));
            i3++;
        }
    }

    @Override // e8c
    public final void updateColors() {
        try {
            do6 do6Var = this.d;
            if (do6Var != null) {
                do6Var.g(l8c.v0(null, l8c.t8, false), l8c.q1(0.2f, l8c.v0(null, l8c.v6, false)));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
