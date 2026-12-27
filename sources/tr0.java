// default package

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class tr0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final go c;
    public final en d;
    public jr e;
    public final rr0[] f;
    public rr0 h;
    public qhe n;
    public Runnable r;

    public tr0(Context context, krd krdVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        d93 d93Var = d93.h;
        this.c = new go(this, 0L, 320L, d93Var);
        this.d = new en(this, 320L, d93Var, 0);
        jr jrVar = new jr((byte) 2, false);
        jrVar.c = new sr0();
        jrVar.d = new sr0();
        this.e = jrVar;
        this.f = new rr0[]{new rr0(this), new rr0(this)};
        setWillNotDraw(false);
        paint2.setColor(ord.q1(0.1f, -16777216));
        jr jrVar2 = this.e;
        int u0 = ord.u0(ord.X5, krdVar);
        jrVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(hp hpVar, sr0 sr0Var, boolean z) {
        hpVar.a();
        if (sr0Var.f == 0) {
            hpVar.t(sr0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) sr0Var.e);
        spannableStringBuilder.setSpan(new ao(sr0Var.f, 1.4f, hpVar.a.getFontMetricsInt()), 0, 1, 33);
        hpVar.t(spannableStringBuilder, z, true);
    }

    public final rr0 a(float f, float f2) {
        int i = 0;
        while (true) {
            rr0[] rr0VarArr = this.f;
            if (i >= rr0VarArr.length) {
                return null;
            }
            jr jrVar = this.e;
            sr0 sr0Var = (sr0) (i == 0 ? jrVar.c : jrVar.d);
            if (rr0VarArr[i].a.contains(f, f2) && sr0Var.a && sr0Var.b) {
                return rr0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dh1 dh1Var;
        float f;
        float f2;
        lm2 lm2Var;
        float f3;
        float f4;
        float f5;
        float f6;
        tr0 tr0Var;
        e4a e4aVar;
        int i;
        tr0 tr0Var2 = this;
        float height = tr0Var2.getHeight() - tr0Var2.c.f(false, tr0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, tr0Var2.getWidth(), height, tr0Var2.b);
        int a = tr0Var2.d.a(tr0Var2.e.b, false);
        Paint paint = tr0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, tr0Var2.getWidth(), tr0Var2.getHeight(), paint);
        float f7 = height;
        String str = ((sr0) tr0Var2.e.d).i;
        rr0[] rr0VarArr = tr0Var2.f;
        int i2 = 1;
        int i3 = rr0VarArr[1].b.c < rr0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            rr0 rr0Var = rr0VarArr[i4];
            jr jrVar = tr0Var2.e;
            sr0 sr0Var = (sr0) (i4 == 0 ? jrVar.c : jrVar.d);
            go goVar = rr0Var.b;
            dh1 dh1Var2 = rr0Var.p;
            Paint paint2 = rr0Var.k;
            e4a e4aVar2 = rr0Var.n;
            lm2 lm2Var2 = rr0Var.o;
            en enVar = rr0Var.g;
            hp hpVar = rr0Var.l;
            rr0[] rr0VarArr2 = rr0VarArr;
            RectF rectF = rr0Var.a;
            float f8 = f7;
            float e = goVar.e(sr0Var.a);
            boolean z = sr0Var.a;
            int i5 = i3;
            go goVar2 = rr0Var.c;
            int i6 = i4;
            if (z) {
                jr jrVar2 = tr0Var2.e;
                dh1Var = dh1Var2;
                if (((sr0) jrVar2.d).a && ((sr0) jrVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                f2 = goVar2.f(false, f);
            } else {
                f2 = goVar2.c;
                dh1Var = dh1Var2;
            }
            boolean z2 = sr0Var.a;
            go goVar3 = rr0Var.d;
            if (z2) {
                jr jrVar3 = tr0Var2.e;
                lm2Var = lm2Var2;
                if (((sr0) jrVar3.d).a && ((sr0) jrVar3.c).a) {
                    f3 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f3 = 0.0f;
                }
                f4 = goVar3.f(false, f3);
            } else {
                f4 = goVar3.c;
                lm2Var = lm2Var2;
            }
            boolean z3 = sr0Var.a;
            go goVar4 = rr0Var.e;
            if (z3) {
                jr jrVar4 = tr0Var2.e;
                f5 = goVar4.f(false, (((sr0) jrVar4.d).a && ((sr0) jrVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                f5 = goVar4.c;
            }
            float V1 = an.V1((getWidth() - an.M(26.0f)) / 2.0f, getWidth() - an.M(16.0f), f5);
            float M = an.M(44.0f);
            float f9 = V1 / 2.0f;
            float V12 = an.V1(an.M(8.0f), ((getWidth() - an.M(26.0f)) / 2.0f) + an.M(18.0f), f2) + f9;
            float f10 = M / 2.0f;
            float Y1 = f8 + an.Y1(f4, an.M(7.0f), an.M(58.0f)) + f10;
            rectF.set(V12 - f9, Y1 - f10, f9 + V12, f10 + Y1);
            float e2 = rr0Var.h.e(sr0Var.c);
            float e3 = rr0Var.i.e(sr0Var.d);
            canvas.save();
            float V13 = an.V1(0.7f, 1.0f, e) * rr0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(ord.q1(e, rr0Var.f.a(sr0Var.g, false)));
            canvas.drawRoundRect(rectF, an.M(9.0f), an.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f11 = 1.0f - e2;
                float V14 = an.V1(0.75f, 1.0f, f11);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, an.M(-10.0f) * e2);
                float f12 = f11 * e;
                int q1 = ord.q1(f12, enVar.a(sr0Var.h, false));
                if (hpVar.a0 != q1) {
                    hpVar.a0 = q1;
                    hpVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                hpVar.u(ord.q1(f12, enVar.a(sr0Var.h, false)));
                hpVar.p(rectF);
                hpVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = an.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * an.M(10.0f));
                lm2 lm2Var3 = lm2Var;
                lm2Var3.b(ord.q1(e2 * e, enVar.a(sr0Var.h, false)));
                lm2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                lm2Var3.draw(canvas);
                canvas.restore();
                f6 = 0.0f;
            } else {
                f6 = 0.0f;
            }
            if (e3 > f6) {
                int q12 = ord.q1(e * e3, enVar.a(sr0Var.h, false));
                dh1 dh1Var3 = dh1Var;
                dh1Var3.b(q12, 64);
                tr0Var = this;
                dh1Var3.a(an.M(8.0f), canvas, rectF, tr0Var);
            } else {
                tr0Var = this;
            }
            if (rr0Var.m != ord.q1(0.15f, sr0Var.h)) {
                int q13 = ord.q1(0.15f, sr0Var.h);
                rr0Var.m = q13;
                e4aVar = e4aVar2;
                i = 1;
                ord.G1(e4aVar, q13, true);
            } else {
                e4aVar = e4aVar2;
                i = 1;
            }
            e4aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            e4aVar.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            tr0Var2 = tr0Var;
            i2 = i;
            rr0VarArr = rr0VarArr2;
            f7 = f8;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        jr jrVar = this.e;
        boolean z = ((sr0) jrVar.c).a;
        int i = (z || ((sr0) jrVar.d).a) ? 1 : 0;
        if (z) {
            sr0 sr0Var = (sr0) jrVar.d;
            if (sr0Var.a && ("top".equalsIgnoreCase(sr0Var.i) || "bottom".equalsIgnoreCase(((sr0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? an.M(58.0f) : an.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(109.0f) + 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qhe qheVar;
        if (motionEvent.getAction() == 0) {
            rr0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                rr0 a2 = a(motionEvent.getX(), motionEvent.getY());
                rr0 rr0Var = this.h;
                if (a2 == rr0Var && (qheVar = this.n) != null) {
                    qheVar.a(Boolean.valueOf(rr0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(qhe qheVar) {
        this.n = qheVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        rr0[] rr0VarArr = this.f;
        rr0 rr0Var = rr0VarArr[0];
        if (rr0Var.n != drawable && rr0Var.o != drawable) {
            rr0 rr0Var2 = rr0VarArr[1];
            if (rr0Var2.n != drawable && rr0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
