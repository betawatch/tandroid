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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sd2 {
    public final qd2 a;
    public boolean b;
    public hsb c;
    public hsb d;
    public z51 e;
    public z51 f;
    public StaticLayout g;
    public StaticLayout h;
    public ab6 i;
    public eb6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ai9 t;
    public boolean u;
    public boolean v;

    public sd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        kd2 kd2Var;
        qd2 qd2Var = this.a;
        xd2 xd2Var = qd2Var.xb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new z51(qd2Var);
        }
        if (this.f == null) {
            z51 z51Var = new z51(qd2Var);
            this.f = z51Var;
            z51Var.f = new ad2(qd2Var, b);
        }
        float backgroundDrawableRight = ((qd2Var.getBackgroundDrawableRight() + (xd2Var != null ? xd2Var.i0 : 0.0f)) - ul.M(10 + ((!qd2Var.S5.P3() || qd2Var.E6 || qd2Var.J) ? 0 : 6))) - qd2Var.getExtraTextX();
        f97 f97Var = qd2Var.K;
        if (f97Var == null || f97Var.i) {
            if (qd2Var.S5.P3()) {
                i = qd2Var.getExtraTextX() + ul.M(12.0f) + qd2Var.P6;
                if (qd2Var.S5.D == 19) {
                    i -= Math.max(0, (ul.M(14.0f) + (Math.max(qd2Var.Z7, qd2Var.b8) + i)) - ul.q.x);
                }
            } else {
                boolean z = qd2Var.E6;
                int i2 = qd2Var.P6;
                if (z) {
                    M = ul.M(12.0f) + i2;
                    extraTextX = qd2Var.getExtraTextX();
                } else {
                    M = ul.M(qd2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = qd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) qd2Var.u3;
        }
        int M2 = ((int) (i + xd2Var.h0)) - ul.M(1.33f);
        int i3 = qd2Var.q0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int O1 = (int) qd2Var.O1(motionEvent);
        int M3 = (int) (ul.M(10.0f) + M2 + this.c.c + ul.M(4.0f));
        int M4 = ul.M(4.33f) + i3;
        RectF rectF = ul.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + ul.M(4.0f), ul.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), qd2Var.O1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !qd2Var.Pc && this.j == null && rectF.contains(motionEvent.getX(), qd2Var.O1(motionEvent));
        if (((z2 && !qd2Var.Pc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ab6 ab6Var = new ab6(qd2Var);
                this.i = ab6Var;
                ab6Var.d = new ad2(qd2Var, (byte) 0);
            }
            int M5 = (ul.M(10.0f) + M2) - this.o;
            int M6 = ul.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || O1 < M6 || x > M5 + i4 || O1 > this.g.getHeight() + M6) {
                    qd2Var.f3(1);
                } else {
                    try {
                        int i5 = O1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bgc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof zfc) || zfc.h) && !ul.C1())) {
                                int action = motionEvent.getAction();
                                eb6 eb6Var = this.j;
                                if (action == 0) {
                                    if (eb6Var == null || eb6Var.i != characterStyleArr[0]) {
                                        this.i.l(eb6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        nvb nvbVar = qd2Var.fc;
                                        float f4 = i5;
                                        float[] fArr = qd2.Kd;
                                        eb6 eb6Var2 = new eb6(characterStyle, nvbVar, f3, f4, 0);
                                        this.j = eb6Var2;
                                        ai9 ai9Var = this.t;
                                        if (ai9Var != null) {
                                            eb6Var2.d(svb.r1(0.1f, ai9Var.h()));
                                        }
                                        try {
                                            ta6 b2 = this.j.b();
                                            int[] Y1 = qd2.Y1(spannable, this.j.i);
                                            b2.d(this.g, Y1[0], 0.0f);
                                            this.g.getSelectionPath(Y1[0], Y1[1], b2);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    qd2Var.invalidate();
                                } else if (eb6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = eb6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        qd2Var.hb.K(qd2Var, characterStyle3, false);
                                        qd2Var.f3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        if4.g(e2, true);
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
                kd2 kd2Var2 = qd2Var.hb;
                if (kd2Var2 != null) {
                    kd2Var2.m0(qd2Var, (int) ((this.d.c / 2.0f) + ul.M(4.0f) + M3), M4);
                }
            } else if (this.v && !xd2Var.a3 && (kd2Var = qd2Var.hb) != null) {
                kd2Var.J0(qd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ab6 ab6Var2 = this.i;
            if (ab6Var2 != null) {
                ab6Var2.e(true);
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
        qd2 qd2Var = this.a;
        xd2 xd2Var = qd2Var.xb;
        c97 c97Var = qd2Var.L;
        if (c97Var == null || c97Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (xd2Var.S2) {
                f = ul.T1(1.0f - f, f, xd2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((qd2Var.getBackgroundDrawableRight() + (xd2Var != null ? xd2Var.i0 : 0.0f)) - ul.M(10 + ((!qd2Var.S5.P3() || qd2Var.E6 || qd2Var.J) ? 0 : 6))) - qd2Var.getExtraTextX();
            f97 f97Var = qd2Var.K;
            if (f97Var != null && !f97Var.i) {
                i = (int) qd2Var.u3;
            } else if (qd2Var.S5.P3()) {
                i = qd2Var.getExtraTextX() + ul.M(12.0f) + qd2Var.P6;
                if (qd2Var.S5.D == 19) {
                    i -= Math.max(0, (ul.M(14.0f) + (Math.max(qd2Var.Z7, qd2Var.b8) + i)) - ul.q.x);
                }
            } else {
                boolean z = qd2Var.E6;
                int i2 = qd2Var.P6;
                if (z) {
                    M = ul.M(12.0f) + i2;
                    extraTextX = qd2Var.getExtraTextX();
                } else {
                    M = ul.M(qd2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = qd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + xd2Var.h0)) - ul.M(1.33f);
            int i3 = qd2Var.q0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (xd2Var.Y2) {
                i5 = ul.W1(xd2Var.L1, xd2Var.U2, i5);
            }
            if (this.n && qd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = qd2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = xd2Var.a3;
            ai9 ai9Var = this.t;
            if (ai9Var == null) {
                ai9Var = new ai9(qd2Var);
                this.t = ai9Var;
            }
            int n = ai9Var.n(qd2Var.fc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            z51 z51Var = this.f;
            float a = z51Var != null ? z51Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            hsb hsbVar = this.c;
            if (hsbVar != null) {
                hsbVar.c(ul.M(10.0f), ul.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (ul.M(10.0f) + this.c.c + ul.M(4.0f)), ul.M(4.33f), ul.M(10.0f) + r1 + this.d.c, ul.M(21.66f));
                    z51 z51Var2 = this.e;
                    float a2 = z51Var2 != null ? z51Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, ul.M(17.0f), ul.M(17.0f), this.t.g);
                    this.d.c(ul.M(5.0f) + r1, ul.M(12.0f), f2, n, canvas);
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
        qd2 qd2Var = this.a;
        xd2 xd2Var = qd2Var.xb;
        c97 c97Var = qd2Var.L;
        if (c97Var == null || c97Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (xd2Var.S2) {
                f5 = ul.T1(1.0f - f5, f5, xd2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((qd2Var.getBackgroundDrawableRight() + (xd2Var != null ? xd2Var.i0 : 0.0f)) - ul.M(10 + ((!qd2Var.S5.P3() || qd2Var.E6 || qd2Var.J) ? 0 : 6))) - qd2Var.getExtraTextX();
            f97 f97Var = qd2Var.K;
            if (f97Var == null || f97Var.i) {
                if (qd2Var.S5.P3()) {
                    i = qd2Var.getExtraTextX() + ul.M(12.0f) + qd2Var.P6;
                    if (qd2Var.S5.D == 19) {
                        i -= Math.max(0, (ul.M(14.0f) + (Math.max(qd2Var.Z7, qd2Var.b8) + i)) - ul.q.x);
                    }
                } else {
                    boolean z = qd2Var.E6;
                    int i5 = qd2Var.P6;
                    if (z) {
                        M = ul.M(12.0f) + i5;
                        extraTextX = qd2Var.getExtraTextX();
                    } else {
                        M = ul.M(qd2Var.J ? 12.0f : 18.0f) + i5;
                        extraTextX = qd2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) qd2Var.u3;
            }
            int M2 = ((int) (i + xd2Var.h0)) - ul.M(1.33f);
            int i6 = qd2Var.q0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (xd2Var.Y2) {
                i8 = ul.W1(xd2Var.L1, xd2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (qd2Var.getPrimaryMessageObject() != null && qd2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (xd2Var.a3) {
                f8 = ul.T1(1.0f - f8, f8, xd2Var.L1);
            }
            float f9 = f8;
            ai9 ai9Var = this.t;
            if (ai9Var == null) {
                ai9Var = new ai9(qd2Var);
                this.t = ai9Var;
            }
            int n = ai9Var.n(qd2Var.fc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = ul.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            z51 z51Var = this.f;
            float a = z51Var != null ? z51Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, yt7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(ul.M(10.0f) - this.o, ul.M(22.0f));
                svb.Z2.linkColor = i2;
                ab6 ab6Var = this.i;
                if (ab6Var != null && ab6Var.g(canvas2)) {
                    qd2Var.q2();
                }
                if (qd2Var.S5.P3()) {
                    svb.Z2.setColor(svb.w0(svb.Wc, qd2Var.fc));
                } else {
                    svb.Z2.setColor(svb.w0(svb.Vc, qd2Var.fc));
                }
                int alpha = svb.Z2.getAlpha();
                svb.Z2.setAlpha((int) (alpha * f6));
                kd2 kd2Var = qd2Var.hb;
                if (kd2Var != null && kd2Var.k2() != null && qd2Var.getDelegate().k2().y(qd2Var.S5)) {
                    utb k2 = qd2Var.hb.k2();
                    boolean P3 = qd2Var.S5.P3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = k2.p;
                    if (k2.s0) {
                        Paint paint2 = k2.o;
                        if (P3) {
                            int i10 = svb.Mc;
                            paint2.setColor(k2.s(i10));
                            paint.setColor(k2.s(i10));
                        } else {
                            int i11 = svb.lg;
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
                        svb.Z2.setAlpha(i4);
                        rectF.set(ul.M(10.0f), ul.M(6.33f) + ul.M(22.0f) + this.p, i3 - ul.M(10.0f), to9.w(6.33f, ul.M(22.0f) + this.p, 1));
                        svb.c3.setColor(i2);
                        svb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, svb.c3);
                        canvas2.save();
                        canvas2.translate(ul.M(10.0f) - this.q, ul.M(12.66f) + ul.M(22.0f) + this.p);
                        svb.c3.setColor(i2);
                        svb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (qd2Var.O1 == null) {
                            qd2Var.O1 = new uo3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = ul.M(ul.M(12.66f) + (ul.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, ez6.x(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            qd2Var.O1.r(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - ul.M(60.0f), f14, i3 - ul.M(32.0f), f12);
                            qd2Var.O1.r(canvas2, rectF, 2, f13);
                            rectF.set(i3 - ul.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, qd2Var.O1.w(f13, 2));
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
                svb.Z2.setAlpha(i4);
                rectF.set(ul.M(10.0f), ul.M(6.33f) + ul.M(22.0f) + this.p, i3 - ul.M(10.0f), to9.w(6.33f, ul.M(22.0f) + this.p, 1));
                svb.c3.setColor(i2);
                svb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, svb.c3);
                canvas2.save();
                canvas2.translate(ul.M(10.0f) - this.q, ul.M(12.66f) + ul.M(22.0f) + this.p);
                svb.c3.setColor(i2);
                svb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (qd2Var.O1 == null) {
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
                    Drawable mutate = qd2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = ul.M(16.0f);
                this.l.setBounds((i3 - M4) - ul.M(7.0f), (i9 - M4) - ul.M(5.0f), i3 - ul.M(7.0f), i9 - ul.M(5.0f));
                canvas2.rotate(ul.W1(f, 0, yt7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
