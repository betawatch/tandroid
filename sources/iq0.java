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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class iq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final gn c;
    public final fm d;
    public kq e;
    public final gq0[] f;
    public gq0 h;
    public zmc n;
    public Runnable r;

    public iq0(Context context, ayb aybVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        f73 f73Var = f73.h;
        this.c = new gn(this, 0L, 320L, f73Var);
        this.d = new fm(this, 320L, f73Var, 0);
        kq kqVar = new kq((byte) 2, false);
        kqVar.c = new hq0();
        kqVar.d = new hq0();
        this.e = kqVar;
        this.f = new gq0[]{new gq0(this), new gq0(this)};
        setWillNotDraw(false);
        paint2.setColor(eyb.p1(0.1f, -16777216));
        kq kqVar2 = this.e;
        int u0 = eyb.u0(eyb.X5, aybVar);
        kqVar2.b = u0;
        paint.setColor(u0);
    }

    public static void b(io ioVar, hq0 hq0Var, boolean z) {
        ioVar.a();
        if (hq0Var.f == 0) {
            ioVar.t(hq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) hq0Var.e);
        spannableStringBuilder.setSpan(new bn(hq0Var.f, 1.4f, ioVar.a.getFontMetricsInt()), 0, 1, 33);
        ioVar.t(spannableStringBuilder, z, true);
    }

    public final gq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            gq0[] gq0VarArr = this.f;
            if (i >= gq0VarArr.length) {
                return null;
            }
            kq kqVar = this.e;
            hq0 hq0Var = (hq0) (i == 0 ? kqVar.c : kqVar.d);
            if (gq0VarArr[i].a.contains(f, f2) && hq0Var.a && hq0Var.b) {
                return gq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tf1 tf1Var;
        float f;
        float e;
        nk2 nk2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        iq0 iq0Var;
        xv9 xv9Var;
        int i;
        iq0 iq0Var2 = this;
        float height = iq0Var2.getHeight() - iq0Var2.c.e(false, iq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, iq0Var2.getWidth(), height, iq0Var2.b);
        int a = iq0Var2.d.a(iq0Var2.e.b, false);
        Paint paint = iq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, iq0Var2.getWidth(), iq0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((hq0) iq0Var2.e.d).i;
        gq0[] gq0VarArr = iq0Var2.f;
        int i2 = 1;
        int i3 = gq0VarArr[1].b.c < gq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            gq0 gq0Var = gq0VarArr[i4];
            kq kqVar = iq0Var2.e;
            hq0 hq0Var = (hq0) (i4 == 0 ? kqVar.c : kqVar.d);
            gn gnVar = gq0Var.b;
            tf1 tf1Var2 = gq0Var.p;
            Paint paint2 = gq0Var.k;
            xv9 xv9Var2 = gq0Var.n;
            nk2 nk2Var2 = gq0Var.o;
            fm fmVar = gq0Var.g;
            io ioVar = gq0Var.l;
            gq0[] gq0VarArr2 = gq0VarArr;
            RectF rectF = gq0Var.a;
            float f5 = f4;
            float d = gnVar.d(hq0Var.a);
            boolean z = hq0Var.a;
            int i5 = i3;
            gn gnVar2 = gq0Var.c;
            int i6 = i4;
            if (z) {
                kq kqVar2 = iq0Var2.e;
                tf1Var = tf1Var2;
                if (((hq0) kqVar2.d).a && ((hq0) kqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = gnVar2.e(false, f);
            } else {
                e = gnVar2.c;
                tf1Var = tf1Var2;
            }
            boolean z2 = hq0Var.a;
            gn gnVar3 = gq0Var.d;
            if (z2) {
                kq kqVar3 = iq0Var2.e;
                nk2Var = nk2Var2;
                if (((hq0) kqVar3.d).a && ((hq0) kqVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = gnVar3.e(false, f2);
            } else {
                e2 = gnVar3.c;
                nk2Var = nk2Var2;
            }
            boolean z3 = hq0Var.a;
            gn gnVar4 = gq0Var.e;
            if (z3) {
                kq kqVar4 = iq0Var2.e;
                e3 = gnVar4.e(false, (((hq0) kqVar4.d).a && ((hq0) kqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                e3 = gnVar4.c;
            }
            float U1 = bm.U1((getWidth() - bm.M(26.0f)) / 2.0f, getWidth() - bm.M(16.0f), e3);
            float M = bm.M(44.0f);
            float f6 = U1 / 2.0f;
            float U12 = bm.U1(bm.M(8.0f), ((getWidth() - bm.M(26.0f)) / 2.0f) + bm.M(18.0f), e) + f6;
            float f7 = M / 2.0f;
            float X1 = f5 + bm.X1(e2, bm.M(7.0f), bm.M(58.0f)) + f7;
            rectF.set(U12 - f6, X1 - f7, f6 + U12, f7 + X1);
            float d2 = gq0Var.h.d(hq0Var.c);
            float d3 = gq0Var.i.d(hq0Var.d);
            canvas.save();
            float U13 = bm.U1(0.7f, 1.0f, d) * gq0Var.j.a(0.02f);
            canvas.scale(U13, U13, U12, X1);
            paint2.setColor(eyb.p1(d, gq0Var.f.a(hq0Var.g, false)));
            canvas.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float U14 = bm.U1(0.75f, 1.0f, f8);
                canvas.scale(U14, U14, U12, X1);
                canvas.translate(0.0f, bm.M(-10.0f) * d2);
                float f9 = f8 * d;
                int p1 = eyb.p1(f9, fmVar.a(hq0Var.h, false));
                if (ioVar.a0 != p1) {
                    ioVar.a0 = p1;
                    ioVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                ioVar.u(eyb.p1(f9, fmVar.a(hq0Var.h, false)));
                ioVar.p(rectF);
                ioVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float U15 = bm.U1(0.75f, 1.0f, d2);
                canvas.scale(U15, U15, U12, X1);
                canvas.translate(0.0f, (1.0f - d2) * bm.M(10.0f));
                nk2 nk2Var3 = nk2Var;
                nk2Var3.b(eyb.p1(d2 * d, fmVar.a(hq0Var.h, false)));
                nk2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                nk2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int p12 = eyb.p1(d * d3, fmVar.a(hq0Var.h, false));
                tf1 tf1Var3 = tf1Var;
                tf1Var3.b(p12, 64);
                iq0Var = this;
                tf1Var3.a(bm.M(8.0f), canvas, rectF, iq0Var);
            } else {
                iq0Var = this;
            }
            if (gq0Var.m != eyb.p1(0.15f, hq0Var.h)) {
                int p13 = eyb.p1(0.15f, hq0Var.h);
                gq0Var.m = p13;
                xv9Var = xv9Var2;
                i = 1;
                eyb.F1(xv9Var, p13, true);
            } else {
                xv9Var = xv9Var2;
                i = 1;
            }
            xv9Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            xv9Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            iq0Var2 = iq0Var;
            i2 = i;
            gq0VarArr = gq0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        kq kqVar = this.e;
        boolean z = ((hq0) kqVar.c).a;
        int i = (z || ((hq0) kqVar.d).a) ? 1 : 0;
        if (z) {
            hq0 hq0Var = (hq0) kqVar.d;
            if (hq0Var.a && ("top".equalsIgnoreCase(hq0Var.i) || "bottom".equalsIgnoreCase(((hq0) this.e.d).i))) {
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
        zmc zmcVar;
        if (motionEvent.getAction() == 0) {
            gq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                gq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                gq0 gq0Var = this.h;
                if (a2 == gq0Var && (zmcVar = this.n) != null) {
                    zmcVar.a(Boolean.valueOf(gq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(zmc zmcVar) {
        this.n = zmcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        gq0[] gq0VarArr = this.f;
        gq0 gq0Var = gq0VarArr[0];
        if (gq0Var.n != drawable && gq0Var.o != drawable) {
            gq0 gq0Var2 = gq0VarArr[1];
            if (gq0Var2.n != drawable && gq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
