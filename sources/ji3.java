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
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ji3 extends FrameLayout implements ss7, ka4 {
    public final m03 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final fi3 I;
    public float I0;
    public final fi3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final bc1 M;
    public float M0;
    public wj5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final gk4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final ad3 V;
    public final l86 W;
    public final zn0 a;
    public final xo a0;
    public final int b;
    public final d6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final ei3 d;
    public final ImageView d0;
    public int e;
    public final cn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final ci3 h;
    public float h0;
    public final jl3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public f79 n;
    public ValueAnimator n0;
    public hi3 o0;
    public boolean p0;
    public boolean q0;
    public final ci3 r;
    public float r0;
    public final t8b s;
    public int s0;
    public ii3 t0;
    public a u0;
    public uw0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public ji3(Context context, jl3 jl3Var, int i, int i2) {
        super(context);
        this.a = new zn0(1, this, t43.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        bk3 bk3Var = (bk3) this;
        byte b = 0;
        fi3 fi3Var = new fi3(bk3Var, false);
        this.I = fi3Var;
        byte b2 = 1;
        fi3 fi3Var2 = new fi3(bk3Var, true);
        this.J = fi3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        bc1 bc1Var = new bc1(this);
        this.M = bc1Var;
        this.R = -1.0f;
        this.S = -1;
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.f0 = new ArrayList();
        this.g0 = -1.0f;
        this.p0 = true;
        this.x0 = 1.0f;
        this.y0 = 0.95f;
        this.z0 = 0.9f;
        this.A0 = new m03((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        gk4 gk4Var = new gk4(this);
        this.P0 = gk4Var;
        this.b = i2;
        this.f = i;
        this.i0 = jl3Var;
        this.w0 = pm.M(68.0f);
        this.s = gg7.w1(i).S1();
        ci3 ci3Var = new ci3(bk3Var, context, b);
        this.h = ci3Var;
        ci3Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        ci3Var.setClipToPadding(false);
        ci3Var.setClipChildren(false);
        bc1Var.h = new zh3(bk3Var, b);
        ud udVar = new ud(bk3Var, (byte) 26);
        bc1Var.l = true;
        bc1Var.j = udVar;
        ci3Var.l(new qo2(bk3Var, (byte) 7));
        ad3 ad3Var = new ad3();
        this.V = ad3Var;
        ad3Var.C = false;
        ad3Var.n(150L);
        ad3Var.m = false;
        ci3Var.setItemAnimator(ad3Var);
        l86 l86Var = new l86(0, false);
        this.W = l86Var;
        ci3Var.setLayoutManager(l86Var);
        ci3Var.setOnItemClickListener(new t(bk3Var, (byte) 21));
        ci3Var.setOnItemLongClickListener(new mm2(bk3Var, (byte) 23));
        ci3Var.setAdapter(fi3Var);
        addView(ci3Var, g2i.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        xo xoVar = new xo(getContext(), true, true, false);
        this.a0 = xoVar;
        xoVar.setGravity(3);
        xoVar.setTextColor(getTextLogoColor());
        xoVar.setTypeface(pm.o());
        xoVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        xoVar.setTextSize(pm.M((pm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        xoVar.setImportantForAccessibility(1);
        xoVar.setFocusableInTouchMode(true);
        addView(xoVar, g2i.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(rf6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, g2i.c(22.0f, 90));
        cn cnVar = new cn(pm.M(26.0f), null);
        this.e0 = cnVar;
        cnVar.a = true;
        cnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(cnVar);
        addView(imageView2, g2i.c(40.0f, 40));
        d6 d6Var = new d6(bk3Var, context, gk4Var);
        this.b0 = d6Var;
        addView(d6Var, g2i.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        ci3 ci3Var2 = new ci3(bk3Var, getContext(), b2);
        this.r = ci3Var2;
        getContext();
        ci3Var2.setLayoutManager(new l86(0, false));
        ci3Var2.i(new di3(b));
        ei3 ei3Var = new ei3();
        this.d = ei3Var;
        ei3Var.C = false;
        ei3Var.m = false;
        ci3Var2.setItemAnimator(ei3Var);
        ci3Var2.setAdapter(fi3Var2);
        ci3Var2.setClipChildren(false);
        addView(ci3Var2, g2i.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(ave.u8) : f(ave.J8);
    }

    private int getTextLogoColor() {
        return f(ave.Pl);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.R = 1.0f - pm.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                pm.h3(new xh3(this, b));
            }
            int i2 = this.S;
            ci3 ci3Var = this.r;
            ci3 ci3Var2 = this.h;
            if (i2 == 0) {
                pm.e0(ci3Var2, new un0((byte) 7));
                ci3Var.setVisibility(4);
                ci3Var2.setVisibility(0);
                if (System.currentTimeMillis() >= this.Q0) {
                    this.Q0 = System.currentTimeMillis() + 60000;
                }
            } else {
                int i3 = this.f;
                if (i2 == 1) {
                    ArrayList arrayList = this.U;
                    arrayList.clear();
                    int i4 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.y;
                        if (i4 >= arrayList2.size()) {
                            break;
                        }
                        if (((gi3) arrayList2.get(i4)).c != zhf.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((gi3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ci3Var.setVisibility(4);
                    ci3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ci3Var.setVisibility(0);
                    ci3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    uh7 uh7Var = gg7.w1(i3).S1().K;
                    pm.r(uh7Var);
                    uh7Var.run();
                    uw0 uw0Var = this.v0;
                    if (uw0Var != null) {
                        uw0Var.a();
                        this.v0 = null;
                    }
                }
            }
            invalidate();
        }
        invalidate();
    }

    public final void c() {
        int M0;
        l86 l86Var = this.W;
        int M02 = l86Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        t8b t8bVar = this.s;
        if (M02 > size || ((M0 = l86Var.M0() + 9) < arrayList.size() && t8bVar.D(0, ((gi3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!t8bVar.z) {
                    return;
                }
            } else if (!t8bVar.p) {
                return;
            }
            t8bVar.S(z);
        }
    }

    public final void d() {
        float a = o3i.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        xo xoVar = this.a0;
        if (xoVar != null) {
            xoVar.setAlpha(f3);
            xoVar.setVisibility(f3 > 0.0f ? 0 : 8);
        }
        ImageView imageView = this.c0;
        if (imageView != null) {
            imageView.setAlpha(f4);
            imageView.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        ImageView imageView2 = this.d0;
        if (imageView2 != null) {
            imageView2.setAlpha(f4);
            imageView2.setVisibility(f4 > 0.0f ? 0 : 8);
        }
        d6 d6Var = this.b0;
        if (d6Var != null) {
            d6Var.setAlpha(a);
            d6Var.setVisibility(a > 0.0f ? 0 : 8);
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.E5 && this.p0) {
            p(getVisibility() == 0, false);
            pm.h3(new xh3(this, (byte) 2));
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
        ci3 ci3Var;
        float f3;
        float f4;
        ci3 ci3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        ci3 ci3Var3;
        float M;
        float f8;
        float V1;
        float f9;
        float V12;
        int i2;
        float f10;
        float f11;
        float V13;
        float f12;
        float f13;
        int U;
        canvas.save();
        int i3 = this.P;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - pm.M(4.0f);
        float f14 = 0.0f;
        float V14 = pm.V1(0.0f, measuredHeight, this.g0);
        ci3 ci3Var4 = this.h;
        ci3Var4.setTranslationY(V14);
        ci3 ci3Var5 = this.r;
        ci3Var5.setTranslationY(V14);
        ci3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((ii3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < ci3Var4.getChildCount(); i7++) {
                ii3 ii3Var = (ii3) ci3Var4.getChildAt(i7);
                i = ii3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(ii3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            ci3Var = ci3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < ci3Var5.getChildCount(); i9++) {
                float x = ((ii3) ci3Var5.getChildAt(i9)).getX() + ci3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                l86 l86Var = this.W;
                i = l86Var.H0();
                if (i == -1) {
                    i = l86Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            ci3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < ci3Var4.getChildCount()) {
                    View childAt = ci3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((gi3) this.y.get(U)).c != zhf.h(this.f).n) {
                            this.t0 = (ii3) childAt;
                            i10 = U;
                        }
                    }
                    i11++;
                    V14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = V14;
                this.s0 = i10;
            } else {
                f2 = V14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < ci3Var4.getChildCount()) {
                ii3 ii3Var2 = (ii3) ci3Var4.getChildAt(i12);
                ii3Var2.setClipInParent(false);
                f9b f9bVar = ii3Var2.S;
                int U2 = RecyclerView.U(ii3Var2);
                float f17 = this.R;
                if (U2 < i || U2 >= arrayList2.size() + i) {
                    f5 = measuredHeight;
                } else {
                    int i13 = U2 - i;
                    int i14 = i + 2;
                    float f18 = this.R;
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
                        if (U2 < i) {
                            f17 = (float) Math.pow(this.R, d);
                        }
                        ii3Var2.d(f17, this.h0, this.r0, this.s0 != ii3Var2.b);
                        f9bVar.g = 0.0f;
                        RectF rectF = f9bVar.F;
                        f9bVar.h = 0.0f;
                        f9bVar.i = 0.0f;
                        f9bVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            ci3Var3 = ci3Var4;
                            f9bVar.k = false;
                        } else {
                            ii3 ii3Var3 = (ii3) ci3Var4.getChildAt(i12 - 1);
                            if (ii3Var3 != null) {
                                f9b f9bVar2 = ii3Var3.S;
                                float M2 = pm.M(48.0f);
                                float M3 = pm.M(26.33f);
                                z3 = z2;
                                float V15 = (pm.V1(M2, M3, ii3Var3.N) + pm.M(8.0f)) / f3;
                                float V16 = (pm.V1(M2, M3, ii3Var2.N) + pm.M(8.0f)) / f3;
                                float x2 = ii3Var3.getX() + f9bVar2.F.centerX();
                                float y = ii3Var3.getY() + f9bVar2.F.centerY();
                                float x3 = ii3Var2.getX() + rectF.centerX();
                                float y2 = ii3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    ci3Var3 = ci3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    f9bVar2.g = degrees2 - f21;
                                    f9bVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    f9bVar.i = f22;
                                    f9bVar.j = abs;
                                } else {
                                    f7 = f17;
                                    ci3Var3 = ci3Var4;
                                    f9bVar2.g = 0.0f;
                                    f9bVar2.h = 0.0f;
                                    f9bVar.i = 0.0f;
                                    f9bVar.j = 0.0f;
                                }
                                f9bVar2.k = false;
                                f9bVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                ci3Var3 = ci3Var4;
                            }
                        }
                        M = pm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (U2 > i) {
                            f8 = 0.0f;
                            V1 = 0.0f;
                        } else if (U2 == i + 1) {
                            V1 = pm.V1(pm.M(16.0f), 0.0f, this.R) + ((pm.M(16.0f) * f7) - pm.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            V1 = pm.V1(pm.M(32.0f), 0.0f, this.R) + (((pm.M(16.0f) * f7) + pm.M(16.0f)) - pm.O(0.5f));
                        }
                        float f24 = V1 + this.w0;
                        if (this.E0) {
                            if (this.r0 > f8) {
                                int i15 = ii3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = pm.V1(f24 - ii3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = pm.V1(f24 - ii3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = pm.V1(0.0f, f24 - ii3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = o3i.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = pm.V1(f9, f2 - f5, t43.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = pm.V1(f9, (f2 - f5) * 0.65f, t43.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (ii3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = pm.V1(i2 == 0 ? pm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? pm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        ii3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        ii3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        ii3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    ii3Var2.a = z4;
                                    ii3Var2.d = U2 == i;
                                    ii3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    ii3Var2.setTranslationX(V12);
                                    ii3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(ii3Var2);
                                    }
                                } else if (ci3Var3.getItemAnimator() == null || !ci3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = ii3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            ii3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            ii3Var2.setAlpha(f23);
                                        } else {
                                            ii3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        ii3Var2.setAlpha(1.0f);
                                    }
                                    ii3Var2.setTranslationX(V12);
                                    ii3Var2.setTranslationY(V17);
                                }
                                if (ii3Var2.a) {
                                    float M4 = (pm.M(70.0f) / f3) + (ii3Var2.getMeasuredWidth() / f3) + ii3Var2.getX() + ci3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        ci3Var4 = ci3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                ci3Var4 = ci3Var3;
                            }
                        }
                        f11 = V13;
                        if (ii3Var2.b == this.s0) {
                        }
                        float V172 = pm.V1(i2 == 0 ? pm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? pm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (ii3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        ci3Var4 = ci3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                ii3Var2.d(f17, this.h0, this.r0, this.s0 != ii3Var2.b);
                f9bVar.g = 0.0f;
                RectF rectF2 = f9bVar.F;
                f9bVar.h = 0.0f;
                f9bVar.i = 0.0f;
                f9bVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                ci3Var3 = ci3Var4;
                f9bVar.k = false;
                M = pm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.w0;
                if (this.E0) {
                }
                float a2 = o3i.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (ii3Var2.b == this.s0) {
                }
                float V1722 = pm.V1(i2 == 0 ? pm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? pm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (ii3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                ci3Var4 = ci3Var3;
            }
            f4 = f16;
            ci3Var = ci3Var4;
        }
        if (this.N != null) {
            float Y1 = pm.Y1(t43.g.getInterpolation(this.R), 29, 74);
            ci3Var2 = ci3Var;
            z = false;
            if (ci3Var.getChildCount() > 0) {
                Y1 += ci3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, Y1);
        } else {
            ci3Var2 = ci3Var;
            z = false;
        }
        float min = Math.min(this.R, this.h0);
        float visibleItemsMeasuredWidthWithAlpha = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) - pm.M(6.0f);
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
            d6 d6Var = this.b0;
            float totalVisibility = d6Var.getTotalVisibility() * (-pm.M(10.0f));
            xo xoVar = this.a0;
            xoVar.setPivotX(0.0f);
            xoVar.setScaleX(pm.V1(1.0f, 0.95f, d6Var.getTotalVisibility()));
            xoVar.setScaleY(pm.V1(1.0f, 0.95f, d6Var.getTotalVisibility()));
            float M5 = f2 - ((pm.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            xoVar.setTranslationY((((pm.M(14.0f) + M5) - ((xoVar.getMeasuredHeight() - xoVar.getTextHeight()) / f3)) + pm.M(f)) - (d6Var.getTotalVisibility() * pm.M(6.0f)));
            int M6 = pm.M(72.0f);
            float f26 = this.R;
            float V18 = pm.V1(pm.M(48.0f), pm.M(26.33f), f26) / f3;
            float i19 = os2.i(V18, f3, pm.V1((M6 / f3) - V18, 0.0f, f26), -M6) + pm.M(12.0f) + f4;
            xoVar.setTranslationX(i19);
            wo drawable = xoVar.getDrawable();
            drawable.O = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - pm.M(12.0f));
            drawable.invalidateSelf();
            float translationX = xoVar.getTranslationX() + pm.M(1.0f);
            ImageView imageView = this.c0;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(pm.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (xoVar.getTranslationX() - pm.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.d0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(pm.M(11.333f) + M5 + totalVisibility);
            d6Var.setTranslationX(xoVar.getTranslationX());
            d6Var.setTranslationY(M5 + pm.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.S;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.A0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                ii3 ii3Var4 = (ii3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(ii3Var4.getX() + ci3Var2.getX(), ii3Var4.getY() + ci3Var2.getY());
                ii3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = pm.M(16.0f);
            if (this.B0 == null) {
                this.B0 = new LinearGradient(0.0f, 0.0f, M7, 0.0f, new int[]{16711680, -65536}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.C0 = new Matrix();
                Paint paint = new Paint(1);
                this.D0 = paint;
                paint.setShader(this.B0);
                this.D0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            this.C0.reset();
            this.C0.postTranslate((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f);
            this.B0.setLocalMatrix(this.C0);
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + pm.M(1.0f), getHeight(), this.D0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final ii3 e(long j) {
        ci3 ci3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < ci3Var.getChildCount(); i++) {
            View childAt = ci3Var.getChildAt(i);
            if (childAt instanceof ii3) {
                ii3 ii3Var = (ii3) childAt;
                if (ii3Var.I == j) {
                    return ii3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        jl3 jl3Var = this.i0;
        return (jl3Var == null || jl3Var.getResourceProvider() == null) ? ave.v0(null, i, false) : jl3Var.getThemedColor(i);
    }

    public final boolean g() {
        int i = this.S;
        return i == 0 || i == 1;
    }

    public float getCollapsedProgress() {
        return this.R;
    }

    public float getOverScrollCoef() {
        return this.x0;
    }

    public wj5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(zhf.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, b9b.a(this.r), false);
        }
    }

    public final void i(ii3 ii3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || ii3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = ii3Var.J;
        t8b t8bVar = this.s;
        if (z2 && !t8bVar.I()) {
            if (gg7.w1(this.f).p5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (t8bVar.J(ii3Var.I) || t8bVar.L(ii3Var.I)) {
            qnc x = t8bVar.x(ii3Var.I);
            long j = ii3Var.I;
            uw0 uw0Var = this.v0;
            if (uw0Var != null) {
                uw0Var.a();
                this.v0 = null;
            }
            bf2 bf2Var = new bf2((Object) this, (Object) ii3Var, j, (byte) 21);
            if (z) {
                bf2Var.run();
                return;
            }
            uw0 n = h9b.n(x, bf2Var);
            ii3Var.e = n;
            this.v0 = n;
            if (n != null) {
                t8bVar.g0(ii3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        ii3 ii3Var;
        ez n;
        jl3 jl3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = gg7.w1(i).S1().n()) != null && n.a(i, 1)) {
            jl3Var.showDialog(new z76(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            ci3 ci3Var = this.h;
            if (i2 >= ci3Var.getChildCount()) {
                ii3Var = null;
                break;
            }
            ii3Var = (ii3) ci3Var.getChildAt(i2);
            if (j != 0) {
                if (ii3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (ii3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (ii3Var == null) {
            return;
        }
        if (j == 0) {
            neb.D(jl3Var.getParentActivity(), i).R(jeb.c(ii3Var));
            return;
        }
        wue resourceProvider = jl3Var != null ? jl3Var.getResourceProvider() : null;
        bf bfVar = new bf(3, resourceProvider, getContext());
        bfVar.r(500L);
        gg7.w1(i).S1().j(j, new sbf((Object) this, (Object) bfVar, j, (Object) ii3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((gi3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            l86 l86Var = this.W;
            if (i < l86Var.H0()) {
                l86Var.g1(i, 0);
                return true;
            }
            if (i > l86Var.L0()) {
                l86Var.h1(i, 0, true);
                return true;
            }
        }
        return false;
    }

    public final void l(boolean z, float f) {
        if (this.g0 != f) {
            this.g0 = f;
            b();
            final byte b = 0;
            final byte b2 = 1;
            boolean z2 = f > this.F0;
            if (z2 != this.E0) {
                this.E0 = z2;
                AnimatorSet animatorSet = this.O0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    this.O0.cancel();
                    this.O0 = null;
                }
                if (!z) {
                    this.h0 = z2 ? 1.0f : 0.0f;
                    b();
                    pm.e0(this.h, new un0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wh3
                    public final /* synthetic */ ji3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        ji3 ji3Var = this.b;
                        switch (b4) {
                            case 0:
                                ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ji3Var.b();
                                break;
                            case 1:
                                ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ji3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(t43.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wh3
                    public final /* synthetic */ ji3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        ji3 ji3Var = this.b;
                        switch (b4) {
                            case 0:
                                ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ji3Var.b();
                                break;
                            case 1:
                                ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ji3Var.invalidate();
                                break;
                        }
                    }
                });
                this.J0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.O0 = animatorSet2;
                animatorSet2.addListener(new a8((Object) this, z2, (byte) 27));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.G0);
                arrayList.add(this.J0);
                if (this.E0) {
                    this.O0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                    this.H0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wh3
                        public final /* synthetic */ ji3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            ji3 ji3Var = this.b;
                            switch (b4) {
                                case 0:
                                    ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.b();
                                    break;
                                case 1:
                                    ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    OvershootInterpolator overshootInterpolator = new OvershootInterpolator(this.y0);
                    this.N0 = overshootInterpolator;
                    this.H0.setInterpolator(overshootInterpolator);
                    this.H0.setDuration(750L);
                    arrayList.add(this.H0);
                } else {
                    this.L0 = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                    this.L0.setInterpolator(new OvershootInterpolator(this.z0));
                    this.L0.setDuration(350L);
                    final byte b4 = 3;
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: wh3
                        public final /* synthetic */ ji3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            ji3 ji3Var = this.b;
                            switch (b42) {
                                case 0:
                                    ji3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.b();
                                    break;
                                case 1:
                                    ji3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ji3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ji3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ji3Var.invalidate();
                                    break;
                            }
                        }
                    });
                    arrayList.add(this.L0);
                }
                this.O0.playTogether(arrayList);
                this.O0.start();
            }
        }
    }

    public final boolean m() {
        long j = zhf.h(this.f).n;
        t8b t8bVar = this.s;
        if (t8bVar.K(j)) {
            return true;
        }
        return t8bVar.I() && t8bVar.g.size() <= 3;
    }

    public final void n() {
        wj5 wj5Var = this.N;
        if (wj5Var == null) {
            wj5 wj5Var2 = new wj5(getContext(), 1);
            wj5Var2.i(f(ave.oj));
            wj5Var2.r(true);
            wj5Var2.O = Layout.Alignment.ALIGN_CENTER;
            wj5Var2.p(0.0f, 29.0f);
            this.N = wj5Var2;
            SpannableStringBuilder S2 = pm.S2(rf6.N0("StoriesPremiumHint2").replace('\n', ' '), ave.pj, 0, new xh3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new xef(pm.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            wj5 wj5Var3 = this.N;
            wj5Var3.h = wj5.a(S2, wj5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(pm.M(8.0f), pm.M(24.0f), pm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, g2i.e(-1, ws7.f2, 51));
            }
            wj5Var = this.N;
        }
        if (wj5Var != null) {
            if (wj5Var.c0) {
                dy0.H.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        g65 g65Var = h9b.b;
        byte b = 0;
        if (g65Var != null) {
            g65Var.d(ave.v0(null, ave.Uk, false), ave.v0(null, ave.Vk, false), 0, 0);
        }
        g65 g65Var2 = h9b.c;
        if (g65Var2 != null) {
            g65Var2.d(ave.v0(null, ave.Wk, false), ave.v0(null, ave.Xk, false), 0, 0);
        }
        g65[] g65VarArr = h9b.a;
        g65 g65Var3 = g65VarArr[0];
        if (g65Var3 != null) {
            g65Var3.d(ave.v0(null, ave.Sk, false), ave.v0(null, ave.Tk, false), 0, 0);
        }
        g65 g65Var4 = g65VarArr[1];
        if (g65Var4 != null) {
            g65Var4.d(ave.v0(null, ave.Qk, false), ave.v0(null, ave.Rk, false), 0, 0);
        }
        if (h9b.d != null) {
            int v0 = ave.v0(null, ave.gk, false);
            int v02 = ave.v0(null, ave.k7, false);
            h9b.d.d(en2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        d6 d6Var = this.b0;
        if (d6Var != null) {
            d6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        pm.e0(this.h, new yh3(textColor, b));
        pm.e0(this.r, new un0((byte) 9));
        try {
            cn cnVar = this.e0;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(f(ave.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ws7.f(this.f).b(this, ws7.E5);
        gk4 gk4Var = this.P0;
        gk4Var.b = true;
        AnimatorSet animatorSet = (AnimatorSet) gk4Var.e;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.f).n(this, ws7.E5);
        gk4 gk4Var = this.P0;
        gk4Var.b = false;
        ((AnimatorSet) gk4Var.e).cancel();
        uw0 uw0Var = this.v0;
        if (uw0Var != null) {
            uw0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a0.setTextSize(pm.M((pm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.Q = pm.M(70.0f);
        pm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int M = pm.M((this.H.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            ci3 ci3Var = this.r;
            int x = (int) ci3Var.getX();
            int y = (int) ci3Var.getY();
            int x2 = (int) (ci3Var.getX() + M);
            int y2 = (int) (ci3Var.getY() + ci3Var.getHeight());
            bc1 bc1Var = this.M;
            bc1Var.getClass();
            RectF rectF = pm.P;
            rectF.set(x, y, x2, y2);
            bc1Var.i = false;
            bc1Var.c = 0;
            bc1Var.a(rectF);
            if (bc1Var.b(motionEvent)) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z3;
        if ((this.S == 1 || this.r0 != 0.0f) && !z2) {
            this.O = true;
            return;
        }
        ArrayList arrayList3 = this.w;
        arrayList3.clear();
        ArrayList arrayList4 = this.y;
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = this.x;
        arrayList5.clear();
        ArrayList arrayList6 = this.H;
        arrayList5.addAll(arrayList6);
        arrayList4.clear();
        int i = this.b;
        int i2 = this.f;
        t8b t8bVar = this.s;
        if (i != 1) {
            arrayList4.add(new gi3(zhf.h(i2).e()));
            arrayList = t8bVar.g;
        } else {
            arrayList = t8bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = nth.n(((qnc) arrayList.get(i3)).peer);
            if (n != zhf.h(i2).e()) {
                arrayList4.add(new gi3(n));
            }
        }
        int size = arrayList4.size();
        if (!t8bVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(t8bVar.C(i == 1), size));
        this.j0 = null;
        boolean H = t8bVar.H();
        xo xoVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (t8bVar.L(zhf.h(i2).e())) {
                String M0 = rf6.M0(2131743213, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        qhf qhfVar = new qhf();
                        spannableStringBuilder.setSpan(qhfVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        qhfVar.a = xoVar;
                        qhfVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) pm.M(50.0f)) ? null : rf6.M0(2131747902, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) pm.M(50.0f)) ? null : rf6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            xoVar.c(this.j0, z && !rf6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((gi3) arrayList2.get(i4)).c != zhf.h(i2).n || m()) {
                arrayList6.add((gi3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ci3 ci3Var = this.h;
        ci3 ci3Var2 = this.r;
        if (!z) {
            ci3Var.setItemAnimator(null);
            ci3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            ci3Var2.setItemAnimator(this.d);
            ci3Var.setItemAnimator(null);
        } else {
            ci3Var.setItemAnimator(this.V);
            ci3Var2.setItemAnimator(null);
        }
        this.I.E(arrayList3, arrayList2);
        this.J.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    public void setActionBar(a aVar) {
        this.u0 = aVar;
    }

    public void setClipTop(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.P != i) {
            this.P = i;
            invalidate();
        }
    }

    public void setMenuItemsOffset(float f) {
        this.w0 = f;
    }

    public void setOverscroll(float f) {
        this.r0 = f / pm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        wj5 wj5Var = this.N;
        if (wj5Var != null) {
            wj5Var.setTranslationY(f);
        }
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
