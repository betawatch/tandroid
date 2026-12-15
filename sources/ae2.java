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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ae2 {
    public final yd2 a;
    public boolean b;
    public xub c;
    public xub d;
    public e61 e;
    public e61 f;
    public StaticLayout g;
    public StaticLayout h;
    public fd6 i;
    public jd6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ck9 t;
    public boolean u;
    public boolean v;

    public ae2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        sd2 sd2Var;
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new e61(yd2Var);
        }
        if (this.f == null) {
            e61 e61Var = new e61(yd2Var);
            this.f = e61Var;
            e61Var.f = new id2(yd2Var, b);
        }
        float backgroundDrawableRight = ((yd2Var.getBackgroundDrawableRight() + (fe2Var != null ? fe2Var.i0 : 0.0f)) - bm.M(10 + ((!yd2Var.T5.Q3() || yd2Var.F6 || yd2Var.J) ? 0 : 6))) - yd2Var.getExtraTextX();
        ya7 ya7Var = yd2Var.K;
        if (ya7Var == null || ya7Var.i) {
            if (yd2Var.T5.Q3()) {
                i = yd2Var.getExtraTextX() + bm.M(12.0f) + yd2Var.S6;
                if (yd2Var.T5.D == 19) {
                    i -= Math.max(0, (bm.M(14.0f) + (Math.max(yd2Var.c8, yd2Var.e8) + i)) - bm.q.x);
                }
            } else {
                boolean z = yd2Var.F6;
                int i2 = yd2Var.S6;
                if (z) {
                    M = bm.M(12.0f) + i2;
                    extraTextX = yd2Var.getExtraTextX();
                } else {
                    M = bm.M(yd2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = yd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) yd2Var.v3;
        }
        int M2 = ((int) (i + fe2Var.h0)) - bm.M(1.33f);
        int i3 = yd2Var.r0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int O1 = (int) yd2Var.O1(motionEvent);
        int M3 = (int) (bm.M(10.0f) + M2 + this.c.c + bm.M(4.0f));
        int M4 = bm.M(4.33f) + i3;
        RectF rectF = bm.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + bm.M(4.0f), bm.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), yd2Var.O1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !yd2Var.Vc && this.j == null && rectF.contains(motionEvent.getX(), yd2Var.O1(motionEvent));
        if (((z2 && !yd2Var.Vc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                fd6 fd6Var = new fd6(yd2Var);
                this.i = fd6Var;
                fd6Var.d = new id2(yd2Var, (byte) 0);
            }
            int M5 = (bm.M(10.0f) + M2) - this.o;
            int M6 = bm.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || O1 < M6 || x > M5 + i4 || O1 > this.g.getHeight() + M6) {
                    yd2Var.k3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, nic.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof lic) || lic.h) && !bm.D1())) {
                                int action = motionEvent.getAction();
                                jd6 jd6Var = this.j;
                                if (action == 0) {
                                    if (jd6Var == null || jd6Var.i != characterStyleArr[0]) {
                                        this.i.l(jd6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        cyb cybVar = yd2Var.ic;
                                        float f4 = i5;
                                        float[] fArr = yd2.ge;
                                        jd6 jd6Var2 = new jd6(characterStyle, cybVar, f3, f4, 0);
                                        this.j = jd6Var2;
                                        ck9 ck9Var = this.t;
                                        if (ck9Var != null) {
                                            jd6Var2.d(gyb.p1(0.1f, ck9Var.h()));
                                        }
                                        try {
                                            yc6 b2 = this.j.b();
                                            int[] Y1 = yd2.Y1(spannable, this.j.i);
                                            b2.d(this.g, Y1[0], 0.0f);
                                            this.g.getSelectionPath(Y1[0], Y1[1], b2);
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    yd2Var.invalidate();
                                } else if (jd6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = jd6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        yd2Var.kb.Q(yd2Var, characterStyle3, false);
                                        yd2Var.k3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        cg4.g(e2, true);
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
                sd2 sd2Var2 = yd2Var.kb;
                if (sd2Var2 != null) {
                    sd2Var2.y0(yd2Var, (int) ((this.d.c / 2.0f) + bm.M(4.0f) + M3), M4);
                }
            } else if (this.v && !fe2Var.a3 && (sd2Var = yd2Var.kb) != null) {
                sd2Var.a1(yd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            fd6 fd6Var2 = this.i;
            if (fd6Var2 != null) {
                fd6Var2.e(true);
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
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        va7 va7Var = yd2Var.L;
        if (va7Var == null || va7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (fe2Var.S2) {
                f = bm.U1(1.0f - f, f, fe2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((yd2Var.getBackgroundDrawableRight() + (fe2Var != null ? fe2Var.i0 : 0.0f)) - bm.M(10 + ((!yd2Var.T5.Q3() || yd2Var.F6 || yd2Var.J) ? 0 : 6))) - yd2Var.getExtraTextX();
            ya7 ya7Var = yd2Var.K;
            if (ya7Var != null && !ya7Var.i) {
                i = (int) yd2Var.v3;
            } else if (yd2Var.T5.Q3()) {
                i = yd2Var.getExtraTextX() + bm.M(12.0f) + yd2Var.S6;
                if (yd2Var.T5.D == 19) {
                    i -= Math.max(0, (bm.M(14.0f) + (Math.max(yd2Var.c8, yd2Var.e8) + i)) - bm.q.x);
                }
            } else {
                boolean z = yd2Var.F6;
                int i2 = yd2Var.S6;
                if (z) {
                    M = bm.M(12.0f) + i2;
                    extraTextX = yd2Var.getExtraTextX();
                } else {
                    M = bm.M(yd2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = yd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + fe2Var.h0)) - bm.M(1.33f);
            int i3 = yd2Var.r0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (fe2Var.Y2) {
                i5 = bm.X1(fe2Var.L1, fe2Var.U2, i5);
            }
            if (this.n && yd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = yd2Var.getPrimaryMessageObject().d3;
            }
            boolean z3 = fe2Var.a3;
            ck9 ck9Var = this.t;
            if (ck9Var == null) {
                ck9Var = new ck9(yd2Var);
                this.t = ck9Var;
            }
            int n = ck9Var.n(yd2Var.ic);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            e61 e61Var = this.f;
            float a = e61Var != null ? e61Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            xub xubVar = this.c;
            if (xubVar != null) {
                xubVar.c(bm.M(10.0f), bm.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (bm.M(10.0f) + this.c.c + bm.M(4.0f)), bm.M(4.33f), bm.M(10.0f) + r1 + this.d.c, bm.M(21.66f));
                    e61 e61Var2 = this.e;
                    float a2 = e61Var2 != null ? e61Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, bm.M(17.0f), bm.M(17.0f), this.t.g);
                    this.d.c(bm.M(5.0f) + r1, bm.M(12.0f), f2, n, canvas);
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
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        va7 va7Var = yd2Var.L;
        if (va7Var == null || va7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (fe2Var.S2) {
                f5 = bm.U1(1.0f - f5, f5, fe2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((yd2Var.getBackgroundDrawableRight() + (fe2Var != null ? fe2Var.i0 : 0.0f)) - bm.M(10 + ((!yd2Var.T5.Q3() || yd2Var.F6 || yd2Var.J) ? 0 : 6))) - yd2Var.getExtraTextX();
            ya7 ya7Var = yd2Var.K;
            if (ya7Var == null || ya7Var.i) {
                if (yd2Var.T5.Q3()) {
                    i = yd2Var.getExtraTextX() + bm.M(12.0f) + yd2Var.S6;
                    if (yd2Var.T5.D == 19) {
                        i -= Math.max(0, (bm.M(14.0f) + (Math.max(yd2Var.c8, yd2Var.e8) + i)) - bm.q.x);
                    }
                } else {
                    boolean z = yd2Var.F6;
                    int i5 = yd2Var.S6;
                    if (z) {
                        M = bm.M(12.0f) + i5;
                        extraTextX = yd2Var.getExtraTextX();
                    } else {
                        M = bm.M(yd2Var.J ? 12.0f : 18.0f) + i5;
                        extraTextX = yd2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) yd2Var.v3;
            }
            int M2 = ((int) (i + fe2Var.h0)) - bm.M(1.33f);
            int i6 = yd2Var.r0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (fe2Var.Y2) {
                i8 = bm.X1(fe2Var.L1, fe2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (yd2Var.getPrimaryMessageObject() != null && yd2Var.getPrimaryMessageObject().d3)) ? 1.0f : 0.0f;
            if (fe2Var.a3) {
                f8 = bm.U1(1.0f - f8, f8, fe2Var.L1);
            }
            float f9 = f8;
            ck9 ck9Var = this.t;
            if (ck9Var == null) {
                ck9Var = new ck9(yd2Var);
                this.t = ck9Var;
            }
            int n = ck9Var.n(yd2Var.ic);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = bm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            e61 e61Var = this.f;
            float a = e61Var != null ? e61Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, uv7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(bm.M(10.0f) - this.o, bm.M(22.0f));
                gyb.T2.linkColor = i2;
                fd6 fd6Var = this.i;
                if (fd6Var != null && fd6Var.g(canvas2)) {
                    yd2Var.s2();
                }
                if (yd2Var.T5.Q3()) {
                    gyb.T2.setColor(gyb.u0(gyb.Qc, yd2Var.ic));
                } else {
                    gyb.T2.setColor(gyb.u0(gyb.Pc, yd2Var.ic));
                }
                int alpha = gyb.T2.getAlpha();
                gyb.T2.setAlpha((int) (alpha * f6));
                sd2 sd2Var = yd2Var.kb;
                if (sd2Var != null && sd2Var.B2() != null && yd2Var.getDelegate().B2().y(yd2Var.T5)) {
                    kwb B2 = yd2Var.kb.B2();
                    boolean Q3 = yd2Var.T5.Q3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = B2.p;
                    if (B2.s0) {
                        Paint paint2 = B2.o;
                        if (Q3) {
                            int i10 = gyb.Gc;
                            paint2.setColor(B2.s(i10));
                            paint.setColor(B2.s(i10));
                        } else {
                            int i11 = gyb.fg;
                            paint2.setColor(B2.s(i11));
                            paint.setColor(B2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        B2.g(canvas, staticLayout, B2.u, B2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        gyb.T2.setAlpha(i4);
                        rectF.set(bm.M(10.0f), bm.M(6.33f) + bm.M(22.0f) + this.p, i3 - bm.M(10.0f), ss9.v(6.33f, bm.M(22.0f) + this.p, 1));
                        gyb.W2.setColor(i2);
                        gyb.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, gyb.W2);
                        canvas2.save();
                        canvas2.translate(bm.M(10.0f) - this.q, bm.M(12.66f) + bm.M(22.0f) + this.p);
                        gyb.W2.setColor(i2);
                        gyb.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (yd2Var.P1 == null) {
                            yd2Var.P1 = new lp3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = bm.M(bm.M(12.66f) + (bm.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, g37.x(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            yd2Var.P1.q(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - bm.M(60.0f), f14, i3 - bm.M(32.0f), f12);
                            yd2Var.P1.q(canvas2, rectF, 2, f13);
                            rectF.set(i3 - bm.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, yd2Var.P1.v(f13, 2));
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
                gyb.T2.setAlpha(i4);
                rectF.set(bm.M(10.0f), bm.M(6.33f) + bm.M(22.0f) + this.p, i3 - bm.M(10.0f), ss9.v(6.33f, bm.M(22.0f) + this.p, 1));
                gyb.W2.setColor(i2);
                gyb.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, gyb.W2);
                canvas2.save();
                canvas2.translate(bm.M(10.0f) - this.q, bm.M(12.66f) + bm.M(22.0f) + this.p);
                gyb.W2.setColor(i2);
                gyb.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (yd2Var.P1 == null) {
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
                    Drawable mutate = yd2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = bm.M(16.0f);
                this.l.setBounds((i3 - M4) - bm.M(7.0f), (i9 - M4) - bm.M(5.0f), i3 - bm.M(7.0f), i9 - bm.M(5.0f));
                canvas2.rotate(bm.X1(f, 0, uv7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
