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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class cn3 extends FrameLayout implements r28, fg4 {
    public final b53 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final ym3 I;
    public float I0;
    public final ym3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final be1 M;
    public float M0;
    public ss5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final tq4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final rh3 V;
    public final bi6 W;
    public final ep0 a;
    public final kp a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final xm3 d;
    public final ImageView d0;
    public int e;
    public final pn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final vm3 h;
    public float h0;
    public final eq3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public aj9 n;
    public ValueAnimator n0;
    public an3 o0;
    public boolean p0;
    public boolean q0;
    public final vm3 r;
    public float r0;
    public final uob s;
    public int s0;
    public bn3 t0;
    public a u0;
    public iy0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public cn3(Context context, eq3 eq3Var, int i, int i2) {
        super(context);
        this.a = new ep0(1, this, k93.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        to3 to3Var = (to3) this;
        byte b = 0;
        ym3 ym3Var = new ym3(to3Var, false);
        this.I = ym3Var;
        byte b2 = 1;
        ym3 ym3Var2 = new ym3(to3Var, true);
        this.J = ym3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        be1 be1Var = new be1(this);
        this.M = be1Var;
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
        this.A0 = new b53((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        tq4 tq4Var = new tq4(this);
        this.P0 = tq4Var;
        this.b = i2;
        this.f = i;
        this.i0 = eq3Var;
        this.w0 = cn.M(68.0f);
        this.s = cq7.w1(i).S1();
        vm3 vm3Var = new vm3(to3Var, context, b);
        this.h = vm3Var;
        vm3Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        vm3Var.setClipToPadding(false);
        vm3Var.setClipChildren(false);
        be1Var.h = new sm3(to3Var, b);
        wd wdVar = new wd(to3Var, (byte) 27);
        be1Var.l = true;
        be1Var.j = wdVar;
        vm3Var.l(new zs2(to3Var, (byte) 7));
        rh3 rh3Var = new rh3();
        this.V = rh3Var;
        rh3Var.C = false;
        rh3Var.n(150L);
        rh3Var.m = false;
        vm3Var.setItemAnimator(rh3Var);
        bi6 bi6Var = new bi6(0, false);
        this.W = bi6Var;
        vm3Var.setLayoutManager(bi6Var);
        vm3Var.setOnItemClickListener(new t(to3Var, (byte) 21));
        vm3Var.setOnItemLongClickListener(new uq2(to3Var, (byte) 23));
        vm3Var.setAdapter(ym3Var);
        addView(vm3Var, eff.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        kp kpVar = new kp(getContext(), true, true, false);
        this.a0 = kpVar;
        kpVar.setGravity(3);
        kpVar.setTextColor(getTextLogoColor());
        kpVar.setTypeface(cn.o());
        kpVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        kpVar.setTextSize(cn.M((cn.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        kpVar.setImportantForAccessibility(1);
        kpVar.setFocusableInTouchMode(true);
        addView(kpVar, eff.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(uo6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, eff.c(22.0f, 90));
        pn pnVar = new pn(cn.M(26.0f), null);
        this.e0 = pnVar;
        pnVar.a = true;
        pnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(pnVar);
        addView(imageView2, eff.c(40.0f, 40));
        c6 c6Var = new c6(to3Var, context, tq4Var);
        this.b0 = c6Var;
        addView(c6Var, eff.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        vm3 vm3Var2 = new vm3(to3Var, getContext(), b2);
        this.r = vm3Var2;
        getContext();
        vm3Var2.setLayoutManager(new bi6(0, false));
        vm3Var2.i(new wm3(b));
        xm3 xm3Var = new xm3();
        this.d = xm3Var;
        xm3Var.C = false;
        xm3Var.m = false;
        vm3Var2.setItemAnimator(xm3Var);
        vm3Var2.setAdapter(ym3Var2);
        vm3Var2.setClipChildren(false);
        addView(vm3Var2, eff.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(d7c.u8) : f(d7c.J8);
    }

    private int getTextLogoColor() {
        return f(d7c.Pl);
    }

    public final void b() {
        this.R = 1.0f - cn.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                cn.g3(new qm3(this, b));
            }
            int i2 = this.S;
            vm3 vm3Var = this.r;
            vm3 vm3Var2 = this.h;
            if (i2 == 0) {
                cn.e0(vm3Var2, new zo0((byte) 7));
                vm3Var.setVisibility(4);
                vm3Var2.setVisibility(0);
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
                        if (((zm3) arrayList2.get(i4)).c != yuc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((zm3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    vm3Var.setVisibility(4);
                    vm3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    vm3Var.setVisibility(0);
                    vm3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    pr7 pr7Var = cq7.w1(i3).S1().K;
                    cn.r(pr7Var);
                    pr7Var.run();
                    iy0 iy0Var = this.v0;
                    if (iy0Var != null) {
                        iy0Var.a();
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
        bi6 bi6Var = this.W;
        int M02 = bi6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        uob uobVar = this.s;
        if (M02 > size || ((M0 = bi6Var.M0() + 9) < arrayList.size() && uobVar.D(0, ((zm3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!uobVar.z) {
                    return;
                }
            } else if (!uobVar.p) {
                return;
            }
            uobVar.S(z);
        }
    }

    public final void d() {
        float a = igf.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        kp kpVar = this.a0;
        if (kpVar != null) {
            kpVar.setAlpha(f3);
            kpVar.setVisibility(f3 > 0.0f ? 0 : 8);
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
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.setAlpha(a);
            c6Var.setVisibility(a > 0.0f ? 0 : 8);
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.E5 && this.p0) {
            p(getVisibility() == 0, false);
            cn.g3(new qm3(this, (byte) 2));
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
        vm3 vm3Var;
        float f3;
        float f4;
        vm3 vm3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        vm3 vm3Var3;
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
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - cn.M(4.0f);
        float f14 = 0.0f;
        float V14 = cn.V1(0.0f, measuredHeight, this.g0);
        vm3 vm3Var4 = this.h;
        vm3Var4.setTranslationY(V14);
        vm3 vm3Var5 = this.r;
        vm3Var5.setTranslationY(V14);
        vm3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((bn3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < vm3Var4.getChildCount(); i7++) {
                bn3 bn3Var = (bn3) vm3Var4.getChildAt(i7);
                i = bn3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(bn3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            vm3Var = vm3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < vm3Var5.getChildCount(); i9++) {
                float x = ((bn3) vm3Var5.getChildAt(i9)).getX() + vm3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                bi6 bi6Var = this.W;
                i = bi6Var.H0();
                if (i == -1) {
                    i = bi6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            vm3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < vm3Var4.getChildCount()) {
                    View childAt = vm3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((zm3) this.y.get(U)).c != yuc.h(this.f).n) {
                            this.t0 = (bn3) childAt;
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
            while (i12 < vm3Var4.getChildCount()) {
                bn3 bn3Var2 = (bn3) vm3Var4.getChildAt(i12);
                bn3Var2.setClipInParent(false);
                ipb ipbVar = bn3Var2.S;
                int U2 = RecyclerView.U(bn3Var2);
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
                        bn3Var2.d(f17, this.h0, this.r0, this.s0 != bn3Var2.b);
                        ipbVar.g = 0.0f;
                        RectF rectF = ipbVar.F;
                        ipbVar.h = 0.0f;
                        ipbVar.i = 0.0f;
                        ipbVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            vm3Var3 = vm3Var4;
                            ipbVar.k = false;
                        } else {
                            bn3 bn3Var3 = (bn3) vm3Var4.getChildAt(i12 - 1);
                            if (bn3Var3 != null) {
                                ipb ipbVar2 = bn3Var3.S;
                                float M2 = cn.M(48.0f);
                                float M3 = cn.M(26.33f);
                                z3 = z2;
                                float V15 = (cn.V1(M2, M3, bn3Var3.N) + cn.M(8.0f)) / f3;
                                float V16 = (cn.V1(M2, M3, bn3Var2.N) + cn.M(8.0f)) / f3;
                                float x2 = bn3Var3.getX() + ipbVar2.F.centerX();
                                float y = bn3Var3.getY() + ipbVar2.F.centerY();
                                float x3 = bn3Var2.getX() + rectF.centerX();
                                float y2 = bn3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    vm3Var3 = vm3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    ipbVar2.g = degrees2 - f21;
                                    ipbVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    ipbVar.i = f22;
                                    ipbVar.j = abs;
                                } else {
                                    f7 = f17;
                                    vm3Var3 = vm3Var4;
                                    ipbVar2.g = 0.0f;
                                    ipbVar2.h = 0.0f;
                                    ipbVar.i = 0.0f;
                                    ipbVar.j = 0.0f;
                                }
                                ipbVar2.k = false;
                                ipbVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                vm3Var3 = vm3Var4;
                            }
                        }
                        M = cn.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (U2 > i) {
                            f8 = 0.0f;
                            V1 = 0.0f;
                        } else if (U2 == i + 1) {
                            V1 = cn.V1(cn.M(16.0f), 0.0f, this.R) + ((cn.M(16.0f) * f7) - cn.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            V1 = cn.V1(cn.M(32.0f), 0.0f, this.R) + (((cn.M(16.0f) * f7) + cn.M(16.0f)) - cn.O(0.5f));
                        }
                        float f24 = V1 + this.w0;
                        if (this.E0) {
                            if (this.r0 > f8) {
                                int i15 = bn3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = cn.V1(f24 - bn3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = cn.V1(f24 - bn3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = cn.V1(0.0f, f24 - bn3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = igf.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = cn.V1(f9, f2 - f5, k93.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = cn.V1(f9, (f2 - f5) * 0.65f, k93.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (bn3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = cn.V1(i2 == 0 ? cn.V1(f25, f2 - f5, this.K0) : i2 == 1 ? cn.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        bn3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        bn3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        bn3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    bn3Var2.a = z4;
                                    bn3Var2.d = U2 == i;
                                    bn3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    bn3Var2.setTranslationX(V12);
                                    bn3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(bn3Var2);
                                    }
                                } else if (vm3Var3.getItemAnimator() == null || !vm3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = bn3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            bn3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            bn3Var2.setAlpha(f23);
                                        } else {
                                            bn3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        bn3Var2.setAlpha(1.0f);
                                    }
                                    bn3Var2.setTranslationX(V12);
                                    bn3Var2.setTranslationY(V17);
                                }
                                if (bn3Var2.a) {
                                    float M4 = (cn.M(70.0f) / f3) + (bn3Var2.getMeasuredWidth() / f3) + bn3Var2.getX() + vm3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        vm3Var4 = vm3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                vm3Var4 = vm3Var3;
                            }
                        }
                        f11 = V13;
                        if (bn3Var2.b == this.s0) {
                        }
                        float V172 = cn.V1(i2 == 0 ? cn.V1(f25, f2 - f5, this.K0) : i2 == 1 ? cn.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (bn3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        vm3Var4 = vm3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                bn3Var2.d(f17, this.h0, this.r0, this.s0 != bn3Var2.b);
                ipbVar.g = 0.0f;
                RectF rectF2 = ipbVar.F;
                ipbVar.h = 0.0f;
                ipbVar.i = 0.0f;
                ipbVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                vm3Var3 = vm3Var4;
                ipbVar.k = false;
                M = cn.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.w0;
                if (this.E0) {
                }
                float a2 = igf.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (bn3Var2.b == this.s0) {
                }
                float V1722 = cn.V1(i2 == 0 ? cn.V1(f25, f2 - f5, this.K0) : i2 == 1 ? cn.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (bn3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                vm3Var4 = vm3Var3;
            }
            f4 = f16;
            vm3Var = vm3Var4;
        }
        if (this.N != null) {
            float Y1 = cn.Y1(k93.g.getInterpolation(this.R), 29, 74);
            vm3Var2 = vm3Var;
            z = false;
            if (vm3Var.getChildCount() > 0) {
                Y1 += vm3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, Y1);
        } else {
            vm3Var2 = vm3Var;
            z = false;
        }
        float min = Math.min(this.R, this.h0);
        float visibleItemsMeasuredWidthWithAlpha = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) - cn.M(6.0f);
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
            c6 c6Var = this.b0;
            float totalVisibility = c6Var.getTotalVisibility() * (-cn.M(10.0f));
            kp kpVar = this.a0;
            kpVar.setPivotX(0.0f);
            kpVar.setScaleX(cn.V1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            kpVar.setScaleY(cn.V1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((cn.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            kpVar.setTranslationY((((cn.M(14.0f) + M5) - ((kpVar.getMeasuredHeight() - kpVar.getTextHeight()) / f3)) + cn.M(f)) - (c6Var.getTotalVisibility() * cn.M(6.0f)));
            int M6 = cn.M(72.0f);
            float f26 = this.R;
            float V18 = cn.V1(cn.M(48.0f), cn.M(26.33f), f26) / f3;
            float i19 = yw2.i(V18, f3, cn.V1((M6 / f3) - V18, 0.0f, f26), -M6) + cn.M(12.0f) + f4;
            kpVar.setTranslationX(i19);
            jp drawable = kpVar.getDrawable();
            drawable.O = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - cn.M(12.0f));
            drawable.invalidateSelf();
            float translationX = kpVar.getTranslationX() + cn.M(1.0f);
            ImageView imageView = this.c0;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(cn.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (kpVar.getTranslationX() - cn.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.d0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(cn.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(kpVar.getTranslationX());
            c6Var.setTranslationY(M5 + cn.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.S;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.A0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                bn3 bn3Var4 = (bn3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(bn3Var4.getX() + vm3Var2.getX(), bn3Var4.getY() + vm3Var2.getY());
                bn3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = cn.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + cn.M(1.0f), getHeight(), this.D0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final bn3 e(long j) {
        vm3 vm3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < vm3Var.getChildCount(); i++) {
            View childAt = vm3Var.getChildAt(i);
            if (childAt instanceof bn3) {
                bn3 bn3Var = (bn3) childAt;
                if (bn3Var.I == j) {
                    return bn3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        eq3 eq3Var = this.i0;
        return (eq3Var == null || eq3Var.getResourceProvider() == null) ? d7c.v0(null, i, false) : eq3Var.getThemedColor(i);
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

    public ss5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(yuc.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, cpb.a(this.r), false);
        }
    }

    public final void i(bn3 bn3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || bn3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = bn3Var.J;
        uob uobVar = this.s;
        if (z2 && !uobVar.I()) {
            if (cq7.w1(this.f).q5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (uobVar.J(bn3Var.I) || uobVar.L(bn3Var.I)) {
            TL_stories.PeerStories x = uobVar.x(bn3Var.I);
            long j = bn3Var.I;
            iy0 iy0Var = this.v0;
            if (iy0Var != null) {
                iy0Var.a();
                this.v0 = null;
            }
            gj2 gj2Var = new gj2((Object) this, (Object) bn3Var, j, (byte) 21);
            if (z) {
                gj2Var.run();
                return;
            }
            iy0 n = lpb.n(x, gj2Var);
            bn3Var.e = n;
            this.v0 = n;
            if (n != null) {
                uobVar.g0(bn3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        bn3 bn3Var;
        zz n;
        eq3 eq3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = cq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            eq3Var.showDialog(new ph6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            vm3 vm3Var = this.h;
            if (i2 >= vm3Var.getChildCount()) {
                bn3Var = null;
                break;
            }
            bn3Var = (bn3) vm3Var.getChildAt(i2);
            if (j != 0) {
                if (bn3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (bn3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (bn3Var == null) {
            return;
        }
        if (j == 0) {
            uub.D(eq3Var.getParentActivity(), i).R(pub.c(bn3Var));
            return;
        }
        z6c resourceProvider = eq3Var != null ? eq3Var.getResourceProvider() : null;
        ef efVar = new ef(3, resourceProvider, getContext());
        efVar.r(500L);
        cq7.w1(i).S1().j(j, new ooc((Object) this, (Object) efVar, j, (Object) bn3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((zm3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            bi6 bi6Var = this.W;
            if (i < bi6Var.H0()) {
                bi6Var.g1(i, 0);
                return true;
            }
            if (i > bi6Var.L0()) {
                bi6Var.h1(i, 0, true);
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
                    cn.e0(this.h, new zo0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pm3
                    public final /* synthetic */ cn3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        cn3 cn3Var = this.b;
                        switch (b4) {
                            case 0:
                                cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cn3Var.b();
                                break;
                            case 1:
                                cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cn3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(k93.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pm3
                    public final /* synthetic */ cn3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        cn3 cn3Var = this.b;
                        switch (b4) {
                            case 0:
                                cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cn3Var.b();
                                break;
                            case 1:
                                cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                cn3Var.invalidate();
                                break;
                        }
                    }
                });
                this.J0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.O0 = animatorSet2;
                animatorSet2.addListener(new a8((byte) 27, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.G0);
                arrayList.add(this.J0);
                if (this.E0) {
                    this.O0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                    this.H0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pm3
                        public final /* synthetic */ cn3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            cn3 cn3Var = this.b;
                            switch (b4) {
                                case 0:
                                    cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.b();
                                    break;
                                case 1:
                                    cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.invalidate();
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
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pm3
                        public final /* synthetic */ cn3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            cn3 cn3Var = this.b;
                            switch (b42) {
                                case 0:
                                    cn3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.b();
                                    break;
                                case 1:
                                    cn3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    cn3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    cn3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    cn3Var.invalidate();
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
        long j = yuc.h(this.f).n;
        uob uobVar = this.s;
        if (uobVar.K(j)) {
            return true;
        }
        return uobVar.I() && uobVar.g.size() <= 3;
    }

    public final void n() {
        ss5 ss5Var = this.N;
        if (ss5Var == null) {
            ss5 ss5Var2 = new ss5(getContext(), 1);
            ss5Var2.i(f(d7c.oj));
            ss5Var2.r(true);
            ss5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ss5Var2.p(0.0f, 29.0f);
            this.N = ss5Var2;
            SpannableStringBuilder R2 = cn.R2(uo6.N0("StoriesPremiumHint2").replace('\n', ' '), d7c.pj, 0, new qm3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) R2.getSpans(0, R2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                R2.setSpan(new vrc(cn.o()), R2.getSpanStart(clickableSpanArr[0]), R2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ss5 ss5Var3 = this.N;
            ss5Var3.h = ss5.a(R2, ss5Var3.getTextPaint());
            this.N.v(R2);
            this.N.setPadding(cn.M(8.0f), cn.M(24.0f), cn.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, eff.e(-1, v28.f2, 51));
            }
            ss5Var = this.N;
        }
        if (ss5Var != null) {
            if (ss5Var.c0) {
                sz0.H.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        gd5 gd5Var = lpb.b;
        byte b = 0;
        if (gd5Var != null) {
            gd5Var.d(d7c.v0(null, d7c.Uk, false), d7c.v0(null, d7c.Vk, false), 0, 0);
        }
        gd5 gd5Var2 = lpb.c;
        if (gd5Var2 != null) {
            gd5Var2.d(d7c.v0(null, d7c.Wk, false), d7c.v0(null, d7c.Xk, false), 0, 0);
        }
        gd5[] gd5VarArr = lpb.a;
        gd5 gd5Var3 = gd5VarArr[0];
        if (gd5Var3 != null) {
            gd5Var3.d(d7c.v0(null, d7c.Sk, false), d7c.v0(null, d7c.Tk, false), 0, 0);
        }
        gd5 gd5Var4 = gd5VarArr[1];
        if (gd5Var4 != null) {
            gd5Var4.d(d7c.v0(null, d7c.Qk, false), d7c.v0(null, d7c.Rk, false), 0, 0);
        }
        if (lpb.d != null) {
            int v0 = d7c.v0(null, d7c.gk, false);
            int v02 = d7c.v0(null, d7c.k7, false);
            lpb.d.d(mr2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.b();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        cn.e0(this.h, new rm3(textColor, b));
        cn.e0(this.r, new zo0((byte) 9));
        try {
            pn pnVar = this.e0;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(f(d7c.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        v28.f(this.f).b(this, v28.E5);
        tq4 tq4Var = this.P0;
        tq4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) tq4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.f).n(this, v28.E5);
        tq4 tq4Var = this.P0;
        tq4Var.a = false;
        ((AnimatorSet) tq4Var.d).cancel();
        iy0 iy0Var = this.v0;
        if (iy0Var != null) {
            iy0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a0.setTextSize(cn.M((cn.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.Q = cn.M(70.0f);
        cn.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int M = cn.M((this.H.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            vm3 vm3Var = this.r;
            int x = (int) vm3Var.getX();
            int y = (int) vm3Var.getY();
            int x2 = (int) (vm3Var.getX() + M);
            int y2 = (int) (vm3Var.getY() + vm3Var.getHeight());
            be1 be1Var = this.M;
            be1Var.getClass();
            RectF rectF = cn.P;
            rectF.set(x, y, x2, y2);
            be1Var.i = false;
            be1Var.c = 0;
            be1Var.a(rectF);
            if (be1Var.b(motionEvent)) {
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
        uob uobVar = this.s;
        if (i != 1) {
            arrayList4.add(new zm3(yuc.h(i2).e()));
            arrayList = uobVar.g;
        } else {
            arrayList = uobVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = im3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != yuc.h(i2).e()) {
                arrayList4.add(new zm3(n));
            }
        }
        int size = arrayList4.size();
        if (!uobVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(uobVar.C(i == 1), size));
        this.j0 = null;
        boolean H = uobVar.H();
        kp kpVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (uobVar.L(yuc.h(i2).e())) {
                String M0 = uo6.M0(2131743249, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        quc qucVar = new quc();
                        spannableStringBuilder.setSpan(qucVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        qucVar.a = kpVar;
                        qucVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) cn.M(50.0f)) ? null : uo6.M0(2131747935, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) cn.M(50.0f)) ? null : uo6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            kpVar.c(this.j0, z && !uo6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((zm3) arrayList2.get(i4)).c != yuc.h(i2).n || m()) {
                arrayList6.add((zm3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        vm3 vm3Var = this.h;
        vm3 vm3Var2 = this.r;
        if (!z) {
            vm3Var.setItemAnimator(null);
            vm3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            vm3Var2.setItemAnimator(this.d);
            vm3Var.setItemAnimator(null);
        } else {
            vm3Var.setItemAnimator(this.V);
            vm3Var2.setItemAnimator(null);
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
        this.r0 = f / cn.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ss5 ss5Var = this.N;
        if (ss5Var != null) {
            ss5Var.setTranslationY(f);
        }
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }
}
