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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class gq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final gn c;
    public final fm d;
    public kq e;
    public final eq0[] f;
    public eq0 h;
    public cqc n;
    public Runnable r;

    public gq0(Context context, k0c k0cVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        a73 a73Var = a73.h;
        this.c = new gn(this, 0L, 320L, a73Var);
        this.d = new fm(this, 320L, a73Var, 0);
        kq kqVar = new kq((byte) 2, false);
        kqVar.c = new fq0();
        kqVar.d = new fq0();
        this.e = kqVar;
        this.f = new eq0[]{new eq0(this), new eq0(this)};
        setWillNotDraw(false);
        paint2.setColor(p0c.p1(0.1f, -16777216));
        kq kqVar2 = this.e;
        int u0 = p0c.u0(p0c.X5, k0cVar);
        kqVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(io ioVar, fq0 fq0Var, boolean z) {
        ioVar.a();
        if (fq0Var.f == 0) {
            ioVar.t(fq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) fq0Var.e);
        spannableStringBuilder.setSpan(new bn(fq0Var.f, 1.4f, ioVar.a.getFontMetricsInt()), 0, 1, 33);
        ioVar.t(spannableStringBuilder, z, true);
    }

    public final eq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            eq0[] eq0VarArr = this.f;
            if (i >= eq0VarArr.length) {
                return null;
            }
            kq kqVar = this.e;
            fq0 fq0Var = (fq0) (i == 0 ? kqVar.c : kqVar.d);
            if (eq0VarArr[i].a.contains(f, f2) && fq0Var.a && fq0Var.b) {
                return eq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qf1 qf1Var;
        float f;
        float f2;
        nk2 nk2Var;
        float f3;
        float f4;
        float f5;
        float f6;
        gq0 gq0Var;
        tx9 tx9Var;
        int i;
        gq0 gq0Var2 = this;
        float height = gq0Var2.getHeight() - gq0Var2.c.f(false, gq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, gq0Var2.getWidth(), height, gq0Var2.b);
        int a = gq0Var2.d.a(gq0Var2.e.b, false);
        Paint paint = gq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, gq0Var2.getWidth(), gq0Var2.getHeight(), paint);
        float f7 = height;
        String str = ((fq0) gq0Var2.e.d).i;
        eq0[] eq0VarArr = gq0Var2.f;
        int i2 = 1;
        int i3 = eq0VarArr[1].b.c < eq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            eq0 eq0Var = eq0VarArr[i4];
            kq kqVar = gq0Var2.e;
            fq0 fq0Var = (fq0) (i4 == 0 ? kqVar.c : kqVar.d);
            gn gnVar = eq0Var.b;
            qf1 qf1Var2 = eq0Var.p;
            Paint paint2 = eq0Var.k;
            tx9 tx9Var2 = eq0Var.n;
            nk2 nk2Var2 = eq0Var.o;
            fm fmVar = eq0Var.g;
            io ioVar = eq0Var.l;
            eq0[] eq0VarArr2 = eq0VarArr;
            RectF rectF = eq0Var.a;
            float f8 = f7;
            float e = gnVar.e(fq0Var.a);
            boolean z = fq0Var.a;
            int i5 = i3;
            gn gnVar2 = eq0Var.c;
            int i6 = i4;
            if (z) {
                kq kqVar2 = gq0Var2.e;
                qf1Var = qf1Var2;
                if (((fq0) kqVar2.d).a && ((fq0) kqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                f2 = gnVar2.f(false, f);
            } else {
                f2 = gnVar2.c;
                qf1Var = qf1Var2;
            }
            boolean z2 = fq0Var.a;
            gn gnVar3 = eq0Var.d;
            if (z2) {
                kq kqVar3 = gq0Var2.e;
                nk2Var = nk2Var2;
                if (((fq0) kqVar3.d).a && ((fq0) kqVar3.c).a) {
                    f3 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f3 = 0.0f;
                }
                f4 = gnVar3.f(false, f3);
            } else {
                f4 = gnVar3.c;
                nk2Var = nk2Var2;
            }
            boolean z3 = fq0Var.a;
            gn gnVar4 = eq0Var.e;
            if (z3) {
                kq kqVar4 = gq0Var2.e;
                f5 = gnVar4.f(false, (((fq0) kqVar4.d).a && ((fq0) kqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                f5 = gnVar4.c;
            }
            float V1 = bm.V1((getWidth() - bm.M(26.0f)) / 2.0f, getWidth() - bm.M(16.0f), f5);
            float M = bm.M(44.0f);
            float f9 = V1 / 2.0f;
            float V12 = bm.V1(bm.M(8.0f), ((getWidth() - bm.M(26.0f)) / 2.0f) + bm.M(18.0f), f2) + f9;
            float f10 = M / 2.0f;
            float Y1 = f8 + bm.Y1(f4, bm.M(7.0f), bm.M(58.0f)) + f10;
            rectF.set(V12 - f9, Y1 - f10, f9 + V12, f10 + Y1);
            float e2 = eq0Var.h.e(fq0Var.c);
            float e3 = eq0Var.i.e(fq0Var.d);
            canvas.save();
            float V13 = bm.V1(0.7f, 1.0f, e) * eq0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(p0c.p1(e, eq0Var.f.a(fq0Var.g, false)));
            canvas.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f11 = 1.0f - e2;
                float V14 = bm.V1(0.75f, 1.0f, f11);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, bm.M(-10.0f) * e2);
                float f12 = f11 * e;
                int p1 = p0c.p1(f12, fmVar.a(fq0Var.h, false));
                if (ioVar.a0 != p1) {
                    ioVar.a0 = p1;
                    ioVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                ioVar.u(p0c.p1(f12, fmVar.a(fq0Var.h, false)));
                ioVar.p(rectF);
                ioVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = bm.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * bm.M(10.0f));
                nk2 nk2Var3 = nk2Var;
                nk2Var3.b(p0c.p1(e2 * e, fmVar.a(fq0Var.h, false)));
                nk2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                nk2Var3.draw(canvas);
                canvas.restore();
                f6 = 0.0f;
            } else {
                f6 = 0.0f;
            }
            if (e3 > f6) {
                int p12 = p0c.p1(e * e3, fmVar.a(fq0Var.h, false));
                qf1 qf1Var3 = qf1Var;
                qf1Var3.b(p12, 64);
                gq0Var = this;
                qf1Var3.a(bm.M(8.0f), canvas, rectF, gq0Var);
            } else {
                gq0Var = this;
            }
            if (eq0Var.m != p0c.p1(0.15f, fq0Var.h)) {
                int p13 = p0c.p1(0.15f, fq0Var.h);
                eq0Var.m = p13;
                tx9Var = tx9Var2;
                i = 1;
                p0c.F1(tx9Var, p13, true);
            } else {
                tx9Var = tx9Var2;
                i = 1;
            }
            tx9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            tx9Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            gq0Var2 = gq0Var;
            i2 = i;
            eq0VarArr = eq0VarArr2;
            f7 = f8;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        kq kqVar = this.e;
        boolean z = ((fq0) kqVar.c).a;
        int i = (z || ((fq0) kqVar.d).a) ? 1 : 0;
        if (z) {
            fq0 fq0Var = (fq0) kqVar.d;
            if (fq0Var.a && ("top".equalsIgnoreCase(fq0Var.i) || "bottom".equalsIgnoreCase(((fq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? bm.M(58.0f) : bm.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(109.0f) + 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cqc cqcVar;
        if (motionEvent.getAction() == 0) {
            eq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                eq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                eq0 eq0Var = this.h;
                if (a2 == eq0Var && (cqcVar = this.n) != null) {
                    cqcVar.a(Boolean.valueOf(eq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(cqc cqcVar) {
        this.n = cqcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        eq0[] eq0VarArr = this.f;
        eq0 eq0Var = eq0VarArr[0];
        if (eq0Var.n != drawable && eq0Var.o != drawable) {
            eq0 eq0Var2 = eq0VarArr[1];
            if (eq0Var2.n != drawable && eq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
