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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class hq0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final gn c;
    public final fm d;
    public jq e;
    public final fq0[] f;
    public fq0 h;
    public glc n;
    public Runnable r;

    public hq0(Context context, iwb iwbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        t63 t63Var = t63.h;
        this.c = new gn(this, 0L, 320L, t63Var);
        this.d = new fm(this, 320L, t63Var, 0);
        jq jqVar = new jq((byte) 2, false);
        jqVar.c = new gq0();
        jqVar.d = new gq0();
        this.e = jqVar;
        this.f = new fq0[]{new fq0(this), new fq0(this)};
        setWillNotDraw(false);
        paint2.setColor(nwb.r1(0.1f, -16777216));
        jq jqVar2 = this.e;
        int w0 = nwb.w0(nwb.d6, iwbVar);
        jqVar2.b = w0;
        paint.setColor(w0);
    }

    public static void b(ho hoVar, gq0 gq0Var, boolean z) {
        hoVar.a();
        if (gq0Var.f == 0) {
            hoVar.t(gq0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) gq0Var.e);
        spannableStringBuilder.setSpan(new bn(gq0Var.f, 1.4f, hoVar.a.getFontMetricsInt()), 0, 1, 33);
        hoVar.t(spannableStringBuilder, z, true);
    }

    public final fq0 a(float f, float f2) {
        int i = 0;
        while (true) {
            fq0[] fq0VarArr = this.f;
            if (i >= fq0VarArr.length) {
                return null;
            }
            jq jqVar = this.e;
            gq0 gq0Var = (gq0) (i == 0 ? jqVar.c : jqVar.d);
            if (fq0VarArr[i].a.contains(f, f2) && gq0Var.a && gq0Var.b) {
                return fq0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qf1 qf1Var;
        float f;
        float e;
        bk2 bk2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        hq0 hq0Var;
        pg0 pg0Var;
        int i;
        hq0 hq0Var2 = this;
        float height = hq0Var2.getHeight() - hq0Var2.c.e(false, hq0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, hq0Var2.getWidth(), height, hq0Var2.b);
        int a = hq0Var2.d.a(hq0Var2.e.b, false);
        Paint paint = hq0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, hq0Var2.getWidth(), hq0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((gq0) hq0Var2.e.d).i;
        fq0[] fq0VarArr = hq0Var2.f;
        int i2 = 1;
        int i3 = fq0VarArr[1].b.c < fq0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            fq0 fq0Var = fq0VarArr[i4];
            jq jqVar = hq0Var2.e;
            gq0 gq0Var = (gq0) (i4 == 0 ? jqVar.c : jqVar.d);
            gn gnVar = fq0Var.b;
            qf1 qf1Var2 = fq0Var.p;
            Paint paint2 = fq0Var.k;
            pg0 pg0Var2 = fq0Var.n;
            bk2 bk2Var2 = fq0Var.o;
            fm fmVar = fq0Var.g;
            ho hoVar = fq0Var.l;
            fq0[] fq0VarArr2 = fq0VarArr;
            RectF rectF = fq0Var.a;
            float f5 = f4;
            float d = gnVar.d(gq0Var.a);
            boolean z = gq0Var.a;
            int i5 = i3;
            gn gnVar2 = fq0Var.c;
            int i6 = i4;
            if (z) {
                jq jqVar2 = hq0Var2.e;
                qf1Var = qf1Var2;
                if (((gq0) jqVar2.d).a && ((gq0) jqVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = gnVar2.e(false, f);
            } else {
                e = gnVar2.c;
                qf1Var = qf1Var2;
            }
            boolean z2 = gq0Var.a;
            gn gnVar3 = fq0Var.d;
            if (z2) {
                jq jqVar3 = hq0Var2.e;
                bk2Var = bk2Var2;
                if (((gq0) jqVar3.d).a && ((gq0) jqVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = gnVar3.e(false, f2);
            } else {
                e2 = gnVar3.c;
                bk2Var = bk2Var2;
            }
            boolean z3 = gq0Var.a;
            gn gnVar4 = fq0Var.e;
            if (z3) {
                jq jqVar4 = hq0Var2.e;
                e3 = gnVar4.e(false, (((gq0) jqVar4.d).a && ((gq0) jqVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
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
            float d2 = fq0Var.h.d(gq0Var.c);
            float d3 = fq0Var.i.d(gq0Var.d);
            canvas.save();
            float U13 = bm.U1(0.7f, 1.0f, d) * fq0Var.j.a(0.02f);
            canvas.scale(U13, U13, U12, X1);
            paint2.setColor(nwb.r1(d, fq0Var.f.a(gq0Var.g, false)));
            canvas.drawRoundRect(rectF, bm.M(9.0f), bm.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float U14 = bm.U1(0.75f, 1.0f, f8);
                canvas.scale(U14, U14, U12, X1);
                canvas.translate(0.0f, bm.M(-10.0f) * d2);
                float f9 = f8 * d;
                int r1 = nwb.r1(f9, fmVar.a(gq0Var.h, false));
                if (hoVar.a0 != r1) {
                    hoVar.a0 = r1;
                    hoVar.b0 = new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN);
                }
                hoVar.u(nwb.r1(f9, fmVar.a(gq0Var.h, false)));
                hoVar.p(rectF);
                hoVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float U15 = bm.U1(0.75f, 1.0f, d2);
                canvas.scale(U15, U15, U12, X1);
                canvas.translate(0.0f, (1.0f - d2) * bm.M(10.0f));
                bk2 bk2Var3 = bk2Var;
                bk2Var3.b(nwb.r1(d2 * d, fmVar.a(gq0Var.h, false)));
                bk2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                bk2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int r12 = nwb.r1(d * d3, fmVar.a(gq0Var.h, false));
                qf1 qf1Var3 = qf1Var;
                qf1Var3.b(r12, 64);
                hq0Var = this;
                qf1Var3.a(bm.M(8.0f), canvas, rectF, hq0Var);
            } else {
                hq0Var = this;
            }
            if (fq0Var.m != nwb.r1(0.15f, gq0Var.h)) {
                int r13 = nwb.r1(0.15f, gq0Var.h);
                fq0Var.m = r13;
                pg0Var = pg0Var2;
                i = 1;
                nwb.H1(pg0Var, r13, true);
            } else {
                pg0Var = pg0Var2;
                i = 1;
            }
            pg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            pg0Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            hq0Var2 = hq0Var;
            i2 = i;
            fq0VarArr = fq0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        jq jqVar = this.e;
        boolean z = ((gq0) jqVar.c).a;
        int i = (z || ((gq0) jqVar.d).a) ? 1 : 0;
        if (z) {
            gq0 gq0Var = (gq0) jqVar.d;
            if (gq0Var.a && ("top".equalsIgnoreCase(gq0Var.i) || "bottom".equalsIgnoreCase(((gq0) this.e.d).i))) {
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), js8.B(109.0f, 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        glc glcVar;
        if (motionEvent.getAction() == 0) {
            fq0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                fq0 a2 = a(motionEvent.getX(), motionEvent.getY());
                fq0 fq0Var = this.h;
                if (a2 == fq0Var && (glcVar = this.n) != null) {
                    glcVar.a(Boolean.valueOf(fq0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(glc glcVar) {
        this.n = glcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        fq0[] fq0VarArr = this.f;
        fq0 fq0Var = fq0VarArr[0];
        if (fq0Var.n != drawable && fq0Var.o != drawable) {
            fq0 fq0Var2 = fq0VarArr[1];
            if (fq0Var2.n != drawable && fq0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
