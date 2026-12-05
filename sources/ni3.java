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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ni3 extends FrameLayout implements nt7, sa4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final ji3 F;
    public float F0;
    public final ji3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final ac1 J;
    public float J0;
    public ok5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final bl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final yd3 S;
    public final g96 T;
    public final vn U;
    public final c6 V;
    public final ImageView W;
    public final dn0 a;
    public final ImageView a0;
    public final int b;
    public final cm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ii3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final rl3 f0;
    public CharSequence g0;
    public final hi3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public li3 l0;
    public boolean m0;
    public z89 n;
    public boolean n0;
    public float o0;
    public int p0;
    public mi3 q0;
    public final hi3 r;
    public a r0;
    public final mdb s;
    public nw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final b23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public ni3(Context context, rl3 rl3Var, int i, int i2) {
        super(context);
        this.a = new dn0(1, this, j63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        gk3 gk3Var = (gk3) this;
        byte b = 0;
        ji3 ji3Var = new ji3(gk3Var, false);
        this.F = ji3Var;
        byte b2 = 1;
        ji3 ji3Var2 = new ji3(gk3Var, true);
        this.G = ji3Var2;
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
        this.x0 = new b23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        bl4 bl4Var = new bl4(this);
        this.M0 = bl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = rl3Var;
        this.t0 = pl.M(68.0f);
        this.s = kh7.s1(i).O1();
        hi3 hi3Var = new hi3(gk3Var, context, b);
        this.h = hi3Var;
        hi3Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        hi3Var.setClipToPadding(false);
        hi3Var.setClipChildren(false);
        ac1Var.h = new ei3(gk3Var, b);
        sc scVar = new sc(gk3Var, (byte) 27);
        ac1Var.l = true;
        ac1Var.j = scVar;
        hi3Var.j(new hq2(gk3Var, (byte) 6));
        yd3 yd3Var = new yd3();
        this.S = yd3Var;
        yd3Var.C = false;
        yd3Var.n(150L);
        yd3Var.m = false;
        hi3Var.setItemAnimator(yd3Var);
        g96 g96Var = new g96(0, false);
        this.T = g96Var;
        hi3Var.setLayoutManager(g96Var);
        hi3Var.setOnItemClickListener(new u(gk3Var, (byte) 20));
        hi3Var.setOnItemLongClickListener(new dv2(gk3Var, (byte) 22));
        hi3Var.setAdapter(ji3Var);
        addView(hi3Var, j0f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        vn vnVar = new vn(getContext(), true, true, false);
        this.U = vnVar;
        vnVar.setGravity(3);
        vnVar.setTextColor(getTextLogoColor());
        vnVar.setTypeface(pl.o());
        vnVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        vnVar.setTextSize(pl.M((pl.Q1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        vnVar.setImportantForAccessibility(1);
        vnVar.setFocusableInTouchMode(true);
        addView(vnVar, j0f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(ag6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, j0f.c(22.0f, 90));
        cm cmVar = new cm(pl.M(26.0f), null);
        this.b0 = cmVar;
        cmVar.a = true;
        cmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(cmVar);
        addView(imageView2, j0f.c(40.0f, 40));
        c6 c6Var = new c6(gk3Var, context, bl4Var);
        this.V = c6Var;
        addView(c6Var, j0f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        hi3 hi3Var2 = new hi3(gk3Var, getContext(), b2);
        this.r = hi3Var2;
        getContext();
        hi3Var2.setLayoutManager(new g96(0, false));
        hi3Var2.i(new bs1(b2));
        ii3 ii3Var = new ii3();
        this.d = ii3Var;
        ii3Var.C = false;
        ii3Var.m = false;
        hi3Var2.setItemAnimator(ii3Var);
        hi3Var2.setAdapter(ji3Var2);
        hi3Var2.setClipChildren(false);
        addView(hi3Var2, j0f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(lvb.A8) : f(lvb.P8);
    }

    private int getTextLogoColor() {
        return f(lvb.Xl);
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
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
                pl.e3(new ci3(this, b));
            }
            int i2 = this.P;
            hi3 hi3Var = this.r;
            hi3 hi3Var2 = this.h;
            if (i2 == 0) {
                pl.e0(hi3Var2, new zm0((byte) 7));
                hi3Var.setVisibility(4);
                hi3Var2.setVisibility(0);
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
                        if (((ki3) arrayList2.get(i4)).c != nic.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((ki3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    hi3Var.setVisibility(4);
                    hi3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    hi3Var.setVisibility(0);
                    hi3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    yi7 yi7Var = kh7.s1(i3).O1().K;
                    pl.r(yi7Var);
                    yi7Var.run();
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
        g96 g96Var = this.T;
        int M02 = g96Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        mdb mdbVar = this.s;
        if (M02 > size || ((M0 = g96Var.M0() + 9) < arrayList.size() && mdbVar.D(0, ((ki3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!mdbVar.z) {
                    return;
                }
            } else if (!mdbVar.p) {
                return;
            }
            mdbVar.S(z);
        }
    }

    public final void d() {
        float a = p1f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.A5 && this.m0) {
            p(getVisibility() == 0, false);
            pl.e3(new ci3(this, (byte) 2));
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
        hi3 hi3Var;
        float f3;
        float f4;
        hi3 hi3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        hi3 hi3Var3;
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
        hi3 hi3Var4 = this.h;
        hi3Var4.setTranslationY(T14);
        hi3 hi3Var5 = this.r;
        hi3Var5.setTranslationY(T14);
        hi3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((mi3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < hi3Var4.getChildCount(); i7++) {
                mi3 mi3Var = (mi3) hi3Var4.getChildAt(i7);
                i = mi3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(mi3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = T14;
            hi3Var = hi3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < hi3Var5.getChildCount(); i9++) {
                float x = ((mi3) hi3Var5.getChildAt(i9)).getX() + hi3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                g96 g96Var = this.T;
                i = g96Var.H0();
                if (i == -1) {
                    i = g96Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            hi3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < hi3Var4.getChildCount()) {
                    View childAt = hi3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = T14;
                    } else {
                        f13 = T14;
                        if (((ki3) this.y.get(S)).c != nic.h(this.f).n) {
                            this.q0 = (mi3) childAt;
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
            while (i12 < hi3Var4.getChildCount()) {
                mi3 mi3Var2 = (mi3) hi3Var4.getChildAt(i12);
                mi3Var2.setClipInParent(false);
                aeb aebVar = mi3Var2.P;
                int S2 = RecyclerView.S(mi3Var2);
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
                        mi3Var2.d(f17, this.e0, this.o0, this.p0 != mi3Var2.b);
                        aebVar.g = 0.0f;
                        RectF rectF = aebVar.F;
                        aebVar.h = 0.0f;
                        aebVar.i = 0.0f;
                        aebVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            hi3Var3 = hi3Var4;
                            aebVar.k = false;
                        } else {
                            mi3 mi3Var3 = (mi3) hi3Var4.getChildAt(i12 - 1);
                            if (mi3Var3 != null) {
                                aeb aebVar2 = mi3Var3.P;
                                float M2 = pl.M(48.0f);
                                float M3 = pl.M(26.33f);
                                z3 = z2;
                                float T15 = (pl.T1(M2, M3, mi3Var3.K) + pl.M(8.0f)) / f3;
                                float T16 = (pl.T1(M2, M3, mi3Var2.K) + pl.M(8.0f)) / f3;
                                float x2 = mi3Var3.getX() + aebVar2.F.centerX();
                                float y = mi3Var3.getY() + aebVar2.F.centerY();
                                float x3 = mi3Var2.getX() + rectF.centerX();
                                float y2 = mi3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < T15 + T16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    hi3Var3 = hi3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    aebVar2.g = degrees2 - f21;
                                    aebVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    aebVar.i = f22;
                                    aebVar.j = abs;
                                } else {
                                    f7 = f17;
                                    hi3Var3 = hi3Var4;
                                    aebVar2.g = 0.0f;
                                    aebVar2.h = 0.0f;
                                    aebVar.i = 0.0f;
                                    aebVar.j = 0.0f;
                                }
                                aebVar2.k = false;
                                aebVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                hi3Var3 = hi3Var4;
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
                                int i15 = mi3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                T12 = pl.T1(f24 - mi3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            T12 = pl.T1(f24 - mi3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            T12 = pl.T1(0.0f, f24 - mi3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = p1f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            T13 = pl.T1(f9, f2 - f5, j63.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                T13 = pl.T1(f9, (f2 - f5) * 0.65f, j63.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (mi3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float T17 = pl.T1(i2 == 0 ? pl.T1(f25, f2 - f5, this.H0) : i2 == 1 ? pl.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        mi3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        mi3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        mi3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    mi3Var2.a = z4;
                                    mi3Var2.d = S2 == i;
                                    mi3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    mi3Var2.setTranslationX(T12);
                                    mi3Var2.setTranslationY(T17);
                                    if (z4) {
                                        arrayList.add(mi3Var2);
                                    }
                                } else if (hi3Var3.getItemAnimator() == null || !hi3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = mi3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            mi3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            mi3Var2.setAlpha(f23);
                                        } else {
                                            mi3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        mi3Var2.setAlpha(1.0f);
                                    }
                                    mi3Var2.setTranslationX(T12);
                                    mi3Var2.setTranslationY(T17);
                                }
                                if (mi3Var2.a) {
                                    float M4 = (pl.M(70.0f) / f3) + (mi3Var2.getMeasuredWidth() / f3) + mi3Var2.getX() + hi3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        hi3Var4 = hi3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                hi3Var4 = hi3Var3;
                            }
                        }
                        f11 = T13;
                        if (mi3Var2.b == this.p0) {
                        }
                        float T172 = pl.T1(i2 == 0 ? pl.T1(f25, f2 - f5, this.H0) : i2 == 1 ? pl.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (mi3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        hi3Var4 = hi3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                mi3Var2.d(f17, this.e0, this.o0, this.p0 != mi3Var2.b);
                aebVar.g = 0.0f;
                RectF rectF2 = aebVar.F;
                aebVar.h = 0.0f;
                aebVar.i = 0.0f;
                aebVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                hi3Var3 = hi3Var4;
                aebVar.k = false;
                M = pl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = T1 + this.t0;
                if (this.B0) {
                }
                float a2 = p1f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = T13;
                if (mi3Var2.b == this.p0) {
                }
                float T1722 = pl.T1(i2 == 0 ? pl.T1(f25, f2 - f5, this.H0) : i2 == 1 ? pl.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (mi3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                hi3Var4 = hi3Var3;
            }
            f4 = f16;
            hi3Var = hi3Var4;
        }
        if (this.K != null) {
            float W1 = pl.W1(j63.g.getInterpolation(this.O), 29, 74);
            hi3Var2 = hi3Var;
            z = false;
            if (hi3Var.getChildCount() > 0) {
                W1 += hi3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, W1);
        } else {
            hi3Var2 = hi3Var;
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
                mi3 mi3Var4 = (mi3) arrayList.get(i20);
                canvas2.save();
                canvas2.translate(mi3Var4.getX() + hi3Var2.getX(), mi3Var4.getY() + hi3Var2.getY());
                mi3Var4.draw(canvas2);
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

    public final mi3 e(long j) {
        hi3 hi3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < hi3Var.getChildCount(); i++) {
            View childAt = hi3Var.getChildAt(i);
            if (childAt instanceof mi3) {
                mi3 mi3Var = (mi3) childAt;
                if (mi3Var.F == j) {
                    return mi3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        rl3 rl3Var = this.f0;
        return (rl3Var == null || rl3Var.getResourceProvider() == null) ? lvb.w0(null, i, false) : rl3Var.getThemedColor(i);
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

    public ok5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(nic.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, udb.a(this.r), false);
        }
    }

    public final void i(mi3 mi3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || mi3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = mi3Var.G;
        mdb mdbVar = this.s;
        if (z2 && !mdbVar.I()) {
            if (kh7.s1(this.f).l5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (mdbVar.J(mi3Var.F) || mdbVar.L(mi3Var.F)) {
            TL_stories.PeerStories x = mdbVar.x(mi3Var.F);
            long j = mi3Var.F;
            nw0 nw0Var = this.s0;
            if (nw0Var != null) {
                nw0Var.a();
                this.s0 = null;
            }
            kg2 kg2Var = new kg2((Object) this, (Object) mi3Var, j, (byte) 20);
            if (z) {
                kg2Var.run();
                return;
            }
            nw0 n = deb.n(x, kg2Var);
            mi3Var.e = n;
            this.s0 = n;
            if (n != null) {
                mdbVar.g0(mi3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        mi3 mi3Var;
        ky n;
        rl3 rl3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = kh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            rl3Var.showDialog(new u86(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            hi3 hi3Var = this.h;
            if (i2 >= hi3Var.getChildCount()) {
                mi3Var = null;
                break;
            }
            mi3Var = (mi3) hi3Var.getChildAt(i2);
            if (j != 0) {
                if (mi3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (mi3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (mi3Var == null) {
            return;
        }
        if (j == 0) {
            bjb.D(rl3Var.getParentActivity(), i).R(wib.c(mi3Var));
            return;
        }
        hvb resourceProvider = rl3Var != null ? rl3Var.getResourceProvider() : null;
        qd qdVar = new qd(3, resourceProvider, getContext());
        qdVar.q(500L);
        kh7.s1(i).O1().j(j, new dcc((Object) this, (Object) qdVar, j, (Object) mi3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((ki3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            g96 g96Var = this.T;
            if (i < g96Var.H0()) {
                g96Var.g1(i, 0);
                return true;
            }
            if (i > g96Var.L0()) {
                g96Var.h1(i, 0, true);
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
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bi3
                    public final /* synthetic */ ni3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        ni3 ni3Var = this.b;
                        switch (b4) {
                            case 0:
                                ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ni3Var.b();
                                break;
                            case 1:
                                ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ni3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(j63.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bi3
                    public final /* synthetic */ ni3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        ni3 ni3Var = this.b;
                        switch (b4) {
                            case 0:
                                ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ni3Var.b();
                                break;
                            case 1:
                                ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ni3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L0 = animatorSet2;
                animatorSet2.addListener(new z7((byte) 28, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D0);
                arrayList.add(this.G0);
                if (this.B0) {
                    this.L0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.E0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bi3
                        public final /* synthetic */ ni3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            ni3 ni3Var = this.b;
                            switch (b4) {
                                case 0:
                                    ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.b();
                                    break;
                                case 1:
                                    ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.invalidate();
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: bi3
                        public final /* synthetic */ ni3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            ni3 ni3Var = this.b;
                            switch (b42) {
                                case 0:
                                    ni3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.b();
                                    break;
                                case 1:
                                    ni3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ni3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ni3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ni3Var.invalidate();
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
        long j = nic.h(this.f).n;
        mdb mdbVar = this.s;
        if (mdbVar.K(j)) {
            return true;
        }
        return mdbVar.I() && mdbVar.g.size() <= 3;
    }

    public final void n() {
        ok5 ok5Var = this.K;
        if (ok5Var == null) {
            ok5 ok5Var2 = new ok5(getContext(), 1);
            ok5Var2.i(f(lvb.wj));
            ok5Var2.q(true);
            ok5Var2.L = Layout.Alignment.ALIGN_CENTER;
            ok5Var2.o(0.0f, 29.0f);
            this.K = ok5Var2;
            SpannableStringBuilder P2 = pl.P2(ag6.N0("StoriesPremiumHint2").replace('\n', ' '), lvb.xj, 0, new ci3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) P2.getSpans(0, P2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                P2.setSpan(new ofc(pl.o()), P2.getSpanStart(clickableSpanArr[0]), P2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ok5 ok5Var3 = this.K;
            ok5Var3.h = ok5.a(P2, ok5Var3.getTextPaint());
            this.K.u(P2);
            this.K.setPadding(pl.M(8.0f), pl.M(24.0f), pl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, j0f.e(-1, rt7.f2, 51));
            }
            ok5Var = this.K;
        }
        if (ok5Var != null) {
            if (ok5Var.W) {
                wx0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        h55 h55Var = deb.b;
        byte b = 0;
        if (h55Var != null) {
            h55Var.d(lvb.w0(null, lvb.cl, false), lvb.w0(null, lvb.dl, false), 0, 0);
        }
        h55 h55Var2 = deb.c;
        if (h55Var2 != null) {
            h55Var2.d(lvb.w0(null, lvb.el, false), lvb.w0(null, lvb.fl, false), 0, 0);
        }
        h55[] h55VarArr = deb.a;
        h55 h55Var3 = h55VarArr[0];
        if (h55Var3 != null) {
            h55Var3.d(lvb.w0(null, lvb.al, false), lvb.w0(null, lvb.bl, false), 0, 0);
        }
        h55 h55Var4 = h55VarArr[1];
        if (h55Var4 != null) {
            h55Var4.d(lvb.w0(null, lvb.Yk, false), lvb.w0(null, lvb.Zk, false), 0, 0);
        }
        if (deb.d != null) {
            int w0 = lvb.w0(null, lvb.ok, false);
            int w02 = lvb.w0(null, lvb.q7, false);
            deb.d.d(mo2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        pl.e0(this.h, new di3(textColor, b));
        pl.e0(this.r, new zm0((byte) 9));
        try {
            cm cmVar = this.b0;
            if (cmVar != null) {
                cmVar.k(Integer.valueOf(f(lvb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        rt7.f(this.f).b(this, rt7.A5);
        bl4 bl4Var = this.M0;
        bl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) bl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.f).n(this, rt7.A5);
        bl4 bl4Var = this.M0;
        bl4Var.a = false;
        ((AnimatorSet) bl4Var.d).cancel();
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
            hi3 hi3Var = this.r;
            int x = (int) hi3Var.getX();
            int y = (int) hi3Var.getY();
            int x2 = (int) (hi3Var.getX() + M);
            int y2 = (int) (hi3Var.getY() + hi3Var.getHeight());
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
        mdb mdbVar = this.s;
        if (i != 1) {
            arrayList4.add(new ki3(nic.h(i2).e()));
            arrayList = mdbVar.g;
        } else {
            arrayList = mdbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = uh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != nic.h(i2).e()) {
                arrayList4.add(new ki3(n));
            }
        }
        int size = arrayList4.size();
        if (!mdbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(mdbVar.C(i == 1), size));
        this.g0 = null;
        boolean H = mdbVar.H();
        vn vnVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (mdbVar.L(nic.h(i2).e())) {
                String M0 = ag6.M0(2131743396, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        fic ficVar = new fic();
                        spannableStringBuilder.setSpan(ficVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        ficVar.a = vnVar;
                        ficVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) pl.M(50.0f)) ? null : ag6.M0(2131748044, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) pl.M(50.0f)) ? null : ag6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            vnVar.c(this.g0, z && !ag6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((ki3) arrayList2.get(i4)).c != nic.h(i2).n || m()) {
                arrayList6.add((ki3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        hi3 hi3Var = this.h;
        hi3 hi3Var2 = this.r;
        if (!z) {
            hi3Var.setItemAnimator(null);
            hi3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            hi3Var2.setItemAnimator(this.d);
            hi3Var.setItemAnimator(null);
        } else {
            hi3Var.setItemAnimator(this.S);
            hi3Var2.setItemAnimator(null);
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
        ok5 ok5Var = this.K;
        if (ok5Var != null) {
            ok5Var.setTranslationY(f);
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
