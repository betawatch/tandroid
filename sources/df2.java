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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class df2 {
    public final bf2 a;
    public boolean b;
    public y2c c;
    public y2c d;
    public v61 e;
    public v61 f;
    public StaticLayout g;
    public StaticLayout h;
    public ji6 i;
    public ni6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ar9 t;
    public boolean u;
    public boolean v;

    public df2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        ve2 ve2Var;
        bf2 bf2Var = this.a;
        if2 if2Var = bf2Var.Hb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new v61(bf2Var);
        }
        if (this.f == null) {
            v61 v61Var = new v61(bf2Var);
            this.f = v61Var;
            v61Var.f = new le2(bf2Var, b);
        }
        float backgroundDrawableRight = ((bf2Var.getBackgroundDrawableRight() + (if2Var != null ? if2Var.i0 : 0.0f)) - cm.M(10 + ((!bf2Var.W5.T3() || bf2Var.I6 || bf2Var.M) ? 0 : 6))) - bf2Var.getExtraTextX();
        pg7 pg7Var = bf2Var.N;
        if (pg7Var == null || pg7Var.i) {
            if (bf2Var.W5.T3()) {
                i = bf2Var.getExtraTextX() + cm.M(12.0f) + bf2Var.V6;
                if (bf2Var.W5.D == 19) {
                    i -= Math.max(0, (cm.M(14.0f) + (Math.max(bf2Var.f8, bf2Var.h8) + i)) - cm.q.x);
                }
            } else {
                boolean z = bf2Var.I6;
                int i2 = bf2Var.V6;
                if (z) {
                    M = cm.M(12.0f) + i2;
                    extraTextX = bf2Var.getExtraTextX();
                } else {
                    M = cm.M(bf2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = bf2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) bf2Var.y3;
        }
        int M2 = ((int) (i + if2Var.h0)) - cm.M(1.33f);
        int i3 = bf2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int P1 = (int) bf2Var.P1(motionEvent);
        int M3 = (int) (cm.M(10.0f) + M2 + this.c.c + cm.M(4.0f));
        int M4 = cm.M(4.33f) + i3;
        RectF rectF = cm.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + cm.M(4.0f), cm.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), bf2Var.P1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !bf2Var.cd && this.j == null && rectF.contains(motionEvent.getX(), bf2Var.P1(motionEvent));
        if (((z2 && !bf2Var.cd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ji6 ji6Var = new ji6(bf2Var);
                this.i = ji6Var;
                ji6Var.d = new le2(bf2Var, (byte) 0);
            }
            int M5 = (cm.M(10.0f) + M2) - this.o;
            int M6 = cm.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || P1 < M6 || x > M5 + i4 || P1 > this.g.getHeight() + M6) {
                    bf2Var.m3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, crc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof arc) || arc.h) && !cm.D1())) {
                                int action = motionEvent.getAction();
                                ni6 ni6Var = this.j;
                                if (action == 0) {
                                    if (ni6Var == null || ni6Var.i != characterStyleArr[0]) {
                                        this.i.l(ni6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        f6c f6cVar = bf2Var.pc;
                                        float f4 = i5;
                                        float[] fArr = bf2.ne;
                                        ni6 ni6Var2 = new ni6(characterStyle, f6cVar, f3, f4, 0);
                                        this.j = ni6Var2;
                                        ar9 ar9Var = this.t;
                                        if (ar9Var != null) {
                                            ni6Var2.d(j6c.p1(0.1f, ar9Var.h()));
                                        }
                                        try {
                                            ci6 b2 = this.j.b();
                                            int[] Z1 = bf2.Z1(spannable, this.j.i);
                                            b2.d(this.g, Z1[0], 0.0f);
                                            this.g.getSelectionPath(Z1[0], Z1[1], b2);
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    bf2Var.invalidate();
                                } else if (ni6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ni6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        bf2Var.rb.J(bf2Var, characterStyle3, false);
                                        bf2Var.m3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        pj4.g(e2, true);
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
                ve2 ve2Var2 = bf2Var.rb;
                if (ve2Var2 != null) {
                    ve2Var2.l0(bf2Var, (int) ((this.d.c / 2.0f) + cm.M(4.0f) + M3), M4);
                }
            } else if (this.v && !if2Var.a3 && (ve2Var = bf2Var.rb) != null) {
                ve2Var.L0(bf2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ji6 ji6Var2 = this.i;
            if (ji6Var2 != null) {
                ji6Var2.e(true);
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
        bf2 bf2Var = this.a;
        if2 if2Var = bf2Var.Hb;
        mg7 mg7Var = bf2Var.O;
        if (mg7Var == null || mg7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (if2Var.S2) {
                f = cm.U1(1.0f - f, f, if2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((bf2Var.getBackgroundDrawableRight() + (if2Var != null ? if2Var.i0 : 0.0f)) - cm.M(10 + ((!bf2Var.W5.T3() || bf2Var.I6 || bf2Var.M) ? 0 : 6))) - bf2Var.getExtraTextX();
            pg7 pg7Var = bf2Var.N;
            if (pg7Var != null && !pg7Var.i) {
                i = (int) bf2Var.y3;
            } else if (bf2Var.W5.T3()) {
                i = bf2Var.getExtraTextX() + cm.M(12.0f) + bf2Var.V6;
                if (bf2Var.W5.D == 19) {
                    i -= Math.max(0, (cm.M(14.0f) + (Math.max(bf2Var.f8, bf2Var.h8) + i)) - cm.q.x);
                }
            } else {
                boolean z = bf2Var.I6;
                int i2 = bf2Var.V6;
                if (z) {
                    M = cm.M(12.0f) + i2;
                    extraTextX = bf2Var.getExtraTextX();
                } else {
                    M = cm.M(bf2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = bf2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + if2Var.h0)) - cm.M(1.33f);
            int i3 = bf2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (if2Var.Y2) {
                i5 = cm.X1(if2Var.L1, if2Var.U2, i5);
            }
            if (this.n && bf2Var.getPrimaryMessageObject() != null) {
                boolean z2 = bf2Var.getPrimaryMessageObject().g3;
            }
            boolean z3 = if2Var.a3;
            ar9 ar9Var = this.t;
            if (ar9Var == null) {
                ar9Var = new ar9(bf2Var);
                this.t = ar9Var;
            }
            int n = ar9Var.n(bf2Var.pc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            v61 v61Var = this.f;
            float a = v61Var != null ? v61Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            y2c y2cVar = this.c;
            if (y2cVar != null) {
                y2cVar.c(cm.M(10.0f), cm.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (cm.M(10.0f) + this.c.c + cm.M(4.0f)), cm.M(4.33f), cm.M(10.0f) + r1 + this.d.c, cm.M(21.66f));
                    v61 v61Var2 = this.e;
                    float a2 = v61Var2 != null ? v61Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, cm.M(17.0f), cm.M(17.0f), this.t.g);
                    this.d.c(cm.M(5.0f) + r1, cm.M(12.0f), f2, n, canvas);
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
        bf2 bf2Var = this.a;
        if2 if2Var = bf2Var.Hb;
        mg7 mg7Var = bf2Var.O;
        if (mg7Var == null || mg7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (if2Var.S2) {
                f5 = cm.U1(1.0f - f5, f5, if2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((bf2Var.getBackgroundDrawableRight() + (if2Var != null ? if2Var.i0 : 0.0f)) - cm.M(10 + ((!bf2Var.W5.T3() || bf2Var.I6 || bf2Var.M) ? 0 : 6))) - bf2Var.getExtraTextX();
            pg7 pg7Var = bf2Var.N;
            if (pg7Var == null || pg7Var.i) {
                if (bf2Var.W5.T3()) {
                    i = bf2Var.getExtraTextX() + cm.M(12.0f) + bf2Var.V6;
                    if (bf2Var.W5.D == 19) {
                        i -= Math.max(0, (cm.M(14.0f) + (Math.max(bf2Var.f8, bf2Var.h8) + i)) - cm.q.x);
                    }
                } else {
                    boolean z = bf2Var.I6;
                    int i5 = bf2Var.V6;
                    if (z) {
                        M = cm.M(12.0f) + i5;
                        extraTextX = bf2Var.getExtraTextX();
                    } else {
                        M = cm.M(bf2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = bf2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) bf2Var.y3;
            }
            int M2 = ((int) (i + if2Var.h0)) - cm.M(1.33f);
            int i6 = bf2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (if2Var.Y2) {
                i8 = cm.X1(if2Var.L1, if2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (bf2Var.getPrimaryMessageObject() != null && bf2Var.getPrimaryMessageObject().g3)) ? 1.0f : 0.0f;
            if (if2Var.a3) {
                f8 = cm.U1(1.0f - f8, f8, if2Var.L1);
            }
            float f9 = f8;
            ar9 ar9Var = this.t;
            if (ar9Var == null) {
                ar9Var = new ar9(bf2Var);
                this.t = ar9Var;
            }
            int n = ar9Var.n(bf2Var.pc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = cm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            v61 v61Var = this.f;
            float a = v61Var != null ? v61Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, v18.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(cm.M(10.0f) - this.o, cm.M(22.0f));
                j6c.T2.linkColor = i2;
                ji6 ji6Var = this.i;
                if (ji6Var != null && ji6Var.g(canvas2)) {
                    bf2Var.t2();
                }
                if (bf2Var.W5.T3()) {
                    j6c.T2.setColor(j6c.u0(j6c.Qc, bf2Var.pc));
                } else {
                    j6c.T2.setColor(j6c.u0(j6c.Pc, bf2Var.pc));
                }
                int alpha = j6c.T2.getAlpha();
                j6c.T2.setAlpha((int) (alpha * f6));
                ve2 ve2Var = bf2Var.rb;
                if (ve2Var != null && ve2Var.e2() != null && bf2Var.getDelegate().e2().y(bf2Var.W5)) {
                    l4c e2 = bf2Var.rb.e2();
                    boolean T3 = bf2Var.W5.T3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = e2.p;
                    if (e2.s0) {
                        Paint paint2 = e2.o;
                        if (T3) {
                            int i10 = j6c.Gc;
                            paint2.setColor(e2.s(i10));
                            paint.setColor(e2.s(i10));
                        } else {
                            int i11 = j6c.fg;
                            paint2.setColor(e2.s(i11));
                            paint.setColor(e2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        e2.g(canvas, staticLayout, e2.u, e2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        j6c.T2.setAlpha(i4);
                        rectF.set(cm.M(10.0f), cm.M(6.33f) + cm.M(22.0f) + this.p, i3 - cm.M(10.0f), le9.w(6.33f, cm.M(22.0f) + this.p, 1));
                        j6c.W2.setColor(i2);
                        j6c.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, j6c.W2);
                        canvas2.save();
                        canvas2.translate(cm.M(10.0f) - this.q, cm.M(12.66f) + cm.M(22.0f) + this.p);
                        j6c.W2.setColor(i2);
                        j6c.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (bf2Var.S1 == null) {
                            bf2Var.S1 = new re3((byte) 12);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = cm.M(cm.M(12.66f) + (cm.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, ny6.y(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            bf2Var.S1.n(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - cm.M(60.0f), f14, i3 - cm.M(32.0f), f12);
                            bf2Var.S1.n(canvas2, rectF, 2, f13);
                            rectF.set(i3 - cm.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, bf2Var.S1.u(f13, 2));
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
                j6c.T2.setAlpha(i4);
                rectF.set(cm.M(10.0f), cm.M(6.33f) + cm.M(22.0f) + this.p, i3 - cm.M(10.0f), le9.w(6.33f, cm.M(22.0f) + this.p, 1));
                j6c.W2.setColor(i2);
                j6c.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, j6c.W2);
                canvas2.save();
                canvas2.translate(cm.M(10.0f) - this.q, cm.M(12.66f) + cm.M(22.0f) + this.p);
                j6c.W2.setColor(i2);
                j6c.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (bf2Var.S1 == null) {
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
                    Drawable mutate = bf2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = cm.M(16.0f);
                this.l.setBounds((i3 - M4) - cm.M(7.0f), (i9 - M4) - cm.M(5.0f), i3 - cm.M(7.0f), i9 - cm.M(5.0f));
                canvas2.rotate(cm.X1(f, 0, v18.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
