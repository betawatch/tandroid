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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class kp0 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final lm c;
    public final kl d;
    public jp e;
    public final ip0[] f;
    public ip0 h;
    public vhc n;
    public Runnable r;

    public kp0(Context context, atb atbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        q53 q53Var = q53.h;
        this.c = new lm(this, 0L, 320L, q53Var);
        this.d = new kl(this, 320L, q53Var, 0);
        jp jpVar = new jp((byte) 2, false);
        jpVar.c = new jp0();
        jpVar.d = new jp0();
        this.e = jpVar;
        this.f = new ip0[]{new ip0(this), new ip0(this)};
        setWillNotDraw(false);
        paint2.setColor(etb.p1(0.1f, -16777216));
        jp jpVar2 = this.e;
        int v0 = etb.v0(etb.d6, atbVar);
        jpVar2.b = v0;
        paint.setColor(v0);
    }

    public static void b(gn gnVar, jp0 jp0Var, boolean z) {
        gnVar.a();
        if (jp0Var.f == 0) {
            gnVar.t(jp0Var.e, z, true);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.append((CharSequence) jp0Var.e);
        spannableStringBuilder.setSpan(new gm(jp0Var.f, 1.4f, gnVar.a.getFontMetricsInt()), 0, 1, 33);
        gnVar.t(spannableStringBuilder, z, true);
    }

    public final ip0 a(float f, float f2) {
        int i = 0;
        while (true) {
            ip0[] ip0VarArr = this.f;
            if (i >= ip0VarArr.length) {
                return null;
            }
            jp jpVar = this.e;
            jp0 jp0Var = (jp0) (i == 0 ? jpVar.c : jpVar.d);
            if (ip0VarArr[i].a.contains(f, f2) && jp0Var.a && jp0Var.b) {
                return ip0VarArr[i];
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        te1 te1Var;
        float f;
        float e;
        fj2 fj2Var;
        float f2;
        float e2;
        float e3;
        float f3;
        kp0 kp0Var;
        rf0 rf0Var;
        int i;
        kp0 kp0Var2 = this;
        float height = kp0Var2.getHeight() - kp0Var2.c.e(false, kp0Var2.getTotalHeight());
        canvas.drawRect(0.0f, height - 1.0f, kp0Var2.getWidth(), height, kp0Var2.b);
        int a = kp0Var2.d.a(kp0Var2.e.b, false);
        Paint paint = kp0Var2.a;
        paint.setColor(a);
        canvas.drawRect(0.0f, height, kp0Var2.getWidth(), kp0Var2.getHeight(), paint);
        float f4 = height;
        String str = ((jp0) kp0Var2.e.d).i;
        ip0[] ip0VarArr = kp0Var2.f;
        int i2 = 1;
        int i3 = ip0VarArr[1].b.c < ip0VarArr[0].b.c ? 1 : 0;
        int i4 = i3;
        while (true) {
            if (i3 != 0) {
                if (i4 < 0) {
                    return;
                }
            } else if (i4 > i2) {
                return;
            }
            ip0 ip0Var = ip0VarArr[i4];
            jp jpVar = kp0Var2.e;
            jp0 jp0Var = (jp0) (i4 == 0 ? jpVar.c : jpVar.d);
            lm lmVar = ip0Var.b;
            te1 te1Var2 = ip0Var.p;
            Paint paint2 = ip0Var.k;
            rf0 rf0Var2 = ip0Var.n;
            fj2 fj2Var2 = ip0Var.o;
            kl klVar = ip0Var.g;
            gn gnVar = ip0Var.l;
            ip0[] ip0VarArr2 = ip0VarArr;
            RectF rectF = ip0Var.a;
            float f5 = f4;
            float d = lmVar.d(jp0Var.a);
            boolean z = jp0Var.a;
            int i5 = i3;
            lm lmVar2 = ip0Var.c;
            int i6 = i4;
            if (z) {
                jp jpVar2 = kp0Var2.e;
                te1Var = te1Var2;
                if (((jp0) jpVar2.d).a && ((jp0) jpVar2.c).a) {
                    f = (!"left".equalsIgnoreCase(str) ? !(!"right".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f = 0.0f;
                }
                e = lmVar2.e(false, f);
            } else {
                e = lmVar2.c;
                te1Var = te1Var2;
            }
            boolean z2 = jp0Var.a;
            lm lmVar3 = ip0Var.d;
            if (z2) {
                jp jpVar3 = kp0Var2.e;
                fj2Var = fj2Var2;
                if (((jp0) jpVar3.d).a && ((jp0) jpVar3.c).a) {
                    f2 = (!"top".equalsIgnoreCase(str) ? !(!"bottom".equalsIgnoreCase(str) || i6 == 0) : i6 == 0) ? 0 : 1;
                } else {
                    f2 = 0.0f;
                }
                e2 = lmVar3.e(false, f2);
            } else {
                e2 = lmVar3.c;
                fj2Var = fj2Var2;
            }
            boolean z3 = jp0Var.a;
            lm lmVar4 = ip0Var.e;
            if (z3) {
                jp jpVar4 = kp0Var2.e;
                e3 = lmVar4.e(false, (((jp0) jpVar4.d).a && ((jp0) jpVar4.c).a && ("left".equalsIgnoreCase(str) || "right".equalsIgnoreCase(str))) ? 0.0f : 1.0f);
            } else {
                e3 = lmVar4.c;
            }
            float S1 = gl.S1((getWidth() - gl.M(26.0f)) / 2.0f, getWidth() - gl.M(16.0f), e3);
            float M = gl.M(44.0f);
            float f6 = S1 / 2.0f;
            float S12 = gl.S1(gl.M(8.0f), ((getWidth() - gl.M(26.0f)) / 2.0f) + gl.M(18.0f), e) + f6;
            float f7 = M / 2.0f;
            float V1 = f5 + gl.V1(e2, gl.M(7.0f), gl.M(58.0f)) + f7;
            rectF.set(S12 - f6, V1 - f7, f6 + S12, f7 + V1);
            float d2 = ip0Var.h.d(jp0Var.c);
            float d3 = ip0Var.i.d(jp0Var.d);
            canvas.save();
            float S13 = gl.S1(0.7f, 1.0f, d) * ip0Var.j.a(0.02f);
            canvas.scale(S13, S13, S12, V1);
            paint2.setColor(etb.p1(d, ip0Var.f.a(jp0Var.g, false)));
            canvas.drawRoundRect(rectF, gl.M(9.0f), gl.M(9.0f), paint2);
            if (d2 < 1.0f) {
                canvas.save();
                float f8 = 1.0f - d2;
                float S14 = gl.S1(0.75f, 1.0f, f8);
                canvas.scale(S14, S14, S12, V1);
                canvas.translate(0.0f, gl.M(-10.0f) * d2);
                float f9 = f8 * d;
                int p1 = etb.p1(f9, klVar.a(jp0Var.h, false));
                if (gnVar.a0 != p1) {
                    gnVar.a0 = p1;
                    gnVar.b0 = new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN);
                }
                gnVar.u(etb.p1(f9, klVar.a(jp0Var.h, false)));
                gnVar.p(rectF);
                gnVar.draw(canvas);
                canvas.restore();
            }
            if (d2 > 0.0f) {
                canvas.save();
                float S15 = gl.S1(0.75f, 1.0f, d2);
                canvas.scale(S15, S15, S12, V1);
                canvas.translate(0.0f, (1.0f - d2) * gl.M(10.0f));
                fj2 fj2Var3 = fj2Var;
                fj2Var3.b(etb.p1(d2 * d, klVar.a(jp0Var.h, false)));
                fj2Var3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                fj2Var3.draw(canvas);
                canvas.restore();
                f3 = 0.0f;
            } else {
                f3 = 0.0f;
            }
            if (d3 > f3) {
                int p12 = etb.p1(d * d3, klVar.a(jp0Var.h, false));
                te1 te1Var3 = te1Var;
                te1Var3.b(p12, 64);
                kp0Var = this;
                te1Var3.a(gl.M(8.0f), canvas, rectF, kp0Var);
            } else {
                kp0Var = this;
            }
            if (ip0Var.m != etb.p1(0.15f, jp0Var.h)) {
                int p13 = etb.p1(0.15f, jp0Var.h);
                ip0Var.m = p13;
                rf0Var = rf0Var2;
                i = 1;
                etb.F1(rf0Var, p13, true);
            } else {
                rf0Var = rf0Var2;
                i = 1;
            }
            rf0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            rf0Var.draw(canvas);
            canvas.restore();
            i4 = i6 + (i5 != 0 ? -1 : i);
            kp0Var2 = kp0Var;
            i2 = i;
            ip0VarArr = ip0VarArr2;
            f4 = f5;
            i3 = i5;
        }
    }

    public float getAnimatedTotalHeight() {
        return this.c.c;
    }

    public int getTotalHeight() {
        jp jpVar = this.e;
        boolean z = ((jp0) jpVar.c).a;
        int i = (z || ((jp0) jpVar.d).a) ? 1 : 0;
        if (z) {
            jp0 jp0Var = (jp0) jpVar.d;
            if (jp0Var.a && ("top".equalsIgnoreCase(jp0Var.i) || "bottom".equalsIgnoreCase(((jp0) this.e.d).i))) {
                i++;
            }
        }
        if (i == 0) {
            return 0;
        }
        return i == 1 ? gl.M(58.0f) : gl.M(109.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), zo8.E(109.0f, 1, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vhc vhcVar;
        if (motionEvent.getAction() == 0) {
            ip0 a = a(motionEvent.getX(), motionEvent.getY());
            this.h = a;
            if (a != null) {
                a.j.c(true);
                this.h.n.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.h.n.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled});
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.h != null) {
            if (motionEvent.getAction() == 1) {
                ip0 a2 = a(motionEvent.getX(), motionEvent.getY());
                ip0 ip0Var = this.h;
                if (a2 == ip0Var && (vhcVar = this.n) != null) {
                    vhcVar.a(Boolean.valueOf(ip0Var == this.f[0]));
                }
            }
            this.h.j.c(false);
            this.h.n.setState(new int[0]);
            this.h = null;
        }
        return this.h != null;
    }

    public void setOnButtonClickListener(vhc vhcVar) {
        this.n = vhcVar;
    }

    public void setOnResizeListener(Runnable runnable) {
        this.r = runnable;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        ip0[] ip0VarArr = this.f;
        ip0 ip0Var = ip0VarArr[0];
        if (ip0Var.n != drawable && ip0Var.o != drawable) {
            ip0 ip0Var2 = ip0VarArr[1];
            if (ip0Var2.n != drawable && ip0Var2.o != drawable && !super.verifyDrawable(drawable)) {
                return false;
            }
        }
        return true;
    }
}
