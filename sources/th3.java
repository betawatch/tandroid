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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class th3 extends FrameLayout {
    public dra E;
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
    public final qbb P;
    public float Q;
    public float R;
    public w69 S;
    public mh3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final lm b0;
    public boolean c;
    public final /* synthetic */ nj3 c0;
    public boolean d;
    public aw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final bc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final bc0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th3(nj3 nj3Var, Context context) {
        super(context);
        this.c0 = nj3Var;
        this.n = new bc0((ysb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new bc0((ysb) null);
        this.x = true;
        qbb qbbVar = new qbb(null, true);
        this.P = qbbVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new lm(this, 0L, 350L, q53.h);
        qbbVar.o = nj3Var.b == 1;
        qbbVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, uxe.c(-2.0f, -1));
        imageReceiver.q0(gl.M(48.0f) / 2);
        imageReceiver2.q0(gl.M(48.0f) / 2);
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
        dra draVar = new dra(getContext());
        this.E = draVar;
        draVar.setTypeface(gl.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(this.c0.getTextColor());
        nr7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, uxe.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(gl.M(48.0f) / 2);
        this.s.q0(gl.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        nj3 nj3Var = this.c0;
        Paint paint = nj3Var.I;
        int i = nj3Var.b;
        Paint paint2 = nj3Var.H;
        dbb dbbVar = nj3Var.s;
        Drawable drawable = nj3Var.c;
        if (this.G && !dbbVar.J(this.F) && Utilities.x(dbbVar.E(this.F))) {
            float M = f + gl.M(16.0f);
            float M2 = f2 + gl.M(16.0f);
            paint2.setColor(ctb.p1(f3, nj3Var.f(ctb.Yl)));
            if (i == 0) {
                paint.setColor(ctb.p1(f3, nj3Var.f(ctb.s8)));
            } else {
                paint.setColor(ctb.p1(f3, nj3Var.f(ctb.M8)));
            }
            canvas.drawCircle(M, M2, gl.M(11.0f), paint);
            canvas.drawCircle(M, M2, gl.M(9.0f), paint2);
            int f4 = nj3Var.f(i == 0 ? ctb.s8 : ctb.M8);
            if (f4 != nj3Var.e) {
                nj3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.K;
        nj3 nj3Var = this.c0;
        if (f4 != f || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            nj3Var.h.invalidate();
        }
        float i = this.O ? 0.0f : 1.0f - Utilities.i(nj3Var.O / nj3Var.C0, 1.0f, 0.0f);
        this.R = i;
        float f5 = i * this.Q;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f5);
        frameLayout.setVisibility(f5 > 0.0f ? 0 : 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0222  */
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
        qbb qbbVar;
        float f2;
        ImageReceiver imageReceiver2;
        float f3;
        ?? r11;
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
        w69 w69Var;
        float M = gl.M(48.0f);
        float M2 = gl.M(26.33f);
        float M3 = gl.M(8.0f);
        nj3 nj3Var = this.c0;
        int i2 = nj3Var.b;
        dbb dbbVar = nj3Var.s;
        Paint paint = nj3Var.I;
        float i3 = Utilities.i(nj3Var.o0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.W) {
            i3 += Utilities.i((nj3Var.o0 - 0.5f) / 0.5f, 1.0f, 0.0f) * gl.M(16.0f);
        }
        float S1 = gl.S1(M + i3, M2, this.K);
        float f7 = S1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float S12 = gl.S1(measuredWidth, 0.0f, this.K);
        float S13 = gl.S1(gl.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.K);
        float i4 = Utilities.i(this.K / 0.5f, 1.0f, 0.0f);
        qbb qbbVar2 = this.P;
        qbbVar2.a = true;
        RectF rectF = qbbVar2.F;
        if (!qbbVar2.p) {
            qbbVar2.e = 1.0f - nj3Var.e0;
        }
        float f8 = S13 + S1;
        rectF.set(S12, S13, S12 + S1, f8);
        qbbVar2.G = gl.O(1.33f) * this.K;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.q0((int) f7);
        float f9 = S12 + f7;
        this.M = f9;
        float f10 = S13 + f7;
        this.N = f10;
        if (i2 == 0) {
            paint.setColor(nj3Var.f(ctb.s8));
        } else {
            paint.setColor(nj3Var.f(ctb.M8));
        }
        if (this.K != 0.0f) {
            imageReceiver = imageReceiver4;
            f = S12;
            canvas.drawCircle(this.M, this.N, gl.O(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = S12;
        }
        canvas.save();
        float f11 = this.M;
        float f12 = this.N;
        float f13 = this.U;
        canvas.scale(f13, f13, f11, f12);
        if (this.S == null) {
            this.S = nj3Var.n;
        }
        ArrayList arrayList = (ArrayList) dbbVar.c.f(this.F);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            qbbVar = qbbVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((cbb) arrayList.get(i5)).h;
            }
            size = (dbbVar.d + f14) / (arrayList.size() + r2);
            z = ((cbb) m00.g(1, arrayList)).H;
            nj3Var.n0 = z;
        } else {
            if (!this.a0 || (w69Var = this.S) == null || w69Var.f >= 0.98f) {
                float d = this.b0.d(this.H);
                if (this.x) {
                    if (this.a0) {
                        qbbVar2.p = true;
                        qbbVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new ts1(this, (byte) 19));
                        ofFloat.addListener(new rh2(this, (byte) 8));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = d * qbbVar2.e;
                    qbbVar2.b = !this.a0;
                    if (!this.c && nj3Var.o0 <= 0.0f) {
                        if (gl.V1(q53.g.getInterpolation(this.K), getMeasuredWidth(), gl.M(16.0f)) < (gl.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            qbbVar2.f = f6;
                            qbbVar2.l = this.c;
                            qbbVar2.m = this.d;
                            qbbVar2.u = 1.0f - f15;
                            z3 = this.G;
                            if (z3 && this.I) {
                                qbbVar2.s = this.J;
                            } else {
                                qbbVar2.s = 0L;
                            }
                            qbbVar = qbbVar2;
                            long j = this.F;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                tbb.i(j, canvas2, imageReceiver3, dbbVar.J(j), qbbVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                tbb.i(j, canvas2, imageReceiver3, dbbVar.I(), qbbVar);
                            }
                            if (f15 > 0.0f) {
                                if (tbb.d == null) {
                                    e45 e45Var = new e45();
                                    tbb.d = e45Var;
                                    e45Var.a = true;
                                    e45Var.b = true;
                                    e45Var.c.setStrokeWidth(gl.O(2.0f));
                                    tbb.d.c.setStyle(Paint.Style.STROKE);
                                    tbb.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int w0 = ctb.w0(zArr, ctb.ok, z4);
                                int w02 = ctb.w0(zArr, ctb.q7, z4);
                                tbb.d.d(yn2.f(0.25f, w0, w02), w02, z4 ? 1 : 0, z4 ? 1 : 0);
                                tbb.d.b(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), imageReceiver3.x());
                                Paint paint2 = tbb.d.c;
                                paint2.setStrokeWidth(gl.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, qbbVar.b() * (f7 + gl.M(4.0f)), paint2);
                            }
                            d = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    qbbVar2.f = f6;
                    qbbVar2.l = this.c;
                    qbbVar2.m = this.d;
                    qbbVar2.u = 1.0f - f15;
                    z3 = this.G;
                    if (z3) {
                    }
                    qbbVar2.s = 0L;
                    qbbVar = qbbVar2;
                    long j2 = this.F;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    d = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    qbbVar = qbbVar2;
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
                    canvas2.scale(f16, f16, this.M + gl.M(16.0f), this.N + gl.M(16.0f));
                    c(canvas2, this.M, this.N, 1.0f);
                    float f17 = this.M;
                    float f18 = this.N;
                    if (d > 0.0f) {
                        float M4 = f17 + gl.M(17.0f);
                        float M5 = f18 + gl.M(17.0f);
                        Paint paint3 = nj3Var.H;
                        paint3.setColor(ctb.p1(d, nj3Var.f(ctb.q7)));
                        if (i2 == 0) {
                            paint.setColor(ctb.p1(d, nj3Var.f(ctb.s8)));
                        } else {
                            paint.setColor(ctb.p1(d, nj3Var.f(ctb.M8)));
                        }
                        float interpolation = q53.k.getInterpolation(d) * gl.M(9.0f);
                        canvas2.drawCircle(M4, M5, gl.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(ctb.p1(d, nj3Var.getTextColor()));
                        RectF rectF2 = gl.P;
                        rectF2.set(M4 - gl.M(1.0f), M5 - gl.O(4.6f), gl.M(1.0f) + M4, gl.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, gl.M(3.0f), gl.M(3.0f), paint3);
                        rectF2.set(M4 - gl.M(1.0f), gl.O(2.6f) + M5, M4 + gl.M(1.0f), gl.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, gl.M(3.0f), gl.M(3.0f), paint3);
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
                    imageReceiver5.i0(f4, S13, S1, S1);
                    imageReceiver5.setAlpha(this.L);
                    imageReceiver5.h(canvas2, null);
                }
                float M6 = ((1.0f - this.K) * gl.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.O) {
                    if (this.G) {
                        this.Q = 1.0f;
                    } else {
                        r15 = qbbVar.n == 2 ? 0.7f : 1.0f;
                        this.Q = r15;
                    }
                    float f19 = this.R * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = nj3Var.n0;
            canvas2 = canvas;
            qbbVar = qbbVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            size = 1.0f;
            r11 = 0;
        }
        invalidate();
        if (this.S == null) {
            w69 w69Var2 = nj3Var.n;
            if (w69Var2 != null) {
                this.S = w69Var2;
            } else {
                w69 w69Var3 = new w69(this);
                this.S = w69Var3;
                nj3Var.n = w69Var3;
                w69Var3.d(null, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(qbbVar.b(), qbbVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.k0(rectF);
            imageReceiver2.h(canvas2, null);
            canvas2.restore();
        }
        this.S.q = r11;
        Paint o = z ? tbb.o(imageReceiver2) : tbb.t(imageReceiver2, true);
        o.setAlpha(nr7.d4);
        w69 w69Var4 = this.S;
        w69Var4.r = o;
        w69Var4.f((int) (imageReceiver2.L0 - gl.M(3.0f)), (int) (imageReceiver2.M0 - gl.M(3.0f)), (int) (imageReceiver2.w() + gl.M(3.0f)), (int) (imageReceiver2.x() + gl.M(3.0f)));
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
        float M62 = ((1.0f - this.K) * gl.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.O) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = gl.M(48.0f);
        float M2 = gl.M(26.33f);
        return gl.S1(gl.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.c0.d0) + (gl.S1(M, M2, this.K) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            nj3 nj3Var = this.c0;
            oh3 oh3Var = nj3Var.r;
            if (parent == oh3Var) {
                oh3Var.invalidate();
            } else {
                nj3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.I();
        this.s.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.K();
        this.s.K();
        this.P.g();
        aw0 aw0Var = this.e;
        if (aw0Var != null) {
            aw0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.O ? gl.M(70.0f) : this.c0.N, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(81.0f), TLObject.FLAG_30));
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
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                this.f = X1;
                this.h = null;
                chat = X1;
            } else {
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                this.h = M0;
                this.f = null;
                chat = M0;
            }
            if (chat != null) {
                bc0 bc0Var = this.w;
                bc0Var.o(chat);
                imageReceiver.U(chat, bc0Var, null);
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
        cbb cbbVar;
        nj3 nj3Var = this.c0;
        int i = nj3Var.f;
        dbb dbbVar = nj3Var.s;
        long j2 = this.F;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            dbbVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.F = j;
        this.G = j == bgc.h(i).e();
        this.H = dbbVar.P(j);
        if (j > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            this.f = X1;
            this.h = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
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
        bc0 bc0Var = this.n;
        bc0Var.o(chat);
        imageReceiver.U(chat, bc0Var, null);
        if (this.O) {
            return;
        }
        this.E.i(null);
        if (dbbVar.P(j)) {
            this.E.setTextSize(10);
            this.E.l(ve6.M0(2131750802, null), false);
            this.V = false;
            return;
        }
        if (!Utilities.x(dbbVar.E(j))) {
            this.E.setTextSize(10);
            tbb.a(this.E);
            this.V = true;
            return;
        }
        HashMap hashMap = (HashMap) dbbVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                cbbVar = (cbb) values.iterator().next();
                if (cbbVar == null) {
                    this.E.setTextSize(10);
                    tbb.a(this.E);
                    this.V = true;
                    return;
                }
                if (this.G) {
                    if (z && this.V && !this.O) {
                        dra draVar = this.E;
                        b();
                        ValueAnimator valueAnimator = nj3Var.k0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            nj3Var.k0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        nj3Var.k0 = ofFloat;
                        ofFloat.addUpdateListener(new kk(this, draVar, (byte) 13));
                        nj3Var.k0.addListener(new v5(this, draVar, (byte) 17));
                        nj3Var.k0.setDuration(150L);
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(gl.M(5.0f));
                        nj3Var.l0 = new sh3(this, b);
                    }
                    gl.e3(nj3Var.l0, 500L);
                    this.V = false;
                    this.E.setTextSize(10);
                    this.E.l(ve6.M0(2131748047, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                dra draVar2 = this.E;
                if (user == null) {
                    draVar2.setTextSize(11);
                    this.E.l(m00.f(this.E, this.h.title, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                draVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.E.l(m00.f(this.E, str2, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                if (this.T == null) {
                    Drawable mutate = nj3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = nj3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    mh3 mh3Var = new mh3(nj3Var, mutate, mutate2, mutate, mutate2);
                    mh3Var.x = true;
                    this.T = mh3Var;
                }
                this.E.l(m00.f(this.E, str2, false, null, 0), false);
                this.E.i(this.T);
                return;
            }
        }
        cbbVar = null;
        if (cbbVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        qbb qbbVar = this.P;
        if (z && qbbVar.H == null) {
            qbbVar.H = new h51(this, 1.5f, 5.0f);
        }
        h51 h51Var = qbbVar.H;
        if (h51Var != null) {
            h51Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            nj3 nj3Var = this.c0;
            oh3 oh3Var = nj3Var.r;
            if (parent == oh3Var) {
                oh3Var.invalidate();
            }
            nj3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
