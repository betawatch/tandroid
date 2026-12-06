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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class cq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final zm c;
    public final yl d;
    public cq e;
    public final aq0[] f;
    public aq0 h;
    public mkc n;
    public Runnable r;

    public cq0(Context context, nvb nvbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        n63 n63Var = n63.h;
        this.c = new zm(this, 0L, 320L, n63Var);
        this.d = new yl(this, 320L, n63Var, 0);
        cq cqVar = new cq((byte) 2, false);
        cqVar.c = new bq0();
        cqVar.d = new bq0();
        this.e = cqVar;
        this.f = new aq0[]{new aq0(this), new aq0(this)};
        setWillNotDraw(false);
        paint2.setColor(svb.r1(0.1f, -16777216));
        cq cqVar2 = this.e;
        int w0 = svb.w0(svb.d6, nvbVar);
        cqVar2.b = w0;
        paint.setColor(w0);
    }

    public static void b(zn znVar, bq0 bq0Var, boolean z) {
        znVar.a();
        if (bq0Var.f == 0) {
            znVar.t(bq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) bq0Var.e);
        spannableStringBuilder.setSpan(new um(bq0Var.f, 1.4f, znVar.a.getFontMetricsInt()), 0, 1, 33);
        znVar.t(spannableStringBuilder, z, true);
    }

    public final aq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            aq0[] aq0VarArr = this.f;
            if (i >= aq0VarArr.length) {
                return null;
            }
            cq cqVar = this.e;
            bq0 bq0Var = (bq0) (i == 0 ? cqVar.c : cqVar.d);
            if (aq0VarArr[i].a.contains(f, f2) && bq0Var.a && bq0Var.b) {
                return aq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mf1 mf1Var;
        float f;
        float e;
        xj2 xj2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        cq0 cq0Var;
        kg0 kg0Var;
        int i;
        cq0 cq0Var2 = this;
        float height = cq0Var2.getHeight() - cq0Var2.c.e(false, cq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, cq0Var2.getWidth(), height, cq0Var2.b);
        int a = cq0Var2.d.a(cq0Var2.e.b, false);
        Paint paint = cq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, cq0Var2.getWidth(), cq0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((bq0) cq0Var2.e.d).i;
        aq0[] aq0VarArr = cq0Var2.f;
        int i2 = 1;
        int i3 = aq0VarArr[1].b.c < aq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            aq0 aq0Var = aq0VarArr[i4];
            cq cqVar = cq0Var2.e;
            bq0 bq0Var = (bq0) (i4 == 0 ? cqVar.c : cqVar.d);
            zm zmVar = aq0Var.b;
            mf1 mf1Var2 = aq0Var.p;
            Paint paint2 = aq0Var.k;
            kg0 kg0Var2 = aq0Var.n;
            xj2 xj2Var2 = aq0Var.o;
            yl ylVar = aq0Var.g;
            zn znVar = aq0Var.l;
            aq0[] aq0VarArr2 = aq0VarArr;
            RectF rectF = aq0Var.a;
            float f5 = f4;
            float d = zmVar.d(bq0Var.a);
            boolean z = bq0Var.a;
            int i5 = i3;
            zm zmVar2 = aq0Var.c;
            int i6 = i4;
            if (z) {
                cq cqVar2 = cq0Var2.e;
                mf1Var = mf1Var2;
                if (((bq0) cqVar2.d).a && ((bq0) cqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = zmVar2.e(false, f);
            } else {
                e = zmVar2.c;
                mf1Var = mf1Var2;
            }
            boolean z2 = bq0Var.a;
            zm zmVar3 = aq0Var.d;
            if (z2) {
                cq cqVar3 = cq0Var2.e;
                xj2Var = xj2Var2;
                if (((bq0) cqVar3.d).a && ((bq0) cqVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = zmVar3.e(false, f2);
            } else {
                e2 = zmVar3.c;
                xj2Var = xj2Var2;
            }
            boolean z3 = bq0Var.a;
            zm zmVar4 = aq0Var.e;
            if (z3) {
                cq cqVar4 = cq0Var2.e;
                e3 = zmVar4.e(false, (((bq0) cqVar4.d).a && ((bq0) cqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                e3 = zmVar4.c;
            }
            float T1 = ul.T1((getWidth() - ul.M(26.0f)) / 2.0f, getWidth() - ul.M(16.0f), e3);
            float M = ul.M(44.0f);
            float f6 = T1 / 2.0f;
            float T12 = ul.T1(ul.M(8.0f), ((getWidth() - ul.M(26.0f)) / 2.0f) + ul.M(18.0f), e) + f6;
            float f7 = M / 2.0f;
            float W1 = f5 + ul.W1(e2, ul.M(7.0f), ul.M(58.0f)) + f7;
            rectF.set(T12 - f6, W1 - f7, f6 + T12, f7 + W1);
            float d2 = aq0Var.h.d(bq0Var.c);
            float d3 = aq0Var.i.d(bq0Var.d);
            canvas.save();
            float T13 = ul.T1(0.7f, 1.0f, d) * aq0Var.j.a(0.02f);
            canvas.scale(T13, T13, T12, W1);
            paint2.setColor(svb.r1(d, aq0Var.f.a(bq0Var.g, false)));
            canvas.drawRoundRect(rectF, ul.M(9.0f), ul.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float T14 = ul.T1(0.75f, 1.0f, f8);
                canvas.scale(T14, T14, T12, W1);
                canvas.translate(0.0f, ul.M(-10.0f) * d2);
                float f9 = f8 * d;
                int r1 = svb.r1(f9, ylVar.a(bq0Var.h, false));
                if (znVar.a0 != r1) {
                    znVar.a0 = r1;
                    znVar.b0 = new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN);
                }
                znVar.u(svb.r1(f9, ylVar.a(bq0Var.h, false)));
                znVar.p(rectF);
                znVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float T15 = ul.T1(0.75f, 1.0f, d2);
                canvas.scale(T15, T15, T12, W1);
                canvas.translate(0.0f, (1.0f - d2) * ul.M(10.0f));
                xj2 xj2Var3 = xj2Var;
                xj2Var3.b(svb.r1(d2 * d, ylVar.a(bq0Var.h, false)));
                xj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                xj2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int r12 = svb.r1(d * d3, ylVar.a(bq0Var.h, false));
                mf1 mf1Var3 = mf1Var;
                mf1Var3.b(r12, 64);
                cq0Var = this;
                mf1Var3.a(ul.M(8.0f), canvas, rectF, cq0Var);
            } else {
                cq0Var = this;
            }
            if (aq0Var.m != svb.r1(0.15f, bq0Var.h)) {
                int r13 = svb.r1(0.15f, bq0Var.h);
                aq0Var.m = r13;
                kg0Var = kg0Var2;
                i = 1;
                svb.H1(kg0Var, r13, true);
            } else {
                kg0Var = kg0Var2;
                i = 1;
            }
            kg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            kg0Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            cq0Var2 = cq0Var;
            i2 = i;
            aq0VarArr = aq0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        cq cqVar = this.e;
        boolean z = ((bq0) cqVar.c).a;
        int i = (z || ((bq0) cqVar.d).a) ? 1 : 0;
        if (z) {
            bq0 bq0Var = (bq0) cqVar.d;
            if (bq0Var.a && ("top".equalsIgnoreCase(bq0Var.i) || "bottom".equalsIgnoreCase(((bq0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? ul.M(58.0f) : ul.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), er8.B(109.0f, 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mkc mkcVar;
        if (motionEvent.getAction() == 0) {
            aq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                aq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                aq0 aq0Var = this.h;
                if (a2 == aq0Var && (mkcVar = this.n) != null) {
                    mkcVar.a(Boolean.valueOf(aq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(mkc mkcVar) {
        this.n = mkcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        aq0[] aq0VarArr = this.f;
        aq0 aq0Var = aq0VarArr[0];
        if (aq0Var.n != drawable && aq0Var.o != drawable) {
            aq0 aq0Var2 = aq0VarArr[1];
            if (aq0Var2.n != drawable && aq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
