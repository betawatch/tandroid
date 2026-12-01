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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ad2 {
    public final yc2 a;
    public boolean b;
    public upb c;
    public upb d;
    public h51 e;
    public h51 f;
    public StaticLayout g;
    public StaticLayout h;
    public q96 i;
    public u96 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public uf9 t;
    public boolean u;
    public boolean v;

    public ad2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        sc2 sc2Var;
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new h51(yc2Var);
        }
        if (this.f == null) {
            h51 h51Var = new h51(yc2Var);
            this.f = h51Var;
            h51Var.f = new jc2(yc2Var, (byte) 0);
        }
        float backgroundDrawableRight = ((yc2Var.getBackgroundDrawableRight() + (fd2Var != null ? fd2Var.i0 : 0.0f)) - gl.M(10 + ((!yc2Var.Q5.O3() || yc2Var.C6 || yc2Var.K) ? 0 : 6))) - yc2Var.getExtraTextX();
        u77 u77Var = yc2Var.L;
        if (u77Var == null || u77Var.i) {
            if (yc2Var.Q5.O3()) {
                i = yc2Var.getExtraTextX() + gl.M(12.0f) + yc2Var.N6;
                if (yc2Var.Q5.D == 19) {
                    i -= Math.max(0, (gl.M(14.0f) + (Math.max(yc2Var.X7, yc2Var.Z7) + i)) - gl.q.x);
                }
            } else {
                boolean z = yc2Var.C6;
                int i2 = yc2Var.N6;
                if (z) {
                    M = gl.M(12.0f) + i2;
                    extraTextX = yc2Var.getExtraTextX();
                } else {
                    M = gl.M(yc2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = yc2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) yc2Var.s3;
        }
        int M2 = ((int) (i + fd2Var.h0)) - gl.M(1.33f);
        int i3 = yc2Var.r0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int P1 = (int) yc2Var.P1(motionEvent);
        int M3 = (int) (gl.M(10.0f) + M2 + this.c.c + gl.M(4.0f));
        int M4 = gl.M(4.33f) + i3;
        RectF rectF = gl.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + gl.M(4.0f), gl.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), yc2Var.P1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !yc2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), yc2Var.P1(motionEvent));
        if (((z2 && !yc2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                q96 q96Var = new q96(yc2Var);
                this.i = q96Var;
                q96Var.d = new jc2(yc2Var, (byte) 0);
            }
            int M5 = (gl.M(10.0f) + M2) - this.o;
            int M6 = gl.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || P1 < M6 || x > M5 + i4 || P1 > this.g.getHeight() + M6) {
                    yc2Var.i3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, kdc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof idc) || idc.h) && !gl.B1())) {
                                int action = motionEvent.getAction();
                                u96 u96Var = this.j;
                                if (action == 0) {
                                    if (u96Var == null || u96Var.i != characterStyleArr[0]) {
                                        this.i.l(u96Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        atb atbVar = yc2Var.dc;
                                        float f4 = i5;
                                        float[] fArr = yc2.Jd;
                                        u96 u96Var2 = new u96(characterStyle, atbVar, f3, f4, 0);
                                        this.j = u96Var2;
                                        uf9 uf9Var = this.t;
                                        if (uf9Var != null) {
                                            u96Var2.d(etb.p1(0.1f, uf9Var.h()));
                                        }
                                        try {
                                            j96 b = this.j.b();
                                            int[] Z1 = yc2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            zd4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    yc2Var.invalidate();
                                } else if (u96Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = u96Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        yc2Var.fb.M(yc2Var, characterStyle3, false);
                                        yc2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        zd4.g(e2, true);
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
                sc2 sc2Var2 = yc2Var.fb;
                if (sc2Var2 != null) {
                    sc2Var2.o0(yc2Var, (int) ((this.d.c / 2.0f) + gl.M(4.0f) + M3), M4);
                }
            } else if (this.v && !fd2Var.a3 && (sc2Var = yc2Var.fb) != null) {
                sc2Var.M0(yc2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            q96 q96Var2 = this.i;
            if (q96Var2 != null) {
                q96Var2.e(true);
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
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        r77 r77Var = yc2Var.M;
        if (r77Var == null || r77Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (fd2Var.S2) {
                f = gl.S1(1.0f - f, f, fd2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((yc2Var.getBackgroundDrawableRight() + (fd2Var != null ? fd2Var.i0 : 0.0f)) - gl.M(10 + ((!yc2Var.Q5.O3() || yc2Var.C6 || yc2Var.K) ? 0 : 6))) - yc2Var.getExtraTextX();
            u77 u77Var = yc2Var.L;
            if (u77Var != null && !u77Var.i) {
                i = (int) yc2Var.s3;
            } else if (yc2Var.Q5.O3()) {
                i = yc2Var.getExtraTextX() + gl.M(12.0f) + yc2Var.N6;
                if (yc2Var.Q5.D == 19) {
                    i -= Math.max(0, (gl.M(14.0f) + (Math.max(yc2Var.X7, yc2Var.Z7) + i)) - gl.q.x);
                }
            } else {
                boolean z = yc2Var.C6;
                int i2 = yc2Var.N6;
                if (z) {
                    M = gl.M(12.0f) + i2;
                    extraTextX = yc2Var.getExtraTextX();
                } else {
                    M = gl.M(yc2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = yc2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + fd2Var.h0)) - gl.M(1.33f);
            int i3 = yc2Var.r0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (fd2Var.Y2) {
                i5 = gl.V1(fd2Var.L1, fd2Var.U2, i5);
            }
            if (this.n && yc2Var.getPrimaryMessageObject() != null) {
                boolean z2 = yc2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = fd2Var.a3;
            uf9 uf9Var = this.t;
            if (uf9Var == null) {
                uf9Var = new uf9(yc2Var);
                this.t = uf9Var;
            }
            int n = uf9Var.n(yc2Var.dc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            h51 h51Var = this.f;
            float a = h51Var != null ? h51Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            upb upbVar = this.c;
            if (upbVar != null) {
                upbVar.c(gl.M(10.0f), gl.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (gl.M(10.0f) + this.c.c + gl.M(4.0f)), gl.M(4.33f), gl.M(10.0f) + r1 + this.d.c, gl.M(21.66f));
                    h51 h51Var2 = this.e;
                    float a2 = h51Var2 != null ? h51Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, gl.M(17.0f), gl.M(17.0f), this.t.g);
                    this.d.c(gl.M(5.0f) + r1, gl.M(12.0f), f2, n, canvas);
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
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        r77 r77Var = yc2Var.M;
        if (r77Var == null || r77Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (fd2Var.S2) {
                f5 = gl.S1(1.0f - f5, f5, fd2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((yc2Var.getBackgroundDrawableRight() + (fd2Var != null ? fd2Var.i0 : 0.0f)) - gl.M(10 + ((!yc2Var.Q5.O3() || yc2Var.C6 || yc2Var.K) ? 0 : 6))) - yc2Var.getExtraTextX();
            u77 u77Var = yc2Var.L;
            if (u77Var == null || u77Var.i) {
                if (yc2Var.Q5.O3()) {
                    i = yc2Var.getExtraTextX() + gl.M(12.0f) + yc2Var.N6;
                    if (yc2Var.Q5.D == 19) {
                        i -= Math.max(0, (gl.M(14.0f) + (Math.max(yc2Var.X7, yc2Var.Z7) + i)) - gl.q.x);
                    }
                } else {
                    boolean z = yc2Var.C6;
                    int i5 = yc2Var.N6;
                    if (z) {
                        M = gl.M(12.0f) + i5;
                        extraTextX = yc2Var.getExtraTextX();
                    } else {
                        M = gl.M(yc2Var.K ? 12.0f : 18.0f) + i5;
                        extraTextX = yc2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) yc2Var.s3;
            }
            int M2 = ((int) (i + fd2Var.h0)) - gl.M(1.33f);
            int i6 = yc2Var.r0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (fd2Var.Y2) {
                i8 = gl.V1(fd2Var.L1, fd2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (yc2Var.getPrimaryMessageObject() != null && yc2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (fd2Var.a3) {
                f8 = gl.S1(1.0f - f8, f8, fd2Var.L1);
            }
            float f9 = f8;
            uf9 uf9Var = this.t;
            if (uf9Var == null) {
                uf9Var = new uf9(yc2Var);
                this.t = uf9Var;
            }
            int n = uf9Var.n(yc2Var.dc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = gl.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            h51 h51Var = this.f;
            float a = h51Var != null ? h51Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, or7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(gl.M(10.0f) - this.o, gl.M(22.0f));
                etb.Z2.linkColor = i2;
                q96 q96Var = this.i;
                if (q96Var != null && q96Var.g(canvas2)) {
                    yc2Var.r2();
                }
                if (yc2Var.Q5.O3()) {
                    etb.Z2.setColor(etb.v0(etb.Wc, yc2Var.dc));
                } else {
                    etb.Z2.setColor(etb.v0(etb.Vc, yc2Var.dc));
                }
                int alpha = etb.Z2.getAlpha();
                etb.Z2.setAlpha((int) (alpha * f6));
                sc2 sc2Var = yc2Var.fb;
                if (sc2Var != null && sc2Var.p2() != null && yc2Var.getDelegate().p2().y(yc2Var.Q5)) {
                    hrb p2 = yc2Var.fb.p2();
                    boolean O3 = yc2Var.Q5.O3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = p2.p;
                    if (p2.s0) {
                        Paint paint2 = p2.o;
                        if (O3) {
                            int i10 = etb.Mc;
                            paint2.setColor(p2.s(i10));
                            paint.setColor(p2.s(i10));
                        } else {
                            int i11 = etb.lg;
                            paint2.setColor(p2.s(i11));
                            paint.setColor(p2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        p2.g(canvas, staticLayout, p2.u, p2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        etb.Z2.setAlpha(i4);
                        rectF.set(gl.M(10.0f), gl.M(6.33f) + gl.M(22.0f) + this.p, i3 - gl.M(10.0f), nm9.v(6.33f, gl.M(22.0f) + this.p, 1));
                        etb.c3.setColor(i2);
                        etb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, etb.c3);
                        canvas2.save();
                        canvas2.translate(gl.M(10.0f) - this.q, gl.M(12.66f) + gl.M(22.0f) + this.p);
                        etb.c3.setColor(i2);
                        etb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (yc2Var.P1 == null) {
                            yc2Var.P1 = new un3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = gl.M(gl.M(12.66f) + (gl.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, rw6.y(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            yc2Var.P1.s(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - gl.M(60.0f), f14, i3 - gl.M(32.0f), f12);
                            yc2Var.P1.s(canvas2, rectF, 2, f13);
                            rectF.set(i3 - gl.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, yc2Var.P1.x(f13, 2));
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
                etb.Z2.setAlpha(i4);
                rectF.set(gl.M(10.0f), gl.M(6.33f) + gl.M(22.0f) + this.p, i3 - gl.M(10.0f), nm9.v(6.33f, gl.M(22.0f) + this.p, 1));
                etb.c3.setColor(i2);
                etb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, etb.c3);
                canvas2.save();
                canvas2.translate(gl.M(10.0f) - this.q, gl.M(12.66f) + gl.M(22.0f) + this.p);
                etb.c3.setColor(i2);
                etb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (yc2Var.P1 == null) {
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
                    Drawable mutate = yc2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = gl.M(16.0f);
                this.l.setBounds((i3 - M4) - gl.M(7.0f), (i9 - M4) - gl.M(5.0f), i3 - gl.M(7.0f), i9 - gl.M(5.0f));
                canvas2.rotate(gl.V1(f, 0, or7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
