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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q81 extends FrameLayout implements c6c {
    public float[] H;
    public final /* synthetic */ c91 I;
    public final ko a;
    public final TextView[] b;
    public final RectF c;
    public final um6 d;
    public Float e;
    public Float f;
    public final hn h;
    public final hn n;
    public final hn r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q81(c91 c91Var, Context context) {
        super(context);
        this.I = c91Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new um6();
        i83 i83Var = i83.h;
        this.h = new hn(450L, this, i83Var);
        this.n = new hn(450L, this, i83Var);
        this.r = new hn(450L, this, i83Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        ko koVar = new ko(context, false, false, false);
        this.a = koVar;
        koVar.b(0.35f, 350L, i83Var);
        koVar.setTypeface(cm.o());
        koVar.setTextSize(cm.M(20.0f));
        koVar.setText(on6.M0(2131744340, null));
        koVar.setGravity(17);
        m7c.U(koVar, j6c.A6, null);
        addView(koVar, zdf.e(-2, 26, 49));
        int i = 0;
        while (i < 3) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(on6.M0(2131744339, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(on6.M0(2131744337, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(on6.M0(2131744345, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            m7c.X(this.b[i], j6c.v6, null);
            addView(this.b[i], zdf.d(-2, -2.0f, 17, 0.0f, i == 2 ? 12.0f : -6.0f, 0.0f, 0.0f));
            i++;
        }
        this.d.g(j6c.v0(null, j6c.t8, false), j6c.p1(0.2f, j6c.v0(null, j6c.v6, false)));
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

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t8));
    }

    public final void b(float f, float f2, boolean z) {
        this.a.setText(z ? on6.M0(2131744340, null) : on6.M0(2131744346, null));
        if (z) {
            TextView[] textViewArr = this.b;
            if (f < 0.01f) {
                textViewArr[1].setText(on6.a0(null, null, 2131744336, c91.s0(f)));
            } else {
                textViewArr[1].setText(on6.a0(null, null, 2131744337, c91.s0(f)));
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
            textView.setTranslationY(z ? 0.0f : cm.M(8.0f));
            invalidate();
            return;
        }
        if (!z) {
            textView.animate().alpha(0.0f).translationY(cm.M(8.0f)).setListener(new ro4(textView)).setInterpolator(i83.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: p81
                public final /* synthetic */ q81 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    q81 q81Var = this.b;
                    switch (b2) {
                        case 0:
                            q81Var.invalidate();
                            break;
                        default:
                            q81Var.invalidate();
                            break;
                    }
                }
            }).start();
            return;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
            textView.setTranslationY(cm.M(8.0f));
        }
        textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(i83.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: p81
            public final /* synthetic */ q81 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                q81 q81Var = this.b;
                switch (b2) {
                    case 0:
                        q81Var.invalidate();
                        break;
                    default:
                        q81Var.invalidate();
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
        float e = this.r.e(false, this.e == null ? 1.0f : 0.0f);
        Float f = this.e;
        float floatValue = f == null ? 0.0f : f.floatValue();
        hn hnVar = this.h;
        float e2 = hnVar.e(false, floatValue);
        Float f2 = this.f;
        float e3 = this.n.e(false, f2 == null ? 0.0f : f2.floatValue());
        int i2 = j6c.t8;
        int v0 = j6c.v0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(v0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = cm.P;
        RectF rectF3 = this.c;
        float f3 = 1.0f - e;
        rectF2.set(Math.max((Math.max(cm.M(4.0f), rectF3.width() * e3) * f3) + rectF3.left, (Math.max(cm.M(4.0f), rectF3.width() * e2) * f3) + rectF3.left) + cm.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left >= rectF2.right || rectF2.width() <= cm.M(3.0f)) {
            rectF = rectF3;
        } else {
            rectF = rectF3;
            a(cm.M(cm.X1(e, 1, 2)), cm.M(2.0f), canvas, paint, rectF2);
        }
        um6 um6Var = this.d;
        um6Var.f(rectF);
        um6Var.setAlpha((int) (255.0f * alpha * e));
        um6Var.draw(canvas);
        int i3 = j6c.b7;
        int f4 = lq2.f(0.75f, j6c.v0(null, i3, false), j6c.v0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f4);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(cm.M(4.0f), rectF.width() * e2) * f3) + rectF.left + cm.M(1.0f), rectF.top, (Math.max(cm.M(4.0f), rectF.width() * e3) * f3) + rectF.left, rectF.bottom);
        if (rectF2.width() > cm.M(3.0f)) {
            i = i3;
            a(cm.M(1.0f), cm.M(e3 > 0.97f ? 2.0f : 1.0f), canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int v02 = j6c.v0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(v02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f5 = rectF.left;
        rectF2.set(f5, rectF.top, (Math.max(cm.M(4.0f), rectF.width() * e2) * f3) + f5, rectF.bottom);
        a(cm.M(2.0f), cm.M(e2 > 0.97f ? 2.0f : 1.0f), canvas, paint3, rectF2);
        if (e > 0.0f || hnVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(cm.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        int M = cm.M(72.0f);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i3 >= textViewArr.length) {
                setMeasuredDimension(size, M + i4);
                this.c.set((size - min) / 2.0f, r8 - cm.M(30.0f), (size + min) / 2.0f, r8 - cm.M(26.0f));
                return;
            }
            i4 = Math.max(i4, textViewArr[i3].getMeasuredHeight() - (i3 == 2 ? cm.M(16.0f) : 0));
            i3++;
        }
    }

    @Override // c6c
    public final void updateColors() {
        try {
            um6 um6Var = this.d;
            if (um6Var != null) {
                um6Var.g(j6c.v0(null, j6c.t8, false), j6c.p1(0.2f, j6c.v0(null, j6c.v6, false)));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
