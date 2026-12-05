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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m71 extends FrameLayout implements evb {
    public float[] E;
    public final /* synthetic */ y71 F;
    public final vn a;
    public final TextView[] b;
    public final RectF c;
    public final gf6 d;
    public Float e;
    public Float f;
    public final um h;
    public final um n;
    public final um r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    private Path y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m71(y71 y71Var, Context context) {
        super(context);
        this.F = y71Var;
        this.b = new TextView[3];
        this.c = new RectF();
        this.d = new gf6();
        j63 j63Var = j63.h;
        this.h = new um(450L, this, j63Var);
        this.n = new um(450L, this, j63Var);
        this.r = new um(450L, this, j63Var);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        vn vnVar = new vn(context, false, false, false);
        this.a = vnVar;
        vnVar.b(0.35f, 350L, j63Var);
        vnVar.setTypeface(pl.o());
        vnVar.setTextSize(pl.M(20.0f));
        vnVar.setText(ag6.M0(2131744414, null));
        vnVar.setGravity(17);
        jwb.U(vnVar, lvb.G6, null);
        addView(vnVar, j0f.e(-2, 26, 49));
        int i = 0;
        while (i < 3) {
            this.b[i] = new TextView(context);
            this.b[i].setTextSize(1, 13.0f);
            this.b[i].setGravity(17);
            this.b[i].setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
            if (i == 0) {
                this.b[i].setText(ag6.M0(2131744413, null));
            } else if (i == 1) {
                this.b[i].setAlpha(0.0f);
                this.b[i].setText(ag6.M0(2131744411, null));
                this.b[i].setVisibility(4);
            } else if (i == 2) {
                this.b[i].setText(ag6.M0(2131744419, null));
                this.b[i].setAlpha(0.0f);
                this.b[i].setVisibility(4);
            }
            jwb.X(this.b[i], lvb.B6, null);
            addView(this.b[i], j0f.d(-2, -2.0f, 17, 0.0f, i == 2 ? 12.0f : -6.0f, 0.0f, 0.0f));
            i++;
        }
        this.d.f(lvb.w0(null, lvb.z8, false), lvb.p1(0.2f, lvb.w0(null, lvb.B6, false)));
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

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.z8));
    }

    public final void b(float f, float f2, boolean z) {
        this.a.setText(z ? ag6.M0(2131744414, null) : ag6.M0(2131744420, null));
        if (z) {
            TextView[] textViewArr = this.b;
            if (f < 0.01f) {
                textViewArr[1].setText(ag6.a0(null, null, 2131744410, y71.l0(f)));
            } else {
                textViewArr[1].setText(ag6.a0(null, null, 2131744411, y71.l0(f)));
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
            textView.setTranslationY(z ? 0.0f : pl.M(8.0f));
            invalidate();
            return;
        }
        if (!z) {
            textView.animate().alpha(0.0f).translationY(pl.M(8.0f)).setListener(new ki4(textView)).setInterpolator(j63.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l71
                public final /* synthetic */ m71 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    m71 m71Var = this.b;
                    switch (b2) {
                        case 0:
                            m71Var.invalidate();
                            break;
                        default:
                            m71Var.invalidate();
                            break;
                    }
                }
            }).start();
            return;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
            textView.setTranslationY(pl.M(8.0f));
        }
        textView.animate().alpha(1.0f).translationY(0.0f).setInterpolator(j63.h).setDuration(340L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l71
            public final /* synthetic */ m71 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = r2;
                m71 m71Var = this.b;
                switch (b2) {
                    case 0:
                        m71Var.invalidate();
                        break;
                    default:
                        m71Var.invalidate();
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
        um umVar = this.h;
        float e2 = umVar.e(false, floatValue);
        Float f2 = this.f;
        float e3 = this.n.e(false, f2 == null ? 0.0f : f2.floatValue());
        int i2 = lvb.z8;
        int w0 = lvb.w0(null, i2, false);
        Paint paint = this.s;
        paint.setColor(w0);
        paint.setAlpha((int) (paint.getAlpha() * alpha));
        RectF rectF2 = pl.P;
        RectF rectF3 = this.c;
        float f3 = 1.0f - e;
        rectF2.set(Math.max((Math.max(pl.M(4.0f), rectF3.width() * e3) * f3) + rectF3.left, (Math.max(pl.M(4.0f), rectF3.width() * e2) * f3) + rectF3.left) + pl.M(1.0f), rectF3.top, rectF3.right, rectF3.bottom);
        if (rectF2.left >= rectF2.right || rectF2.width() <= pl.M(3.0f)) {
            rectF = rectF3;
        } else {
            rectF = rectF3;
            a(pl.M(pl.W1(e, 1, 2)), pl.M(2.0f), canvas, paint, rectF2);
        }
        gf6 gf6Var = this.d;
        gf6Var.e(rectF);
        gf6Var.setAlpha((int) (255.0f * alpha * e));
        gf6Var.draw(canvas);
        int i3 = lvb.h7;
        int f4 = mo2.f(0.75f, lvb.w0(null, i3, false), lvb.w0(null, i2, false));
        Paint paint2 = this.x;
        paint2.setColor(f4);
        paint2.setAlpha((int) (paint2.getAlpha() * alpha));
        rectF2.set((Math.max(pl.M(4.0f), rectF.width() * e2) * f3) + rectF.left + pl.M(1.0f), rectF.top, (Math.max(pl.M(4.0f), rectF.width() * e3) * f3) + rectF.left, rectF.bottom);
        if (rectF2.width() > pl.M(3.0f)) {
            i = i3;
            a(pl.M(1.0f), pl.M(e3 > 0.97f ? 2.0f : 1.0f), canvas, paint2, rectF2);
        } else {
            i = i3;
        }
        int w02 = lvb.w0(null, i, false);
        Paint paint3 = this.w;
        paint3.setColor(w02);
        paint3.setAlpha((int) (paint3.getAlpha() * alpha));
        float f5 = rectF.left;
        rectF2.set(f5, rectF.top, (Math.max(pl.M(4.0f), rectF.width() * e2) * f3) + f5, rectF.bottom);
        a(pl.M(2.0f), pl.M(e2 > 0.97f ? 2.0f : 1.0f), canvas, paint3, rectF2);
        if (e > 0.0f || umVar.i) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int min = (int) Math.min(pl.M(174.0f), size * 0.8d);
        measureChildren(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
        int M = pl.M(72.0f);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.b;
            if (i3 >= textViewArr.length) {
                setMeasuredDimension(size, M + i4);
                this.c.set((size - min) / 2.0f, r8 - pl.M(30.0f), (size + min) / 2.0f, r8 - pl.M(26.0f));
                return;
            }
            i4 = Math.max(i4, textViewArr[i3].getMeasuredHeight() - (i3 == 2 ? pl.M(16.0f) : 0));
            i3++;
        }
    }

    @Override // evb
    public final void updateColors() {
        try {
            gf6 gf6Var = this.d;
            if (gf6Var != null) {
                gf6Var.f(lvb.w0(null, lvb.z8, false), lvb.p1(0.2f, lvb.w0(null, lvb.B6, false)));
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
