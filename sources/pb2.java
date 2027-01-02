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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pb2 {
    public final nb2 a;
    public boolean b;
    public tre c;
    public tre d;
    public u51 e;
    public u51 f;
    public StaticLayout g;
    public StaticLayout h;
    public u76 i;
    public y76 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public wb9 t;
    public boolean u;
    public boolean v;

    public pb2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        gb2 gb2Var;
        nb2 nb2Var = this.a;
        tb2 tb2Var = nb2Var.Vb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new u51(nb2Var);
        }
        if (this.f == null) {
            u51 u51Var = new u51(nb2Var);
            this.f = u51Var;
            u51Var.f = new va2(nb2Var, b);
        }
        float backgroundDrawableRight = ((nb2Var.getBackgroundDrawableRight() + (tb2Var != null ? tb2Var.i0 : 0.0f)) - pm.M(10 + ((!nb2Var.W5.c4() || nb2Var.I6 || nb2Var.M) ? 0 : 6))) - nb2Var.getExtraTextX();
        i57 i57Var = nb2Var.N;
        if (i57Var == null || i57Var.i) {
            if (nb2Var.W5.c4()) {
                i = nb2Var.getExtraTextX() + pm.M(12.0f) + nb2Var.V6;
                if (nb2Var.W5.D == 19) {
                    i -= Math.max(0, (pm.M(14.0f) + (Math.max(nb2Var.f8, nb2Var.h8) + i)) - pm.q.x);
                }
            } else {
                boolean z = nb2Var.I6;
                int i2 = nb2Var.V6;
                if (z) {
                    M = pm.M(12.0f) + i2;
                    extraTextX = nb2Var.getExtraTextX();
                } else {
                    M = pm.M(nb2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = nb2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) nb2Var.y3;
        }
        int M2 = ((int) (i + tb2Var.h0)) - pm.M(1.33f);
        int i3 = nb2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int V1 = (int) nb2Var.V1(motionEvent);
        int M3 = (int) (pm.M(10.0f) + M2 + this.c.c + pm.M(4.0f));
        int M4 = pm.M(4.33f) + i3;
        RectF rectF = pm.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + pm.M(4.0f), pm.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), nb2Var.V1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !nb2Var.zd && this.j == null && rectF.contains(motionEvent.getX(), nb2Var.V1(motionEvent));
        if (((z2 && !nb2Var.zd) || this.j != null) && this.g != null) {
            if (this.i == null) {
                u76 u76Var = new u76(nb2Var);
                this.i = u76Var;
                u76Var.d = new va2(nb2Var, (byte) 0);
            }
            int M5 = (pm.M(10.0f) + M2) - this.o;
            int M6 = pm.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || V1 < M6 || x > M5 + i4 || V1 > this.g.getHeight() + M6) {
                    nb2Var.x3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cff.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof aff) || aff.h) && !pm.E1())) {
                                int action = motionEvent.getAction();
                                y76 y76Var = this.j;
                                if (action == 0) {
                                    if (y76Var == null || y76Var.i != characterStyleArr[0]) {
                                        this.i.m(y76Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        ave aveVar = nb2Var.Dc;
                                        float f4 = i5;
                                        float[] fArr = nb2.Se;
                                        y76 y76Var2 = new y76(characterStyle, aveVar, f3, f4, 0);
                                        this.j = y76Var2;
                                        wb9 wb9Var = this.t;
                                        if (wb9Var != null) {
                                            y76Var2.d(eve.q1(0.1f, wb9Var.h()));
                                        }
                                        try {
                                            n76 b2 = this.j.b();
                                            int[] f22 = nb2.f2(spannable, this.j.i);
                                            b2.d(this.g, f22[0], 0.0f);
                                            this.g.getSelectionPath(f22[0], f22[1], b2);
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    nb2Var.invalidate();
                                } else if (y76Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = y76Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        nb2Var.Eb.d0(nb2Var, characterStyle3, false);
                                        nb2Var.x3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        xc4.g(e2, true);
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
                gb2 gb2Var2 = nb2Var.Eb;
                if (gb2Var2 != null) {
                    gb2Var2.L0(nb2Var, (int) ((this.d.c / 2.0f) + pm.M(4.0f) + M3), M4);
                }
            } else if (this.v && !tb2Var.c3 && (gb2Var = nb2Var.Eb) != null) {
                gb2Var.r1(nb2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            u76 u76Var2 = this.i;
            if (u76Var2 != null) {
                u76Var2.f(true);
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
        nb2 nb2Var = this.a;
        tb2 tb2Var = nb2Var.Vb;
        f57 f57Var = nb2Var.O;
        if (f57Var == null || f57Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (tb2Var.U2) {
                f = pm.V1(1.0f - f, f, tb2Var.N1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((nb2Var.getBackgroundDrawableRight() + (tb2Var != null ? tb2Var.i0 : 0.0f)) - pm.M(10 + ((!nb2Var.W5.c4() || nb2Var.I6 || nb2Var.M) ? 0 : 6))) - nb2Var.getExtraTextX();
            i57 i57Var = nb2Var.N;
            if (i57Var != null && !i57Var.i) {
                i = (int) nb2Var.y3;
            } else if (nb2Var.W5.c4()) {
                i = nb2Var.getExtraTextX() + pm.M(12.0f) + nb2Var.V6;
                if (nb2Var.W5.D == 19) {
                    i -= Math.max(0, (pm.M(14.0f) + (Math.max(nb2Var.f8, nb2Var.h8) + i)) - pm.q.x);
                }
            } else {
                boolean z = nb2Var.I6;
                int i2 = nb2Var.V6;
                if (z) {
                    M = pm.M(12.0f) + i2;
                    extraTextX = nb2Var.getExtraTextX();
                } else {
                    M = pm.M(nb2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = nb2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + tb2Var.h0)) - pm.M(1.33f);
            int i3 = nb2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (tb2Var.a3) {
                i5 = pm.Y1(tb2Var.N1, tb2Var.W2, i5);
            }
            if (this.n && nb2Var.getPrimaryMessageObject() != null) {
                boolean z2 = nb2Var.getPrimaryMessageObject().l3;
            }
            boolean z3 = tb2Var.c3;
            wb9 wb9Var = this.t;
            if (wb9Var == null) {
                wb9Var = new wb9(nb2Var);
                this.t = wb9Var;
            }
            int n = wb9Var.n(nb2Var.Dc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            u51 u51Var = this.f;
            float a = u51Var != null ? u51Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            tre treVar = this.c;
            if (treVar != null) {
                treVar.c(pm.M(10.0f), pm.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (pm.M(10.0f) + this.c.c + pm.M(4.0f)), pm.M(4.33f), pm.M(10.0f) + r1 + this.d.c, pm.M(21.66f));
                    u51 u51Var2 = this.e;
                    float a2 = u51Var2 != null ? u51Var2.a(0.1f) : 1.0f;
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
        nb2 nb2Var = this.a;
        tb2 tb2Var = nb2Var.Vb;
        f57 f57Var = nb2Var.O;
        if (f57Var == null || f57Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (tb2Var.U2) {
                f5 = pm.V1(1.0f - f5, f5, tb2Var.N1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((nb2Var.getBackgroundDrawableRight() + (tb2Var != null ? tb2Var.i0 : 0.0f)) - pm.M(10 + ((!nb2Var.W5.c4() || nb2Var.I6 || nb2Var.M) ? 0 : 6))) - nb2Var.getExtraTextX();
            i57 i57Var = nb2Var.N;
            if (i57Var == null || i57Var.i) {
                if (nb2Var.W5.c4()) {
                    i = nb2Var.getExtraTextX() + pm.M(12.0f) + nb2Var.V6;
                    if (nb2Var.W5.D == 19) {
                        i -= Math.max(0, (pm.M(14.0f) + (Math.max(nb2Var.f8, nb2Var.h8) + i)) - pm.q.x);
                    }
                } else {
                    boolean z = nb2Var.I6;
                    int i5 = nb2Var.V6;
                    if (z) {
                        M = pm.M(12.0f) + i5;
                        extraTextX = nb2Var.getExtraTextX();
                    } else {
                        M = pm.M(nb2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = nb2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) nb2Var.y3;
            }
            int M2 = ((int) (i + tb2Var.h0)) - pm.M(1.33f);
            int i6 = nb2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (tb2Var.a3) {
                i8 = pm.Y1(tb2Var.N1, tb2Var.W2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (nb2Var.getPrimaryMessageObject() != null && nb2Var.getPrimaryMessageObject().l3)) ? 1.0f : 0.0f;
            if (tb2Var.c3) {
                f8 = pm.V1(1.0f - f8, f8, tb2Var.N1);
            }
            float f9 = f8;
            wb9 wb9Var = this.t;
            if (wb9Var == null) {
                wb9Var = new wb9(nb2Var);
                this.t = wb9Var;
            }
            int n = wb9Var.n(nb2Var.Dc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = pm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            u51 u51Var = this.f;
            float a = u51Var != null ? u51Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, jq7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(pm.M(10.0f) - this.o, pm.M(22.0f));
                eve.T2.linkColor = i2;
                u76 u76Var = this.i;
                if (u76Var != null && u76Var.h(canvas2)) {
                    nb2Var.B2();
                }
                if (nb2Var.W5.c4()) {
                    eve.T2.setColor(eve.u0(eve.Qc, nb2Var.Dc));
                } else {
                    eve.T2.setColor(eve.u0(eve.Pc, nb2Var.Dc));
                }
                int alpha = eve.T2.getAlpha();
                eve.T2.setAlpha((int) (alpha * f6));
                gb2 gb2Var = nb2Var.Eb;
                if (gb2Var != null && gb2Var.Z2() != null && nb2Var.getDelegate().Z2().y(nb2Var.W5)) {
                    jt1 Z2 = nb2Var.Eb.Z2();
                    boolean c4 = nb2Var.W5.c4();
                    StaticLayout staticLayout = this.g;
                    Paint paint = Z2.p;
                    if (Z2.s0) {
                        Paint paint2 = Z2.o;
                        if (c4) {
                            int i10 = eve.Gc;
                            paint2.setColor(Z2.s(i10));
                            paint.setColor(Z2.s(i10));
                        } else {
                            int i11 = eve.fg;
                            paint2.setColor(Z2.s(i11));
                            paint.setColor(Z2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        Z2.g(canvas, staticLayout, Z2.u, Z2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        eve.T2.setAlpha(i4);
                        rectF.set(pm.M(10.0f), pm.M(6.33f) + pm.M(22.0f) + this.p, i3 - pm.M(10.0f), s98.u(6.33f, pm.M(22.0f) + this.p, 1));
                        eve.W2.setColor(i2);
                        eve.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, eve.W2);
                        canvas2.save();
                        canvas2.translate(pm.M(10.0f) - this.q, pm.M(12.66f) + pm.M(22.0f) + this.p);
                        eve.W2.setColor(i2);
                        eve.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (nb2Var.S1 == null) {
                            nb2Var.S1 = new qg2((byte) 21);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = pm.M(pm.M(12.66f) + (pm.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, tm6.B(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            nb2Var.S1.l(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - pm.M(60.0f), f14, i3 - pm.M(32.0f), f12);
                            nb2Var.S1.l(canvas2, rectF, 2, f13);
                            rectF.set(i3 - pm.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, nb2Var.S1.v(f13, 2));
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
                eve.T2.setAlpha(i4);
                rectF.set(pm.M(10.0f), pm.M(6.33f) + pm.M(22.0f) + this.p, i3 - pm.M(10.0f), s98.u(6.33f, pm.M(22.0f) + this.p, 1));
                eve.W2.setColor(i2);
                eve.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, eve.W2);
                canvas2.save();
                canvas2.translate(pm.M(10.0f) - this.q, pm.M(12.66f) + pm.M(22.0f) + this.p);
                eve.W2.setColor(i2);
                eve.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (nb2Var.S1 == null) {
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
                    Drawable mutate = nb2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                canvas2.rotate(pm.Y1(f, 0, jq7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
