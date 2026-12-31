// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ii3 extends FrameLayout {
    public kpa H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public boolean R;
    public final f9b S;
    public float T;
    public float U;
    public f79 V;
    public ai3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public uw0 e;
    public final un e0;
    public s8d f;
    public final /* synthetic */ bk3 f0;
    public iqb h;
    public final nd0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final nd0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii3(bk3 bk3Var, Context context) {
        super(context);
        this.f0 = bk3Var;
        this.n = new nd0((wue) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new nd0((wue) null);
        this.x = true;
        f9b f9bVar = new f9b(null, true);
        this.S = f9bVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new un(this, 0L, 350L, t43.h);
        f9bVar.o = bk3Var.b == 1;
        f9bVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, g2i.c(-2.0f, -1));
        imageReceiver.o0(pm.M(48.0f) / 2);
        imageReceiver2.o0(pm.M(48.0f) / 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClipInParent(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).setClipChildren(z);
        }
        if (getParent() == null || getParent().getParent() == null || getParent().getParent().getParent() == null) {
            return;
        }
        ((ViewGroup) getParent().getParent().getParent()).setClipChildren(z);
    }

    public final void b() {
        kpa kpaVar = new kpa(getContext());
        this.H = kpaVar;
        kpaVar.setTypeface(pm.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        this.H.setTextColor(this.f0.getTextColor());
        ws7.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, g2i.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.o0(pm.M(48.0f) / 2);
        this.s.o0(pm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        bk3 bk3Var = this.f0;
        Paint paint = bk3Var.L;
        int i = bk3Var.b;
        Paint paint2 = bk3Var.K;
        t8b t8bVar = bk3Var.s;
        Drawable drawable = bk3Var.c;
        if (this.J && !t8bVar.J(this.I) && Utilities.y(t8bVar.E(this.I))) {
            float M = f + pm.M(16.0f);
            float M2 = f2 + pm.M(16.0f);
            paint2.setColor(ave.q1(f3, bk3Var.f(ave.Ql)));
            if (i == 0) {
                paint.setColor(ave.q1(f3, bk3Var.f(ave.m8)));
            } else {
                paint.setColor(ave.q1(f3, bk3Var.f(ave.G8)));
            }
            canvas.drawCircle(M, M2, pm.M(11.0f), paint);
            canvas.drawCircle(M, M2, pm.M(9.0f), paint2);
            int f4 = bk3Var.f(i == 0 ? ave.m8 : ave.G8);
            if (f4 != bk3Var.e) {
                bk3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.N;
        bk3 bk3Var = this.f0;
        if (f4 != f || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            bk3Var.h.invalidate();
        }
        float i = this.R ? 0.0f : 1.0f - Utilities.i(bk3Var.R / bk3Var.F0, 1.0f, 0.0f);
        this.U = i;
        float f5 = i * this.T;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f5);
        frameLayout.setVisibility(f5 > 0.0f ? 0 : 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0223  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean, int] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        float f;
        Canvas canvas2;
        Drawable drawable;
        float f2;
        ImageReceiver imageReceiver2;
        float f3;
        ?? r11;
        f9b f9bVar;
        float size;
        boolean z;
        int i;
        float f4;
        float f5;
        boolean z2;
        float f6;
        boolean z3;
        boolean[] zArr;
        ImageReceiver imageReceiver3;
        boolean z4;
        f79 f79Var;
        float M = pm.M(48.0f);
        float M2 = pm.M(26.33f);
        float M3 = pm.M(8.0f);
        bk3 bk3Var = this.f0;
        int i2 = bk3Var.b;
        t8b t8bVar = bk3Var.s;
        Paint paint = bk3Var.L;
        float i3 = Utilities.i(bk3Var.r0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.c0) {
            i3 += Utilities.i((bk3Var.r0 - 0.5f) / 0.5f, 1.0f, 0.0f) * pm.M(16.0f);
        }
        float V1 = pm.V1(M + i3, M2, this.N);
        float f7 = V1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float V12 = pm.V1(measuredWidth, 0.0f, this.N);
        float V13 = pm.V1(pm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.N);
        float i4 = Utilities.i(this.N / 0.5f, 1.0f, 0.0f);
        f9b f9bVar2 = this.S;
        f9bVar2.a = true;
        RectF rectF = f9bVar2.F;
        if (!f9bVar2.p) {
            f9bVar2.e = 1.0f - bk3Var.h0;
        }
        float f8 = V13 + V1;
        rectF.set(V12, V13, V12 + V1, f8);
        f9bVar2.G = pm.O(1.33f) * this.N;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.o0((int) f7);
        float f9 = V12 + f7;
        this.P = f9;
        float f10 = V13 + f7;
        this.Q = f10;
        if (i2 == 0) {
            paint.setColor(bk3Var.f(ave.m8));
        } else {
            paint.setColor(bk3Var.f(ave.G8));
        }
        if (this.N != 0.0f) {
            imageReceiver = imageReceiver4;
            f = V12;
            canvas.drawCircle(this.P, this.Q, pm.O(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = V12;
        }
        canvas.save();
        float f11 = this.P;
        float f12 = this.Q;
        float f13 = this.a0;
        canvas.scale(f13, f13, f11, f12);
        if (this.V == null) {
            this.V = bk3Var.n;
        }
        ArrayList arrayList = (ArrayList) t8bVar.c.f(this.I);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            f9bVar = f9bVar2;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((s8b) arrayList.get(i5)).h;
            }
            size = (t8bVar.d + f14) / (arrayList.size() + r2);
            z = ((s8b) c50.g(1, arrayList)).K;
            bk3Var.q0 = z;
        } else {
            if (!this.d0 || (f79Var = this.V) == null || f79Var.f >= 0.98f) {
                float e = this.e0.e(this.K);
                if (this.x) {
                    if (this.d0) {
                        f9bVar2.p = true;
                        f9bVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new ls1(this, (byte) 20));
                        ofFloat.addListener(new qf2((Object) this, (byte) 10));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = e * f9bVar2.e;
                    f9bVar2.b = !this.d0;
                    if (!this.c && bk3Var.r0 <= 0.0f) {
                        if (pm.Y1(t43.g.getInterpolation(this.N), getMeasuredWidth(), pm.M(16.0f)) < (pm.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            f9bVar2.f = f6;
                            f9bVar2.l = this.c;
                            f9bVar2.m = this.d;
                            f9bVar2.u = 1.0f - f15;
                            z3 = this.J;
                            if (z3 && this.L) {
                                f9bVar2.s = this.M;
                            } else {
                                f9bVar2.s = 0L;
                            }
                            f9bVar = f9bVar2;
                            long j = this.I;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                h9b.i(j, canvas2, imageReceiver3, t8bVar.J(j), f9bVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                h9b.i(j, canvas2, imageReceiver3, t8bVar.I(), f9bVar);
                            }
                            if (f15 > 0.0f) {
                                if (h9b.d == null) {
                                    g65 g65Var = new g65();
                                    h9b.d = g65Var;
                                    g65Var.a = true;
                                    g65Var.b = true;
                                    g65Var.c.setStrokeWidth(pm.O(2.0f));
                                    h9b.d.c.setStyle(Paint.Style.STROKE);
                                    h9b.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int v0 = ave.v0(zArr, ave.gk, z4);
                                int v02 = ave.v0(zArr, ave.k7, z4);
                                h9b.d.d(en2.f(0.25f, v0, v02), v02, z4 ? 1 : 0, z4 ? 1 : 0);
                                h9b.d.b(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                                Paint paint2 = h9b.d.c;
                                paint2.setStrokeWidth(pm.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, f9bVar.b() * (f7 + pm.M(4.0f)), paint2);
                            }
                            e = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    f9bVar2.f = f6;
                    f9bVar2.l = this.c;
                    f9bVar2.m = this.d;
                    f9bVar2.u = 1.0f - f15;
                    z3 = this.J;
                    if (z3) {
                    }
                    f9bVar2.s = 0L;
                    f9bVar = f9bVar2;
                    long j2 = this.I;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    e = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    f9bVar = f9bVar2;
                    f2 = f8;
                    f5 = i4;
                    f3 = f;
                    z2 = 0;
                }
                this.d0 = z2;
                i = z2;
                if (this.x) {
                    canvas2.save();
                    float f16 = 1.0f - f5;
                    canvas2.scale(f16, f16, this.P + pm.M(16.0f), this.Q + pm.M(16.0f));
                    c(canvas2, this.P, this.Q, 1.0f);
                    float f17 = this.P;
                    float f18 = this.Q;
                    if (e > 0.0f) {
                        float M4 = f17 + pm.M(17.0f);
                        float M5 = f18 + pm.M(17.0f);
                        Paint paint3 = bk3Var.K;
                        paint3.setColor(ave.q1(e, bk3Var.f(ave.k7)));
                        if (i2 == 0) {
                            paint.setColor(ave.q1(e, bk3Var.f(ave.m8)));
                        } else {
                            paint.setColor(ave.q1(e, bk3Var.f(ave.G8)));
                        }
                        float interpolation = t43.k.getInterpolation(e) * pm.M(9.0f);
                        canvas2.drawCircle(M4, M5, pm.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(ave.q1(e, bk3Var.getTextColor()));
                        RectF rectF2 = pm.P;
                        rectF2.set(M4 - pm.M(1.0f), M5 - pm.O(4.6f), pm.M(1.0f) + M4, pm.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, pm.M(3.0f), pm.M(3.0f), paint3);
                        rectF2.set(M4 - pm.M(1.0f), pm.O(2.6f) + M5, M4 + pm.M(1.0f), pm.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, pm.M(3.0f), pm.M(3.0f), paint3);
                    }
                    canvas2.restore();
                    i = z2;
                }
                canvas2.restore();
                if (this.L || this.O <= 0.0f) {
                    f4 = f3;
                } else {
                    ImageReceiver imageReceiver5 = this.s;
                    f4 = f3;
                    imageReceiver5.g0(f4, V13, V1, V1);
                    imageReceiver5.setAlpha(this.O);
                    imageReceiver5.g(canvas2);
                }
                float M6 = ((1.0f - this.N) * pm.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.R) {
                    if (this.J) {
                        this.T = 1.0f;
                    } else {
                        r15 = f9bVar.n == 2 ? 0.7f : 1.0f;
                        this.T = r15;
                    }
                    float f19 = this.U * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = bk3Var.q0;
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            f9bVar = f9bVar2;
            size = 1.0f;
        }
        invalidate();
        if (this.V == null) {
            f79 f79Var2 = bk3Var.n;
            if (f79Var2 != null) {
                this.V = f79Var2;
            } else {
                f79 f79Var3 = new f79(this);
                this.V = f79Var3;
                bk3Var.n = f79Var3;
                f79Var3.d(drawable, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(f9bVar.b(), f9bVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.i0(rectF);
            imageReceiver2.g(canvas2);
            canvas2.restore();
        }
        this.V.q = r11;
        Paint o = z ? h9b.o(imageReceiver2) : h9b.t(imageReceiver2, true);
        o.setAlpha(ws7.d4);
        f79 f79Var4 = this.V;
        f79Var4.r = o;
        f79Var4.f((int) (imageReceiver2.O0 - pm.M(3.0f)), (int) (imageReceiver2.P0 - pm.M(3.0f)), (int) (imageReceiver2.v() + pm.M(3.0f)), (int) (imageReceiver2.w() + pm.M(3.0f)));
        this.V.e(this.d0, Utilities.i(size, 1.0f, 0.0f));
        if (imageReceiver2.U0) {
            this.V.a(canvas2);
        }
        this.d0 = true;
        invalidate();
        i = r11;
        canvas2.restore();
        if (this.L) {
        }
        f4 = f3;
        float M62 = ((1.0f - this.N) * pm.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.R) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = pm.M(48.0f);
        float M2 = pm.M(26.33f);
        return pm.V1(pm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.f0.g0) + (pm.V1(M, M2, this.N) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            bk3 bk3Var = this.f0;
            ci3 ci3Var = bk3Var.r;
            if (parent == ci3Var) {
                ci3Var.invalidate();
            } else {
                bk3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.H();
        this.s.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.J();
        this.s.J();
        this.S.g();
        uw0 uw0Var = this.e;
        if (uw0Var != null) {
            uw0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.R ? pm.M(70.0f) : this.f0.Q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(81.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCrossfadeTo(long j) {
        iqb iqbVar;
        if (this.M != j) {
            this.M = j;
            boolean z = j != -1;
            this.L = z;
            ImageReceiver imageReceiver = this.s;
            if (!z) {
                imageReceiver.f();
                return;
            }
            int i = this.f0.f;
            if (j > 0) {
                s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
                this.f = b2;
                this.h = null;
                iqbVar = b2;
            } else {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                this.h = O0;
                this.f = null;
                iqbVar = O0;
            }
            if (iqbVar != null) {
                nd0 nd0Var = this.w;
                nd0Var.q(iqbVar);
                imageReceiver.S(iqbVar, nd0Var, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setDialogId(long j) {
        iqb iqbVar;
        s8b s8bVar;
        bk3 bk3Var = this.f0;
        int i = bk3Var.f;
        t8b t8bVar = bk3Var.s;
        long j2 = this.I;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            t8bVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.I = j;
        this.J = j == zhf.h(i).e();
        this.K = t8bVar.P(j);
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            this.f = b2;
            this.h = null;
            iqbVar = b2;
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            this.h = O0;
            this.f = null;
            iqbVar = O0;
        }
        ImageReceiver imageReceiver = this.r;
        if (iqbVar == null) {
            this.H.l("", false);
            imageReceiver.f();
            return;
        }
        nd0 nd0Var = this.n;
        nd0Var.q(iqbVar);
        imageReceiver.S(iqbVar, nd0Var, null);
        if (this.R) {
            return;
        }
        this.H.i(null);
        if (t8bVar.P(j)) {
            this.H.setTextSize(10);
            this.H.l(rf6.M0(2131750768, null), false);
            this.b0 = false;
            return;
        }
        if (!Utilities.y(t8bVar.E(j))) {
            this.H.setTextSize(10);
            h9b.a(this.H);
            this.b0 = true;
            return;
        }
        HashMap hashMap = (HashMap) t8bVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                s8bVar = (s8b) values.iterator().next();
                if (s8bVar == null) {
                    this.H.setTextSize(10);
                    h9b.a(this.H);
                    this.b0 = true;
                    return;
                }
                if (this.J) {
                    if (z && this.b0 && !this.R) {
                        kpa kpaVar = this.H;
                        b();
                        ValueAnimator valueAnimator = bk3Var.n0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            bk3Var.n0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        bk3Var.n0 = ofFloat;
                        ofFloat.addUpdateListener(new tl(this, kpaVar, (byte) 13));
                        bk3Var.n0.addListener(new w5((Object) this, (Object) kpaVar, (byte) 19));
                        bk3Var.n0.setDuration(150L);
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(pm.M(5.0f));
                        bk3Var.o0 = new hi3(this, b);
                    }
                    pm.i3(bk3Var.o0, 500L);
                    this.b0 = false;
                    this.H.setTextSize(10);
                    this.H.l(rf6.M0(2131747902, null), false);
                    return;
                }
                s8d s8dVar = this.f;
                kpa kpaVar2 = this.H;
                if (s8dVar == null) {
                    kpaVar2.setTextSize(11);
                    this.H.l(c50.f(this.H, this.h.title, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                kpaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.H.l(c50.f(this.H, str2, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                if (this.W == null) {
                    Drawable mutate = bk3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = bk3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    ai3 ai3Var = new ai3(bk3Var, mutate, mutate2, mutate, mutate2);
                    ai3Var.x = true;
                    this.W = ai3Var;
                }
                this.H.l(c50.f(this.H, str2, false, null, 0), false);
                this.H.i(this.W);
                return;
            }
        }
        s8bVar = null;
        if (s8bVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        f9b f9bVar = this.S;
        if (z && f9bVar.H == null) {
            f9bVar.H = new a61(this, 1.5f, 5.0f);
        }
        a61 a61Var = f9bVar.H;
        if (a61Var != null) {
            a61Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            bk3 bk3Var = this.f0;
            ci3 ci3Var = bk3Var.r;
            if (parent == ci3Var) {
                ci3Var.invalidate();
            }
            bk3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
