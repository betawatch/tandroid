// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rd2 {
    public final pd2 a;
    public boolean b;
    public mie c;
    public mie d;
    public m61 e;
    public m61 f;
    public StaticLayout g;
    public StaticLayout h;
    public ld6 i;
    public pd6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public al9 t;
    public boolean u;
    public boolean v;

    public rd2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        id2 id2Var;
        pd2 pd2Var = this.a;
        wd2 wd2Var = pd2Var.Vb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new m61(pd2Var);
        }
        if (this.f == null) {
            m61 m61Var = new m61(pd2Var);
            this.f = m61Var;
            m61Var.f = new xc2(pd2Var, b);
        }
        float backgroundDrawableRight = ((pd2Var.getBackgroundDrawableRight() + (wd2Var != null ? wd2Var.i0 : 0.0f)) - nm.M(10 + ((!pd2Var.W5.c4() || pd2Var.I6 || pd2Var.M) ? 0 : 6))) - pd2Var.getExtraTextX();
        xb7 xb7Var = pd2Var.N;
        if (xb7Var == null || xb7Var.i) {
            if (pd2Var.W5.c4()) {
                i = pd2Var.getExtraTextX() + nm.M(12.0f) + pd2Var.V6;
                if (pd2Var.W5.D == 19) {
                    i -= Math.max(0, (nm.M(14.0f) + (Math.max(pd2Var.f8, pd2Var.h8) + i)) - nm.q.x);
                }
            } else {
                boolean z = pd2Var.I6;
                int i2 = pd2Var.V6;
                if (z) {
                    M = nm.M(12.0f) + i2;
                    extraTextX = pd2Var.getExtraTextX();
                } else {
                    M = nm.M(pd2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = pd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) pd2Var.y3;
        }
        int M2 = ((int) (i + wd2Var.h0)) - nm.M(1.33f);
        int i3 = pd2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int V1 = (int) pd2Var.V1(motionEvent);
        int M3 = (int) (nm.M(10.0f) + M2 + this.c.c + nm.M(4.0f));
        int M4 = nm.M(4.33f) + i3;
        RectF rectF = nm.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + nm.M(4.0f), nm.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), pd2Var.V1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !pd2Var.zd && this.j == null && rectF.contains(motionEvent.getX(), pd2Var.V1(motionEvent));
        if (((z2 && !pd2Var.zd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ld6 ld6Var = new ld6(pd2Var);
                this.i = ld6Var;
                ld6Var.d = new xc2(pd2Var, (byte) 0);
            }
            int M5 = (nm.M(10.0f) + M2) - this.o;
            int M6 = nm.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || V1 < M6 || x > M5 + i4 || V1 > this.g.getHeight() + M6) {
                    pd2Var.x3(1);
                } else {
                    try {
                        int i5 = V1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, y6f.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof w6f) || w6f.h) && !nm.E1())) {
                                int action = motionEvent.getAction();
                                pd6 pd6Var = this.j;
                                if (action == 0) {
                                    if (pd6Var == null || pd6Var.i != characterStyleArr[0]) {
                                        this.i.l(pd6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        ule uleVar = pd2Var.Dc;
                                        float f4 = i5;
                                        float[] fArr = pd2.Se;
                                        pd6 pd6Var2 = new pd6(characterStyle, uleVar, f3, f4, 0);
                                        this.j = pd6Var2;
                                        al9 al9Var = this.t;
                                        if (al9Var != null) {
                                            pd6Var2.d(yle.q1(0.1f, al9Var.h()));
                                        }
                                        try {
                                            ed6 b2 = this.j.b();
                                            int[] f22 = pd2.f2(spannable, this.j.i);
                                            b2.d(this.g, f22[0], 0.0f);
                                            this.g.getSelectionPath(f22[0], f22[1], b2);
                                        } catch (Exception e) {
                                            ug4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    pd2Var.invalidate();
                                } else if (pd6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = pd6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        pd2Var.Eb.K(pd2Var, characterStyle3, false);
                                        pd2Var.x3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                    }
                }
            }
        }
        boolean z3 = this.n && z2;
        if (motionEvent.getAction() == 0) {
            this.u = contains;
            this.v = z3;
        } else if (motionEvent.getAction() == 2) {
            this.u = contains;
            this.v = z3;
        } else if (motionEvent.getAction() == 1) {
            if (this.u) {
                id2 id2Var2 = pd2Var.Eb;
                if (id2Var2 != null) {
                    id2Var2.l0(pd2Var, (int) ((this.d.c / 2.0f) + nm.M(4.0f) + M3), M4);
                }
            } else if (this.v && !wd2Var.c3 && (id2Var = pd2Var.Eb) != null) {
                id2Var.S0(pd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ld6 ld6Var2 = this.i;
            if (ld6Var2 != null) {
                ld6Var2.e(true);
            }
            this.j = null;
        }
        this.e.c(this.u);
        this.f.c(this.v);
        return this.u || this.v || this.j != null;
    }

    public final void b(Canvas canvas) {
        int M;
        int extraTextX;
        int i;
        pd2 pd2Var = this.a;
        wd2 wd2Var = pd2Var.Vb;
        ub7 ub7Var = pd2Var.O;
        if (ub7Var == null || ub7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (wd2Var.U2) {
                f = nm.V1(1.0f - f, f, wd2Var.N1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((pd2Var.getBackgroundDrawableRight() + (wd2Var != null ? wd2Var.i0 : 0.0f)) - nm.M(10 + ((!pd2Var.W5.c4() || pd2Var.I6 || pd2Var.M) ? 0 : 6))) - pd2Var.getExtraTextX();
            xb7 xb7Var = pd2Var.N;
            if (xb7Var != null && !xb7Var.i) {
                i = (int) pd2Var.y3;
            } else if (pd2Var.W5.c4()) {
                i = pd2Var.getExtraTextX() + nm.M(12.0f) + pd2Var.V6;
                if (pd2Var.W5.D == 19) {
                    i -= Math.max(0, (nm.M(14.0f) + (Math.max(pd2Var.f8, pd2Var.h8) + i)) - nm.q.x);
                }
            } else {
                boolean z = pd2Var.I6;
                int i2 = pd2Var.V6;
                if (z) {
                    M = nm.M(12.0f) + i2;
                    extraTextX = pd2Var.getExtraTextX();
                } else {
                    M = nm.M(pd2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = pd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + wd2Var.h0)) - nm.M(1.33f);
            int i3 = pd2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (wd2Var.a3) {
                i5 = nm.Y1(wd2Var.N1, wd2Var.W2, i5);
            }
            if (this.n && pd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = pd2Var.getPrimaryMessageObject().l3;
            }
            boolean z3 = wd2Var.c3;
            al9 al9Var = this.t;
            if (al9Var == null) {
                al9Var = new al9(pd2Var);
                this.t = al9Var;
            }
            int n = al9Var.n(pd2Var.Dc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            m61 m61Var = this.f;
            float a = m61Var != null ? m61Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            mie mieVar = this.c;
            if (mieVar != null) {
                mieVar.c(nm.M(10.0f), nm.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (nm.M(10.0f) + this.c.c + nm.M(4.0f)), nm.M(4.33f), nm.M(10.0f) + r1 + this.d.c, nm.M(21.66f));
                    m61 m61Var2 = this.e;
                    float a2 = m61Var2 != null ? m61Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, nm.M(17.0f), nm.M(17.0f), this.t.g);
                    this.d.c(nm.M(5.0f) + r1, nm.M(12.0f), f2, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas) {
        int M;
        int extraTextX;
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        RectF rectF;
        float f3;
        int i4;
        float f4;
        Canvas canvas2 = canvas;
        pd2 pd2Var = this.a;
        wd2 wd2Var = pd2Var.Vb;
        ub7 ub7Var = pd2Var.O;
        if (ub7Var == null || ub7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (wd2Var.U2) {
                f5 = nm.V1(1.0f - f5, f5, wd2Var.N1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((pd2Var.getBackgroundDrawableRight() + (wd2Var != null ? wd2Var.i0 : 0.0f)) - nm.M(10 + ((!pd2Var.W5.c4() || pd2Var.I6 || pd2Var.M) ? 0 : 6))) - pd2Var.getExtraTextX();
            xb7 xb7Var = pd2Var.N;
            if (xb7Var == null || xb7Var.i) {
                if (pd2Var.W5.c4()) {
                    i = pd2Var.getExtraTextX() + nm.M(12.0f) + pd2Var.V6;
                    if (pd2Var.W5.D == 19) {
                        i -= Math.max(0, (nm.M(14.0f) + (Math.max(pd2Var.f8, pd2Var.h8) + i)) - nm.q.x);
                    }
                } else {
                    boolean z = pd2Var.I6;
                    int i5 = pd2Var.V6;
                    if (z) {
                        M = nm.M(12.0f) + i5;
                        extraTextX = pd2Var.getExtraTextX();
                    } else {
                        M = nm.M(pd2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = pd2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) pd2Var.y3;
            }
            int M2 = ((int) (i + wd2Var.h0)) - nm.M(1.33f);
            int i6 = pd2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (wd2Var.a3) {
                i8 = nm.Y1(wd2Var.N1, wd2Var.W2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (pd2Var.getPrimaryMessageObject() != null && pd2Var.getPrimaryMessageObject().l3)) ? 1.0f : 0.0f;
            if (wd2Var.c3) {
                f8 = nm.V1(1.0f - f8, f8, wd2Var.N1);
            }
            float f9 = f8;
            al9 al9Var = this.t;
            if (al9Var == null) {
                al9Var = new al9(pd2Var);
                this.t = al9Var;
            }
            int n = al9Var.n(pd2Var.Dc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = nm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            m61 m61Var = this.f;
            float a = m61Var != null ? m61Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, ex7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(nm.M(10.0f) - this.o, nm.M(22.0f));
                yle.T2.linkColor = i2;
                ld6 ld6Var = this.i;
                if (ld6Var != null && ld6Var.g(canvas2)) {
                    pd2Var.B2();
                }
                if (pd2Var.W5.c4()) {
                    yle.T2.setColor(yle.u0(yle.Qc, pd2Var.Dc));
                } else {
                    yle.T2.setColor(yle.u0(yle.Pc, pd2Var.Dc));
                }
                int alpha = yle.T2.getAlpha();
                yle.T2.setAlpha((int) (alpha * f6));
                id2 id2Var = pd2Var.Eb;
                if (id2Var != null && id2Var.k2() != null && pd2Var.getDelegate().k2().y(pd2Var.W5)) {
                    zje k2 = pd2Var.Eb.k2();
                    boolean c4 = pd2Var.W5.c4();
                    StaticLayout staticLayout = this.g;
                    Paint paint = k2.p;
                    if (k2.s0) {
                        Paint paint2 = k2.o;
                        if (c4) {
                            int i10 = yle.Gc;
                            paint2.setColor(k2.s(i10));
                            paint.setColor(k2.s(i10));
                        } else {
                            int i11 = yle.fg;
                            paint2.setColor(k2.s(i11));
                            paint.setColor(k2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        k2.g(canvas, staticLayout, k2.u, k2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        yle.T2.setAlpha(i4);
                        rectF.set(nm.M(10.0f), nm.M(6.33f) + nm.M(22.0f) + this.p, i3 - nm.M(10.0f), y69.v(6.33f, nm.M(22.0f) + this.p, 1));
                        yle.W2.setColor(i2);
                        yle.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, yle.W2);
                        canvas2.save();
                        canvas2.translate(nm.M(10.0f) - this.q, nm.M(12.66f) + nm.M(22.0f) + this.p);
                        yle.W2.setColor(i2);
                        yle.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (pd2Var.S1 == null) {
                            pd2Var.S1 = new cl2((byte) 17);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = nm.M(nm.M(12.66f) + (nm.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, zt6.A(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            pd2Var.S1.l(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - nm.M(60.0f), f14, i3 - nm.M(32.0f), f12);
                            pd2Var.S1.l(canvas2, rectF, 2, f13);
                            rectF.set(i3 - nm.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, pd2Var.S1.w(f13, 2));
                            canvas2.restore();
                            canvas2.restore();
                        }
                    }
                }
                f = f9;
                f2 = f6;
                i3 = i7;
                i4 = alpha;
                f4 = f10;
                this.g.draw(canvas2);
                canvas2.restore();
                yle.T2.setAlpha(i4);
                rectF.set(nm.M(10.0f), nm.M(6.33f) + nm.M(22.0f) + this.p, i3 - nm.M(10.0f), y69.v(6.33f, nm.M(22.0f) + this.p, 1));
                yle.W2.setColor(i2);
                yle.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, yle.W2);
                canvas2.save();
                canvas2.translate(nm.M(10.0f) - this.q, nm.M(12.66f) + nm.M(22.0f) + this.p);
                yle.W2.setColor(i2);
                yle.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (pd2Var.S1 == null) {
                }
                if (this.n) {
                }
            } else {
                i2 = n;
                f = f9;
                f2 = f6;
                i3 = i7;
            }
            if (this.n) {
                if (this.l == null) {
                    Drawable mutate = pd2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                    this.l = mutate;
                    this.m = i2;
                    mutate.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                }
                if (i2 != this.m) {
                    Drawable drawable = this.l;
                    this.m = i2;
                    drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                }
                canvas2.save();
                int M4 = nm.M(16.0f);
                this.l.setBounds((i3 - M4) - nm.M(7.0f), (i9 - M4) - nm.M(5.0f), i3 - nm.M(7.0f), i9 - nm.M(5.0f));
                canvas2.rotate(nm.Y1(f, 0, ex7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
