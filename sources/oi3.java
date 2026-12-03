// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class oi3 extends FrameLayout implements as7, ta4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ki3 F;
    public float F0;
    public final ki3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final ac1 J;
    public float J0;
    public gk5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final qk4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final zd3 S;
    public final w86 T;
    public final vn U;
    public final c6 V;
    public final ImageView W;
    public final dn0 a;
    public final ImageView a0;
    public final int b;
    public final cm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ji3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final sl3 f0;
    public CharSequence g0;
    public final ii3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public mi3 l0;
    public boolean m0;
    public q79 n;
    public boolean n0;
    public float o0;
    public int p0;
    public ni3 q0;
    public final ii3 r;
    public a r0;
    public final xbb s;
    public nw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final c23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public oi3(Context context, sl3 sl3Var, int i, int i2) {
        super(context);
        this.a = new dn0(1, this, k63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        hk3 hk3Var = (hk3) this;
        byte b = 0;
        ki3 ki3Var = new ki3(hk3Var, false);
        this.F = ki3Var;
        byte b2 = 1;
        ki3 ki3Var2 = new ki3(hk3Var, true);
        this.G = ki3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        ac1 ac1Var = new ac1(this);
        this.J = ac1Var;
        this.O = -1.0f;
        this.P = -1;
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = -1.0f;
        this.m0 = true;
        this.u0 = 1.0f;
        this.v0 = 0.95f;
        this.w0 = 0.9f;
        this.x0 = new c23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        qk4 qk4Var = new qk4(this);
        this.M0 = qk4Var;
        this.b = i2;
        this.f = i;
        this.f0 = sl3Var;
        this.t0 = pl.M(68.0f);
        this.s = ah7.s1(i).O1();
        ii3 ii3Var = new ii3(hk3Var, context, b);
        this.h = ii3Var;
        ii3Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        ii3Var.setClipToPadding(false);
        ii3Var.setClipChildren(false);
        ac1Var.h = new fi3(hk3Var, b);
        sc scVar = new sc(hk3Var, (byte) 27);
        ac1Var.l = true;
        ac1Var.j = scVar;
        ii3Var.j(new hq2(hk3Var, (byte) 6));
        zd3 zd3Var = new zd3();
        this.S = zd3Var;
        zd3Var.C = false;
        zd3Var.n(150L);
        zd3Var.m = false;
        ii3Var.setItemAnimator(zd3Var);
        w86 w86Var = new w86(0, false);
        this.T = w86Var;
        ii3Var.setLayoutManager(w86Var);
        ii3Var.setOnItemClickListener(new u(hk3Var, (byte) 20));
        ii3Var.setOnItemLongClickListener(new ev2(hk3Var, (byte) 22));
        ii3Var.setAdapter(ki3Var);
        addView(ii3Var, sye.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        vn vnVar = new vn(getContext(), true, true, false);
        this.U = vnVar;
        vnVar.setGravity(3);
        vnVar.setTextColor(getTextLogoColor());
        vnVar.setTypeface(pl.o());
        vnVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        vnVar.setTextSize(pl.M((pl.Q1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        vnVar.setImportantForAccessibility(1);
        vnVar.setFocusableInTouchMode(true);
        addView(vnVar, sye.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(qf6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, sye.c(22.0f, 90));
        cm cmVar = new cm(pl.M(26.0f), null);
        this.b0 = cmVar;
        cmVar.a = true;
        cmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(cmVar);
        addView(imageView2, sye.c(40.0f, 40));
        c6 c6Var = new c6(hk3Var, context, qk4Var);
        this.V = c6Var;
        addView(c6Var, sye.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        ii3 ii3Var2 = new ii3(hk3Var, getContext(), b2);
        this.r = ii3Var2;
        getContext();
        ii3Var2.setLayoutManager(new w86(0, false));
        ii3Var2.i(new cs1(b2));
        ji3 ji3Var = new ji3();
        this.d = ji3Var;
        ji3Var.C = false;
        ji3Var.m = false;
        ii3Var2.setItemAnimator(ji3Var);
        ii3Var2.setAdapter(ki3Var2);
        ii3Var2.setClipChildren(false);
        addView(ii3Var2, sye.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(wtb.A8) : f(wtb.P8);
    }

    private int getTextLogoColor() {
        return f(wtb.Xl);
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.O = 1.0f - pl.T1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                pl.e3(new di3(this, b));
            }
            int i2 = this.P;
            ii3 ii3Var = this.r;
            ii3 ii3Var2 = this.h;
            if (i2 == 0) {
                pl.e0(ii3Var2, new zm0((byte) 7));
                ii3Var.setVisibility(4);
                ii3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.N0) {
                    this.N0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.R;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((li3) arrayList2.get(i4)).c != ygc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((li3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ii3Var.setVisibility(4);
                    ii3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ii3Var.setVisibility(0);
                    ii3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    oi7 oi7Var = ah7.s1(i3).O1().K;
                    pl.r(oi7Var);
                    oi7Var.run();
                    nw0 nw0Var = this.s0;
                    if (nw0Var != null) {
                        nw0Var.a();
                        this.s0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        w86 w86Var = this.T;
        int M02 = w86Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        xbb xbbVar = this.s;
        if (M02 > size || ((M0 = w86Var.M0() + 9) < arrayList.size() && xbbVar.D(0, ((li3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!xbbVar.z) {
                    return;
                }
            } else if (!xbbVar.p) {
                return;
            }
            xbbVar.S(z);
        }
    }

    public final void d() {
        float a = yze.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        vn vnVar = this.U;
        if (vnVar != null) {
            vnVar.setAlpha(f3);
            vnVar.setVisibility(f3 > 0.0f ? 0 : 8);
        }
        ImageView imageView = this.W;
        if (imageView != null) {
            imageView.setAlpha(f4);
            imageView.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        ImageView imageView2 = this.a0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            imageView2.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.setAlpha(a);
            c6Var.setVisibility(a > 0.0f ? 0 : 8);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y5 && this.m0) {
            p(getVisibility() == 0, false);
            pl.e3(new di3(this, (byte) 2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03bf  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        float f;
        float f2;
        ii3 ii3Var;
        float f3;
        float f4;
        ii3 ii3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        ii3 ii3Var3;
        float M;
        float f8;
        float T1;
        float f9;
        float T12;
        int i2;
        float f10;
        float f11;
        float T13;
        float f12;
        float f13;
        int S;
        canvas.save();
        int i3 = this.M;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - pl.M(4.0f);
        float f14 = 0.0f;
        float T14 = pl.T1(0.0f, measuredHeight, this.d0);
        ii3 ii3Var4 = this.h;
        ii3Var4.setTranslationY(T14);
        ii3 ii3Var5 = this.r;
        ii3Var5.setTranslationY(T14);
        ii3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((ni3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < ii3Var4.getChildCount(); i7++) {
                ni3 ni3Var = (ni3) ii3Var4.getChildAt(i7);
                i = ni3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(ni3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = T14;
            ii3Var = ii3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < ii3Var5.getChildCount(); i9++) {
                float x = ((ni3) ii3Var5.getChildAt(i9)).getX() + ii3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                w86 w86Var = this.T;
                i = w86Var.H0();
                if (i == -1) {
                    i = w86Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            ii3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < ii3Var4.getChildCount()) {
                    View childAt = ii3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = T14;
                    } else {
                        f13 = T14;
                        if (((li3) this.y.get(S)).c != ygc.h(this.f).n) {
                            this.q0 = (ni3) childAt;
                            i10 = S;
                        }
                    }
                    i11++;
                    T14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = T14;
                this.p0 = i10;
            } else {
                f2 = T14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < ii3Var4.getChildCount()) {
                ni3 ni3Var2 = (ni3) ii3Var4.getChildAt(i12);
                ni3Var2.setClipInParent(false);
                lcb lcbVar = ni3Var2.P;
                int S2 = RecyclerView.S(ni3Var2);
                float f17 = this.O;
                if (S2 < i || S2 >= arrayList2.size() + i) {
                    f5 = measuredHeight;
                } else {
                    int i13 = S2 - i;
                    int i14 = i + 2;
                    float f18 = this.O;
                    if (i13 == i14) {
                        f5 = measuredHeight;
                        f17 = f18;
                    } else if (i13 == i + 1) {
                        f5 = measuredHeight;
                        f17 = (float) Math.pow(f18, 0.5d);
                    } else {
                        f5 = measuredHeight;
                        d = 0.25d;
                        f17 = (float) Math.pow(f18, 0.25d);
                        if (S2 < i) {
                            f17 = (float) Math.pow(this.O, d);
                        }
                        ni3Var2.d(f17, this.e0, this.o0, this.p0 != ni3Var2.b);
                        lcbVar.g = 0.0f;
                        RectF rectF = lcbVar.F;
                        lcbVar.h = 0.0f;
                        lcbVar.i = 0.0f;
                        lcbVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            ii3Var3 = ii3Var4;
                            lcbVar.k = false;
                        } else {
                            ni3 ni3Var3 = (ni3) ii3Var4.getChildAt(i12 - 1);
                            if (ni3Var3 != null) {
                                lcb lcbVar2 = ni3Var3.P;
                                float M2 = pl.M(48.0f);
                                float M3 = pl.M(26.33f);
                                z3 = z2;
                                float T15 = (pl.T1(M2, M3, ni3Var3.K) + pl.M(8.0f)) / f3;
                                float T16 = (pl.T1(M2, M3, ni3Var2.K) + pl.M(8.0f)) / f3;
                                float x2 = ni3Var3.getX() + lcbVar2.F.centerX();
                                float y = ni3Var3.getY() + lcbVar2.F.centerY();
                                float x3 = ni3Var2.getX() + rectF.centerX();
                                float y2 = ni3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < T15 + T16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    ii3Var3 = ii3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    lcbVar2.g = degrees2 - f21;
                                    lcbVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    lcbVar.i = f22;
                                    lcbVar.j = abs;
                                } else {
                                    f7 = f17;
                                    ii3Var3 = ii3Var4;
                                    lcbVar2.g = 0.0f;
                                    lcbVar2.h = 0.0f;
                                    lcbVar.i = 0.0f;
                                    lcbVar.j = 0.0f;
                                }
                                lcbVar2.k = false;
                                lcbVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                ii3Var3 = ii3Var4;
                            }
                        }
                        M = pl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (S2 > i) {
                            f8 = 0.0f;
                            T1 = 0.0f;
                        } else if (S2 == i + 1) {
                            T1 = pl.T1(pl.M(16.0f), 0.0f, this.O) + ((pl.M(16.0f) * f7) - pl.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            T1 = pl.T1(pl.M(32.0f), 0.0f, this.O) + (((pl.M(16.0f) * f7) + pl.M(16.0f)) - pl.O(0.5f));
                        }
                        float f24 = T1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = ni3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                T12 = pl.T1(f24 - ni3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            T12 = pl.T1(f24 - ni3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            T12 = pl.T1(0.0f, f24 - ni3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = yze.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            T13 = pl.T1(f9, f2 - f5, k63.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                T13 = pl.T1(f9, (f2 - f5) * 0.65f, k63.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (ni3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float T17 = pl.T1(i2 == 0 ? pl.T1(f25, f2 - f5, this.H0) : i2 == 1 ? pl.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        ni3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        ni3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        ni3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    ni3Var2.a = z4;
                                    ni3Var2.d = S2 == i;
                                    ni3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    ni3Var2.setTranslationX(T12);
                                    ni3Var2.setTranslationY(T17);
                                    if (z4) {
                                        arrayList.add(ni3Var2);
                                    }
                                } else if (ii3Var3.getItemAnimator() == null || !ii3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = ni3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            ni3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            ni3Var2.setAlpha(f23);
                                        } else {
                                            ni3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        ni3Var2.setAlpha(1.0f);
                                    }
                                    ni3Var2.setTranslationX(T12);
                                    ni3Var2.setTranslationY(T17);
                                }
                                if (ni3Var2.a) {
                                    float M4 = (pl.M(70.0f) / f3) + (ni3Var2.getMeasuredWidth() / f3) + ni3Var2.getX() + ii3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        ii3Var4 = ii3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                ii3Var4 = ii3Var3;
                            }
                        }
                        f11 = T13;
                        if (ni3Var2.b == this.p0) {
                        }
                        float T172 = pl.T1(i2 == 0 ? pl.T1(f25, f2 - f5, this.H0) : i2 == 1 ? pl.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (ni3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        ii3Var4 = ii3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                ni3Var2.d(f17, this.e0, this.o0, this.p0 != ni3Var2.b);
                lcbVar.g = 0.0f;
                RectF rectF2 = lcbVar.F;
                lcbVar.h = 0.0f;
                lcbVar.i = 0.0f;
                lcbVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                ii3Var3 = ii3Var4;
                lcbVar.k = false;
                M = pl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = T1 + this.t0;
                if (this.B0) {
                }
                float a2 = yze.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = T13;
                if (ni3Var2.b == this.p0) {
                }
                float T1722 = pl.T1(i2 == 0 ? pl.T1(f25, f2 - f5, this.H0) : i2 == 1 ? pl.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (ni3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                ii3Var4 = ii3Var3;
            }
            f4 = f16;
            ii3Var = ii3Var4;
        }
        if (this.K != null) {
            float W1 = pl.W1(k63.g.getInterpolation(this.O), 29, 74);
            ii3Var2 = ii3Var;
            z = false;
            if (ii3Var.getChildCount() > 0) {
                W1 += ii3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, W1);
        } else {
            ii3Var2 = ii3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - pl.M(6.0f);
        boolean z5 = (min == 0.0f || visibleItemsMeasuredWidthWithAlpha <= 0.0f) ? z : true;
        if (z5) {
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
            canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, getWidth() - visibleItemsMeasuredWidthWithAlpha, getHeight());
        } else {
            canvas2 = canvas;
        }
        if (min != 0.0f) {
            c6 c6Var = this.V;
            float totalVisibility = c6Var.getTotalVisibility() * (-pl.M(10.0f));
            vn vnVar = this.U;
            vnVar.setPivotX(0.0f);
            vnVar.setScaleX(pl.T1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            vnVar.setScaleY(pl.T1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((pl.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            vnVar.setTranslationY((((pl.M(14.0f) + M5) - ((vnVar.getMeasuredHeight() - vnVar.getTextHeight()) / f3)) + pl.M(f)) - (c6Var.getTotalVisibility() * pl.M(6.0f)));
            int M6 = pl.M(72.0f);
            float f26 = this.O;
            float T18 = pl.T1(pl.M(48.0f), pl.M(26.33f), f26) / f3;
            float h = zt2.h(T18, f3, pl.T1((M6 / f3) - T18, 0.0f, f26), -M6) + pl.M(12.0f) + f4;
            vnVar.setTranslationX(h);
            un drawable = vnVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (h - pl.M(12.0f));
            drawable.invalidateSelf();
            float translationX = vnVar.getTranslationX() + pl.M(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(pl.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (vnVar.getTranslationX() - pl.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(pl.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(vnVar.getTranslationX());
            c6Var.setTranslationY(M5 + pl.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i19 = this.P;
        if (i19 >= 0 && i19 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i20 = 0; i20 < arrayList.size(); i20++) {
                ni3 ni3Var4 = (ni3) arrayList.get(i20);
                canvas2.save();
                canvas2.translate(ni3Var4.getX() + ii3Var2.getX(), ni3Var4.getY() + ii3Var2.getY());
                ni3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = pl.M(16.0f);
            if (this.y0 == null) {
                this.y0 = new LinearGradient(0.0f, 0.0f, M7, 0.0f, new int[]{16711680, -65536}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.z0 = new Matrix();
                Paint paint = new Paint(1);
                this.A0 = paint;
                paint.setShader(this.y0);
                this.A0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            this.z0.reset();
            this.z0.postTranslate((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f);
            this.y0.setLocalMatrix(this.z0);
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + pl.M(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final ni3 e(long j) {
        ii3 ii3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < ii3Var.getChildCount(); i++) {
            View childAt = ii3Var.getChildAt(i);
            if (childAt instanceof ni3) {
                ni3 ni3Var = (ni3) childAt;
                if (ni3Var.F == j) {
                    return ni3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        sl3 sl3Var = this.f0;
        return (sl3Var == null || sl3Var.getResourceProvider() == null) ? wtb.w0(null, i, false) : sl3Var.getThemedColor(i);
    }

    public final boolean g() {
        int i = this.P;
        return i == 0 || i == 1;
    }

    public float getCollapsedProgress() {
        return this.O;
    }

    public float getOverScrollCoef() {
        return this.u0;
    }

    public gk5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(ygc.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, fcb.a(this.r), false);
        }
    }

    public final void i(ni3 ni3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || ni3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = ni3Var.G;
        xbb xbbVar = this.s;
        if (z2 && !xbbVar.I()) {
            if (ah7.s1(this.f).l5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (xbbVar.J(ni3Var.F) || xbbVar.L(ni3Var.F)) {
            TL_stories.PeerStories x = xbbVar.x(ni3Var.F);
            long j = ni3Var.F;
            nw0 nw0Var = this.s0;
            if (nw0Var != null) {
                nw0Var.a();
                this.s0 = null;
            }
            lg2 lg2Var = new lg2((Object) this, (Object) ni3Var, j, (byte) 20);
            if (z) {
                lg2Var.run();
                return;
            }
            nw0 n = ocb.n(x, lg2Var);
            ni3Var.e = n;
            this.s0 = n;
            if (n != null) {
                xbbVar.g0(ni3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        ni3 ni3Var;
        ky n;
        sl3 sl3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = ah7.s1(i).O1().n()) != null && n.a(i, 1)) {
            sl3Var.showDialog(new k86(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            ii3 ii3Var = this.h;
            if (i2 >= ii3Var.getChildCount()) {
                ni3Var = null;
                break;
            }
            ni3Var = (ni3) ii3Var.getChildAt(i2);
            if (j != 0) {
                if (ni3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (ni3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (ni3Var == null) {
            return;
        }
        if (j == 0) {
            ohb.D(sl3Var.getParentActivity(), i).R(jhb.c(ni3Var));
            return;
        }
        stb resourceProvider = sl3Var != null ? sl3Var.getResourceProvider() : null;
        qd qdVar = new qd(3, resourceProvider, getContext());
        qdVar.q(500L);
        ah7.s1(i).O1().j(j, new qac((Object) this, (Object) qdVar, j, (Object) ni3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((li3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            w86 w86Var = this.T;
            if (i < w86Var.H0()) {
                w86Var.g1(i, 0);
                return true;
            }
            if (i > w86Var.L0()) {
                w86Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        if (this.d0 != f) {
            this.d0 = f;
            b();
            final byte b = 0;
            final byte b2 = 1;
            boolean z2 = f > this.C0;
            if (z2 != this.B0) {
                this.B0 = z2;
                AnimatorSet animatorSet = this.L0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.L0.cancel();
                    this.L0 = null;
                }
                if (!z) {
                    this.e0 = z2 ? 1.0f : 0.0f;
                    b();
                    pl.e0(this.h, new zm0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ci3
                    public final /* synthetic */ oi3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        oi3 oi3Var = this.b;
                        switch (b4) {
                            case 0:
                                oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oi3Var.b();
                                break;
                            case 1:
                                oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oi3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(k63.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ci3
                    public final /* synthetic */ oi3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        oi3 oi3Var = this.b;
                        switch (b4) {
                            case 0:
                                oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oi3Var.b();
                                break;
                            case 1:
                                oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oi3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L0 = animatorSet2;
                animatorSet2.addListener(new y7((byte) 28, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D0);
                arrayList.add(this.G0);
                if (this.B0) {
                    this.L0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.E0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ci3
                        public final /* synthetic */ oi3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            oi3 oi3Var = this.b;
                            switch (b4) {
                                case 0:
                                    oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.b();
                                    break;
                                case 1:
                                    oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.v0);
                    this.K0 = overshootInterpolator;
                    this.E0.setInterpolator(overshootInterpolator);
                    this.E0.setDuration(750L);
                    arrayList.add(this.E0);
                } else {
                    this.I0 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.I0.setInterpolator(new OvershootInterpolator(this.w0));
                    this.I0.setDuration(350L);
                    final byte b4 = 3;
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ci3
                        public final /* synthetic */ oi3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            oi3 oi3Var = this.b;
                            switch (b42) {
                                case 0:
                                    oi3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.b();
                                    break;
                                case 1:
                                    oi3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    oi3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    oi3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    oi3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    arrayList.add(this.I0);
                }
                this.L0.playTogether(arrayList);
                this.L0.start();
            }
        }
    }

    public final boolean m() {
        long j = ygc.h(this.f).n;
        xbb xbbVar = this.s;
        if (xbbVar.K(j)) {
            return true;
        }
        return xbbVar.I() && xbbVar.g.size() <= 3;
    }

    public final void n() {
        gk5 gk5Var = this.K;
        if (gk5Var == null) {
            gk5 gk5Var2 = new gk5(getContext(), 1);
            gk5Var2.i(f(wtb.wj));
            gk5Var2.q(true);
            gk5Var2.L = Layout.Alignment.ALIGN_CENTER;
            gk5Var2.o(0.0f, 29.0f);
            this.K = gk5Var2;
            SpannableStringBuilder P2 = pl.P2(qf6.N0("StoriesPremiumHint2").replace('\n', ' '), wtb.xj, 0, new di3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) P2.getSpans(0, P2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                P2.setSpan(new zdc(pl.o()), P2.getSpanStart(clickableSpanArr[0]), P2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            gk5 gk5Var3 = this.K;
            gk5Var3.h = gk5.a(P2, gk5Var3.getTextPaint());
            this.K.u(P2);
            this.K.setPadding(pl.M(8.0f), pl.M(24.0f), pl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, sye.e(-1, es7.f2, 51));
            }
            gk5Var = this.K;
        }
        if (gk5Var != null) {
            if (gk5Var.W) {
                wx0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        z45 z45Var = ocb.b;
        byte b = 0;
        if (z45Var != null) {
            z45Var.d(wtb.w0(null, wtb.cl, false), wtb.w0(null, wtb.dl, false), 0, 0);
        }
        z45 z45Var2 = ocb.c;
        if (z45Var2 != null) {
            z45Var2.d(wtb.w0(null, wtb.el, false), wtb.w0(null, wtb.fl, false), 0, 0);
        }
        z45[] z45VarArr = ocb.a;
        z45 z45Var3 = z45VarArr[0];
        if (z45Var3 != null) {
            z45Var3.d(wtb.w0(null, wtb.al, false), wtb.w0(null, wtb.bl, false), 0, 0);
        }
        z45 z45Var4 = z45VarArr[1];
        if (z45Var4 != null) {
            z45Var4.d(wtb.w0(null, wtb.Yk, false), wtb.w0(null, wtb.Zk, false), 0, 0);
        }
        if (ocb.d != null) {
            int w0 = wtb.w0(null, wtb.ok, false);
            int w02 = wtb.w0(null, wtb.q7, false);
            ocb.d.d(mo2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        pl.e0(this.h, new ei3(textColor, b));
        pl.e0(this.r, new zm0((byte) 9));
        try {
            cm cmVar = this.b0;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(f(wtb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        es7.f(this.f).b(this, es7.y5);
        qk4 qk4Var = this.M0;
        qk4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) qk4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.f).n(this, es7.y5);
        qk4 qk4Var = this.M0;
        qk4Var.a = false;
        ((AnimatorSet) qk4Var.d).cancel();
        nw0 nw0Var = this.s0;
        if (nw0Var != null) {
            nw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(pl.M((pl.Q1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = pl.M(70.0f);
        pl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = pl.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            ii3 ii3Var = this.r;
            int x = (int) ii3Var.getX();
            int y = (int) ii3Var.getY();
            int x2 = (int) (ii3Var.getX() + M);
            int y2 = (int) (ii3Var.getY() + ii3Var.getHeight());
            ac1 ac1Var = this.J;
            ac1Var.getClass();
            RectF rectF = pl.P;
            rectF.set(x, y, x2, y2);
            ac1Var.i = false;
            ac1Var.c = 0;
            ac1Var.a(rectF);
            if (ac1Var.b(motionEvent)) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z3;
        if ((this.P == 1 || this.o0 != 0.0f) && !z2) {
            this.L = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.E;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        xbb xbbVar = this.s;
        if (i != 1) {
            arrayList4.add(new li3(ygc.h(i2).e()));
            arrayList = xbbVar.g;
        } else {
            arrayList = xbbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = vh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != ygc.h(i2).e()) {
                arrayList4.add(new li3(n));
            }
        }
        int size = arrayList4.size();
        if (!xbbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(xbbVar.C(i == 1), size));
        this.g0 = null;
        boolean H = xbbVar.H();
        vn vnVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (xbbVar.L(ygc.h(i2).e())) {
                String M0 = qf6.M0(2131743438, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        qgc qgcVar = new qgc();
                        spannableStringBuilder.setSpan(qgcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        qgcVar.a = vnVar;
                        qgcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) pl.M(50.0f)) ? null : qf6.M0(2131748044, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) pl.M(50.0f)) ? null : qf6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            vnVar.c(this.g0, z && !qf6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((li3) arrayList2.get(i4)).c != ygc.h(i2).n || m()) {
                arrayList6.add((li3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ii3 ii3Var = this.h;
        ii3 ii3Var2 = this.r;
        if (!z) {
            ii3Var.setItemAnimator(null);
            ii3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            ii3Var2.setItemAnimator(this.d);
            ii3Var.setItemAnimator(null);
        } else {
            ii3Var.setItemAnimator(this.S);
            ii3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    public void setActionBar(a aVar) {
        this.r0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.M != i) {
            this.M = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.t0 = f;
    }

    public void setOverscroll(float f) {
        this.o0 = f / pl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        gk5 gk5Var = this.K;
        if (gk5Var != null) {
            gk5Var.setTranslationY(f);
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
