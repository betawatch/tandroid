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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u71 extends FrameLayout implements tue {
    public float[] H;
    public final /* synthetic */ h81 I;
    public final xo a;
    public final TextView[] b;
    public final RectF c;
    public final ge6 d;
    public Float e;
    public Float f;
    public final un h;
    public final un n;
    public final un r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u71(h81 h81Var, Context context) {
        super(context);
        this.I = h81Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new ge6();
        t43 t43Var = t43.h;
        this.h = new un(450L, this, t43Var);
        this.n = new un(450L, this, t43Var);
        this.r = new un(450L, this, t43Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        xo xoVar = new xo(context, false, false, false);
        this.a = xoVar;
        xoVar.b(0.35f, 350L, t43Var);
        xoVar.setTypeface(pm.o());
        xoVar.setTextSize(pm.M(20.0f));
        xoVar.setText(rf6.M0(2131744234, null));
        xoVar.setGravity(17);
        bwe.U(xoVar, ave.A6, null);
        addView(xoVar, g2i.e(-2, 26, 49));
        int i = 0;
        while (i < 3) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(rf6.M0(2131744233, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(rf6.M0(2131744231, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(rf6.M0(2131744239, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            bwe.X(this.b[i], ave.v6, null);
            addView(this.b[i], g2i.d(-2, -2.0f, 17, 0.0f, i == 2 ? 12.0f : -6.0f, 0.0f, 0.0f));
            i++;
        }
        this.d.f(ave.v0(null, ave.t8, false), ave.q1(0.2f, ave.v0(null, ave.v6, false)));
        this.d.j(4.0f);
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

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.t8));
    }

    public final void b(float f, float f2, boolean z) {
        this.a.setText(z ? rf6.M0(2131744234, null) : rf6.M0(2131744240, null));
        if (z) {
            TextView[] textViewArr = this.b;
            if (f < 0.01f) {
                textViewArr[1].setText(rf6.a0(null, null, 2131744230, h81.s0(f)));
            } else {
                textViewArr[1].setText(rf6.a0(null, null, 2131744231, h81.s0(f)));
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
            textView.setTranslationY(z ? 0.0f : pm.M(8.0f));
            invalidate();
            return;
        }
        if (!z) {
            textView.animate().alpha(0.0f).translationY(pm.M(8.0f)).setListener(new ij4(textView)).setInterpolator(t43.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: t71
                public final /* synthetic */ u71 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    u71 u71Var = this.b;
                    switch (b2) {
                        case 0:
                            u71Var.invalidate();
                            break;
                        default:
                            u71Var.invalidate();
                            break;
                    }
                }
            }).start();
            return;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
            textView.setTranslationY(pm.M(8.0f));
        }
        textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(t43.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: t71
            public final /* synthetic */ u71 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                u71 u71Var = this.b;
                switch (b2) {
                    case 0:
                        u71Var.invalidate();
                        break;
                    default:
                        u71Var.invalidate();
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
        un unVar = this.h;
        float f3 = unVar.f(false, floatValue);
        Float f4 = this.f;
        float f5 = this.n.f(false, f4 == null ? 0.0f : f4.floatValue());
        int i2 = ave.t8;
        int v0 = ave.v0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(v0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = pm.P;
        RectF rectF3 = this.c;
        float f6 = 1.0f - f;
        rectF2.set(Math.max((Math.max(pm.M(4.0f), rectF3.width() * f5) * f6) + rectF3.left, (Math.max(pm.M(4.0f), rectF3.width() * f3) * f6) + rectF3.left) + pm.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left >= rectF2.right || rectF2.width() <= pm.M(3.0f)) {
            rectF = rectF3;
        } else {
            rectF = rectF3;
            a(pm.M(pm.Y1(f, 1, 2)), pm.M(2.0f), canvas, paint, rectF2);
        }
        ge6 ge6Var = this.d;
        ge6Var.e(rectF);
        ge6Var.setAlpha((int) (255.0f * alpha * f));
        ge6Var.draw(canvas);
        int i3 = ave.b7;
        int f7 = en2.f(0.75f, ave.v0(null, i3, false), ave.v0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f7);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(pm.M(4.0f), rectF.width() * f3) * f6) + rectF.left + pm.M(1.0f), rectF.top, (Math.max(pm.M(4.0f), rectF.width() * f5) * f6) + rectF.left, rectF.bottom);
        if (rectF2.width() > pm.M(3.0f)) {
            i = i3;
            a(pm.M(1.0f), pm.M(f5 > 0.97f ? 2.0f : 1.0f), canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int v02 = ave.v0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(v02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f8 = rectF.left;
        rectF2.set(f8, rectF.top, (Math.max(pm.M(4.0f), rectF.width() * f3) * f6) + f8, rectF.bottom);
        a(pm.M(2.0f), pm.M(f3 > 0.97f ? 2.0f : 1.0f), canvas, paint3, rectF2);
        if (f > 0.0f || unVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(pm.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        int M = pm.M(72.0f);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i3 >= textViewArr.length) {
                setMeasuredDimension(size, M + i4);
                this.c.set((size - min) / 2.0f, r8 - pm.M(30.0f), (size + min) / 2.0f, r8 - pm.M(26.0f));
                return;
            }
            i4 = Math.max(i4, textViewArr[i3].getMeasuredHeight() - (i3 == 2 ? pm.M(16.0f) : 0));
            i3++;
        }
    }

    @Override // tue
    public final void updateColors() {
        try {
            ge6 ge6Var = this.d;
            if (ge6Var != null) {
                ge6Var.f(ave.v0(null, ave.t8, false), ave.q1(0.2f, ave.v0(null, ave.v6, false)));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
