// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class pn extends Drawable implements zn {
    public boolean H;
    public ojb I;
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
    public final io d;
    public final io e;
    public final Drawable[] f;
    public View h;
    public xja n;
    public final boolean r;
    public final int s;
    public int w;
    public boolean x;
    public Integer y;

    /* JADX WARN: Multi-variable type inference failed */
    public pn(int i, int i2, View view, boolean z) {
        this.a = false;
        this.c = new OvershootInterpolator(2.0f);
        m93 m93Var = m93.g;
        io ioVar = new io(300L, (View) null, m93Var);
        this.d = ioVar;
        io ioVar2 = new io(300L, (View) null, m93Var);
        this.e = ioVar2;
        this.f = new Drawable[2];
        this.w = j38.d4;
        this.O = new Rect();
        this.P = new b1(this, (byte) 19);
        ioVar.a = view;
        this.h = view;
        ioVar2.a = view;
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
        if (drawable instanceof rn) {
            ((rn) drawable).a(this);
        }
        Drawable drawable2 = drawableArr[1];
        if (drawable2 instanceof rn) {
            ((rn) drawable2).a(this);
        }
    }

    public final void b() {
        if (this.x) {
            this.x = false;
            Drawable[] drawableArr = this.f;
            Drawable drawable = drawableArr[0];
            if (drawable instanceof rn) {
                ((rn) drawable).n(this);
            }
            Drawable drawable2 = drawableArr[1];
            if (drawable2 instanceof rn) {
                ((rn) drawable2).n(this);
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
            ojb ojbVar = this.I;
            ojbVar.c.set(rect);
            ojbVar.e();
            this.I.d();
            ojb ojbVar2 = this.I;
            Integer num = this.J;
            ojbVar2.a(canvas, l8c.q1(e, num == null ? -1 : num.intValue()));
            zl2.e().a(15, b1Var);
        } else {
            zl2.e().h(b1Var);
        }
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[1];
        int i = this.s;
        if (drawable != null && f < 1.0f) {
            drawable.setAlpha((int) ((1.0f - f) * this.w));
            int intrinsicWidth = drawableArr[1].getIntrinsicWidth() < 0 ? i : drawableArr[1].getIntrinsicWidth();
            int intrinsicHeight = drawableArr[1].getIntrinsicHeight() < 0 ? i : drawableArr[1].getIntrinsicHeight();
            Drawable drawable2 = drawableArr[1];
            if (drawable2 instanceof rn) {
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
            boolean z = drawable3 instanceof rn;
            OvershootInterpolator overshootInterpolator = this.c;
            if (z) {
                in inVar = ((rn) drawable3).k;
                if (inVar != null) {
                    inVar.p0(cn.M(4.0f));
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
        io ioVar = this.d;
        return (drawable != null ? 1.0f - ioVar.c : 0.0f) + (drawableArr[0] != null ? ioVar.c : 0.0f);
    }

    public final void f() {
        rn rnVar;
        in inVar;
        Drawable drawable = this.f[0];
        if (!(drawable instanceof rn) || (inVar = (rnVar = (rn) drawable).k) == null) {
            return;
        }
        rnVar.u(inVar);
        inVar.v0(false);
    }

    public final void g(Drawable drawable, boolean z) {
        Drawable[] drawableArr = this.f;
        if (drawableArr[0] == drawable) {
            return;
        }
        io ioVar = this.d;
        if (z) {
            ioVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (this.x && (drawable2 instanceof rn)) {
                    ((rn) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            drawableArr[0] = drawable;
        } else {
            ioVar.f(true, 1.0f);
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

    public final void h(TLRPC.Document document, int i, boolean z) {
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[0];
        if ((drawable instanceof rn) && document != null && ((rn) drawable).h() == document.id) {
            return;
        }
        io ioVar = this.d;
        if (z) {
            ioVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (drawable2 instanceof rn) {
                    ((rn) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            if (document != null) {
                Integer num = this.y;
                rn l = rn.l(num != null ? num.intValue() : hwc.w0, i, document);
                drawableArr[0] = l;
                if (this.x) {
                    l.a(this);
                }
            } else {
                drawableArr[0] = null;
            }
        } else {
            ioVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            if (document != null) {
                Integer num2 = this.y;
                drawableArr[0] = rn.l(num2 != null ? num2.intValue() : hwc.w0, i, document);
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

    public final void i(TLRPC.Document document, boolean z) {
        h(document, this.b, z);
    }

    @Override // zn
    public void invalidate() {
        View view = this.h;
        if (view != null) {
            if (this.r && (view.getParent() instanceof View)) {
                ((View) this.h.getParent()).invalidate();
            } else {
                this.h.invalidate();
            }
        }
        xja xjaVar = this.n;
        if (xjaVar != null) {
            xjaVar.invalidate();
        }
        invalidateSelf();
    }

    public final boolean j(long j, boolean z) {
        Drawable[] drawableArr = this.f;
        Drawable drawable = drawableArr[0];
        if ((drawable instanceof rn) && ((rn) drawable).h() == j) {
            return false;
        }
        byte b = this.b;
        io ioVar = this.d;
        if (z) {
            ioVar.f(true, 0.0f);
            Drawable drawable2 = drawableArr[1];
            if (drawable2 != null) {
                if (this.x && (drawable2 instanceof rn)) {
                    ((rn) drawable2).n(this);
                }
                drawableArr[1] = null;
            }
            drawableArr[1] = drawableArr[0];
            Integer num = this.y;
            rn m = rn.m(num != null ? num.intValue() : hwc.w0, j, null, b);
            drawableArr[0] = m;
            if (this.x) {
                m.a(this);
            }
        } else {
            ioVar.f(true, 1.0f);
            boolean z2 = this.x;
            if (z2) {
                b();
            }
            Integer num2 = this.y;
            drawableArr[0] = rn.m(num2 != null ? num2.intValue() : hwc.w0, j, null, b);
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
                this.I = new ojb(1, 8);
            }
            this.H = z;
            invalidate();
            return;
        }
        this.H = z;
        ojb ojbVar = this.I;
        if (z) {
            if (ojbVar == null) {
                this.I = new ojb(1, 8);
            }
        } else if (ojbVar != null) {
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

    public pn(int i, View view, boolean z) {
        this(i, 7, view, z);
    }

    public pn(int i, View view) {
        this(i, 7, view, false);
    }
}
