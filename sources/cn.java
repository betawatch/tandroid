// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class cn extends Drawable implements mn {
    public boolean H;
    public zxa I;
    public Integer J;
    public int K;
    public PorterDuffColorFilter L;
    public int M;
    public int N;
    public final Rect O;
    public final b1 P;
    public boolean a;
    public final byte b;
    public final OvershootInterpolator c;
    public final un d;
    public final un e;
    public final Drawable[] f;
    public View h;
    public d1a n;
    public final boolean r;
    public final int s;
    public int w;
    public boolean x;
    public Integer y;

    /* JADX WARN: Multi-variable type inference failed */
    public cn(int i, int i2, View view, boolean z) {
        this.a = false;
        this.c = new OvershootInterpolator(2.0f);
        q33 q33Var = q33.g;
        un unVar = new un(300L, (View) null, q33Var);
        this.d = unVar;
        un unVar2 = new un(300L, (View) null, q33Var);
        this.e = unVar2;
        this.f = new Drawable[2];
        this.w = jq7.d4;
        this.O = new Rect();
        this.P = new b1(this, (byte) 19);
        unVar.a = view;
        this.h = view;
        unVar2.a = view;
        this.s = i;
        this.b = i2;
        this.r = z;
    }

    public final void a() {
        if (this.x) {
            return;
        }
        this.x = true;
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[0];
        if (drawable instanceof en) {
            ((en) drawable).a(this);
        }
        Drawable drawable2 = drawableArr[1];
        if (drawable2 instanceof en) {
            ((en) drawable2).a(this);
        }
    }

    public final void b() {
        if (this.x) {
            this.x = false;
            Drawable[] drawableArr = this.f;
            Drawable drawable = drawableArr[0];
            if (drawable instanceof en) {
                ((en) drawable).n(this);
            }
            Drawable drawable2 = drawableArr[1];
            if (drawable2 instanceof en) {
                ((en) drawable2).n(this);
            }
        }
    }

    public final Drawable c() {
        return this.f[0];
    }

    public final boolean d() {
        return this.f[0] == null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = this.d.f(false, 1.0f);
        Rect bounds = getBounds();
        Rect rect = this.O;
        rect.set(bounds);
        rect.offset(this.M, this.N);
        float e = this.e.e(this.H);
        b1 b1Var = this.P;
        if (e > 0.0f) {
            zxa zxaVar = this.I;
            zxaVar.c.set(rect);
            zxaVar.e();
            this.I.d();
            zxa zxaVar2 = this.I;
            Integer num = this.J;
            zxaVar2.a(canvas, eve.q1(e, num == null ? -1 : num.intValue()));
            wg2.e().a(15, b1Var);
        } else {
            wg2.e().h(b1Var);
        }
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[1];
        int i = this.s;
        if (drawable != null && f < 1.0f) {
            drawable.setAlpha((int) ((1.0f - f) * this.w));
            int intrinsicWidth = drawableArr[1].getIntrinsicWidth() < 0 ? i : drawableArr[1].getIntrinsicWidth();
            int intrinsicHeight = drawableArr[1].getIntrinsicHeight() < 0 ? i : drawableArr[1].getIntrinsicHeight();
            Drawable drawable2 = drawableArr[1];
            if (drawable2 instanceof en) {
                drawable2.setBounds(rect);
            } else if (this.a) {
                int i2 = intrinsicWidth / 2;
                int i3 = intrinsicHeight / 2;
                drawable2.setBounds(rect.centerX() - i2, rect.centerY() - i3, rect.centerX() + i2, rect.centerY() + i3);
            } else {
                int i4 = intrinsicHeight / 2;
                drawable2.setBounds(rect.left, rect.centerY() - i4, rect.left + intrinsicWidth, rect.centerY() + i4);
            }
            drawableArr[1].setColorFilter(this.L);
            drawableArr[1].draw(canvas);
            drawableArr[1].setColorFilter(null);
        }
        if (drawableArr[0] != null) {
            canvas.save();
            int intrinsicWidth2 = drawableArr[0].getIntrinsicWidth() < 0 ? i : drawableArr[0].getIntrinsicWidth();
            if (drawableArr[0].getIntrinsicHeight() >= 0) {
                i = drawableArr[0].getIntrinsicHeight();
            }
            Drawable drawable3 = drawableArr[0];
            boolean z = drawable3 instanceof en;
            OvershootInterpolator overshootInterpolator = this.c;
            if (z) {
                vm vmVar = ((en) drawable3).k;
                if (vmVar != null) {
                    vmVar.o0(pm.M(4.0f));
                }
                if (f < 1.0f) {
                    float interpolation = overshootInterpolator.getInterpolation(f);
                    canvas.scale(interpolation, interpolation, rect.centerX(), rect.centerY());
                }
                drawableArr[0].setBounds(rect);
            } else if (this.a) {
                if (f < 1.0f) {
                    float interpolation2 = overshootInterpolator.getInterpolation(f);
                    canvas.scale(interpolation2, interpolation2, rect.centerX(), rect.centerY());
                }
                int i5 = intrinsicWidth2 / 2;
                int i6 = i / 2;
                drawableArr[0].setBounds(rect.centerX() - i5, rect.centerY() - i6, rect.centerX() + i5, rect.centerY() + i6);
            } else {
                if (f < 1.0f) {
                    float interpolation3 = overshootInterpolator.getInterpolation(f);
                    canvas.scale(interpolation3, interpolation3, (intrinsicWidth2 / 2.0f) + rect.left, rect.centerY());
                }
                int i7 = i / 2;
                drawableArr[0].setBounds(rect.left, rect.centerY() - i7, rect.left + intrinsicWidth2, rect.centerY() + i7);
            }
            drawableArr[0].setAlpha(this.w);
            drawableArr[0].setColorFilter(this.L);
            drawableArr[0].draw(canvas);
            drawableArr[0].setColorFilter(null);
            canvas.restore();
        }
    }

    public final float e() {
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[1];
        un unVar = this.d;
        return (drawable != null ? 1.0f - unVar.c : 0.0f) + (drawableArr[0] != null ? unVar.c : 0.0f);
    }

    public final void f() {
        en enVar;
        vm vmVar;
        Drawable drawable = this.f[0];
        if (!(drawable instanceof en) || (vmVar = (enVar = (en) drawable).k) == null) {
            return;
        }
        enVar.u(vmVar);
        vmVar.u0(false);
    }

    public final void g(dsb dsbVar, int i, boolean z) {
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[0];
        if ((drawable instanceof en) && dsbVar != null && ((en) drawable).h() == dsbVar.id) {
            return;
        }
        un unVar = this.d;
        if (z) {
            unVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (drawable2 instanceof en) {
                    ((en) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            if (dsbVar != null) {
                Integer num = this.y;
                en l = en.l(num != null ? num.intValue() : yhf.w0, i, dsbVar);
                drawableArr[0] = l;
                if (this.x) {
                    l.a(this);
                }
            } else {
                drawableArr[0] = null;
            }
        } else {
            unVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            if (dsbVar != null) {
                Integer num2 = this.y;
                drawableArr[0] = en.l(num2 != null ? num2.intValue() : yhf.w0, i, dsbVar);
            } else {
                drawableArr[0] = null;
            }
            if (z2) {
                a();
            }
        }
        this.J = null;
        this.L = null;
        this.K = 0;
        f();
        invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void h(dsb dsbVar, boolean z) {
        g(dsbVar, this.b, z);
    }

    public final void i(Drawable drawable, boolean z) {
        Drawable[] drawableArr = this.f;
        if (drawableArr[0] == drawable) {
            return;
        }
        un unVar = this.d;
        if (z) {
            unVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (this.x && (drawable2 instanceof en)) {
                    ((en) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            drawableArr[0] = drawable;
        } else {
            unVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            drawableArr[0] = drawable;
            if (z2) {
                a();
            }
        }
        this.J = null;
        this.L = null;
        this.K = 0;
        f();
        invalidate();
    }

    @Override // mn
    public void invalidate() {
        View view = this.h;
        if (view != null) {
            if (this.r && (view.getParent() instanceof View)) {
                ((View) this.h.getParent()).invalidate();
            } else {
                this.h.invalidate();
            }
        }
        d1a d1aVar = this.n;
        if (d1aVar != null) {
            d1aVar.invalidate();
        }
        invalidateSelf();
    }

    public final boolean j(long j, boolean z) {
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[0];
        if ((drawable instanceof en) && ((en) drawable).h() == j) {
            return false;
        }
        byte b = this.b;
        un unVar = this.d;
        if (z) {
            unVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (this.x && (drawable2 instanceof en)) {
                    ((en) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            Integer num = this.y;
            en m = en.m(num != null ? num.intValue() : yhf.w0, j, null, b);
            drawableArr[0] = m;
            if (this.x) {
                m.a(this);
            }
        } else {
            unVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            Integer num2 = this.y;
            drawableArr[0] = en.m(num2 != null ? num2.intValue() : yhf.w0, j, null, b);
            if (z2) {
                a();
            }
        }
        this.J = null;
        this.L = null;
        this.K = 0;
        f();
        invalidate();
        return true;
    }

    public final void k(Integer num) {
        PorterDuffColorFilter porterDuffColorFilter;
        Integer num2 = this.J;
        if (num2 == null) {
            if (num == null) {
                return;
            }
        } else if (num2.equals(num)) {
            return;
        }
        this.J = num;
        if (num == null) {
            porterDuffColorFilter = null;
        } else {
            if (this.K == num.intValue()) {
                return;
            }
            int intValue = num.intValue();
            this.K = intValue;
            porterDuffColorFilter = new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
        }
        this.L = porterDuffColorFilter;
    }

    public final void l(View view) {
        this.d.a = view;
        this.e.a = view;
        this.h = view;
    }

    public final void m(boolean z, boolean z2) {
        if (this.H == z) {
            return;
        }
        if (z2) {
            if (this.I == null) {
                this.I = new zxa(1, 8);
            }
            this.H = z;
            invalidate();
            return;
        }
        this.H = z;
        zxa zxaVar = this.I;
        if (z) {
            if (zxaVar == null) {
                this.I = new zxa(1, 8);
            }
        } else if (zxaVar != null) {
            this.I = null;
        }
        this.e.g(z, true);
        invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.w = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public cn(int i, View view, boolean z) {
        this(i, 7, view, z);
    }

    public cn(int i, View view) {
        this(i, 7, view, false);
    }
}
