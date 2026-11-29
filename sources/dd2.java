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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dd2 {
    public final bd2 a;
    public boolean b;
    public qnb c;
    public qnb d;
    public v51 e;
    public v51 f;
    public StaticLayout g;
    public StaticLayout h;
    public k86 i;
    public o86 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public td9 t;
    public boolean u;
    public boolean v;

    public dd2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int L;
        int extraTextX;
        int i;
        vc2 vc2Var;
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new v51(bd2Var);
        }
        if (this.f == null) {
            v51 v51Var = new v51(bd2Var);
            this.f = v51Var;
            v51Var.f = new mc2(bd2Var, b);
        }
        float backgroundDrawableRight = ((bd2Var.getBackgroundDrawableRight() + (id2Var != null ? id2Var.i0 : 0.0f)) - hm.L(10 + ((!bd2Var.Q5.O3() || bd2Var.C6 || bd2Var.K) ? 0 : 6))) - bd2Var.getExtraTextX();
        n67 n67Var = bd2Var.L;
        if (n67Var == null || n67Var.i) {
            if (bd2Var.Q5.O3()) {
                i = bd2Var.getExtraTextX() + hm.L(12.0f) + bd2Var.N6;
                if (bd2Var.Q5.D == 19) {
                    i -= Math.max(0, (hm.L(14.0f) + (Math.max(bd2Var.X7, bd2Var.Z7) + i)) - hm.q.x);
                }
            } else {
                boolean z = bd2Var.C6;
                int i2 = bd2Var.N6;
                if (z) {
                    L = hm.L(12.0f) + i2;
                    extraTextX = bd2Var.getExtraTextX();
                } else {
                    L = hm.L(bd2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = bd2Var.getExtraTextX();
                }
                i = L + extraTextX;
            }
        } else {
            i = (int) bd2Var.s3;
        }
        int L2 = ((int) (i + id2Var.h0)) - hm.L(1.33f);
        int i3 = bd2Var.r0;
        float f = L2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int P1 = (int) bd2Var.P1(motionEvent);
        int L3 = (int) (hm.L(10.0f) + L2 + this.c.c + hm.L(4.0f));
        int L4 = hm.L(4.33f) + i3;
        RectF rectF = hm.P;
        float f2 = L3;
        rectF.set(f2, L4, this.d.c + f2 + hm.L(4.0f), hm.L(17.33f) + L4);
        boolean contains = rectF.contains(motionEvent.getX(), bd2Var.P1(motionEvent));
        rectF.set(f, i3, L2 + i4, this.r + i3);
        boolean z2 = !contains && !bd2Var.Oc && this.j == null && rectF.contains(motionEvent.getX(), bd2Var.P1(motionEvent));
        if (((z2 && !bd2Var.Oc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                k86 k86Var = new k86(bd2Var);
                this.i = k86Var;
                k86Var.d = new mc2(bd2Var, (byte) 0);
            }
            int L5 = (hm.L(10.0f) + L2) - this.o;
            int L6 = hm.L(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < L5 || P1 < L6 || x > L5 + i4 || P1 > this.g.getHeight() + L6) {
                    bd2Var.i3(1);
                } else {
                    try {
                        int i5 = P1 - L6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - L5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, hbc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof fbc) || fbc.h) && !hm.A1())) {
                                int action = motionEvent.getAction();
                                o86 o86Var = this.j;
                                if (action == 0) {
                                    if (o86Var == null || o86Var.i != characterStyleArr[0]) {
                                        this.i.l(o86Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        wqb wqbVar = bd2Var.dc;
                                        float f4 = i5;
                                        float[] fArr = bd2.Jd;
                                        o86 o86Var2 = new o86(characterStyle, wqbVar, f3, f4, 0);
                                        this.j = o86Var2;
                                        td9 td9Var = this.t;
                                        if (td9Var != null) {
                                            o86Var2.d(brb.p1(0.1f, td9Var.h()));
                                        }
                                        try {
                                            d86 b2 = this.j.b();
                                            int[] Z1 = bd2.Z1(spannable, this.j.i);
                                            b2.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b2);
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    bd2Var.invalidate();
                                } else if (o86Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = o86Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        bd2Var.fb.L(bd2Var, characterStyle3, false);
                                        bd2Var.i3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        fd4.g(e2, true);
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
                vc2 vc2Var2 = bd2Var.fb;
                if (vc2Var2 != null) {
                    vc2Var2.n0(bd2Var, (int) ((this.d.c / 2.0f) + hm.L(4.0f) + L3), L4);
                }
            } else if (this.v && !id2Var.a3 && (vc2Var = bd2Var.fb) != null) {
                vc2Var.J0(bd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            k86 k86Var2 = this.i;
            if (k86Var2 != null) {
                k86Var2.e(true);
            }
            this.j = null;
        }
        this.e.c(this.u);
        this.f.c(this.v);
        return this.u || this.v || this.j != null;
    }

    public final void b(Canvas canvas) {
        int L;
        int extraTextX;
        int i;
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        k67 k67Var = bd2Var.M;
        if (k67Var == null || k67Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (id2Var.S2) {
                f = hm.R1(1.0f - f, f, id2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((bd2Var.getBackgroundDrawableRight() + (id2Var != null ? id2Var.i0 : 0.0f)) - hm.L(10 + ((!bd2Var.Q5.O3() || bd2Var.C6 || bd2Var.K) ? 0 : 6))) - bd2Var.getExtraTextX();
            n67 n67Var = bd2Var.L;
            if (n67Var != null && !n67Var.i) {
                i = (int) bd2Var.s3;
            } else if (bd2Var.Q5.O3()) {
                i = bd2Var.getExtraTextX() + hm.L(12.0f) + bd2Var.N6;
                if (bd2Var.Q5.D == 19) {
                    i -= Math.max(0, (hm.L(14.0f) + (Math.max(bd2Var.X7, bd2Var.Z7) + i)) - hm.q.x);
                }
            } else {
                boolean z = bd2Var.C6;
                int i2 = bd2Var.N6;
                if (z) {
                    L = hm.L(12.0f) + i2;
                    extraTextX = bd2Var.getExtraTextX();
                } else {
                    L = hm.L(bd2Var.K ? 12.0f : 18.0f) + i2;
                    extraTextX = bd2Var.getExtraTextX();
                }
                i = L + extraTextX;
            }
            int L2 = ((int) (i + id2Var.h0)) - hm.L(1.33f);
            int i3 = bd2Var.r0;
            float f3 = L2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (id2Var.Y2) {
                i5 = hm.U1(id2Var.L1, id2Var.U2, i5);
            }
            if (this.n && bd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = bd2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = id2Var.a3;
            td9 td9Var = this.t;
            if (td9Var == null) {
                td9Var = new td9(bd2Var);
                this.t = td9Var;
            }
            int n = td9Var.n(bd2Var.dc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            v51 v51Var = this.f;
            float a = v51Var != null ? v51Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            qnb qnbVar = this.c;
            if (qnbVar != null) {
                qnbVar.c(hm.L(10.0f), hm.L(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (hm.L(10.0f) + this.c.c + hm.L(4.0f)), hm.L(4.33f), hm.L(10.0f) + r1 + this.d.c, hm.L(21.66f));
                    v51 v51Var2 = this.e;
                    float a2 = v51Var2 != null ? v51Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, hm.L(17.0f), hm.L(17.0f), this.t.g);
                    this.d.c(hm.L(5.0f) + r1, hm.L(12.0f), f2, n, canvas);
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
        int L;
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
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        k67 k67Var = bd2Var.M;
        if (k67Var == null || k67Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (id2Var.S2) {
                f5 = hm.R1(1.0f - f5, f5, id2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((bd2Var.getBackgroundDrawableRight() + (id2Var != null ? id2Var.i0 : 0.0f)) - hm.L(10 + ((!bd2Var.Q5.O3() || bd2Var.C6 || bd2Var.K) ? 0 : 6))) - bd2Var.getExtraTextX();
            n67 n67Var = bd2Var.L;
            if (n67Var == null || n67Var.i) {
                if (bd2Var.Q5.O3()) {
                    i = bd2Var.getExtraTextX() + hm.L(12.0f) + bd2Var.N6;
                    if (bd2Var.Q5.D == 19) {
                        i -= Math.max(0, (hm.L(14.0f) + (Math.max(bd2Var.X7, bd2Var.Z7) + i)) - hm.q.x);
                    }
                } else {
                    boolean z = bd2Var.C6;
                    int i5 = bd2Var.N6;
                    if (z) {
                        L = hm.L(12.0f) + i5;
                        extraTextX = bd2Var.getExtraTextX();
                    } else {
                        L = hm.L(bd2Var.K ? 12.0f : 18.0f) + i5;
                        extraTextX = bd2Var.getExtraTextX();
                    }
                    i = L + extraTextX;
                }
            } else {
                i = (int) bd2Var.s3;
            }
            int L2 = ((int) (i + id2Var.h0)) - hm.L(1.33f);
            int i6 = bd2Var.r0;
            float f7 = L2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (id2Var.Y2) {
                i8 = hm.U1(id2Var.L1, id2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (bd2Var.getPrimaryMessageObject() != null && bd2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (id2Var.a3) {
                f8 = hm.R1(1.0f - f8, f8, id2Var.L1);
            }
            float f9 = f8;
            td9 td9Var = this.t;
            if (td9Var == null) {
                td9Var = new td9(bd2Var);
                this.t = td9Var;
            }
            int n = td9Var.n(bd2Var.dc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = hm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            v51 v51Var = this.f;
            float a = v51Var != null ? v51Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, op7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(hm.L(10.0f) - this.o, hm.L(22.0f));
                brb.Z2.linkColor = i2;
                k86 k86Var = this.i;
                if (k86Var != null && k86Var.g(canvas2)) {
                    bd2Var.r2();
                }
                if (bd2Var.Q5.O3()) {
                    brb.Z2.setColor(brb.v0(brb.Wc, bd2Var.dc));
                } else {
                    brb.Z2.setColor(brb.v0(brb.Vc, bd2Var.dc));
                }
                int alpha = brb.Z2.getAlpha();
                brb.Z2.setAlpha((int) (alpha * f6));
                vc2 vc2Var = bd2Var.fb;
                if (vc2Var != null && vc2Var.l2() != null && bd2Var.getDelegate().l2().y(bd2Var.Q5)) {
                    dpb l2 = bd2Var.fb.l2();
                    boolean O3 = bd2Var.Q5.O3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = l2.p;
                    if (l2.s0) {
                        Paint paint2 = l2.o;
                        if (O3) {
                            int i10 = brb.Mc;
                            paint2.setColor(l2.s(i10));
                            paint.setColor(l2.s(i10));
                        } else {
                            int i11 = brb.lg;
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
                        brb.Z2.setAlpha(i4);
                        rectF.set(hm.L(10.0f), hm.L(6.33f) + hm.L(22.0f) + this.p, i3 - hm.L(10.0f), mk9.w(6.33f, hm.L(22.0f) + this.p, 1));
                        brb.c3.setColor(i2);
                        brb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, brb.c3);
                        canvas2.save();
                        canvas2.translate(hm.L(10.0f) - this.q, hm.L(12.66f) + hm.L(22.0f) + this.p);
                        brb.c3.setColor(i2);
                        brb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (bd2Var.P1 == null) {
                            bd2Var.P1 = new wn3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int L3 = hm.L(hm.L(12.66f) + (hm.L(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, ow6.x(6.66f, i9, L3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            bd2Var.P1.r(canvas2, rectF, 3, f13);
                            float f14 = i9 - L3;
                            rectF.set(i3 - hm.L(60.0f), f14, i3 - hm.L(32.0f), f12);
                            bd2Var.P1.r(canvas2, rectF, 2, f13);
                            rectF.set(i3 - hm.L(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, bd2Var.P1.w(f13, 2));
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
                brb.Z2.setAlpha(i4);
                rectF.set(hm.L(10.0f), hm.L(6.33f) + hm.L(22.0f) + this.p, i3 - hm.L(10.0f), mk9.w(6.33f, hm.L(22.0f) + this.p, 1));
                brb.c3.setColor(i2);
                brb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, brb.c3);
                canvas2.save();
                canvas2.translate(hm.L(10.0f) - this.q, hm.L(12.66f) + hm.L(22.0f) + this.p);
                brb.c3.setColor(i2);
                brb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (bd2Var.P1 == null) {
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
                    Drawable mutate = bd2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int L4 = hm.L(16.0f);
                this.l.setBounds((i3 - L4) - hm.L(7.0f), (i9 - L4) - hm.L(5.0f), i3 - hm.L(7.0f), i9 - hm.L(5.0f));
                canvas2.rotate(hm.U1(f, 0, op7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
