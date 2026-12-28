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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qd2 {
    public final od2 a;
    public boolean b;
    public qfe c;
    public qfe d;
    public l61 e;
    public l61 f;
    public StaticLayout g;
    public StaticLayout h;
    public hd6 i;
    public ld6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ij9 t;
    public boolean u;
    public boolean v;

    public qd2(od2 od2Var) {
        this.a = od2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        hd2 hd2Var;
        od2 od2Var = this.a;
        vd2 vd2Var = od2Var.Hb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new l61(od2Var);
        }
        if (this.f == null) {
            l61 l61Var = new l61(od2Var);
            this.f = l61Var;
            l61Var.f = new wc2(od2Var, b);
        }
        float backgroundDrawableRight = ((od2Var.getBackgroundDrawableRight() + (vd2Var != null ? vd2Var.i0 : 0.0f)) - nm.M(10 + ((!od2Var.W5.b4() || od2Var.I6 || od2Var.M) ? 0 : 6))) - od2Var.getExtraTextX();
        ra7 ra7Var = od2Var.N;
        if (ra7Var == null || ra7Var.i) {
            if (od2Var.W5.b4()) {
                i = od2Var.getExtraTextX() + nm.M(12.0f) + od2Var.V6;
                if (od2Var.W5.D == 19) {
                    i -= Math.max(0, (nm.M(14.0f) + (Math.max(od2Var.f8, od2Var.h8) + i)) - nm.q.x);
                }
            } else {
                boolean z = od2Var.I6;
                int i2 = od2Var.V6;
                if (z) {
                    M = nm.M(12.0f) + i2;
                    extraTextX = od2Var.getExtraTextX();
                } else {
                    M = nm.M(od2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = od2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) od2Var.y3;
        }
        int M2 = ((int) (i + vd2Var.h0)) - nm.M(1.33f);
        int i3 = od2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int T1 = (int) od2Var.T1(motionEvent);
        int M3 = (int) (nm.M(10.0f) + M2 + this.c.c + nm.M(4.0f));
        int M4 = nm.M(4.33f) + i3;
        RectF rectF = nm.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + nm.M(4.0f), nm.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), od2Var.T1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !od2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), od2Var.T1(motionEvent));
        if (((z2 && !od2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                hd6 hd6Var = new hd6(od2Var);
                this.i = hd6Var;
                hd6Var.d = new wc2(od2Var, (byte) 0);
            }
            int M5 = (nm.M(10.0f) + M2) - this.o;
            int M6 = nm.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || T1 < M6 || x > M5 + i4 || T1 > this.g.getHeight() + M6) {
                    od2Var.v3(1);
                } else {
                    try {
                        int i5 = T1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, g3f.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof e3f) || e3f.h) && !nm.E1())) {
                                int action = motionEvent.getAction();
                                ld6 ld6Var = this.j;
                                if (action == 0) {
                                    if (ld6Var == null || ld6Var.i != characterStyleArr[0]) {
                                        this.i.l(ld6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        wie wieVar = od2Var.pc;
                                        float f4 = i5;
                                        float[] fArr = od2.Ee;
                                        ld6 ld6Var2 = new ld6(characterStyle, wieVar, f3, f4, 0);
                                        this.j = ld6Var2;
                                        ij9 ij9Var = this.t;
                                        if (ij9Var != null) {
                                            ld6Var2.d(aje.q1(0.1f, ij9Var.h()));
                                        }
                                        try {
                                            ad6 b2 = this.j.b();
                                            int[] d2 = od2.d2(spannable, this.j.i);
                                            b2.d(this.g, d2[0], 0.0f);
                                            this.g.getSelectionPath(d2[0], d2[1], b2);
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    od2Var.invalidate();
                                } else if (ld6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ld6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        od2Var.rb.K(od2Var, characterStyle3, false);
                                        od2Var.v3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        tg4.g(e2, true);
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
                hd2 hd2Var2 = od2Var.rb;
                if (hd2Var2 != null) {
                    hd2Var2.m0(od2Var, (int) ((this.d.c / 2.0f) + nm.M(4.0f) + M3), M4);
                }
            } else if (this.v && !vd2Var.c3 && (hd2Var = od2Var.rb) != null) {
                hd2Var.S0(od2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            hd6 hd6Var2 = this.i;
            if (hd6Var2 != null) {
                hd6Var2.e(true);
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
        od2 od2Var = this.a;
        vd2 vd2Var = od2Var.Hb;
        oa7 oa7Var = od2Var.O;
        if (oa7Var == null || oa7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (vd2Var.U2) {
                f = nm.V1(1.0f - f, f, vd2Var.N1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((od2Var.getBackgroundDrawableRight() + (vd2Var != null ? vd2Var.i0 : 0.0f)) - nm.M(10 + ((!od2Var.W5.b4() || od2Var.I6 || od2Var.M) ? 0 : 6))) - od2Var.getExtraTextX();
            ra7 ra7Var = od2Var.N;
            if (ra7Var != null && !ra7Var.i) {
                i = (int) od2Var.y3;
            } else if (od2Var.W5.b4()) {
                i = od2Var.getExtraTextX() + nm.M(12.0f) + od2Var.V6;
                if (od2Var.W5.D == 19) {
                    i -= Math.max(0, (nm.M(14.0f) + (Math.max(od2Var.f8, od2Var.h8) + i)) - nm.q.x);
                }
            } else {
                boolean z = od2Var.I6;
                int i2 = od2Var.V6;
                if (z) {
                    M = nm.M(12.0f) + i2;
                    extraTextX = od2Var.getExtraTextX();
                } else {
                    M = nm.M(od2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = od2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + vd2Var.h0)) - nm.M(1.33f);
            int i3 = od2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (vd2Var.a3) {
                i5 = nm.Y1(vd2Var.N1, vd2Var.W2, i5);
            }
            if (this.n && od2Var.getPrimaryMessageObject() != null) {
                boolean z2 = od2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = vd2Var.c3;
            ij9 ij9Var = this.t;
            if (ij9Var == null) {
                ij9Var = new ij9(od2Var);
                this.t = ij9Var;
            }
            int n = ij9Var.n(od2Var.pc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            l61 l61Var = this.f;
            float a = l61Var != null ? l61Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            qfe qfeVar = this.c;
            if (qfeVar != null) {
                qfeVar.c(nm.M(10.0f), nm.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (nm.M(10.0f) + this.c.c + nm.M(4.0f)), nm.M(4.33f), nm.M(10.0f) + r1 + this.d.c, nm.M(21.66f));
                    l61 l61Var2 = this.e;
                    float a2 = l61Var2 != null ? l61Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, nm.M(17.0f), nm.M(17.0f), this.t.g);
                    this.d.c(nm.M(5.0f) + r1, nm.M(12.0f), f2, n, canvas);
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
        od2 od2Var = this.a;
        vd2 vd2Var = od2Var.Hb;
        oa7 oa7Var = od2Var.O;
        if (oa7Var == null || oa7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (vd2Var.U2) {
                f5 = nm.V1(1.0f - f5, f5, vd2Var.N1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((od2Var.getBackgroundDrawableRight() + (vd2Var != null ? vd2Var.i0 : 0.0f)) - nm.M(10 + ((!od2Var.W5.b4() || od2Var.I6 || od2Var.M) ? 0 : 6))) - od2Var.getExtraTextX();
            ra7 ra7Var = od2Var.N;
            if (ra7Var == null || ra7Var.i) {
                if (od2Var.W5.b4()) {
                    i = od2Var.getExtraTextX() + nm.M(12.0f) + od2Var.V6;
                    if (od2Var.W5.D == 19) {
                        i -= Math.max(0, (nm.M(14.0f) + (Math.max(od2Var.f8, od2Var.h8) + i)) - nm.q.x);
                    }
                } else {
                    boolean z = od2Var.I6;
                    int i5 = od2Var.V6;
                    if (z) {
                        M = nm.M(12.0f) + i5;
                        extraTextX = od2Var.getExtraTextX();
                    } else {
                        M = nm.M(od2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = od2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) od2Var.y3;
            }
            int M2 = ((int) (i + vd2Var.h0)) - nm.M(1.33f);
            int i6 = od2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (vd2Var.a3) {
                i8 = nm.Y1(vd2Var.N1, vd2Var.W2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (od2Var.getPrimaryMessageObject() != null && od2Var.getPrimaryMessageObject().k3)) ? 1.0f : 0.0f;
            if (vd2Var.c3) {
                f8 = nm.V1(1.0f - f8, f8, vd2Var.N1);
            }
            float f9 = f8;
            ij9 ij9Var = this.t;
            if (ij9Var == null) {
                ij9Var = new ij9(od2Var);
                this.t = ij9Var;
            }
            int n = ij9Var.n(od2Var.pc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = nm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            l61 l61Var = this.f;
            float a = l61Var != null ? l61Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, yv7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(nm.M(10.0f) - this.o, nm.M(22.0f));
                aje.T2.linkColor = i2;
                hd6 hd6Var = this.i;
                if (hd6Var != null && hd6Var.g(canvas2)) {
                    od2Var.z2();
                }
                if (od2Var.W5.b4()) {
                    aje.T2.setColor(aje.u0(aje.Qc, od2Var.pc));
                } else {
                    aje.T2.setColor(aje.u0(aje.Pc, od2Var.pc));
                }
                int alpha = aje.T2.getAlpha();
                aje.T2.setAlpha((int) (alpha * f6));
                hd2 hd2Var = od2Var.rb;
                if (hd2Var != null && hd2Var.k2() != null && od2Var.getDelegate().k2().y(od2Var.W5)) {
                    dhe k2 = od2Var.rb.k2();
                    boolean b4 = od2Var.W5.b4();
                    StaticLayout staticLayout = this.g;
                    Paint paint = k2.p;
                    if (k2.s0) {
                        Paint paint2 = k2.o;
                        if (b4) {
                            int i10 = aje.Gc;
                            paint2.setColor(k2.s(i10));
                            paint.setColor(k2.s(i10));
                        } else {
                            int i11 = aje.fg;
                            paint2.setColor(k2.s(i11));
                            paint.setColor(k2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        k2.g(canvas, staticLayout, k2.u, k2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        aje.T2.setAlpha(i4);
                        rectF.set(nm.M(10.0f), nm.M(6.33f) + nm.M(22.0f) + this.p, i3 - nm.M(10.0f), g59.v(6.33f, nm.M(22.0f) + this.p, 1));
                        aje.W2.setColor(i2);
                        aje.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, aje.W2);
                        canvas2.save();
                        canvas2.translate(nm.M(10.0f) - this.q, nm.M(12.66f) + nm.M(22.0f) + this.p);
                        aje.W2.setColor(i2);
                        aje.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (od2Var.S1 == null) {
                            od2Var.S1 = new bl2((byte) 17);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = nm.M(nm.M(12.66f) + (nm.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, ss6.A(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            od2Var.S1.l(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - nm.M(60.0f), f14, i3 - nm.M(32.0f), f12);
                            od2Var.S1.l(canvas2, rectF, 2, f13);
                            rectF.set(i3 - nm.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, od2Var.S1.w(f13, 2));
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
                aje.T2.setAlpha(i4);
                rectF.set(nm.M(10.0f), nm.M(6.33f) + nm.M(22.0f) + this.p, i3 - nm.M(10.0f), g59.v(6.33f, nm.M(22.0f) + this.p, 1));
                aje.W2.setColor(i2);
                aje.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, aje.W2);
                canvas2.save();
                canvas2.translate(nm.M(10.0f) - this.q, nm.M(12.66f) + nm.M(22.0f) + this.p);
                aje.W2.setColor(i2);
                aje.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (od2Var.S1 == null) {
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
                    Drawable mutate = od2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = nm.M(16.0f);
                this.l.setBounds((i3 - M4) - nm.M(7.0f), (i9 - M4) - nm.M(5.0f), i3 - nm.M(7.0f), i9 - nm.M(5.0f));
                canvas2.rotate(nm.Y1(f, 0, yv7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
