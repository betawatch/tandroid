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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fh3 extends FrameLayout {
    public nka H;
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
    public final a4b S;
    public float T;
    public float U;
    public r39 V;
    public xg3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public qw0 e;
    public final un e0;
    public w8d f;
    public final /* synthetic */ xi3 f0;
    public jlb h;
    public final md0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final md0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh3(xi3 xi3Var, Context context) {
        super(context);
        this.f0 = xi3Var;
        this.n = new md0((ave) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new md0((ave) null);
        this.x = true;
        a4b a4bVar = new a4b(null, true);
        this.S = a4bVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new un(this, 0L, 350L, q33.h);
        a4bVar.o = xi3Var.b == 1;
        a4bVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, f2i.c(-2.0f, -1));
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
        nka nkaVar = new nka(getContext());
        this.H = nkaVar;
        nkaVar.setTypeface(pm.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        this.H.setTextColor(this.f0.getTextColor());
        jq7.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, f2i.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.o0(pm.M(48.0f) / 2);
        this.s.o0(pm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        xi3 xi3Var = this.f0;
        Paint paint = xi3Var.L;
        int i = xi3Var.b;
        Paint paint2 = xi3Var.K;
        o3b o3bVar = xi3Var.s;
        Drawable drawable = xi3Var.c;
        if (this.J && !o3bVar.J(this.I) && Utilities.y(o3bVar.E(this.I))) {
            float M = f + pm.M(16.0f);
            float M2 = f2 + pm.M(16.0f);
            paint2.setColor(eve.q1(f3, xi3Var.f(eve.Ql)));
            if (i == 0) {
                paint.setColor(eve.q1(f3, xi3Var.f(eve.m8)));
            } else {
                paint.setColor(eve.q1(f3, xi3Var.f(eve.G8)));
            }
            canvas.drawCircle(M, M2, pm.M(11.0f), paint);
            canvas.drawCircle(M, M2, pm.M(9.0f), paint2);
            int f4 = xi3Var.f(i == 0 ? eve.m8 : eve.G8);
            if (f4 != xi3Var.e) {
                xi3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.N;
        xi3 xi3Var = this.f0;
        if (f4 != f || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            xi3Var.h.invalidate();
        }
        float i = this.R ? 0.0f : 1.0f - Utilities.i(xi3Var.R / xi3Var.F0, 1.0f, 0.0f);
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
        a4b a4bVar;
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
        r39 r39Var;
        float M = pm.M(48.0f);
        float M2 = pm.M(26.33f);
        float M3 = pm.M(8.0f);
        xi3 xi3Var = this.f0;
        int i2 = xi3Var.b;
        o3b o3bVar = xi3Var.s;
        Paint paint = xi3Var.L;
        float i3 = Utilities.i(xi3Var.r0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.c0) {
            i3 += Utilities.i((xi3Var.r0 - 0.5f) / 0.5f, 1.0f, 0.0f) * pm.M(16.0f);
        }
        float V1 = pm.V1(M + i3, M2, this.N);
        float f7 = V1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float V12 = pm.V1(measuredWidth, 0.0f, this.N);
        float V13 = pm.V1(pm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.N);
        float i4 = Utilities.i(this.N / 0.5f, 1.0f, 0.0f);
        a4b a4bVar2 = this.S;
        a4bVar2.a = true;
        RectF rectF = a4bVar2.F;
        if (!a4bVar2.p) {
            a4bVar2.e = 1.0f - xi3Var.h0;
        }
        float f8 = V13 + V1;
        rectF.set(V12, V13, V12 + V1, f8);
        a4bVar2.G = pm.O(1.33f) * this.N;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.o0((int) f7);
        float f9 = V12 + f7;
        this.P = f9;
        float f10 = V13 + f7;
        this.Q = f10;
        if (i2 == 0) {
            paint.setColor(xi3Var.f(eve.m8));
        } else {
            paint.setColor(xi3Var.f(eve.G8));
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
            this.V = xi3Var.n;
        }
        ArrayList arrayList = (ArrayList) o3bVar.c.f(this.I);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            a4bVar = a4bVar2;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((n3b) arrayList.get(i5)).h;
            }
            size = (o3bVar.d + f14) / (arrayList.size() + r2);
            z = ((n3b) b50.g(1, arrayList)).K;
            xi3Var.q0 = z;
        } else {
            if (!this.d0 || (r39Var = this.V) == null || r39Var.f >= 0.98f) {
                float e = this.e0.e(this.K);
                if (this.x) {
                    if (this.d0) {
                        a4bVar2.p = true;
                        a4bVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new ds1(this, (byte) 20));
                        ofFloat.addListener(new ve2((Object) this, (byte) 10));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = e * a4bVar2.e;
                    a4bVar2.b = !this.d0;
                    if (!this.c && xi3Var.r0 <= 0.0f) {
                        if (pm.Y1(q33.g.getInterpolation(this.N), getMeasuredWidth(), pm.M(16.0f)) < (pm.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            a4bVar2.f = f6;
                            a4bVar2.l = this.c;
                            a4bVar2.m = this.d;
                            a4bVar2.u = 1.0f - f15;
                            z3 = this.J;
                            if (z3 && this.L) {
                                a4bVar2.s = this.M;
                            } else {
                                a4bVar2.s = 0L;
                            }
                            a4bVar = a4bVar2;
                            long j = this.I;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                c4b.i(j, canvas2, imageReceiver3, o3bVar.J(j), a4bVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                c4b.i(j, canvas2, imageReceiver3, o3bVar.I(), a4bVar);
                            }
                            if (f15 > 0.0f) {
                                if (c4b.d == null) {
                                    k45 k45Var = new k45();
                                    c4b.d = k45Var;
                                    k45Var.a = true;
                                    k45Var.b = true;
                                    k45Var.c.setStrokeWidth(pm.O(2.0f));
                                    c4b.d.c.setStyle(Paint.Style.STROKE);
                                    c4b.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int v0 = eve.v0(zArr, eve.gk, z4);
                                int v02 = eve.v0(zArr, eve.k7, z4);
                                c4b.d.d(im2.f(0.25f, v0, v02), v02, z4 ? 1 : 0, z4 ? 1 : 0);
                                c4b.d.b(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.v(), imageReceiver3.w());
                                Paint paint2 = c4b.d.c;
                                paint2.setStrokeWidth(pm.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, a4bVar.b() * (f7 + pm.M(4.0f)), paint2);
                            }
                            e = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    a4bVar2.f = f6;
                    a4bVar2.l = this.c;
                    a4bVar2.m = this.d;
                    a4bVar2.u = 1.0f - f15;
                    z3 = this.J;
                    if (z3) {
                    }
                    a4bVar2.s = 0L;
                    a4bVar = a4bVar2;
                    long j2 = this.I;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    e = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    a4bVar = a4bVar2;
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
                        Paint paint3 = xi3Var.K;
                        paint3.setColor(eve.q1(e, xi3Var.f(eve.k7)));
                        if (i2 == 0) {
                            paint.setColor(eve.q1(e, xi3Var.f(eve.m8)));
                        } else {
                            paint.setColor(eve.q1(e, xi3Var.f(eve.G8)));
                        }
                        float interpolation = q33.k.getInterpolation(e) * pm.M(9.0f);
                        canvas2.drawCircle(M4, M5, pm.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(eve.q1(e, xi3Var.getTextColor()));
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
                        r15 = a4bVar.n == 2 ? 0.7f : 1.0f;
                        this.T = r15;
                    }
                    float f19 = this.U * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = xi3Var.q0;
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            a4bVar = a4bVar2;
            size = 1.0f;
        }
        invalidate();
        if (this.V == null) {
            r39 r39Var2 = xi3Var.n;
            if (r39Var2 != null) {
                this.V = r39Var2;
            } else {
                r39 r39Var3 = new r39(this);
                this.V = r39Var3;
                xi3Var.n = r39Var3;
                r39Var3.d(drawable, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(a4bVar.b(), a4bVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.i0(rectF);
            imageReceiver2.g(canvas2);
            canvas2.restore();
        }
        this.V.q = r11;
        Paint o = z ? c4b.o(imageReceiver2) : c4b.t(imageReceiver2, true);
        o.setAlpha(jq7.d4);
        r39 r39Var4 = this.V;
        r39Var4.r = o;
        r39Var4.f((int) (imageReceiver2.O0 - pm.M(3.0f)), (int) (imageReceiver2.P0 - pm.M(3.0f)), (int) (imageReceiver2.v() + pm.M(3.0f)), (int) (imageReceiver2.w() + pm.M(3.0f)));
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
            xi3 xi3Var = this.f0;
            zg3 zg3Var = xi3Var.r;
            if (parent == zg3Var) {
                zg3Var.invalidate();
            } else {
                xi3Var.invalidate();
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
        qw0 qw0Var = this.e;
        if (qw0Var != null) {
            qw0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.R ? pm.M(70.0f) : this.f0.Q, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(81.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCrossfadeTo(long j) {
        jlb jlbVar;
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
                w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
                this.f = b2;
                this.h = null;
                jlbVar = b2;
            } else {
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                this.h = O0;
                this.f = null;
                jlbVar = O0;
            }
            if (jlbVar != null) {
                md0 md0Var = this.w;
                md0Var.q(jlbVar);
                imageReceiver.S(jlbVar, md0Var, null);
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
        jlb jlbVar;
        n3b n3bVar;
        xi3 xi3Var = this.f0;
        int i = xi3Var.f;
        o3b o3bVar = xi3Var.s;
        long j2 = this.I;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            o3bVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.I = j;
        this.J = j == yhf.h(i).e();
        this.K = o3bVar.P(j);
        if (j > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            this.f = b2;
            this.h = null;
            jlbVar = b2;
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            this.h = O0;
            this.f = null;
            jlbVar = O0;
        }
        ImageReceiver imageReceiver = this.r;
        if (jlbVar == null) {
            this.H.l("", false);
            imageReceiver.f();
            return;
        }
        md0 md0Var = this.n;
        md0Var.q(jlbVar);
        imageReceiver.S(jlbVar, md0Var, null);
        if (this.R) {
            return;
        }
        this.H.i(null);
        if (o3bVar.P(j)) {
            this.H.setTextSize(10);
            this.H.l(md6.M0(2131750768, null), false);
            this.b0 = false;
            return;
        }
        if (!Utilities.y(o3bVar.E(j))) {
            this.H.setTextSize(10);
            c4b.a(this.H);
            this.b0 = true;
            return;
        }
        HashMap hashMap = (HashMap) o3bVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                n3bVar = (n3b) values.iterator().next();
                if (n3bVar == null) {
                    this.H.setTextSize(10);
                    c4b.a(this.H);
                    this.b0 = true;
                    return;
                }
                if (this.J) {
                    if (z && this.b0 && !this.R) {
                        nka nkaVar = this.H;
                        b();
                        ValueAnimator valueAnimator = xi3Var.n0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            xi3Var.n0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xi3Var.n0 = ofFloat;
                        ofFloat.addUpdateListener(new tl(this, nkaVar, (byte) 13));
                        xi3Var.n0.addListener(new w5((Object) this, (Object) nkaVar, (byte) 19));
                        xi3Var.n0.setDuration(150L);
                        this.H.setAlpha(0.0f);
                        this.H.setTranslationY(pm.M(5.0f));
                        xi3Var.o0 = new eh3(this, b);
                    }
                    pm.i3(xi3Var.o0, 500L);
                    this.b0 = false;
                    this.H.setTextSize(10);
                    this.H.l(md6.M0(2131747902, null), false);
                    return;
                }
                w8d w8dVar = this.f;
                nka nkaVar2 = this.H;
                if (w8dVar == null) {
                    nkaVar2.setTextSize(11);
                    this.H.l(b50.f(this.H, this.h.title, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                nkaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.H.l(b50.f(this.H, str2, false, null, 0), false);
                    this.H.i(null);
                    return;
                }
                if (this.W == null) {
                    Drawable mutate = xi3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = xi3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    xg3 xg3Var = new xg3(xi3Var, mutate, mutate2, mutate, mutate2);
                    xg3Var.x = true;
                    this.W = xg3Var;
                }
                this.H.l(b50.f(this.H, str2, false, null, 0), false);
                this.H.i(this.W);
                return;
            }
        }
        n3bVar = null;
        if (n3bVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        a4b a4bVar = this.S;
        if (z && a4bVar.H == null) {
            a4bVar.H = new u51(this, 1.5f, 5.0f);
        }
        u51 u51Var = a4bVar.H;
        if (u51Var != null) {
            u51Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            xi3 xi3Var = this.f0;
            zg3 zg3Var = xi3Var.r;
            if (parent == zg3Var) {
                zg3Var.invalidate();
            }
            xi3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
