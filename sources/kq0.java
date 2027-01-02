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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class kq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final un c;
    public final tm d;
    public yq e;
    public final iq0[] f;
    public iq0 h;
    public xjf n;
    public Runnable r;

    public kq0(Context context, ave aveVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        q33 q33Var = q33.h;
        this.c = new un(this, 0L, 320L, q33Var);
        this.d = new tm(this, 320L, q33Var, 0);
        yq yqVar = new yq((byte) 2, false);
        yqVar.c = new jq0();
        yqVar.d = new jq0();
        this.e = yqVar;
        this.f = new iq0[]{new iq0(this), new iq0(this)};
        setWillNotDraw(false);
        paint2.setColor(eve.q1(0.1f, -16777216));
        yq yqVar2 = this.e;
        int u0 = eve.u0(eve.X5, aveVar);
        yqVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(wo woVar, jq0 jq0Var, boolean z) {
        woVar.a();
        if (jq0Var.f == 0) {
            woVar.t(jq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) jq0Var.e);
        spannableStringBuilder.setSpan(new pn(jq0Var.f, 1.4f, woVar.a.getFontMetricsInt()), 0, 1, 33);
        woVar.t(spannableStringBuilder, z, true);
    }

    public final iq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            iq0[] iq0VarArr = this.f;
            if (i >= iq0VarArr.length) {
                return null;
            }
            yq yqVar = this.e;
            jq0 jq0Var = (jq0) (i == 0 ? yqVar.c : yqVar.d);
            if (iq0VarArr[i].a.contains(f, f2) && jq0Var.a && jq0Var.b) {
                return iq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        af1 af1Var;
        float f;
        float f2;
        qh2 qh2Var;
        float f3;
        float f4;
        float f5;
        float f6;
        kq0 kq0Var;
        km9 km9Var;
        int i;
        kq0 kq0Var2 = this;
        float height = kq0Var2.getHeight() - kq0Var2.c.f(false, kq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, kq0Var2.getWidth(), height, kq0Var2.b);
        int a = kq0Var2.d.a(kq0Var2.e.b, false);
        Paint paint = kq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, kq0Var2.getWidth(), kq0Var2.getHeight(), paint);
        float f7 = height;
        String str = ((jq0) kq0Var2.e.d).i;
        iq0[] iq0VarArr = kq0Var2.f;
        int i2 = 1;
        int i3 = iq0VarArr[1].b.c < iq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            iq0 iq0Var = iq0VarArr[i4];
            yq yqVar = kq0Var2.e;
            jq0 jq0Var = (jq0) (i4 == 0 ? yqVar.c : yqVar.d);
            un unVar = iq0Var.b;
            af1 af1Var2 = iq0Var.p;
            Paint paint2 = iq0Var.k;
            km9 km9Var2 = iq0Var.n;
            qh2 qh2Var2 = iq0Var.o;
            tm tmVar = iq0Var.g;
            wo woVar = iq0Var.l;
            iq0[] iq0VarArr2 = iq0VarArr;
            RectF rectF = iq0Var.a;
            float f8 = f7;
            float e = unVar.e(jq0Var.a);
            boolean z = jq0Var.a;
            int i5 = i3;
            un unVar2 = iq0Var.c;
            int i6 = i4;
            if (z) {
                yq yqVar2 = kq0Var2.e;
                af1Var = af1Var2;
                if (((jq0) yqVar2.d).a && ((jq0) yqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                f2 = unVar2.f(false, f);
            } else {
                f2 = unVar2.c;
                af1Var = af1Var2;
            }
            boolean z2 = jq0Var.a;
            un unVar3 = iq0Var.d;
            if (z2) {
                yq yqVar3 = kq0Var2.e;
                qh2Var = qh2Var2;
                if (((jq0) yqVar3.d).a && ((jq0) yqVar3.c).a) {
                    f3 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f3 = 0.0f;
                }
                f4 = unVar3.f(false, f3);
            } else {
                f4 = unVar3.c;
                qh2Var = qh2Var2;
            }
            boolean z3 = jq0Var.a;
            un unVar4 = iq0Var.e;
            if (z3) {
                yq yqVar4 = kq0Var2.e;
                f5 = unVar4.f(false, (((jq0) yqVar4.d).a && ((jq0) yqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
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
            float e2 = iq0Var.h.e(jq0Var.c);
            float e3 = iq0Var.i.e(jq0Var.d);
            canvas.save();
            float V13 = pm.V1(0.7f, 1.0f, e) * iq0Var.j.a(0.02f);
            canvas.scale(V13, V13, V12, Y1);
            paint2.setColor(eve.q1(e, iq0Var.f.a(jq0Var.g, false)));
            canvas.drawRoundRect(rectF, pm.M(9.0f), pm.M(9.0f), paint2);
            if (e2 < 1.0f) {
                canvas.save();
                float f11 = 1.0f - e2;
                float V14 = pm.V1(0.75f, 1.0f, f11);
                canvas.scale(V14, V14, V12, Y1);
                canvas.translate(0.0f, pm.M(-10.0f) * e2);
                float f12 = f11 * e;
                int q1 = eve.q1(f12, tmVar.a(jq0Var.h, false));
                if (woVar.a0 != q1) {
                    woVar.a0 = q1;
                    woVar.b0 = new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN);
                }
                woVar.u(eve.q1(f12, tmVar.a(jq0Var.h, false)));
                woVar.p(rectF);
                woVar.draw(canvas);
                canvas.restore();
            }
            if (e2 > 0.0f) {
                canvas.save();
                float V15 = pm.V1(0.75f, 1.0f, e2);
                canvas.scale(V15, V15, V12, Y1);
                canvas.translate(0.0f, (1.0f - e2) * pm.M(10.0f));
                qh2 qh2Var3 = qh2Var;
                qh2Var3.b(eve.q1(e2 * e, tmVar.a(jq0Var.h, false)));
                qh2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                qh2Var3.draw(canvas);
                canvas.restore();
                f6 = 0.0f;
            } else {
                f6 = 0.0f;
            }
            if (e3 > f6) {
                int q12 = eve.q1(e * e3, tmVar.a(jq0Var.h, false));
                af1 af1Var3 = af1Var;
                af1Var3.b(q12, 64);
                kq0Var = this;
                af1Var3.a(pm.M(8.0f), canvas, rectF, kq0Var);
            } else {
                kq0Var = this;
            }
            if (iq0Var.m != eve.q1(0.15f, jq0Var.h)) {
                int q13 = eve.q1(0.15f, jq0Var.h);
                iq0Var.m = q13;
                km9Var = km9Var2;
                i = 1;
                eve.G1(km9Var, q13, true);
            } else {
                km9Var = km9Var2;
                i = 1;
            }
            km9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            km9Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            kq0Var2 = kq0Var;
            i2 = i;
            iq0VarArr = iq0VarArr2;
            f7 = f8;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        yq yqVar = this.e;
        boolean z = ((jq0) yqVar.c).a;
        int i = (z || ((jq0) yqVar.d).a) ? 1 : 0;
        if (z) {
            jq0 jq0Var = (jq0) yqVar.d;
            if (jq0Var.a && ("top".equalsIgnoreCase(jq0Var.i) || "bottom".equalsIgnoreCase(((jq0) this.e.d).i))) {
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
        xjf xjfVar;
        if (motionEvent.getAction() == 0) {
            iq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                iq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                iq0 iq0Var = this.h;
                if (a2 == iq0Var && (xjfVar = this.n) != null) {
                    xjfVar.a(Boolean.valueOf(iq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(xjf xjfVar) {
        this.n = xjfVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        iq0[] iq0VarArr = this.f;
        iq0 iq0Var = iq0VarArr[0];
        if (iq0Var.n != drawable && iq0Var.o != drawable) {
            iq0 iq0Var2 = iq0VarArr[1];
            if (iq0Var2.n != drawable && iq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
