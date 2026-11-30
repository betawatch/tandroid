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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gc2 {
    public final ec2 a;
    public boolean b;
    public enb c;
    public enb d;
    public w41 e;
    public w41 f;
    public StaticLayout g;
    public StaticLayout h;
    public p76 i;
    public t76 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public id9 t;
    public boolean u;
    public boolean v;

    public gc2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        yb2 yb2Var;
        ec2 ec2Var = this.a;
        lc2 lc2Var = ec2Var.vb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new w41(ec2Var);
        }
        if (this.f == null) {
            w41 w41Var = new w41(ec2Var);
            this.f = w41Var;
            w41Var.f = new pb2(ec2Var, (byte) 0);
        }
        float backgroundDrawableRight = ((ec2Var.getBackgroundDrawableRight() + (lc2Var != null ? lc2Var.i0 : 0.0f)) - gl.M(10 + ((!ec2Var.Q5.O3() || ec2Var.C6 || ec2Var.K) ? 0 : 6))) - ec2Var.getExtraTextX();
        t57 t57Var = ec2Var.L;
        if (t57Var == null || t57Var.i) {
            if (ec2Var.Q5.O3()) {
                i = ec2Var.getExtraTextX() + gl.M(12.0f) + ec2Var.N6;
                if (ec2Var.Q5.D == 19) {
                    i -= Math.max(0, (gl.M(14.0f) + (Math.max(ec2Var.X7, ec2Var.Z7) + i)) - gl.q.x);
                }
            } else {
                boolean z = ec2Var.C6;
                int i2 = ec2Var.N6;
                if (z) {
                    M = gl.M(12.0f) + i2;
                    extraTextX = ec2Var.getExtraTextX();
                } else {
                    M = gl.M(ec2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = ec2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) ec2Var.s3;
        }
        int M2 = ((int) (i + lc2Var.h0)) - gl.M(1.33f);
        int i3 = ec2Var.r0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int P1 = (int) ec2Var.P1(motionEvent);
        int M3 = (int) (gl.M(10.0f) + M2 + this.c.c + gl.M(4.0f));
        int M4 = gl.M(4.33f) + i3;
        RectF rectF = gl.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + gl.M(4.0f), gl.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), ec2Var.P1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !ec2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), ec2Var.P1(motionEvent));
        if (((z2 && !ec2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                p76 p76Var = new p76(ec2Var);
                this.i = p76Var;
                p76Var.d = new pb2(ec2Var, (byte) 0);
            }
            int M5 = (gl.M(10.0f) + M2) - this.o;
            int M6 = gl.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || P1 < M6 || x > M5 + i4 || P1 > this.g.getHeight() + M6) {
                    ec2Var.i3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, wac.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof uac) || uac.h) && !gl.B1())) {
                                int action = motionEvent.getAction();
                                t76 t76Var = this.j;
                                if (action == 0) {
                                    if (t76Var == null || t76Var.i != characterStyleArr[0]) {
                                        this.i.l(t76Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        kqb kqbVar = ec2Var.dc;
                                        float f4 = i5;
                                        float[] fArr = ec2.Jd;
                                        t76 t76Var2 = new t76(characterStyle, kqbVar, f3, f4, 0);
                                        this.j = t76Var2;
                                        id9 id9Var = this.t;
                                        if (id9Var != null) {
                                            t76Var2.d(pqb.p1(0.1f, id9Var.h()));
                                        }
                                        try {
                                            i76 b = this.j.b();
                                            int[] Z1 = ec2.Z1(spannable, this.j.i);
                                            b.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b);
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    ec2Var.invalidate();
                                } else if (t76Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = t76Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        ec2Var.fb.L(ec2Var, characterStyle3, false);
                                        ec2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        yc4.g(e2, true);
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
                yb2 yb2Var2 = ec2Var.fb;
                if (yb2Var2 != null) {
                    yb2Var2.n0(ec2Var, (int) ((this.d.c / 2.0f) + gl.M(4.0f) + M3), M4);
                }
            } else if (this.v && !lc2Var.a3 && (yb2Var = ec2Var.fb) != null) {
                yb2Var.J0(ec2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            p76 p76Var2 = this.i;
            if (p76Var2 != null) {
                p76Var2.e(true);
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
        ec2 ec2Var = this.a;
        lc2 lc2Var = ec2Var.vb;
        q57 q57Var = ec2Var.M;
        if (q57Var == null || q57Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (lc2Var.S2) {
                f = gl.S1(1.0f - f, f, lc2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((ec2Var.getBackgroundDrawableRight() + (lc2Var != null ? lc2Var.i0 : 0.0f)) - gl.M(10 + ((!ec2Var.Q5.O3() || ec2Var.C6 || ec2Var.K) ? 0 : 6))) - ec2Var.getExtraTextX();
            t57 t57Var = ec2Var.L;
            if (t57Var != null && !t57Var.i) {
                i = (int) ec2Var.s3;
            } else if (ec2Var.Q5.O3()) {
                i = ec2Var.getExtraTextX() + gl.M(12.0f) + ec2Var.N6;
                if (ec2Var.Q5.D == 19) {
                    i -= Math.max(0, (gl.M(14.0f) + (Math.max(ec2Var.X7, ec2Var.Z7) + i)) - gl.q.x);
                }
            } else {
                boolean z = ec2Var.C6;
                int i2 = ec2Var.N6;
                if (z) {
                    M = gl.M(12.0f) + i2;
                    extraTextX = ec2Var.getExtraTextX();
                } else {
                    M = gl.M(ec2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = ec2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + lc2Var.h0)) - gl.M(1.33f);
            int i3 = ec2Var.r0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (lc2Var.Y2) {
                i5 = gl.V1(lc2Var.L1, lc2Var.U2, i5);
            }
            if (this.n && ec2Var.getPrimaryMessageObject() != null) {
                boolean z2 = ec2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = lc2Var.a3;
            id9 id9Var = this.t;
            if (id9Var == null) {
                id9Var = new id9(ec2Var);
                this.t = id9Var;
            }
            int n = id9Var.n(ec2Var.dc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            w41 w41Var = this.f;
            float a = w41Var != null ? w41Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            enb enbVar = this.c;
            if (enbVar != null) {
                enbVar.c(gl.M(10.0f), gl.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (gl.M(10.0f) + this.c.c + gl.M(4.0f)), gl.M(4.33f), gl.M(10.0f) + r1 + this.d.c, gl.M(21.66f));
                    w41 w41Var2 = this.e;
                    float a2 = w41Var2 != null ? w41Var2.a(0.1f) : 1.0f;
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
    /* JADX WARN: Removed duplicated region for block: B:80:0x02d1  */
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
        ec2 ec2Var = this.a;
        lc2 lc2Var = ec2Var.vb;
        q57 q57Var = ec2Var.M;
        if (q57Var == null || q57Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (lc2Var.S2) {
                f5 = gl.S1(1.0f - f5, f5, lc2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((ec2Var.getBackgroundDrawableRight() + (lc2Var != null ? lc2Var.i0 : 0.0f)) - gl.M(10 + ((!ec2Var.Q5.O3() || ec2Var.C6 || ec2Var.K) ? 0 : 6))) - ec2Var.getExtraTextX();
            t57 t57Var = ec2Var.L;
            if (t57Var == null || t57Var.i) {
                if (ec2Var.Q5.O3()) {
                    i = ec2Var.getExtraTextX() + gl.M(12.0f) + ec2Var.N6;
                    if (ec2Var.Q5.D == 19) {
                        i -= Math.max(0, (gl.M(14.0f) + (Math.max(ec2Var.X7, ec2Var.Z7) + i)) - gl.q.x);
                    }
                } else {
                    boolean z = ec2Var.C6;
                    int i5 = ec2Var.N6;
                    if (z) {
                        M = gl.M(12.0f) + i5;
                        extraTextX = ec2Var.getExtraTextX();
                    } else {
                        M = gl.M(ec2Var.K ? 12.0f : 18.0f) + i5;
                        extraTextX = ec2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) ec2Var.s3;
            }
            int M2 = ((int) (i + lc2Var.h0)) - gl.M(1.33f);
            int i6 = ec2Var.r0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (lc2Var.Y2) {
                i8 = gl.V1(lc2Var.L1, lc2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (ec2Var.getPrimaryMessageObject() != null && ec2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (lc2Var.a3) {
                f8 = gl.S1(1.0f - f8, f8, lc2Var.L1);
            }
            float f9 = f8;
            id9 id9Var = this.t;
            if (id9Var == null) {
                id9Var = new id9(ec2Var);
                this.t = id9Var;
            }
            int n = id9Var.n(ec2Var.dc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = gl.P;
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
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, ep7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(gl.M(10.0f) - this.o, gl.M(22.0f));
                pqb.Z2.linkColor = i2;
                p76 p76Var = this.i;
                if (p76Var != null && p76Var.g(canvas2)) {
                    ec2Var.r2();
                }
                if (ec2Var.Q5.O3()) {
                    pqb.Z2.setColor(pqb.v0(pqb.Wc, ec2Var.dc));
                } else {
                    pqb.Z2.setColor(pqb.v0(pqb.Vc, ec2Var.dc));
                }
                int alpha = pqb.Z2.getAlpha();
                pqb.Z2.setAlpha((int) (alpha * f6));
                yb2 yb2Var = ec2Var.fb;
                if (yb2Var != null && yb2Var.l2() != null && ec2Var.getDelegate().l2().y(ec2Var.Q5)) {
                    rob l2 = ec2Var.fb.l2();
                    boolean O3 = ec2Var.Q5.O3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = l2.p;
                    if (l2.s0) {
                        Paint paint2 = l2.o;
                        if (O3) {
                            int i10 = pqb.Mc;
                            paint2.setColor(l2.s(i10));
                            paint.setColor(l2.s(i10));
                        } else {
                            int i11 = pqb.lg;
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
                        pqb.Z2.setAlpha(i4);
                        rectF.set(gl.M(10.0f), gl.M(6.33f) + gl.M(22.0f) + this.p, i3 - gl.M(10.0f), ck9.w(6.33f, gl.M(22.0f) + this.p, 1));
                        pqb.c3.setColor(i2);
                        pqb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, pqb.c3);
                        canvas2.save();
                        canvas2.translate(gl.M(10.0f) - this.q, gl.M(12.66f) + gl.M(22.0f) + this.p);
                        pqb.c3.setColor(i2);
                        pqb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (ec2Var.P1 == null) {
                            ec2Var.P1 = new zm3((byte) 7);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = gl.M(gl.M(12.66f) + (gl.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, uv6.x(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            ec2Var.P1.r(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - gl.M(60.0f), f14, i3 - gl.M(32.0f), f12);
                            ec2Var.P1.r(canvas2, rectF, 2, f13);
                            rectF.set(i3 - gl.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, ec2Var.P1.w(f13, 2));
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
                pqb.Z2.setAlpha(i4);
                rectF.set(gl.M(10.0f), gl.M(6.33f) + gl.M(22.0f) + this.p, i3 - gl.M(10.0f), ck9.w(6.33f, gl.M(22.0f) + this.p, 1));
                pqb.c3.setColor(i2);
                pqb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, pqb.c3);
                canvas2.save();
                canvas2.translate(gl.M(10.0f) - this.q, gl.M(12.66f) + gl.M(22.0f) + this.p);
                pqb.c3.setColor(i2);
                pqb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (ec2Var.P1 == null) {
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
                    Drawable mutate = ec2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                canvas2.rotate(gl.V1(f, 0, ep7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
