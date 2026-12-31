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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class nq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final un c;
    public final tm d;
    public yq e;
    public final lq0[] f;
    public lq0 h;
    public yjf n;
    public Runnable r;

    public nq0(Context context, wue wueVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        t43 t43Var = t43.h;
        this.c = new un(this, 0L, 320L, t43Var);
        this.d = new tm(this, 320L, t43Var, 0);
        yq yqVar = new yq((byte) 2, false);
        yqVar.c = new mq0();
        yqVar.d = new mq0();
        this.e = yqVar;
        this.f = new lq0[]{new lq0(this), new lq0(this)};
        setWillNotDraw(false);
        paint2.setColor(ave.q1(0.1f, -16777216));
        yq yqVar2 = this.e;
        int u0 = ave.u0(ave.X5, wueVar);
        yqVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(wo woVar, mq0 mq0Var, boolean z) {
        woVar.a();
        if (mq0Var.f == 0) {
            woVar.t(mq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) mq0Var.e);
        spannableStringBuilder.setSpan(new pn(mq0Var.f, 1.4f, woVar.a.getFontMetricsInt()), 0, 1, 33);
        woVar.t(spannableStringBuilder, z, true);
    }

    public final lq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            lq0[] lq0VarArr = this.f;
            if (i >= lq0VarArr.length) {
                return null;
            }
            yq yqVar = this.e;
            mq0 mq0Var = (mq0) (i == 0 ? yqVar.c : yqVar.d);
            if (lq0VarArr[i].a.contains(f, f2) && mq0Var.a && mq0Var.b) {
                return lq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        gf1 gf1Var;
        float f;
        float f2;
        mi2 mi2Var;
        float f3;
        float f4;
        float f5;
        float f6;
        nq0 nq0Var;
        rq9 rq9Var;
        int i;
        nq0 nq0Var2 = this;
        float height = nq0Var2.getHeight() - nq0Var2.c.f(false, nq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, nq0Var2.getWidth(), height, nq0Var2.b);
        int a = nq0Var2.d.a(nq0Var2.e.b, false);
        Paint paint = nq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, nq0Var2.getWidth(), nq0Var2.getHeight(), paint);
        float f7 = height;
        String str = ((mq0) nq0Var2.e.d).i;
        lq0[] lq0VarArr = nq0Var2.f;
        int i2 = 1;
        int i3 = lq0VarArr[1].b.c < lq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            lq0 lq0Var = lq0VarArr[i4];
            yq yqVar = nq0Var2.e;
            mq0 mq0Var = (mq0) (i4 == 0 ? yqVar.c : yqVar.d);
            un unVar = lq0Var.b;
            gf1 gf1Var2 = lq0Var.p;
            Paint paint2 = lq0Var.k;
            rq9 rq9Var2 = lq0Var.n;
            mi2 mi2Var2 = lq0Var.o;
            tm tmVar = lq0Var.g;
            wo woVar = lq0Var.l;
            lq0[] lq0VarArr2 = lq0VarArr;
            RectF rectF = lq0Var.a;
            float f8 = f7;
            float e = unVar.e(mq0Var.a);
            boolean z = mq0Var.a;
            int i5 = i3;
            un unVar2 = lq0Var.c;
            int i6 = i4;
            if (z) {
                yq yqVar2 = nq0Var2.e;
                gf1Var = gf1Var2;
                if (((mq0) yqVar2.d).a && ((mq0) yqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                f2 = unVar2.f(false, f);
            } else {
                f2 = unVar2.c;
                gf1Var = gf1Var2;
            }
            boolean z2 = mq0Var.a;
            un unVar3 = lq0Var.d;
            if (z2) {
                yq yqVar3 = nq0Var2.e;
                mi2Var = mi2Var2;
                if (((mq0) yqVar3.d).a && ((mq0) yqVar3.c).a) {
                    f3 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f3 = 0.0f;
                }
                f4 = unVar3.f(false, f3);
            } else {
                f4 = unVar3.c;
                mi2Var = mi2Var2;
            }
            boolean z3 = mq0Var.a;
            un unVar4 = lq0Var.e;
            if (z3) {
                yq yqVar4 = nq0Var2.e;
                f5 = unVar4.f(false, (((mq0) yqVar4.d).a && ((mq0) yqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                f5 = unVar4.c;
            }
            float V1 = pm.V1((getWidth() - pm.M(26.0f)) / 2.0f, getWidth() - pm.M(16.0f), f5);
            float M = pm.M(44.0f);
            float f9 = V1 / 2.0f;
            float V12 = pm.V1(pm.M(8.0f), ((getWidth() - pm.M(26.0f)) / 2.0f) + pm.M(18.0f), f2) + f9;
            float f10 = M / 2.0f;
            float Y1 = f8 + pm.Y1(f4, pm.M(7.0f), pm.M(58.0f)) + f10;
            rectF.set(V12 - f9, Y1 - f10, f9 + V12, f10 + Y1);
            float e2 = lq0Var.h.e(mq0Var.c);
            float e3 = lq0Var.i.e(mq0Var.d);
            canvas.save();
            float V13 = pm.V1(0.7f, 1.0f, e) * lq0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(ave.q1(e, lq0Var.f.a(mq0Var.g, false)));
            canvas.drawRoundRect(rectF, pm.M(9.0f), pm.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f11 = 1.0f - e2;
                float V14 = pm.V1(0.75f, 1.0f, f11);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, pm.M(-10.0f) * e2);
                float f12 = f11 * e;
                int q1 = ave.q1(f12, tmVar.a(mq0Var.h, false));
                if (woVar.a0 != q1) {
                    woVar.a0 = q1;
                    woVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                woVar.u(ave.q1(f12, tmVar.a(mq0Var.h, false)));
                woVar.p(rectF);
                woVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = pm.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * pm.M(10.0f));
                mi2 mi2Var3 = mi2Var;
                mi2Var3.b(ave.q1(e2 * e, tmVar.a(mq0Var.h, false)));
                mi2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                mi2Var3.draw(canvas);
                canvas.restore();
                f6 = 0.0f;
            } else {
                f6 = 0.0f;
            }
            if (e3 > f6) {
                int q12 = ave.q1(e * e3, tmVar.a(mq0Var.h, false));
                gf1 gf1Var3 = gf1Var;
                gf1Var3.b(q12, 64);
                nq0Var = this;
                gf1Var3.a(pm.M(8.0f), canvas, rectF, nq0Var);
            } else {
                nq0Var = this;
            }
            if (lq0Var.m != ave.q1(0.15f, mq0Var.h)) {
                int q13 = ave.q1(0.15f, mq0Var.h);
                lq0Var.m = q13;
                rq9Var = rq9Var2;
                i = 1;
                ave.G1(rq9Var, q13, true);
            } else {
                rq9Var = rq9Var2;
                i = 1;
            }
            rq9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            rq9Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            nq0Var2 = nq0Var;
            i2 = i;
            lq0VarArr = lq0VarArr2;
            f7 = f8;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        yq yqVar = this.e;
        boolean z = ((mq0) yqVar.c).a;
        int i = (z || ((mq0) yqVar.d).a) ? 1 : 0;
        if (z) {
            mq0 mq0Var = (mq0) yqVar.d;
            if (mq0Var.a && ("top".equalsIgnoreCase(mq0Var.i) || "bottom".equalsIgnoreCase(((mq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? pm.M(58.0f) : pm.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(109.0f) + 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yjf yjfVar;
        if (motionEvent.getAction() == 0) {
            lq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                lq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                lq0 lq0Var = this.h;
                if (a2 == lq0Var && (yjfVar = this.n) != null) {
                    yjfVar.a(Boolean.valueOf(lq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(yjf yjfVar) {
        this.n = yjfVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        lq0[] lq0VarArr = this.f;
        lq0 lq0Var = lq0VarArr[0];
        if (lq0Var.n != drawable && lq0Var.o != drawable) {
            lq0 lq0Var2 = lq0VarArr[1];
            if (lq0Var2.n != drawable && lq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
