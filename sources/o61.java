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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o61 extends FrameLayout implements hqb {
    public float[] E;
    public final /* synthetic */ a71 F;
    public final hn a;
    public final TextView[] b;
    public final RectF c;
    public final zb6 d;
    public Float e;
    public Float f;
    public final lm h;
    public final lm n;
    public final lm r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o61(a71 a71Var, Context context) {
        super(context);
        this.F = a71Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new zb6();
        t43 t43Var = t43.h;
        this.h = new lm(450L, this, t43Var);
        this.n = new lm(450L, this, t43Var);
        this.r = new lm(450L, this, t43Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        hn hnVar = new hn(context, false, false, false);
        this.a = hnVar;
        hnVar.b(0.35f, 350L, t43Var);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(20.0f));
        hnVar.setText(sc6.M0(2131744465, null));
        hnVar.setGravity(17);
        nrb.U(hnVar, pqb.G6, null);
        addView(hnVar, que.e(-2, 26, 49));
        int i = 0;
        while (i < 3) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(sc6.M0(2131744464, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(sc6.M0(2131744462, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(sc6.M0(2131744470, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            nrb.X(this.b[i], pqb.B6, null);
            addView(this.b[i], que.d(-2, -2.0f, 17, 0.0f, i == 2 ? 12.0f : -6.0f, 0.0f, 0.0f));
            i++;
        }
        this.d.f(pqb.w0(null, pqb.z8, false), pqb.p1(0.2f, pqb.w0(null, pqb.B6, false)));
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
        float[] fArr = this.E;
        if (fArr == null) {
            fArr = new float[8];
            this.E = fArr;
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

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z8));
    }

    public final void b(float f, float f2, boolean z) {
        this.a.setText(z ? sc6.M0(2131744465, null) : sc6.M0(2131744471, null));
        if (z) {
            TextView[] textViewArr = this.b;
            if (f < 0.01f) {
                textViewArr[1].setText(sc6.a0(null, null, 2131744461, a71.j0(f)));
            } else {
                textViewArr[1].setText(sc6.a0(null, null, 2131744462, a71.j0(f)));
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
        boolean z = System.currentTimeMillis() - this.F.b0 > 40;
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
            textView.setTranslationY(z ? 0.0f : gl.M(8.0f));
            invalidate();
            return;
        }
        if (!z) {
            textView.animate().alpha(0.0f).translationY(gl.M(8.0f)).setListener(new dg4(textView)).setInterpolator(t43.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: n61
                public final /* synthetic */ o61 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    o61 o61Var = this.b;
                    switch (b2) {
                        case 0:
                            o61Var.invalidate();
                            break;
                        default:
                            o61Var.invalidate();
                            break;
                    }
                }
            }).start();
            return;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
            textView.setTranslationY(gl.M(8.0f));
        }
        textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(t43.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: n61
            public final /* synthetic */ o61 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                o61 o61Var = this.b;
                switch (b2) {
                    case 0:
                        o61Var.invalidate();
                        break;
                    default:
                        o61Var.invalidate();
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
        lm lmVar = this.h;
        float e2 = lmVar.e(false, floatValue);
        Float f2 = this.f;
        float e3 = this.n.e(false, f2 == null ? 0.0f : f2.floatValue());
        int i2 = pqb.z8;
        int w0 = pqb.w0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(w0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = gl.P;
        RectF rectF3 = this.c;
        float f3 = 1.0f - e;
        rectF2.set(Math.max((Math.max(gl.M(4.0f), rectF3.width() * e3) * f3) + rectF3.left, (Math.max(gl.M(4.0f), rectF3.width() * e2) * f3) + rectF3.left) + gl.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left >= rectF2.right || rectF2.width() <= gl.M(3.0f)) {
            rectF = rectF3;
        } else {
            rectF = rectF3;
            a(gl.M(gl.V1(e, 1, 2)), gl.M(2.0f), canvas, paint, rectF2);
        }
        zb6 zb6Var = this.d;
        zb6Var.e(rectF);
        zb6Var.setAlpha((int) (255.0f * alpha * e));
        zb6Var.draw(canvas);
        int i3 = pqb.h7;
        int f4 = en2.f(0.75f, pqb.w0(null, i3, false), pqb.w0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f4);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(gl.M(4.0f), rectF.width() * e2) * f3) + rectF.left + gl.M(1.0f), rectF.top, (Math.max(gl.M(4.0f), rectF.width() * e3) * f3) + rectF.left, rectF.bottom);
        if (rectF2.width() > gl.M(3.0f)) {
            i = i3;
            a(gl.M(1.0f), gl.M(e3 > 0.97f ? 2.0f : 1.0f), canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int w02 = pqb.w0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(w02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f5 = rectF.left;
        rectF2.set(f5, rectF.top, (Math.max(gl.M(4.0f), rectF.width() * e2) * f3) + f5, rectF.bottom);
        a(gl.M(2.0f), gl.M(e2 > 0.97f ? 2.0f : 1.0f), canvas, paint3, rectF2);
        if (e > 0.0f || lmVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(gl.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        int M = gl.M(72.0f);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i3 >= textViewArr.length) {
                setMeasuredDimension(size, M + i4);
                this.c.set((size - min) / 2.0f, r8 - gl.M(30.0f), (size + min) / 2.0f, r8 - gl.M(26.0f));
                return;
            }
            i4 = Math.max(i4, textViewArr[i3].getMeasuredHeight() - (i3 == 2 ? gl.M(16.0f) : 0));
            i3++;
        }
    }

    @Override // hqb
    public final void updateColors() {
        try {
            zb6 zb6Var = this.d;
            if (zb6Var != null) {
                zb6Var.f(pqb.w0(null, pqb.z8, false), pqb.p1(0.2f, pqb.w0(null, pqb.B6, false)));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
