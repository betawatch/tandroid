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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class nd2 {
    public final ld2 a;
    public boolean b;
    public nqb c;
    public nqb d;
    public t51 e;
    public t51 f;
    public StaticLayout g;
    public StaticLayout h;
    public ka6 i;
    public oa6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public kg9 t;
    public boolean u;
    public boolean v;

    public nd2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        fd2 fd2Var;
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new t51(ld2Var);
        }
        if (this.f == null) {
            t51 t51Var = new t51(ld2Var);
            this.f = t51Var;
            t51Var.f = new vc2(ld2Var, (byte) 0);
        }
        float backgroundDrawableRight = ((ld2Var.getBackgroundDrawableRight() + (sd2Var != null ? sd2Var.i0 : 0.0f)) - ol.M(10 + ((!ld2Var.T5.O3() || ld2Var.F6 || ld2Var.K) ? 0 : 6))) - ld2Var.getExtraTextX();
        o87 o87Var = ld2Var.L;
        if (o87Var == null || o87Var.i) {
            if (ld2Var.T5.O3()) {
                i = ld2Var.getExtraTextX() + ol.M(12.0f) + ld2Var.Q6;
                if (ld2Var.T5.D == 19) {
                    i -= Math.max(0, (ol.M(14.0f) + (Math.max(ld2Var.a8, ld2Var.c8) + i)) - ol.q.x);
                }
            } else {
                boolean z = ld2Var.F6;
                int i2 = ld2Var.Q6;
                if (z) {
                    M = ol.M(12.0f) + i2;
                    extraTextX = ld2Var.getExtraTextX();
                } else {
                    M = ol.M(ld2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = ld2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) ld2Var.v3;
        }
        int M2 = ((int) (i + sd2Var.h0)) - ol.M(1.33f);
        int i3 = ld2Var.r0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int P1 = (int) ld2Var.P1(motionEvent);
        int M3 = (int) (ol.M(10.0f) + M2 + this.c.c + ol.M(4.0f));
        int M4 = ol.M(4.33f) + i3;
        RectF rectF = ol.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + ol.M(4.0f), ol.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), ld2Var.P1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !ld2Var.Rc && this.j == null && rectF.contains(motionEvent.getX(), ld2Var.P1(motionEvent));
        if (((z2 && !ld2Var.Rc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ka6 ka6Var = new ka6(ld2Var);
                this.i = ka6Var;
                ka6Var.d = new vc2(ld2Var, (byte) 0);
            }
            int M5 = (ol.M(10.0f) + M2) - this.o;
            int M6 = ol.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || P1 < M6 || x > M5 + i4 || P1 > this.g.getHeight() + M6) {
                    ld2Var.i3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, fec.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof dec) || dec.h) && !ol.B1())) {
                                int action = motionEvent.getAction();
                                oa6 oa6Var = this.j;
                                if (action == 0) {
                                    if (oa6Var == null || oa6Var.i != characterStyleArr[0]) {
                                        this.i.l(oa6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        stb stbVar = ld2Var.gc;
                                        float f4 = i5;
                                        float[] fArr = ld2.Md;
                                        oa6 oa6Var2 = new oa6(characterStyle, stbVar, f3, f4, 0);
                                        this.j = oa6Var2;
                                        kg9 kg9Var = this.t;
                                        if (kg9Var != null) {
                                            oa6Var2.d(xtb.p1(0.1f, kg9Var.h()));
                                        }
                                        try {
                                            da6 b = this.j.b();
                                            int[] Z1 = ld2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    ld2Var.invalidate();
                                } else if (oa6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = oa6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        ld2Var.ib.L(ld2Var, characterStyle3, false);
                                        ld2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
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
                fd2 fd2Var2 = ld2Var.ib;
                if (fd2Var2 != null) {
                    fd2Var2.n0(ld2Var, (int) ((this.d.c / 2.0f) + ol.M(4.0f) + M3), M4);
                }
            } else if (this.v && !sd2Var.a3 && (fd2Var = ld2Var.ib) != null) {
                fd2Var.J0(ld2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ka6 ka6Var2 = this.i;
            if (ka6Var2 != null) {
                ka6Var2.e(true);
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
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        l87 l87Var = ld2Var.M;
        if (l87Var == null || l87Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (sd2Var.S2) {
                f = ol.S1(1.0f - f, f, sd2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((ld2Var.getBackgroundDrawableRight() + (sd2Var != null ? sd2Var.i0 : 0.0f)) - ol.M(10 + ((!ld2Var.T5.O3() || ld2Var.F6 || ld2Var.K) ? 0 : 6))) - ld2Var.getExtraTextX();
            o87 o87Var = ld2Var.L;
            if (o87Var != null && !o87Var.i) {
                i = (int) ld2Var.v3;
            } else if (ld2Var.T5.O3()) {
                i = ld2Var.getExtraTextX() + ol.M(12.0f) + ld2Var.Q6;
                if (ld2Var.T5.D == 19) {
                    i -= Math.max(0, (ol.M(14.0f) + (Math.max(ld2Var.a8, ld2Var.c8) + i)) - ol.q.x);
                }
            } else {
                boolean z = ld2Var.F6;
                int i2 = ld2Var.Q6;
                if (z) {
                    M = ol.M(12.0f) + i2;
                    extraTextX = ld2Var.getExtraTextX();
                } else {
                    M = ol.M(ld2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = ld2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + sd2Var.h0)) - ol.M(1.33f);
            int i3 = ld2Var.r0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (sd2Var.Y2) {
                i5 = ol.V1(sd2Var.L1, sd2Var.U2, i5);
            }
            if (this.n && ld2Var.getPrimaryMessageObject() != null) {
                boolean z2 = ld2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = sd2Var.a3;
            kg9 kg9Var = this.t;
            if (kg9Var == null) {
                kg9Var = new kg9(ld2Var);
                this.t = kg9Var;
            }
            int n = kg9Var.n(ld2Var.gc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            t51 t51Var = this.f;
            float a = t51Var != null ? t51Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            nqb nqbVar = this.c;
            if (nqbVar != null) {
                nqbVar.c(ol.M(10.0f), ol.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (ol.M(10.0f) + this.c.c + ol.M(4.0f)), ol.M(4.33f), ol.M(10.0f) + r1 + this.d.c, ol.M(21.66f));
                    t51 t51Var2 = this.e;
                    float a2 = t51Var2 != null ? t51Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, ol.M(17.0f), ol.M(17.0f), this.t.g);
                    this.d.c(ol.M(5.0f) + r1, ol.M(12.0f), f2, n, canvas);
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
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        l87 l87Var = ld2Var.M;
        if (l87Var == null || l87Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (sd2Var.S2) {
                f5 = ol.S1(1.0f - f5, f5, sd2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((ld2Var.getBackgroundDrawableRight() + (sd2Var != null ? sd2Var.i0 : 0.0f)) - ol.M(10 + ((!ld2Var.T5.O3() || ld2Var.F6 || ld2Var.K) ? 0 : 6))) - ld2Var.getExtraTextX();
            o87 o87Var = ld2Var.L;
            if (o87Var == null || o87Var.i) {
                if (ld2Var.T5.O3()) {
                    i = ld2Var.getExtraTextX() + ol.M(12.0f) + ld2Var.Q6;
                    if (ld2Var.T5.D == 19) {
                        i -= Math.max(0, (ol.M(14.0f) + (Math.max(ld2Var.a8, ld2Var.c8) + i)) - ol.q.x);
                    }
                } else {
                    boolean z = ld2Var.F6;
                    int i5 = ld2Var.Q6;
                    if (z) {
                        M = ol.M(12.0f) + i5;
                        extraTextX = ld2Var.getExtraTextX();
                    } else {
                        M = ol.M(ld2Var.K ? 12.0f : 18.0f) + i5;
                        extraTextX = ld2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) ld2Var.v3;
            }
            int M2 = ((int) (i + sd2Var.h0)) - ol.M(1.33f);
            int i6 = ld2Var.r0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (sd2Var.Y2) {
                i8 = ol.V1(sd2Var.L1, sd2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (ld2Var.getPrimaryMessageObject() != null && ld2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (sd2Var.a3) {
                f8 = ol.S1(1.0f - f8, f8, sd2Var.L1);
            }
            float f9 = f8;
            kg9 kg9Var = this.t;
            if (kg9Var == null) {
                kg9Var = new kg9(ld2Var);
                this.t = kg9Var;
            }
            int n = kg9Var.n(ld2Var.gc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = ol.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            t51 t51Var = this.f;
            float a = t51Var != null ? t51Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, es7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(ol.M(10.0f) - this.o, ol.M(22.0f));
                xtb.Z2.linkColor = i2;
                ka6 ka6Var = this.i;
                if (ka6Var != null && ka6Var.g(canvas2)) {
                    ld2Var.r2();
                }
                if (ld2Var.T5.O3()) {
                    xtb.Z2.setColor(xtb.v0(xtb.Wc, ld2Var.gc));
                } else {
                    xtb.Z2.setColor(xtb.v0(xtb.Vc, ld2Var.gc));
                }
                int alpha = xtb.Z2.getAlpha();
                xtb.Z2.setAlpha((int) (alpha * f6));
                fd2 fd2Var = ld2Var.ib;
                if (fd2Var != null && fd2Var.l2() != null && ld2Var.getDelegate().l2().y(ld2Var.T5)) {
                    asb l2 = ld2Var.ib.l2();
                    boolean O3 = ld2Var.T5.O3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = l2.p;
                    if (l2.s0) {
                        Paint paint2 = l2.o;
                        if (O3) {
                            int i10 = xtb.Mc;
                            paint2.setColor(l2.s(i10));
                            paint.setColor(l2.s(i10));
                        } else {
                            int i11 = xtb.lg;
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
                        xtb.Z2.setAlpha(i4);
                        rectF.set(ol.M(10.0f), ol.M(6.33f) + ol.M(22.0f) + this.p, i3 - ol.M(10.0f), dn9.w(6.33f, ol.M(22.0f) + this.p, 1));
                        xtb.c3.setColor(i2);
                        xtb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, xtb.c3);
                        canvas2.save();
                        canvas2.translate(ol.M(10.0f) - this.q, ol.M(12.66f) + ol.M(22.0f) + this.p);
                        xtb.c3.setColor(i2);
                        xtb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (ld2Var.P1 == null) {
                            ld2Var.P1 = new no3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = ol.M(ol.M(12.66f) + (ol.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, ny6.x(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            ld2Var.P1.r(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - ol.M(60.0f), f14, i3 - ol.M(32.0f), f12);
                            ld2Var.P1.r(canvas2, rectF, 2, f13);
                            rectF.set(i3 - ol.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, ld2Var.P1.w(f13, 2));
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
                xtb.Z2.setAlpha(i4);
                rectF.set(ol.M(10.0f), ol.M(6.33f) + ol.M(22.0f) + this.p, i3 - ol.M(10.0f), dn9.w(6.33f, ol.M(22.0f) + this.p, 1));
                xtb.c3.setColor(i2);
                xtb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, xtb.c3);
                canvas2.save();
                canvas2.translate(ol.M(10.0f) - this.q, ol.M(12.66f) + ol.M(22.0f) + this.p);
                xtb.c3.setColor(i2);
                xtb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (ld2Var.P1 == null) {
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
                    Drawable mutate = ld2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = ol.M(16.0f);
                this.l.setBounds((i3 - M4) - ol.M(7.0f), (i9 - M4) - ol.M(5.0f), i3 - ol.M(7.0f), i9 - ol.M(5.0f));
                canvas2.rotate(ol.V1(f, 0, es7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
