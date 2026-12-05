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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class mi3 extends FrameLayout {
    public gta E;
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
    public final aeb P;
    public float Q;
    public float R;
    public z89 S;
    public fi3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final um b0;
    public boolean c;
    public final /* synthetic */ gk3 c0;
    public boolean d;
    public nw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final pc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final pc0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi3(gk3 gk3Var, Context context) {
        super(context);
        this.c0 = gk3Var;
        this.n = new pc0((hvb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new pc0((hvb) null);
        this.x = true;
        aeb aebVar = new aeb(null, true);
        this.P = aebVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new um(this, 0L, 350L, j63.h);
        aebVar.o = gk3Var.b == 1;
        aebVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, j0f.c(-2.0f, -1));
        imageReceiver.q0(pl.M(48.0f) / 2);
        imageReceiver2.q0(pl.M(48.0f) / 2);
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
        gta gtaVar = new gta(getContext());
        this.E = gtaVar;
        gtaVar.setTypeface(pl.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(this.c0.getTextColor());
        rt7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, j0f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(pl.M(48.0f) / 2);
        this.s.q0(pl.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        gk3 gk3Var = this.c0;
        Paint paint = gk3Var.I;
        int i = gk3Var.b;
        Paint paint2 = gk3Var.H;
        mdb mdbVar = gk3Var.s;
        Drawable drawable = gk3Var.c;
        if (this.G && !mdbVar.J(this.F) && Utilities.x(mdbVar.E(this.F))) {
            float M = f + pl.M(16.0f);
            float M2 = f2 + pl.M(16.0f);
            paint2.setColor(lvb.p1(f3, gk3Var.f(lvb.Yl)));
            if (i == 0) {
                paint.setColor(lvb.p1(f3, gk3Var.f(lvb.s8)));
            } else {
                paint.setColor(lvb.p1(f3, gk3Var.f(lvb.M8)));
            }
            canvas.drawCircle(M, M2, pl.M(11.0f), paint);
            canvas.drawCircle(M, M2, pl.M(9.0f), paint2);
            int f4 = gk3Var.f(i == 0 ? lvb.s8 : lvb.M8);
            if (f4 != gk3Var.e) {
                gk3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.K;
        gk3 gk3Var = this.c0;
        if (f4 != f || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            gk3Var.h.invalidate();
        }
        float i = this.O ? 0.0f : 1.0f - Utilities.i(gk3Var.O / gk3Var.C0, 1.0f, 0.0f);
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
        aeb aebVar;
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
        z89 z89Var;
        float M = pl.M(48.0f);
        float M2 = pl.M(26.33f);
        float M3 = pl.M(8.0f);
        gk3 gk3Var = this.c0;
        int i2 = gk3Var.b;
        mdb mdbVar = gk3Var.s;
        Paint paint = gk3Var.I;
        float i3 = Utilities.i(gk3Var.o0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.W) {
            i3 += Utilities.i((gk3Var.o0 - 0.5f) / 0.5f, 1.0f, 0.0f) * pl.M(16.0f);
        }
        float T1 = pl.T1(M + i3, M2, this.K);
        float f7 = T1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float T12 = pl.T1(measuredWidth, 0.0f, this.K);
        float T13 = pl.T1(pl.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.K);
        float i4 = Utilities.i(this.K / 0.5f, 1.0f, 0.0f);
        aeb aebVar2 = this.P;
        aebVar2.a = true;
        RectF rectF = aebVar2.F;
        if (!aebVar2.p) {
            aebVar2.e = 1.0f - gk3Var.e0;
        }
        float f8 = T13 + T1;
        rectF.set(T12, T13, T12 + T1, f8);
        aebVar2.G = pl.O(1.33f) * this.K;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.q0((int) f7);
        float f9 = T12 + f7;
        this.M = f9;
        float f10 = T13 + f7;
        this.N = f10;
        if (i2 == 0) {
            paint.setColor(gk3Var.f(lvb.s8));
        } else {
            paint.setColor(gk3Var.f(lvb.M8));
        }
        if (this.K != 0.0f) {
            imageReceiver = imageReceiver4;
            f = T12;
            canvas.drawCircle(this.M, this.N, pl.O(1.5f) + f7, paint);
        } else {
            imageReceiver = imageReceiver4;
            f = T12;
        }
        canvas.save();
        float f11 = this.M;
        float f12 = this.N;
        float f13 = this.U;
        canvas.scale(f13, f13, f11, f12);
        if (this.S == null) {
            this.S = gk3Var.n;
        }
        ArrayList arrayList = (ArrayList) mdbVar.c.f(this.F);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            aebVar = aebVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((ldb) arrayList.get(i5)).h;
            }
            size = (mdbVar.d + f14) / (arrayList.size() + r2);
            z = ((ldb) a10.g(1, arrayList)).H;
            gk3Var.n0 = z;
        } else {
            if (!this.a0 || (z89Var = this.S) == null || z89Var.f >= 0.98f) {
                float d = this.b0.d(this.H);
                if (this.x) {
                    if (this.a0) {
                        aebVar2.p = true;
                        aebVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new gt1(this, (byte) 19));
                        ofFloat.addListener(new ei2(this, (byte) 8));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = d * aebVar2.e;
                    aebVar2.b = !this.a0;
                    if (!this.c && gk3Var.o0 <= 0.0f) {
                        if (pl.W1(j63.g.getInterpolation(this.K), getMeasuredWidth(), pl.M(16.0f)) < (pl.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            aebVar2.f = f6;
                            aebVar2.l = this.c;
                            aebVar2.m = this.d;
                            aebVar2.u = 1.0f - f15;
                            z3 = this.G;
                            if (z3 && this.I) {
                                aebVar2.s = this.J;
                            } else {
                                aebVar2.s = 0L;
                            }
                            aebVar = aebVar2;
                            long j = this.F;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                deb.i(j, canvas2, imageReceiver3, mdbVar.J(j), aebVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                deb.i(j, canvas2, imageReceiver3, mdbVar.I(), aebVar);
                            }
                            if (f15 > 0.0f) {
                                if (deb.d == null) {
                                    h55 h55Var = new h55();
                                    deb.d = h55Var;
                                    h55Var.a = true;
                                    h55Var.b = true;
                                    h55Var.c.setStrokeWidth(pl.O(2.0f));
                                    deb.d.c.setStyle(Paint.Style.STROKE);
                                    deb.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int w0 = lvb.w0(zArr, lvb.ok, z4);
                                int w02 = lvb.w0(zArr, lvb.q7, z4);
                                deb.d.d(mo2.f(0.25f, w0, w02), w02, z4 ? 1 : 0, z4 ? 1 : 0);
                                deb.d.b(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), imageReceiver3.x());
                                Paint paint2 = deb.d.c;
                                paint2.setStrokeWidth(pl.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, aebVar.b() * (f7 + pl.M(4.0f)), paint2);
                            }
                            d = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    aebVar2.f = f6;
                    aebVar2.l = this.c;
                    aebVar2.m = this.d;
                    aebVar2.u = 1.0f - f15;
                    z3 = this.G;
                    if (z3) {
                    }
                    aebVar2.s = 0L;
                    aebVar = aebVar2;
                    long j2 = this.F;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    d = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    aebVar = aebVar2;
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
                    canvas2.scale(f16, f16, this.M + pl.M(16.0f), this.N + pl.M(16.0f));
                    c(canvas2, this.M, this.N, 1.0f);
                    float f17 = this.M;
                    float f18 = this.N;
                    if (d > 0.0f) {
                        float M4 = f17 + pl.M(17.0f);
                        float M5 = f18 + pl.M(17.0f);
                        Paint paint3 = gk3Var.H;
                        paint3.setColor(lvb.p1(d, gk3Var.f(lvb.q7)));
                        if (i2 == 0) {
                            paint.setColor(lvb.p1(d, gk3Var.f(lvb.s8)));
                        } else {
                            paint.setColor(lvb.p1(d, gk3Var.f(lvb.M8)));
                        }
                        float interpolation = j63.k.getInterpolation(d) * pl.M(9.0f);
                        canvas2.drawCircle(M4, M5, pl.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(lvb.p1(d, gk3Var.getTextColor()));
                        RectF rectF2 = pl.P;
                        rectF2.set(M4 - pl.M(1.0f), M5 - pl.O(4.6f), pl.M(1.0f) + M4, pl.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, pl.M(3.0f), pl.M(3.0f), paint3);
                        rectF2.set(M4 - pl.M(1.0f), pl.O(2.6f) + M5, M4 + pl.M(1.0f), pl.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, pl.M(3.0f), pl.M(3.0f), paint3);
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
                    imageReceiver5.i0(f4, T13, T1, T1);
                    imageReceiver5.setAlpha(this.L);
                    imageReceiver5.h(canvas2, null);
                }
                float M6 = ((1.0f - this.K) * pl.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.O) {
                    if (this.G) {
                        this.Q = 1.0f;
                    } else {
                        r15 = aebVar.n == 2 ? 0.7f : 1.0f;
                        this.Q = r15;
                    }
                    float f19 = this.R * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = gk3Var.n0;
            canvas2 = canvas;
            aebVar = aebVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            size = 1.0f;
            r11 = 0;
        }
        invalidate();
        if (this.S == null) {
            z89 z89Var2 = gk3Var.n;
            if (z89Var2 != null) {
                this.S = z89Var2;
            } else {
                z89 z89Var3 = new z89(this);
                this.S = z89Var3;
                gk3Var.n = z89Var3;
                z89Var3.d(null, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(aebVar.b(), aebVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.k0(rectF);
            imageReceiver2.h(canvas2, null);
            canvas2.restore();
        }
        this.S.q = r11;
        Paint o = z ? deb.o(imageReceiver2) : deb.t(imageReceiver2, true);
        o.setAlpha(rt7.d4);
        z89 z89Var4 = this.S;
        z89Var4.r = o;
        z89Var4.f((int) (imageReceiver2.L0 - pl.M(3.0f)), (int) (imageReceiver2.M0 - pl.M(3.0f)), (int) (imageReceiver2.w() + pl.M(3.0f)), (int) (imageReceiver2.x() + pl.M(3.0f)));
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
        float M62 = ((1.0f - this.K) * pl.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.O) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = pl.M(48.0f);
        float M2 = pl.M(26.33f);
        return pl.T1(pl.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.c0.d0) + (pl.T1(M, M2, this.K) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            gk3 gk3Var = this.c0;
            hi3 hi3Var = gk3Var.r;
            if (parent == hi3Var) {
                hi3Var.invalidate();
            } else {
                gk3Var.invalidate();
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
        nw0 nw0Var = this.e;
        if (nw0Var != null) {
            nw0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.O ? pl.M(70.0f) : this.c0.N, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(81.0f), TLObject.FLAG_30));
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
                TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
                this.f = X1;
                this.h = null;
                chat = X1;
            } else {
                TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
                this.h = M0;
                this.f = null;
                chat = M0;
            }
            if (chat != null) {
                pc0 pc0Var = this.w;
                pc0Var.o(chat);
                imageReceiver.U(chat, pc0Var, null);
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
        ldb ldbVar;
        gk3 gk3Var = this.c0;
        int i = gk3Var.f;
        mdb mdbVar = gk3Var.s;
        long j2 = this.F;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            mdbVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.F = j;
        this.G = j == nic.h(i).e();
        this.H = mdbVar.P(j);
        if (j > 0) {
            TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
            this.f = X1;
            this.h = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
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
        pc0 pc0Var = this.n;
        pc0Var.o(chat);
        imageReceiver.U(chat, pc0Var, null);
        if (this.O) {
            return;
        }
        this.E.i(null);
        if (mdbVar.P(j)) {
            this.E.setTextSize(10);
            this.E.l(ag6.M0(2131750802, null), false);
            this.V = false;
            return;
        }
        if (!Utilities.x(mdbVar.E(j))) {
            this.E.setTextSize(10);
            deb.a(this.E);
            this.V = true;
            return;
        }
        HashMap hashMap = (HashMap) mdbVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                ldbVar = (ldb) values.iterator().next();
                if (ldbVar == null) {
                    this.E.setTextSize(10);
                    deb.a(this.E);
                    this.V = true;
                    return;
                }
                if (this.G) {
                    if (z && this.V && !this.O) {
                        gta gtaVar = this.E;
                        b();
                        ValueAnimator valueAnimator = gk3Var.k0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            gk3Var.k0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        gk3Var.k0 = ofFloat;
                        ofFloat.addUpdateListener(new tk(this, gtaVar, (byte) 13));
                        gk3Var.k0.addListener(new v5(this, gtaVar, (byte) 17));
                        gk3Var.k0.setDuration(150L);
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(pl.M(5.0f));
                        gk3Var.l0 = new li3(this, b);
                    }
                    pl.f3(gk3Var.l0, 500L);
                    this.V = false;
                    this.E.setTextSize(10);
                    this.E.l(ag6.M0(2131748044, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                gta gtaVar2 = this.E;
                if (user == null) {
                    gtaVar2.setTextSize(11);
                    this.E.l(a10.f(this.E, this.h.title, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                gtaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.E.l(a10.f(this.E, str2, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                if (this.T == null) {
                    Drawable mutate = gk3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = gk3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    fi3 fi3Var = new fi3(gk3Var, mutate, mutate2, mutate, mutate2);
                    fi3Var.x = true;
                    this.T = fi3Var;
                }
                this.E.l(a10.f(this.E, str2, false, null, 0), false);
                this.E.i(this.T);
                return;
            }
        }
        ldbVar = null;
        if (ldbVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        aeb aebVar = this.P;
        if (z && aebVar.H == null) {
            aebVar.H = new u51(this, 1.5f, 5.0f);
        }
        u51 u51Var = aebVar.H;
        if (u51Var != null) {
            u51Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            gk3 gk3Var = this.c0;
            hi3 hi3Var = gk3Var.r;
            if (parent == hi3Var) {
                hi3Var.invalidate();
            }
            gk3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
