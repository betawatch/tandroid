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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fg2 {
    public final dg2 a;
    public boolean b;
    public t3c c;
    public t3c d;
    public t71 e;
    public t71 f;
    public StaticLayout g;
    public StaticLayout h;
    public qj6 i;
    public uj6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public sr9 t;
    public boolean u;
    public boolean v;

    public fg2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        wf2 wf2Var;
        dg2 dg2Var = this.a;
        kg2 kg2Var = dg2Var.Hb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new t71(dg2Var);
        }
        if (this.f == null) {
            t71 t71Var = new t71(dg2Var);
            this.f = t71Var;
            t71Var.f = new lf2(dg2Var, b);
        }
        float backgroundDrawableRight = ((dg2Var.getBackgroundDrawableRight() + (kg2Var != null ? kg2Var.i0 : 0.0f)) - cn.M(10 + ((!dg2Var.W5.a4() || dg2Var.I6 || dg2Var.M) ? 0 : 6))) - dg2Var.getExtraTextX();
        lh7 lh7Var = dg2Var.N;
        if (lh7Var == null || lh7Var.i) {
            if (dg2Var.W5.a4()) {
                i = dg2Var.getExtraTextX() + cn.M(12.0f) + dg2Var.V6;
                if (dg2Var.W5.D == 19) {
                    i -= Math.max(0, (cn.M(14.0f) + (Math.max(dg2Var.f8, dg2Var.h8) + i)) - cn.q.x);
                }
            } else {
                boolean z = dg2Var.I6;
                int i2 = dg2Var.V6;
                if (z) {
                    M = cn.M(12.0f) + i2;
                    extraTextX = dg2Var.getExtraTextX();
                } else {
                    M = cn.M(dg2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = dg2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) dg2Var.y3;
        }
        int M2 = ((int) (i + kg2Var.h0)) - cn.M(1.33f);
        int i3 = dg2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int S1 = (int) dg2Var.S1(motionEvent);
        int M3 = (int) (cn.M(10.0f) + M2 + this.c.c + cn.M(4.0f));
        int M4 = cn.M(4.33f) + i3;
        RectF rectF = cn.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + cn.M(4.0f), cn.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), dg2Var.S1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !dg2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), dg2Var.S1(motionEvent));
        if (((z2 && !dg2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                qj6 qj6Var = new qj6(dg2Var);
                this.i = qj6Var;
                qj6Var.d = new lf2(dg2Var, (byte) 0);
            }
            int M5 = (cn.M(10.0f) + M2) - this.o;
            int M6 = cn.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || S1 < M6 || x > M5 + i4 || S1 > this.g.getHeight() + M6) {
                    dg2Var.u3(1);
                } else {
                    try {
                        int i5 = S1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, bsc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof zrc) || zrc.h) && !cn.E1())) {
                                int action = motionEvent.getAction();
                                uj6 uj6Var = this.j;
                                if (action == 0) {
                                    if (uj6Var == null || uj6Var.i != characterStyleArr[0]) {
                                        this.i.l(uj6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        z6c z6cVar = dg2Var.pc;
                                        float f4 = i5;
                                        float[] fArr = dg2.Ee;
                                        uj6 uj6Var2 = new uj6(characterStyle, z6cVar, f3, f4, 0);
                                        this.j = uj6Var2;
                                        sr9 sr9Var = this.t;
                                        if (sr9Var != null) {
                                            uj6Var2.d(d7c.q1(0.1f, sr9Var.h()));
                                        }
                                        try {
                                            jj6 b2 = this.j.b();
                                            int[] c2 = dg2.c2(spannable, this.j.i);
                                            b2.d(this.g, c2[0], 0.0f);
                                            this.g.getSelectionPath(c2[0], c2[1], b2);
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    dg2Var.invalidate();
                                } else if (uj6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = uj6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        dg2Var.rb.H(dg2Var, characterStyle3, false);
                                        dg2Var.u3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        rk4.g(e2, true);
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
                wf2 wf2Var2 = dg2Var.rb;
                if (wf2Var2 != null) {
                    wf2Var2.k0(dg2Var, (int) ((this.d.c / 2.0f) + cn.M(4.0f) + M3), M4);
                }
            } else if (this.v && !kg2Var.c3 && (wf2Var = dg2Var.rb) != null) {
                wf2Var.K0(dg2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            qj6 qj6Var2 = this.i;
            if (qj6Var2 != null) {
                qj6Var2.e(true);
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
        dg2 dg2Var = this.a;
        kg2 kg2Var = dg2Var.Hb;
        ih7 ih7Var = dg2Var.O;
        if (ih7Var == null || ih7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (kg2Var.U2) {
                f = cn.V1(1.0f - f, f, kg2Var.N1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((dg2Var.getBackgroundDrawableRight() + (kg2Var != null ? kg2Var.i0 : 0.0f)) - cn.M(10 + ((!dg2Var.W5.a4() || dg2Var.I6 || dg2Var.M) ? 0 : 6))) - dg2Var.getExtraTextX();
            lh7 lh7Var = dg2Var.N;
            if (lh7Var != null && !lh7Var.i) {
                i = (int) dg2Var.y3;
            } else if (dg2Var.W5.a4()) {
                i = dg2Var.getExtraTextX() + cn.M(12.0f) + dg2Var.V6;
                if (dg2Var.W5.D == 19) {
                    i -= Math.max(0, (cn.M(14.0f) + (Math.max(dg2Var.f8, dg2Var.h8) + i)) - cn.q.x);
                }
            } else {
                boolean z = dg2Var.I6;
                int i2 = dg2Var.V6;
                if (z) {
                    M = cn.M(12.0f) + i2;
                    extraTextX = dg2Var.getExtraTextX();
                } else {
                    M = cn.M(dg2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = dg2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + kg2Var.h0)) - cn.M(1.33f);
            int i3 = dg2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (kg2Var.a3) {
                i5 = cn.Y1(kg2Var.N1, kg2Var.W2, i5);
            }
            if (this.n && dg2Var.getPrimaryMessageObject() != null) {
                boolean z2 = dg2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = kg2Var.c3;
            sr9 sr9Var = this.t;
            if (sr9Var == null) {
                sr9Var = new sr9(dg2Var);
                this.t = sr9Var;
            }
            int n = sr9Var.n(dg2Var.pc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            t71 t71Var = this.f;
            float a = t71Var != null ? t71Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            t3c t3cVar = this.c;
            if (t3cVar != null) {
                t3cVar.c(cn.M(10.0f), cn.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (cn.M(10.0f) + this.c.c + cn.M(4.0f)), cn.M(4.33f), cn.M(10.0f) + r1 + this.d.c, cn.M(21.66f));
                    t71 t71Var2 = this.e;
                    float a2 = t71Var2 != null ? t71Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, cn.M(17.0f), cn.M(17.0f), this.t.g);
                    this.d.c(cn.M(5.0f) + r1, cn.M(12.0f), f2, n, canvas);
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
        dg2 dg2Var = this.a;
        kg2 kg2Var = dg2Var.Hb;
        ih7 ih7Var = dg2Var.O;
        if (ih7Var == null || ih7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (kg2Var.U2) {
                f5 = cn.V1(1.0f - f5, f5, kg2Var.N1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((dg2Var.getBackgroundDrawableRight() + (kg2Var != null ? kg2Var.i0 : 0.0f)) - cn.M(10 + ((!dg2Var.W5.a4() || dg2Var.I6 || dg2Var.M) ? 0 : 6))) - dg2Var.getExtraTextX();
            lh7 lh7Var = dg2Var.N;
            if (lh7Var == null || lh7Var.i) {
                if (dg2Var.W5.a4()) {
                    i = dg2Var.getExtraTextX() + cn.M(12.0f) + dg2Var.V6;
                    if (dg2Var.W5.D == 19) {
                        i -= Math.max(0, (cn.M(14.0f) + (Math.max(dg2Var.f8, dg2Var.h8) + i)) - cn.q.x);
                    }
                } else {
                    boolean z = dg2Var.I6;
                    int i5 = dg2Var.V6;
                    if (z) {
                        M = cn.M(12.0f) + i5;
                        extraTextX = dg2Var.getExtraTextX();
                    } else {
                        M = cn.M(dg2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = dg2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) dg2Var.y3;
            }
            int M2 = ((int) (i + kg2Var.h0)) - cn.M(1.33f);
            int i6 = dg2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (kg2Var.a3) {
                i8 = cn.Y1(kg2Var.N1, kg2Var.W2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (dg2Var.getPrimaryMessageObject() != null && dg2Var.getPrimaryMessageObject().k3)) ? 1.0f : 0.0f;
            if (kg2Var.c3) {
                f8 = cn.V1(1.0f - f8, f8, kg2Var.N1);
            }
            float f9 = f8;
            sr9 sr9Var = this.t;
            if (sr9Var == null) {
                sr9Var = new sr9(dg2Var);
                this.t = sr9Var;
            }
            int n = sr9Var.n(dg2Var.pc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = cn.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            t71 t71Var = this.f;
            float a = t71Var != null ? t71Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, v28.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(cn.M(10.0f) - this.o, cn.M(22.0f));
                d7c.T2.linkColor = i2;
                qj6 qj6Var = this.i;
                if (qj6Var != null && qj6Var.g(canvas2)) {
                    dg2Var.y2();
                }
                if (dg2Var.W5.a4()) {
                    d7c.T2.setColor(d7c.u0(d7c.Qc, dg2Var.pc));
                } else {
                    d7c.T2.setColor(d7c.u0(d7c.Pc, dg2Var.pc));
                }
                int alpha = d7c.T2.getAlpha();
                d7c.T2.setAlpha((int) (alpha * f6));
                wf2 wf2Var = dg2Var.rb;
                if (wf2Var != null && wf2Var.h2() != null && dg2Var.getDelegate().h2().y(dg2Var.W5)) {
                    g5c h2 = dg2Var.rb.h2();
                    boolean a4 = dg2Var.W5.a4();
                    StaticLayout staticLayout = this.g;
                    Paint paint = h2.p;
                    if (h2.s0) {
                        Paint paint2 = h2.o;
                        if (a4) {
                            int i10 = d7c.Gc;
                            paint2.setColor(h2.s(i10));
                            paint.setColor(h2.s(i10));
                        } else {
                            int i11 = d7c.fg;
                            paint2.setColor(h2.s(i11));
                            paint.setColor(h2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        h2.g(canvas, staticLayout, h2.u, h2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        d7c.T2.setAlpha(i4);
                        rectF.set(cn.M(10.0f), cn.M(6.33f) + cn.M(22.0f) + this.p, i3 - cn.M(10.0f), hd9.v(6.33f, cn.M(22.0f) + this.p, 1));
                        d7c.W2.setColor(i2);
                        d7c.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, d7c.W2);
                        canvas2.save();
                        canvas2.translate(cn.M(10.0f) - this.q, cn.M(12.66f) + cn.M(22.0f) + this.p);
                        d7c.W2.setColor(i2);
                        d7c.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (dg2Var.S1 == null) {
                            dg2Var.S1 = new z63((byte) 13);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = cn.M(cn.M(12.66f) + (cn.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, jz6.z(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            dg2Var.S1.l(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - cn.M(60.0f), f14, i3 - cn.M(32.0f), f12);
                            dg2Var.S1.l(canvas2, rectF, 2, f13);
                            rectF.set(i3 - cn.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, dg2Var.S1.s(f13, 2));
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
                d7c.T2.setAlpha(i4);
                rectF.set(cn.M(10.0f), cn.M(6.33f) + cn.M(22.0f) + this.p, i3 - cn.M(10.0f), hd9.v(6.33f, cn.M(22.0f) + this.p, 1));
                d7c.W2.setColor(i2);
                d7c.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, d7c.W2);
                canvas2.save();
                canvas2.translate(cn.M(10.0f) - this.q, cn.M(12.66f) + cn.M(22.0f) + this.p);
                d7c.W2.setColor(i2);
                d7c.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (dg2Var.S1 == null) {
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
                    Drawable mutate = dg2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = cn.M(16.0f);
                this.l.setBounds((i3 - M4) - cn.M(7.0f), (i9 - M4) - cn.M(5.0f), i3 - cn.M(7.0f), i9 - cn.M(5.0f));
                canvas2.rotate(cn.Y1(f, 0, v28.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
