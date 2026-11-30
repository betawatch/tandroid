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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hc2 {
    public final fc2 a;
    public boolean b;
    public mob c;
    public mob d;
    public w41 e;
    public w41 f;
    public StaticLayout g;
    public StaticLayout h;
    public s86 i;
    public w86 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public qe9 t;
    public boolean u;
    public boolean v;

    public hc2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        zb2 zb2Var;
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new w41(fc2Var);
        }
        if (this.f == null) {
            w41 w41Var = new w41(fc2Var);
            this.f = w41Var;
            w41Var.f = new qb2(fc2Var, b);
        }
        float backgroundDrawableRight = ((fc2Var.getBackgroundDrawableRight() + (mc2Var != null ? mc2Var.i0 : 0.0f)) - hl.M(10 + ((!fc2Var.Q5.O3() || fc2Var.C6 || fc2Var.K) ? 0 : 6))) - fc2Var.getExtraTextX();
        v67 v67Var = fc2Var.L;
        if (v67Var == null || v67Var.i) {
            if (fc2Var.Q5.O3()) {
                i = fc2Var.getExtraTextX() + hl.M(12.0f) + fc2Var.N6;
                if (fc2Var.Q5.D == 19) {
                    i -= Math.max(0, (hl.M(14.0f) + (Math.max(fc2Var.X7, fc2Var.Z7) + i)) - hl.q.x);
                }
            } else {
                boolean z = fc2Var.C6;
                int i2 = fc2Var.N6;
                if (z) {
                    M = hl.M(12.0f) + i2;
                    extraTextX = fc2Var.getExtraTextX();
                } else {
                    M = hl.M(fc2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = fc2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) fc2Var.s3;
        }
        int M2 = ((int) (i + mc2Var.h0)) - hl.M(1.33f);
        int i3 = fc2Var.r0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int P1 = (int) fc2Var.P1(motionEvent);
        int M3 = (int) (hl.M(10.0f) + M2 + this.c.c + hl.M(4.0f));
        int M4 = hl.M(4.33f) + i3;
        RectF rectF = hl.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + hl.M(4.0f), hl.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), fc2Var.P1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !fc2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), fc2Var.P1(motionEvent));
        if (((z2 && !fc2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                s86 s86Var = new s86(fc2Var);
                this.i = s86Var;
                s86Var.d = new qb2(fc2Var, (byte) 0);
            }
            int M5 = (hl.M(10.0f) + M2) - this.o;
            int M6 = hl.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || P1 < M6 || x > M5 + i4 || P1 > this.g.getHeight() + M6) {
                    fc2Var.i3(1);
                } else {
                    try {
                        int i5 = P1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, dcc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof bcc) || bcc.h) && !hl.B1())) {
                                int action = motionEvent.getAction();
                                w86 w86Var = this.j;
                                if (action == 0) {
                                    if (w86Var == null || w86Var.i != characterStyleArr[0]) {
                                        this.i.l(w86Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        trb trbVar = fc2Var.dc;
                                        float f4 = i5;
                                        float[] fArr = fc2.Jd;
                                        w86 w86Var2 = new w86(characterStyle, trbVar, f3, f4, 0);
                                        this.j = w86Var2;
                                        qe9 qe9Var = this.t;
                                        if (qe9Var != null) {
                                            w86Var2.d(xrb.p1(0.1f, qe9Var.h()));
                                        }
                                        try {
                                            l86 b2 = this.j.b();
                                            int[] Z1 = fc2.Z1(spannable, this.j.i);
                                            b2.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b2);
                                        } catch (Exception e) {
                                            ed4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    fc2Var.invalidate();
                                } else if (w86Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = w86Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        fc2Var.fb.L(fc2Var, characterStyle3, false);
                                        fc2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ed4.g(e2, true);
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
                zb2 zb2Var2 = fc2Var.fb;
                if (zb2Var2 != null) {
                    zb2Var2.n0(fc2Var, (int) ((this.d.c / 2.0f) + hl.M(4.0f) + M3), M4);
                }
            } else if (this.v && !mc2Var.a3 && (zb2Var = fc2Var.fb) != null) {
                zb2Var.J0(fc2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            s86 s86Var2 = this.i;
            if (s86Var2 != null) {
                s86Var2.e(true);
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
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        s67 s67Var = fc2Var.M;
        if (s67Var == null || s67Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (mc2Var.S2) {
                f = hl.S1(1.0f - f, f, mc2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((fc2Var.getBackgroundDrawableRight() + (mc2Var != null ? mc2Var.i0 : 0.0f)) - hl.M(10 + ((!fc2Var.Q5.O3() || fc2Var.C6 || fc2Var.K) ? 0 : 6))) - fc2Var.getExtraTextX();
            v67 v67Var = fc2Var.L;
            if (v67Var != null && !v67Var.i) {
                i = (int) fc2Var.s3;
            } else if (fc2Var.Q5.O3()) {
                i = fc2Var.getExtraTextX() + hl.M(12.0f) + fc2Var.N6;
                if (fc2Var.Q5.D == 19) {
                    i -= Math.max(0, (hl.M(14.0f) + (Math.max(fc2Var.X7, fc2Var.Z7) + i)) - hl.q.x);
                }
            } else {
                boolean z = fc2Var.C6;
                int i2 = fc2Var.N6;
                if (z) {
                    M = hl.M(12.0f) + i2;
                    extraTextX = fc2Var.getExtraTextX();
                } else {
                    M = hl.M(fc2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = fc2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + mc2Var.h0)) - hl.M(1.33f);
            int i3 = fc2Var.r0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (mc2Var.Y2) {
                i5 = hl.V1(mc2Var.L1, mc2Var.U2, i5);
            }
            if (this.n && fc2Var.getPrimaryMessageObject() != null) {
                boolean z2 = fc2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = mc2Var.a3;
            qe9 qe9Var = this.t;
            if (qe9Var == null) {
                qe9Var = new qe9(fc2Var);
                this.t = qe9Var;
            }
            int n = qe9Var.n(fc2Var.dc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            w41 w41Var = this.f;
            float a = w41Var != null ? w41Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            mob mobVar = this.c;
            if (mobVar != null) {
                mobVar.c(hl.M(10.0f), hl.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (hl.M(10.0f) + this.c.c + hl.M(4.0f)), hl.M(4.33f), hl.M(10.0f) + r1 + this.d.c, hl.M(21.66f));
                    w41 w41Var2 = this.e;
                    float a2 = w41Var2 != null ? w41Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, hl.M(17.0f), hl.M(17.0f), this.t.g);
                    this.d.c(hl.M(5.0f) + r1, hl.M(12.0f), f2, n, canvas);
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
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        s67 s67Var = fc2Var.M;
        if (s67Var == null || s67Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (mc2Var.S2) {
                f5 = hl.S1(1.0f - f5, f5, mc2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((fc2Var.getBackgroundDrawableRight() + (mc2Var != null ? mc2Var.i0 : 0.0f)) - hl.M(10 + ((!fc2Var.Q5.O3() || fc2Var.C6 || fc2Var.K) ? 0 : 6))) - fc2Var.getExtraTextX();
            v67 v67Var = fc2Var.L;
            if (v67Var == null || v67Var.i) {
                if (fc2Var.Q5.O3()) {
                    i = fc2Var.getExtraTextX() + hl.M(12.0f) + fc2Var.N6;
                    if (fc2Var.Q5.D == 19) {
                        i -= Math.max(0, (hl.M(14.0f) + (Math.max(fc2Var.X7, fc2Var.Z7) + i)) - hl.q.x);
                    }
                } else {
                    boolean z = fc2Var.C6;
                    int i5 = fc2Var.N6;
                    if (z) {
                        M = hl.M(12.0f) + i5;
                        extraTextX = fc2Var.getExtraTextX();
                    } else {
                        M = hl.M(fc2Var.K ? 12.0f : 18.0f) + i5;
                        extraTextX = fc2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) fc2Var.s3;
            }
            int M2 = ((int) (i + mc2Var.h0)) - hl.M(1.33f);
            int i6 = fc2Var.r0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (mc2Var.Y2) {
                i8 = hl.V1(mc2Var.L1, mc2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (fc2Var.getPrimaryMessageObject() != null && fc2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (mc2Var.a3) {
                f8 = hl.S1(1.0f - f8, f8, mc2Var.L1);
            }
            float f9 = f8;
            qe9 qe9Var = this.t;
            if (qe9Var == null) {
                qe9Var = new qe9(fc2Var);
                this.t = qe9Var;
            }
            int n = qe9Var.n(fc2Var.dc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = hl.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            w41 w41Var = this.f;
            float a = w41Var != null ? w41Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, lq7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(hl.M(10.0f) - this.o, hl.M(22.0f));
                xrb.Z2.linkColor = i2;
                s86 s86Var = this.i;
                if (s86Var != null && s86Var.g(canvas2)) {
                    fc2Var.r2();
                }
                if (fc2Var.Q5.O3()) {
                    xrb.Z2.setColor(xrb.v0(xrb.Wc, fc2Var.dc));
                } else {
                    xrb.Z2.setColor(xrb.v0(xrb.Vc, fc2Var.dc));
                }
                int alpha = xrb.Z2.getAlpha();
                xrb.Z2.setAlpha((int) (alpha * f6));
                zb2 zb2Var = fc2Var.fb;
                if (zb2Var != null && zb2Var.l2() != null && fc2Var.getDelegate().l2().y(fc2Var.Q5)) {
                    zpb l2 = fc2Var.fb.l2();
                    boolean O3 = fc2Var.Q5.O3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = l2.p;
                    if (l2.s0) {
                        Paint paint2 = l2.o;
                        if (O3) {
                            int i10 = xrb.Mc;
                            paint2.setColor(l2.s(i10));
                            paint.setColor(l2.s(i10));
                        } else {
                            int i11 = xrb.lg;
                            paint2.setColor(l2.s(i11));
                            paint.setColor(l2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        l2.g(canvas, staticLayout, l2.u, l2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        xrb.Z2.setAlpha(i4);
                        rectF.set(hl.M(10.0f), hl.M(6.33f) + hl.M(22.0f) + this.p, i3 - hl.M(10.0f), jl9.v(6.33f, hl.M(22.0f) + this.p, 1));
                        xrb.c3.setColor(i2);
                        xrb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, xrb.c3);
                        canvas2.save();
                        canvas2.translate(hl.M(10.0f) - this.q, hl.M(12.66f) + hl.M(22.0f) + this.p);
                        xrb.c3.setColor(i2);
                        xrb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (fc2Var.P1 == null) {
                            fc2Var.P1 = new cn3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = hl.M(hl.M(12.66f) + (hl.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, uv6.y(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            fc2Var.P1.r(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - hl.M(60.0f), f14, i3 - hl.M(32.0f), f12);
                            fc2Var.P1.r(canvas2, rectF, 2, f13);
                            rectF.set(i3 - hl.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, fc2Var.P1.w(f13, 2));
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
                xrb.Z2.setAlpha(i4);
                rectF.set(hl.M(10.0f), hl.M(6.33f) + hl.M(22.0f) + this.p, i3 - hl.M(10.0f), jl9.v(6.33f, hl.M(22.0f) + this.p, 1));
                xrb.c3.setColor(i2);
                xrb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, xrb.c3);
                canvas2.save();
                canvas2.translate(hl.M(10.0f) - this.q, hl.M(12.66f) + hl.M(22.0f) + this.p);
                xrb.c3.setColor(i2);
                xrb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (fc2Var.P1 == null) {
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
                    Drawable mutate = fc2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = hl.M(16.0f);
                this.l.setBounds((i3 - M4) - hl.M(7.0f), (i9 - M4) - hl.M(5.0f), i3 - hl.M(7.0f), i9 - hl.M(5.0f));
                canvas2.rotate(hl.V1(f, 0, lq7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
