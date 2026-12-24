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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jj3 extends FrameLayout {
    public xxa E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;
    public long J;
    public float K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public final lib P;
    public float Q;
    public float R;
    public hd9 S;
    public bj3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final gn b0;
    public boolean c;
    public final /* synthetic */ cl3 c0;
    public boolean d;
    public sw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final ad0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final ad0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj3(cl3 cl3Var, Context context) {
        super(context);
        this.c0 = cl3Var;
        this.n = new ad0((k0c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new ad0((k0c) null);
        this.x = true;
        lib libVar = new lib(null, true);
        this.P = libVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new gn(this, 0L, 350L, a73.h);
        libVar.o = cl3Var.b == 1;
        libVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.z1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, n6f.c(-2.0f, -1));
        imageReceiver.o0(bm.M(48.0f) / 2);
        imageReceiver2.o0(bm.M(48.0f) / 2);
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
        xxa xxaVar = new xxa(getContext());
        this.E = xxaVar;
        xxaVar.setTypeface(bm.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(this.c0.getTextColor());
        xw7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, n6f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.o0(bm.M(48.0f) / 2);
        this.s.o0(bm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        cl3 cl3Var = this.c0;
        Paint paint = cl3Var.I;
        int i = cl3Var.b;
        Paint paint2 = cl3Var.H;
        yhb yhbVar = cl3Var.s;
        Drawable drawable = cl3Var.c;
        if (this.G && !yhbVar.J(this.F) && Utilities.x(yhbVar.E(this.F))) {
            float M = f + bm.M(16.0f);
            float M2 = f2 + bm.M(16.0f);
            paint2.setColor(p0c.p1(f3, cl3Var.f(p0c.Ql)));
            if (i == 0) {
                paint.setColor(p0c.p1(f3, cl3Var.f(p0c.m8)));
            } else {
                paint.setColor(p0c.p1(f3, cl3Var.f(p0c.G8)));
            }
            canvas.drawCircle(M, M2, bm.M(11.0f), paint);
            canvas.drawCircle(M, M2, bm.M(9.0f), paint2);
            int f4 = cl3Var.f(i == 0 ? p0c.m8 : p0c.G8);
            if (f4 != cl3Var.e) {
                cl3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.K;
        cl3 cl3Var = this.c0;
        if (f4 != f || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            cl3Var.h.invalidate();
        }
        float i = this.O ? 0.0f : 1.0f - Utilities.i(cl3Var.O / cl3Var.C0, 1.0f, 0.0f);
        this.R = i;
        float f5 = i * this.Q;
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
        lib libVar;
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
        hd9 hd9Var;
        float M = bm.M(48.0f);
        float M2 = bm.M(26.33f);
        float M3 = bm.M(8.0f);
        cl3 cl3Var = this.c0;
        int i2 = cl3Var.b;
        yhb yhbVar = cl3Var.s;
        Paint paint = cl3Var.I;
        float i3 = Utilities.i(cl3Var.o0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.W) {
            i3 += Utilities.i((cl3Var.o0 - 0.5f) / 0.5f, 1.0f, 0.0f) * bm.M(16.0f);
        }
        float V1 = bm.V1(M + i3, M2, this.K);
        float f7 = V1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float V12 = bm.V1(measuredWidth, 0.0f, this.K);
        float V13 = bm.V1(bm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.K);
        float i4 = Utilities.i(this.K / 0.5f, 1.0f, 0.0f);
        lib libVar2 = this.P;
        libVar2.a = true;
        RectF rectF = libVar2.F;
        if (!libVar2.p) {
            libVar2.e = 1.0f - cl3Var.e0;
        }
        float f8 = V13 + V1;
        rectF.set(V12, V13, V12 + V1, f8);
        libVar2.G = bm.O(1.33f) * this.K;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.o0((int) f7);
        float f9 = V12 + f7;
        this.M = f9;
        float f10 = V13 + f7;
        this.N = f10;
        if (i2 == 0) {
            paint.setColor(cl3Var.f(p0c.m8));
        } else {
            paint.setColor(cl3Var.f(p0c.G8));
        }
        if (this.K != 0.0f) {
            imageReceiver = imageReceiver4;
            f = V12;
            canvas.drawCircle(this.M, this.N, bm.O(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = V12;
        }
        canvas.save();
        float f11 = this.M;
        float f12 = this.N;
        float f13 = this.U;
        canvas.scale(f13, f13, f11, f12);
        if (this.S == null) {
            this.S = cl3Var.n;
        }
        ArrayList arrayList = (ArrayList) yhbVar.c.f(this.F);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            libVar = libVar2;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((xhb) arrayList.get(i5)).h;
            }
            size = (yhbVar.d + f14) / (arrayList.size() + r2);
            z = ((xhb) o40.h(1, arrayList)).H;
            cl3Var.n0 = z;
        } else {
            if (!this.a0 || (hd9Var = this.S) == null || hd9Var.f >= 0.98f) {
                float e = this.b0.e(this.H);
                if (this.x) {
                    if (this.a0) {
                        libVar2.p = true;
                        libVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new a02(this, (byte) 18));
                        ofFloat.addListener(new zi2(this, (byte) 8));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = e * libVar2.e;
                    libVar2.b = !this.a0;
                    if (!this.c && cl3Var.o0 <= 0.0f) {
                        if (bm.Y1(a73.g.getInterpolation(this.K), getMeasuredWidth(), bm.M(16.0f)) < (bm.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            libVar2.f = f6;
                            libVar2.l = this.c;
                            libVar2.m = this.d;
                            libVar2.u = 1.0f - f15;
                            z3 = this.G;
                            if (z3 && this.I) {
                                libVar2.s = this.J;
                            } else {
                                libVar2.s = 0L;
                            }
                            libVar = libVar2;
                            long j = this.F;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                oib.i(j, canvas2, imageReceiver3, yhbVar.J(j), libVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                oib.i(j, canvas2, imageReceiver3, yhbVar.I(), libVar);
                            }
                            if (f15 > 0.0f) {
                                if (oib.d == null) {
                                    u75 u75Var = new u75();
                                    oib.d = u75Var;
                                    u75Var.a = true;
                                    u75Var.b = true;
                                    u75Var.c.setStrokeWidth(bm.O(2.0f));
                                    oib.d.c.setStyle(Paint.Style.STROKE);
                                    oib.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int v0 = p0c.v0(zArr, p0c.gk, z4);
                                int v02 = p0c.v0(zArr, p0c.k7, z4);
                                oib.d.d(fp2.f(0.25f, v0, v02), v02, z4 ? 1 : 0, z4 ? 1 : 0);
                                oib.d.b(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.v(), imageReceiver3.w());
                                Paint paint2 = oib.d.c;
                                paint2.setStrokeWidth(bm.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, libVar.b() * (f7 + bm.M(4.0f)), paint2);
                            }
                            e = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    libVar2.f = f6;
                    libVar2.l = this.c;
                    libVar2.m = this.d;
                    libVar2.u = 1.0f - f15;
                    z3 = this.G;
                    if (z3) {
                    }
                    libVar2.s = 0L;
                    libVar = libVar2;
                    long j2 = this.F;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    e = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    libVar = libVar2;
                    f2 = f8;
                    f5 = i4;
                    f3 = f;
                    z2 = 0;
                }
                this.a0 = z2;
                i = z2;
                if (this.x) {
                    canvas2.save();
                    float f16 = 1.0f - f5;
                    canvas2.scale(f16, f16, this.M + bm.M(16.0f), this.N + bm.M(16.0f));
                    c(canvas2, this.M, this.N, 1.0f);
                    float f17 = this.M;
                    float f18 = this.N;
                    if (e > 0.0f) {
                        float M4 = f17 + bm.M(17.0f);
                        float M5 = f18 + bm.M(17.0f);
                        Paint paint3 = cl3Var.H;
                        paint3.setColor(p0c.p1(e, cl3Var.f(p0c.k7)));
                        if (i2 == 0) {
                            paint.setColor(p0c.p1(e, cl3Var.f(p0c.m8)));
                        } else {
                            paint.setColor(p0c.p1(e, cl3Var.f(p0c.G8)));
                        }
                        float interpolation = a73.k.getInterpolation(e) * bm.M(9.0f);
                        canvas2.drawCircle(M4, M5, bm.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(p0c.p1(e, cl3Var.getTextColor()));
                        RectF rectF2 = bm.P;
                        rectF2.set(M4 - bm.M(1.0f), M5 - bm.O(4.6f), bm.M(1.0f) + M4, bm.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, bm.M(3.0f), bm.M(3.0f), paint3);
                        rectF2.set(M4 - bm.M(1.0f), bm.O(2.6f) + M5, M4 + bm.M(1.0f), bm.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, bm.M(3.0f), bm.M(3.0f), paint3);
                    }
                    canvas2.restore();
                    i = z2;
                }
                canvas2.restore();
                if (this.I || this.L <= 0.0f) {
                    f4 = f3;
                } else {
                    ImageReceiver imageReceiver5 = this.s;
                    f4 = f3;
                    imageReceiver5.g0(f4, V13, V1, V1);
                    imageReceiver5.setAlpha(this.L);
                    imageReceiver5.g(canvas2);
                }
                float M6 = ((1.0f - this.K) * bm.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.O) {
                    if (this.G) {
                        this.Q = 1.0f;
                    } else {
                        r15 = libVar.n == 2 ? 0.7f : 1.0f;
                        this.Q = r15;
                    }
                    float f19 = this.R * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = cl3Var.n0;
            canvas2 = canvas;
            drawable = null;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            libVar = libVar2;
            size = 1.0f;
        }
        invalidate();
        if (this.S == null) {
            hd9 hd9Var2 = cl3Var.n;
            if (hd9Var2 != null) {
                this.S = hd9Var2;
            } else {
                hd9 hd9Var3 = new hd9(this);
                this.S = hd9Var3;
                cl3Var.n = hd9Var3;
                hd9Var3.d(drawable, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(libVar.b(), libVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.i0(rectF);
            imageReceiver2.g(canvas2);
            canvas2.restore();
        }
        this.S.q = r11;
        Paint o = z ? oib.o(imageReceiver2) : oib.t(imageReceiver2, true);
        o.setAlpha(xw7.d4);
        hd9 hd9Var4 = this.S;
        hd9Var4.r = o;
        hd9Var4.f((int) (imageReceiver2.L0 - bm.M(3.0f)), (int) (imageReceiver2.M0 - bm.M(3.0f)), (int) (imageReceiver2.v() + bm.M(3.0f)), (int) (imageReceiver2.w() + bm.M(3.0f)));
        this.S.e(this.a0, Utilities.i(size, 1.0f, 0.0f));
        if (imageReceiver2.R0) {
            this.S.a(canvas2);
        }
        this.a0 = true;
        invalidate();
        i = r11;
        canvas2.restore();
        if (this.I) {
        }
        f4 = f3;
        float M62 = ((1.0f - this.K) * bm.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.O) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = bm.M(48.0f);
        float M2 = bm.M(26.33f);
        return bm.V1(bm.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.c0.d0) + (bm.V1(M, M2, this.K) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            cl3 cl3Var = this.c0;
            dj3 dj3Var = cl3Var.r;
            if (parent == dj3Var) {
                dj3Var.invalidate();
            } else {
                cl3Var.invalidate();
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
        this.P.g();
        sw0 sw0Var = this.e;
        if (sw0Var != null) {
            sw0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.O ? bm.M(70.0f) : this.c0.N, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(81.0f), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCrossfadeTo(long j) {
        TLRPC.Chat chat;
        if (this.J != j) {
            this.J = j;
            boolean z = j != -1;
            this.I = z;
            ImageReceiver imageReceiver = this.s;
            if (!z) {
                imageReceiver.f();
                return;
            }
            int i = this.c0.f;
            if (j > 0) {
                TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
                this.f = Z1;
                this.h = null;
                chat = Z1;
            } else {
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
                this.h = M0;
                this.f = null;
                chat = M0;
            }
            if (chat != null) {
                ad0 ad0Var = this.w;
                ad0Var.o(chat);
                imageReceiver.S(chat, ad0Var, null);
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
        TLRPC.Chat chat;
        xhb xhbVar;
        cl3 cl3Var = this.c0;
        int i = cl3Var.f;
        yhb yhbVar = cl3Var.s;
        long j2 = this.F;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            yhbVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.F = j;
        this.G = j == znc.h(i).e();
        this.H = yhbVar.P(j);
        if (j > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            this.f = Z1;
            this.h = null;
            chat = Z1;
        } else {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            this.h = M0;
            this.f = null;
            chat = M0;
        }
        ImageReceiver imageReceiver = this.r;
        if (chat == null) {
            this.E.l("", false);
            imageReceiver.f();
            return;
        }
        ad0 ad0Var = this.n;
        ad0Var.o(chat);
        imageReceiver.S(chat, ad0Var, null);
        if (this.O) {
            return;
        }
        this.E.i(null);
        if (yhbVar.P(j)) {
            this.E.setTextSize(10);
            this.E.l(wi6.M0(2131750801, null), false);
            this.V = false;
            return;
        }
        if (!Utilities.x(yhbVar.E(j))) {
            this.E.setTextSize(10);
            oib.a(this.E);
            this.V = true;
            return;
        }
        HashMap hashMap = (HashMap) yhbVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                xhbVar = (xhb) values.iterator().next();
                if (xhbVar == null) {
                    this.E.setTextSize(10);
                    oib.a(this.E);
                    this.V = true;
                    return;
                }
                if (this.G) {
                    if (z && this.V && !this.O) {
                        xxa xxaVar = this.E;
                        b();
                        ValueAnimator valueAnimator = cl3Var.k0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            cl3Var.k0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        cl3Var.k0 = ofFloat;
                        ofFloat.addUpdateListener(new fl(this, xxaVar, (byte) 13));
                        cl3Var.k0.addListener(new v5((Object) this, (Object) xxaVar, (byte) 19));
                        cl3Var.k0.setDuration(150L);
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(bm.M(5.0f));
                        cl3Var.l0 = new ij3(this, b);
                    }
                    bm.h3(cl3Var.l0, 500L);
                    this.V = false;
                    this.E.setTextSize(10);
                    this.E.l(wi6.M0(2131747963, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                xxa xxaVar2 = this.E;
                if (user == null) {
                    xxaVar2.setTextSize(11);
                    this.E.l(o40.f(this.E, this.h.title, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                xxaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.E.l(o40.f(this.E, str2, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                if (this.T == null) {
                    Drawable mutate = cl3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = cl3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    bj3 bj3Var = new bj3(cl3Var, mutate, mutate2, mutate, mutate2);
                    bj3Var.x = true;
                    this.T = bj3Var;
                }
                this.E.l(o40.f(this.E, str2, false, null, 0), false);
                this.E.i(this.T);
                return;
            }
        }
        xhbVar = null;
        if (xhbVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        lib libVar = this.P;
        if (z && libVar.H == null) {
            libVar.H = new b61(this, 1.5f, 5.0f);
        }
        b61 b61Var = libVar.H;
        if (b61Var != null) {
            b61Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            cl3 cl3Var = this.c0;
            dj3 dj3Var = cl3Var.r;
            if (parent == dj3Var) {
                dj3Var.invalidate();
            }
            cl3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
