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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class si3 extends FrameLayout {
    public tta E;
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
    public final jeb P;
    public float Q;
    public float R;
    public i99 S;
    public li3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final zm b0;
    public boolean c;
    public final /* synthetic */ mk3 c0;
    public boolean d;
    public sw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final uc0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final uc0 w;
    public boolean x;
    public final FrameLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si3(mk3 mk3Var, Context context) {
        super(context);
        this.c0 = mk3Var;
        this.n = new uc0((nvb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new uc0((nvb) null);
        this.x = true;
        jeb jebVar = new jeb(null, true);
        this.P = jebVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new zm(this, 0L, 350L, n63.h);
        jebVar.o = mk3Var.b == 1;
        jebVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.A1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, n0f.c(-2.0f, -1));
        imageReceiver.q0(ul.M(48.0f) / 2);
        imageReceiver2.q0(ul.M(48.0f) / 2);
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
        tta ttaVar = new tta(getContext());
        this.E = ttaVar;
        ttaVar.setTypeface(ul.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        this.E.setTextColor(this.c0.getTextColor());
        yt7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, n0f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.q0(ul.M(48.0f) / 2);
        this.s.q0(ul.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        mk3 mk3Var = this.c0;
        Paint paint = mk3Var.I;
        int i = mk3Var.b;
        Paint paint2 = mk3Var.H;
        vdb vdbVar = mk3Var.s;
        Drawable drawable = mk3Var.c;
        if (this.G && !vdbVar.J(this.F) && Utilities.x(vdbVar.E(this.F))) {
            float M = f + ul.M(16.0f);
            float M2 = f2 + ul.M(16.0f);
            paint2.setColor(svb.r1(f3, mk3Var.f(svb.Wl)));
            if (i == 0) {
                paint.setColor(svb.r1(f3, mk3Var.f(svb.s8)));
            } else {
                paint.setColor(svb.r1(f3, mk3Var.f(svb.M8)));
            }
            canvas.drawCircle(M, M2, ul.M(11.0f), paint);
            canvas.drawCircle(M, M2, ul.M(9.0f), paint2);
            int f4 = mk3Var.f(i == 0 ? svb.s8 : svb.M8);
            if (f4 != mk3Var.e) {
                mk3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float f4 = this.K;
        mk3 mk3Var = this.c0;
        if (f4 != f || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            mk3Var.h.invalidate();
        }
        float i = this.O ? 0.0f : 1.0f - Utilities.i(mk3Var.O / mk3Var.C0, 1.0f, 0.0f);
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
        jeb jebVar;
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
        i99 i99Var;
        float M = ul.M(48.0f);
        float M2 = ul.M(26.33f);
        float M3 = ul.M(8.0f);
        mk3 mk3Var = this.c0;
        int i2 = mk3Var.b;
        vdb vdbVar = mk3Var.s;
        Paint paint = mk3Var.I;
        float i3 = Utilities.i(mk3Var.o0 / 0.5f, 1.0f, 0.0f) * M3;
        if (this.W) {
            i3 += Utilities.i((mk3Var.o0 - 0.5f) / 0.5f, 1.0f, 0.0f) * ul.M(16.0f);
        }
        float T1 = ul.T1(M + i3, M2, this.K);
        float f7 = T1 / 2.0f;
        float measuredWidth = (getMeasuredWidth() / 2.0f) - f7;
        float T12 = ul.T1(measuredWidth, 0.0f, this.K);
        float T13 = ul.T1(ul.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.K);
        float i4 = Utilities.i(this.K / 0.5f, 1.0f, 0.0f);
        jeb jebVar2 = this.P;
        jebVar2.a = true;
        RectF rectF = jebVar2.F;
        if (!jebVar2.p) {
            jebVar2.e = 1.0f - mk3Var.e0;
        }
        float f8 = T13 + T1;
        rectF.set(T12, T13, T12 + T1, f8);
        jebVar2.G = ul.O(1.33f) * this.K;
        ImageReceiver imageReceiver4 = this.r;
        imageReceiver4.setAlpha(1.0f);
        imageReceiver4.q0((int) f7);
        float f9 = T12 + f7;
        this.M = f9;
        float f10 = T13 + f7;
        this.N = f10;
        if (i2 == 0) {
            paint.setColor(mk3Var.f(svb.s8));
        } else {
            paint.setColor(mk3Var.f(svb.M8));
        }
        if (this.K != 0.0f) {
            imageReceiver = imageReceiver4;
            f = T12;
            canvas.drawCircle(this.M, this.N, ul.O(1.5f) + f7, paint);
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
            this.S = mk3Var.n;
        }
        ArrayList arrayList = (ArrayList) vdbVar.c.f(this.F);
        if ((arrayList == null || arrayList.isEmpty()) ? false : true) {
            canvas2 = canvas;
            jebVar = jebVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            r11 = 0;
            float f14 = 0.0f;
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                f14 += ((udb) arrayList.get(i5)).h;
            }
            size = (vdbVar.d + f14) / (arrayList.size() + r2);
            z = ((udb) f10.g(1, arrayList)).H;
            mk3Var.n0 = z;
        } else {
            if (!this.a0 || (i99Var = this.S) == null || i99Var.f >= 0.98f) {
                float d = this.b0.d(this.H);
                if (this.x) {
                    if (this.a0) {
                        jebVar2.p = true;
                        jebVar2.e = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ofFloat.addUpdateListener(new lt1(this, (byte) 19));
                        ofFloat.addListener(new ji2(this, (byte) 8));
                        ofFloat.setDuration(100L);
                        ofFloat.start();
                    }
                    float f15 = d * jebVar2.e;
                    jebVar2.b = !this.a0;
                    if (!this.c && mk3Var.o0 <= 0.0f) {
                        if (ul.W1(n63.g.getInterpolation(this.K), getMeasuredWidth(), ul.M(16.0f)) < (ul.O(3.5f) + f7) * 2.0f) {
                            f6 = ((float) Math.toDegrees(Math.acos((r1 / 2.0f) / r3))) * 2.0f;
                            jebVar2.f = f6;
                            jebVar2.l = this.c;
                            jebVar2.m = this.d;
                            jebVar2.u = 1.0f - f15;
                            z3 = this.G;
                            if (z3 && this.I) {
                                jebVar2.s = this.J;
                            } else {
                                jebVar2.s = 0L;
                            }
                            jebVar = jebVar2;
                            long j = this.F;
                            if (z3) {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                canvas2 = canvas;
                                meb.i(j, canvas2, imageReceiver3, vdbVar.J(j), jebVar);
                            } else {
                                zArr = null;
                                imageReceiver3 = imageReceiver;
                                f5 = i4;
                                canvas2 = canvas;
                                f2 = f8;
                                f3 = f;
                                z4 = false;
                                meb.i(j, canvas2, imageReceiver3, vdbVar.I(), jebVar);
                            }
                            if (f15 > 0.0f) {
                                if (meb.d == null) {
                                    n55 n55Var = new n55();
                                    meb.d = n55Var;
                                    n55Var.a = true;
                                    n55Var.b = true;
                                    n55Var.c.setStrokeWidth(ul.O(2.0f));
                                    meb.d.c.setStyle(Paint.Style.STROKE);
                                    meb.d.c.setStrokeCap(Paint.Cap.ROUND);
                                }
                                int x0 = svb.x0(zArr, svb.mk, z4);
                                int x02 = svb.x0(zArr, svb.q7, z4);
                                meb.d.d(qo2.f(0.25f, x0, x02), x02, z4 ? 1 : 0, z4 ? 1 : 0);
                                meb.d.b(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.w(), imageReceiver3.x());
                                Paint paint2 = meb.d.c;
                                paint2.setStrokeWidth(ul.M(2.0f));
                                paint2.setAlpha((int) (255.0f * f15));
                                canvas2.drawCircle(f9, f10, jebVar.b() * (f7 + ul.M(4.0f)), paint2);
                            }
                            d = f15;
                            z2 = z4;
                        }
                    }
                    f6 = 0.0f;
                    jebVar2.f = f6;
                    jebVar2.l = this.c;
                    jebVar2.m = this.d;
                    jebVar2.u = 1.0f - f15;
                    z3 = this.G;
                    if (z3) {
                    }
                    jebVar2.s = 0L;
                    jebVar = jebVar2;
                    long j2 = this.F;
                    if (z3) {
                    }
                    if (f15 > 0.0f) {
                    }
                    d = f15;
                    z2 = z4;
                } else {
                    canvas2 = canvas;
                    jebVar = jebVar2;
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
                    canvas2.scale(f16, f16, this.M + ul.M(16.0f), this.N + ul.M(16.0f));
                    c(canvas2, this.M, this.N, 1.0f);
                    float f17 = this.M;
                    float f18 = this.N;
                    if (d > 0.0f) {
                        float M4 = f17 + ul.M(17.0f);
                        float M5 = f18 + ul.M(17.0f);
                        Paint paint3 = mk3Var.H;
                        paint3.setColor(svb.r1(d, mk3Var.f(svb.q7)));
                        if (i2 == 0) {
                            paint.setColor(svb.r1(d, mk3Var.f(svb.s8)));
                        } else {
                            paint.setColor(svb.r1(d, mk3Var.f(svb.M8)));
                        }
                        float interpolation = n63.k.getInterpolation(d) * ul.M(9.0f);
                        canvas2.drawCircle(M4, M5, ul.M(2.0f) + interpolation, paint);
                        canvas2.drawCircle(M4, M5, interpolation, paint3);
                        paint3.setColor(svb.r1(d, mk3Var.getTextColor()));
                        RectF rectF2 = ul.P;
                        rectF2.set(M4 - ul.M(1.0f), M5 - ul.O(4.6f), ul.M(1.0f) + M4, ul.O(1.6f) + M5);
                        canvas2.drawRoundRect(rectF2, ul.M(3.0f), ul.M(3.0f), paint3);
                        rectF2.set(M4 - ul.M(1.0f), ul.O(2.6f) + M5, M4 + ul.M(1.0f), ul.O(4.6f) + M5);
                        canvas2.drawRoundRect(rectF2, ul.M(3.0f), ul.M(3.0f), paint3);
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
                float M6 = ((1.0f - this.K) * ul.M(7.0f)) + f2;
                FrameLayout frameLayout = this.y;
                frameLayout.setTranslationY(M6);
                frameLayout.setTranslationX(f4 - measuredWidth);
                if (!this.O) {
                    if (this.G) {
                        this.Q = 1.0f;
                    } else {
                        r15 = jebVar.n == 2 ? 0.7f : 1.0f;
                        this.Q = r15;
                    }
                    float f19 = this.R * r15;
                    frameLayout.setAlpha(f19);
                    frameLayout.setVisibility(f19 > 0.0f ? i : 4);
                }
                super.dispatchDraw(canvas);
            }
            z = mk3Var.n0;
            canvas2 = canvas;
            jebVar = jebVar2;
            f2 = f8;
            imageReceiver2 = imageReceiver;
            f3 = f;
            size = 1.0f;
            r11 = 0;
        }
        invalidate();
        if (this.S == null) {
            i99 i99Var2 = mk3Var.n;
            if (i99Var2 != null) {
                this.S = i99Var2;
            } else {
                i99 i99Var3 = new i99(this);
                this.S = i99Var3;
                mk3Var.n = i99Var3;
                i99Var3.d(null, true, r11);
            }
        }
        if (this.x) {
            canvas2.save();
            canvas2.scale(jebVar.b(), jebVar.b(), rectF.centerX(), rectF.centerY());
            imageReceiver2.k0(rectF);
            imageReceiver2.h(canvas2, null);
            canvas2.restore();
        }
        this.S.q = r11;
        Paint o = z ? meb.o(imageReceiver2) : meb.t(imageReceiver2, true);
        o.setAlpha(yt7.d4);
        i99 i99Var4 = this.S;
        i99Var4.r = o;
        i99Var4.f((int) (imageReceiver2.L0 - ul.M(3.0f)), (int) (imageReceiver2.M0 - ul.M(3.0f)), (int) (imageReceiver2.w() + ul.M(3.0f)), (int) (imageReceiver2.x() + ul.M(3.0f)));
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
        float M62 = ((1.0f - this.K) * ul.M(7.0f)) + f2;
        FrameLayout frameLayout2 = this.y;
        frameLayout2.setTranslationY(M62);
        frameLayout2.setTranslationX(f4 - measuredWidth);
        if (!this.O) {
        }
        super.dispatchDraw(canvas);
    }

    public float getCy() {
        float M = ul.M(48.0f);
        float M2 = ul.M(26.33f);
        return ul.T1(ul.M(5.0f), (a.getCurrentActionBarHeight() - M2) / 2.0f, this.c0.d0) + (ul.T1(M, M2, this.K) / 2.0f);
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            mk3 mk3Var = this.c0;
            ni3 ni3Var = mk3Var.r;
            if (parent == ni3Var) {
                ni3Var.invalidate();
            } else {
                mk3Var.invalidate();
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
        sw0 sw0Var = this.e;
        if (sw0Var != null) {
            sw0Var.a();
            this.e = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.O ? ul.M(70.0f) : this.c0.N, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(81.0f), TLObject.FLAG_30));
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
                TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                this.f = X1;
                this.h = null;
                chat = X1;
            } else {
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                this.h = M0;
                this.f = null;
                chat = M0;
            }
            if (chat != null) {
                uc0 uc0Var = this.w;
                uc0Var.o(chat);
                imageReceiver.U(chat, uc0Var, null);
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
        udb udbVar;
        mk3 mk3Var = this.c0;
        int i = mk3Var.f;
        vdb vdbVar = mk3Var.s;
        long j2 = this.F;
        byte b = 0;
        boolean z = j2 == j;
        if (!z && this.e != null) {
            vdbVar.g0(j2, false);
            this.e.a();
            this.e = null;
        }
        this.F = j;
        this.G = j == uic.h(i).e();
        this.H = vdbVar.P(j);
        if (j > 0) {
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
            this.f = X1;
            this.h = null;
            chat = X1;
        } else {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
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
        uc0 uc0Var = this.n;
        uc0Var.o(chat);
        imageReceiver.U(chat, uc0Var, null);
        if (this.O) {
            return;
        }
        this.E.i(null);
        if (vdbVar.P(j)) {
            this.E.setTextSize(10);
            this.E.l(fg6.M0(2131750803, null), false);
            this.V = false;
            return;
        }
        if (!Utilities.x(vdbVar.E(j))) {
            this.E.setTextSize(10);
            meb.a(this.E);
            this.V = true;
            return;
        }
        HashMap hashMap = (HashMap) vdbVar.e.f(j);
        if (hashMap != null && !hashMap.isEmpty()) {
            Collection values = hashMap.values();
            if (!values.isEmpty()) {
                udbVar = (udb) values.iterator().next();
                if (udbVar == null) {
                    this.E.setTextSize(10);
                    meb.a(this.E);
                    this.V = true;
                    return;
                }
                if (this.G) {
                    if (z && this.V && !this.O) {
                        tta ttaVar = this.E;
                        b();
                        ValueAnimator valueAnimator = mk3Var.k0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            mk3Var.k0 = null;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        mk3Var.k0 = ofFloat;
                        ofFloat.addUpdateListener(new zk(this, ttaVar, (byte) 13));
                        mk3Var.k0.addListener(new v5(this, ttaVar, (byte) 18));
                        mk3Var.k0.setDuration(150L);
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(ul.M(5.0f));
                        mk3Var.l0 = new ri3(this, b);
                    }
                    ul.f3(mk3Var.l0, 500L);
                    this.V = false;
                    this.E.setTextSize(10);
                    this.E.l(fg6.M0(2131748045, null), false);
                    return;
                }
                TLRPC.User user = this.f;
                tta ttaVar2 = this.E;
                if (user == null) {
                    ttaVar2.setTextSize(11);
                    this.E.l(f10.f(this.E, this.h.title, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                ttaVar2.setTextSize(11);
                String str = this.f.first_name;
                String trim = str != null ? str.trim() : "";
                int indexOf = trim.indexOf(" ");
                if (indexOf > 0) {
                    trim = trim.substring(0, indexOf);
                }
                String str2 = trim;
                if (!this.f.verified) {
                    this.E.l(f10.f(this.E, str2, false, null, 0), false);
                    this.E.i(null);
                    return;
                }
                if (this.T == null) {
                    Drawable mutate = mk3Var.getContext().getDrawable(R.drawable.verified_area).mutate();
                    Drawable mutate2 = mk3Var.getContext().getDrawable(R.drawable.verified_check).mutate();
                    li3 li3Var = new li3(mk3Var, mutate, mutate2, mutate, mutate2);
                    li3Var.x = true;
                    this.T = li3Var;
                }
                this.E.l(f10.f(this.E, str2, false, null, 0), false);
                this.E.i(this.T);
                return;
            }
        }
        udbVar = null;
        if (udbVar == null) {
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        jeb jebVar = this.P;
        if (z && jebVar.H == null) {
            jebVar.H = new z51(this, 1.5f, 5.0f);
        }
        z51 z51Var = jebVar.H;
        if (z51Var != null) {
            z51Var.c(z);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            mk3 mk3Var = this.c0;
            ni3 ni3Var = mk3Var.r;
            if (parent == ni3Var) {
                ni3Var.invalidate();
            }
            mk3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
