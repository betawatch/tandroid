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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jc2 {
    public final hc2 a;
    public boolean b;
    public ore c;
    public ore d;
    public a61 e;
    public a61 f;
    public StaticLayout g;
    public StaticLayout h;
    public x96 i;
    public ba6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public pf9 t;
    public boolean u;
    public boolean v;

    public jc2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        ac2 ac2Var;
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new a61(hc2Var);
        }
        if (this.f == null) {
            a61 a61Var = new a61(hc2Var);
            this.f = a61Var;
            a61Var.f = new pb2(hc2Var, b);
        }
        float backgroundDrawableRight = ((hc2Var.getBackgroundDrawableRight() + (nc2Var != null ? nc2Var.i0 : 0.0f)) - pm.M(10 + ((!hc2Var.W5.c4() || hc2Var.I6 || hc2Var.M) ? 0 : 6))) - hc2Var.getExtraTextX();
        u77 u77Var = hc2Var.N;
        if (u77Var == null || u77Var.i) {
            if (hc2Var.W5.c4()) {
                i = hc2Var.getExtraTextX() + pm.M(12.0f) + hc2Var.V6;
                if (hc2Var.W5.D == 19) {
                    i -= Math.max(0, (pm.M(14.0f) + (Math.max(hc2Var.f8, hc2Var.h8) + i)) - pm.q.x);
                }
            } else {
                boolean z = hc2Var.I6;
                int i2 = hc2Var.V6;
                if (z) {
                    M = pm.M(12.0f) + i2;
                    extraTextX = hc2Var.getExtraTextX();
                } else {
                    M = pm.M(hc2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = hc2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) hc2Var.y3;
        }
        int M2 = ((int) (i + nc2Var.h0)) - pm.M(1.33f);
        int i3 = hc2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int V1 = (int) hc2Var.V1(motionEvent);
        int M3 = (int) (pm.M(10.0f) + M2 + this.c.c + pm.M(4.0f));
        int M4 = pm.M(4.33f) + i3;
        RectF rectF = pm.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + pm.M(4.0f), pm.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), hc2Var.V1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !hc2Var.zd && this.j == null && rectF.contains(motionEvent.getX(), hc2Var.V1(motionEvent));
        if (((z2 && !hc2Var.zd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                x96 x96Var = new x96(hc2Var);
                this.i = x96Var;
                x96Var.d = new pb2(hc2Var, (byte) 0);
            }
            int M5 = (pm.M(10.0f) + M2) - this.o;
            int M6 = pm.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || V1 < M6 || x > M5 + i4 || V1 > this.g.getHeight() + M6) {
                    hc2Var.x3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, dff.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof bff) || bff.h) && !pm.E1())) {
                                int action = motionEvent.getAction();
                                ba6 ba6Var = this.j;
                                if (action == 0) {
                                    if (ba6Var == null || ba6Var.i != characterStyleArr[0]) {
                                        this.i.l(ba6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        wue wueVar = hc2Var.Dc;
                                        float f4 = i5;
                                        float[] fArr = hc2.Se;
                                        ba6 ba6Var2 = new ba6(characterStyle, wueVar, f3, f4, 0);
                                        this.j = ba6Var2;
                                        pf9 pf9Var = this.t;
                                        if (pf9Var != null) {
                                            ba6Var2.d(ave.q1(0.1f, pf9Var.h()));
                                        }
                                        try {
                                            q96 b2 = this.j.b();
                                            int[] f22 = hc2.f2(spannable, this.j.i);
                                            b2.d(this.g, f22[0], 0.0f);
                                            this.g.getSelectionPath(f22[0], f22[1], b2);
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    hc2Var.invalidate();
                                } else if (ba6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ba6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        hc2Var.Eb.J(hc2Var, characterStyle3, false);
                                        hc2Var.x3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        qe4.g(e2, true);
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
                ac2 ac2Var2 = hc2Var.Eb;
                if (ac2Var2 != null) {
                    ac2Var2.m0(hc2Var, (int) ((this.d.c / 2.0f) + pm.M(4.0f) + M3), M4);
                }
            } else if (this.v && !nc2Var.c3 && (ac2Var = hc2Var.Eb) != null) {
                ac2Var.N0(hc2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            x96 x96Var2 = this.i;
            if (x96Var2 != null) {
                x96Var2.e(true);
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
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        r77 r77Var = hc2Var.O;
        if (r77Var == null || r77Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (nc2Var.U2) {
                f = pm.V1(1.0f - f, f, nc2Var.N1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((hc2Var.getBackgroundDrawableRight() + (nc2Var != null ? nc2Var.i0 : 0.0f)) - pm.M(10 + ((!hc2Var.W5.c4() || hc2Var.I6 || hc2Var.M) ? 0 : 6))) - hc2Var.getExtraTextX();
            u77 u77Var = hc2Var.N;
            if (u77Var != null && !u77Var.i) {
                i = (int) hc2Var.y3;
            } else if (hc2Var.W5.c4()) {
                i = hc2Var.getExtraTextX() + pm.M(12.0f) + hc2Var.V6;
                if (hc2Var.W5.D == 19) {
                    i -= Math.max(0, (pm.M(14.0f) + (Math.max(hc2Var.f8, hc2Var.h8) + i)) - pm.q.x);
                }
            } else {
                boolean z = hc2Var.I6;
                int i2 = hc2Var.V6;
                if (z) {
                    M = pm.M(12.0f) + i2;
                    extraTextX = hc2Var.getExtraTextX();
                } else {
                    M = pm.M(hc2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = hc2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + nc2Var.h0)) - pm.M(1.33f);
            int i3 = hc2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (nc2Var.a3) {
                i5 = pm.Y1(nc2Var.N1, nc2Var.W2, i5);
            }
            if (this.n && hc2Var.getPrimaryMessageObject() != null) {
                boolean z2 = hc2Var.getPrimaryMessageObject().l3;
            }
            boolean z3 = nc2Var.c3;
            pf9 pf9Var = this.t;
            if (pf9Var == null) {
                pf9Var = new pf9(hc2Var);
                this.t = pf9Var;
            }
            int n = pf9Var.n(hc2Var.Dc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            a61 a61Var = this.f;
            float a = a61Var != null ? a61Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            ore oreVar = this.c;
            if (oreVar != null) {
                oreVar.c(pm.M(10.0f), pm.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (pm.M(10.0f) + this.c.c + pm.M(4.0f)), pm.M(4.33f), pm.M(10.0f) + r1 + this.d.c, pm.M(21.66f));
                    a61 a61Var2 = this.e;
                    float a2 = a61Var2 != null ? a61Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, pm.M(17.0f), pm.M(17.0f), this.t.g);
                    this.d.c(pm.M(5.0f) + r1, pm.M(12.0f), f2, n, canvas);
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
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        r77 r77Var = hc2Var.O;
        if (r77Var == null || r77Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (nc2Var.U2) {
                f5 = pm.V1(1.0f - f5, f5, nc2Var.N1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((hc2Var.getBackgroundDrawableRight() + (nc2Var != null ? nc2Var.i0 : 0.0f)) - pm.M(10 + ((!hc2Var.W5.c4() || hc2Var.I6 || hc2Var.M) ? 0 : 6))) - hc2Var.getExtraTextX();
            u77 u77Var = hc2Var.N;
            if (u77Var == null || u77Var.i) {
                if (hc2Var.W5.c4()) {
                    i = hc2Var.getExtraTextX() + pm.M(12.0f) + hc2Var.V6;
                    if (hc2Var.W5.D == 19) {
                        i -= Math.max(0, (pm.M(14.0f) + (Math.max(hc2Var.f8, hc2Var.h8) + i)) - pm.q.x);
                    }
                } else {
                    boolean z = hc2Var.I6;
                    int i5 = hc2Var.V6;
                    if (z) {
                        M = pm.M(12.0f) + i5;
                        extraTextX = hc2Var.getExtraTextX();
                    } else {
                        M = pm.M(hc2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = hc2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) hc2Var.y3;
            }
            int M2 = ((int) (i + nc2Var.h0)) - pm.M(1.33f);
            int i6 = hc2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (nc2Var.a3) {
                i8 = pm.Y1(nc2Var.N1, nc2Var.W2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (hc2Var.getPrimaryMessageObject() != null && hc2Var.getPrimaryMessageObject().l3)) ? 1.0f : 0.0f;
            if (nc2Var.c3) {
                f8 = pm.V1(1.0f - f8, f8, nc2Var.N1);
            }
            float f9 = f8;
            pf9 pf9Var = this.t;
            if (pf9Var == null) {
                pf9Var = new pf9(hc2Var);
                this.t = pf9Var;
            }
            int n = pf9Var.n(hc2Var.Dc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = pm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            a61 a61Var = this.f;
            float a = a61Var != null ? a61Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, ws7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(pm.M(10.0f) - this.o, pm.M(22.0f));
                ave.T2.linkColor = i2;
                x96 x96Var = this.i;
                if (x96Var != null && x96Var.g(canvas2)) {
                    hc2Var.B2();
                }
                if (hc2Var.W5.c4()) {
                    ave.T2.setColor(ave.u0(ave.Qc, hc2Var.Dc));
                } else {
                    ave.T2.setColor(ave.u0(ave.Pc, hc2Var.Dc));
                }
                int alpha = ave.T2.getAlpha();
                ave.T2.setAlpha((int) (alpha * f6));
                ac2 ac2Var = hc2Var.Eb;
                if (ac2Var != null && ac2Var.j2() != null && hc2Var.getDelegate().j2().y(hc2Var.W5)) {
                    bte j2 = hc2Var.Eb.j2();
                    boolean c4 = hc2Var.W5.c4();
                    StaticLayout staticLayout = this.g;
                    Paint paint = j2.p;
                    if (j2.s0) {
                        Paint paint2 = j2.o;
                        if (c4) {
                            int i10 = ave.Gc;
                            paint2.setColor(j2.s(i10));
                            paint.setColor(j2.s(i10));
                        } else {
                            int i11 = ave.fg;
                            paint2.setColor(j2.s(i11));
                            paint.setColor(j2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        j2.g(canvas, staticLayout, j2.u, j2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        ave.T2.setAlpha(i4);
                        rectF.set(pm.M(10.0f), pm.M(6.33f) + pm.M(22.0f) + this.p, i3 - pm.M(10.0f), dd8.v(6.33f, pm.M(22.0f) + this.p, 1));
                        ave.W2.setColor(i2);
                        ave.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, ave.W2);
                        canvas2.save();
                        canvas2.translate(pm.M(10.0f) - this.q, pm.M(12.66f) + pm.M(22.0f) + this.p);
                        ave.W2.setColor(i2);
                        ave.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (hc2Var.S1 == null) {
                            hc2Var.S1 = new oh2((byte) 20);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = pm.M(pm.M(12.66f) + (pm.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, zo6.A(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            hc2Var.S1.l(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - pm.M(60.0f), f14, i3 - pm.M(32.0f), f12);
                            hc2Var.S1.l(canvas2, rectF, 2, f13);
                            rectF.set(i3 - pm.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, hc2Var.S1.w(f13, 2));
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
                ave.T2.setAlpha(i4);
                rectF.set(pm.M(10.0f), pm.M(6.33f) + pm.M(22.0f) + this.p, i3 - pm.M(10.0f), dd8.v(6.33f, pm.M(22.0f) + this.p, 1));
                ave.W2.setColor(i2);
                ave.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, ave.W2);
                canvas2.save();
                canvas2.translate(pm.M(10.0f) - this.q, pm.M(12.66f) + pm.M(22.0f) + this.p);
                ave.W2.setColor(i2);
                ave.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (hc2Var.S1 == null) {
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
                    Drawable mutate = hc2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = pm.M(16.0f);
                this.l.setBounds((i3 - M4) - pm.M(7.0f), (i9 - M4) - pm.M(5.0f), i3 - pm.M(7.0f), i9 - pm.M(5.0f));
                canvas2.rotate(pm.Y1(f, 0, ws7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
