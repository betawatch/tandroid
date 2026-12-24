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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class en3 extends FrameLayout implements f38, hg4 {
    public final d53 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final an3 I;
    public float I0;
    public final an3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final de1 M;
    public float M0;
    public ws5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final vq4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final th3 V;
    public final di6 W;
    public final fp0 a;
    public final kp a0;
    public final int b;
    public final c6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final zm3 d;
    public final ImageView d0;
    public int e;
    public final pn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final xm3 h;
    public float h0;
    public final gq3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public ak9 n;
    public ValueAnimator n0;
    public cn3 o0;
    public boolean p0;
    public boolean q0;
    public final xm3 r;
    public float r0;
    public final upb s;
    public int s0;
    public dn3 t0;
    public a u0;
    public jy0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public en3(Context context, gq3 gq3Var, int i, int i2) {
        super(context);
        this.a = new fp0(1, this, m93.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        vo3 vo3Var = (vo3) this;
        byte b = 0;
        an3 an3Var = new an3(vo3Var, false);
        this.I = an3Var;
        byte b2 = 1;
        an3 an3Var2 = new an3(vo3Var, true);
        this.J = an3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        de1 de1Var = new de1(this);
        this.M = de1Var;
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
        this.A0 = new d53((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        vq4 vq4Var = new vq4(this);
        this.P0 = vq4Var;
        this.b = i2;
        this.f = i;
        this.i0 = gq3Var;
        this.w0 = cn.M(68.0f);
        this.s = pq7.v1(i).R1();
        xm3 xm3Var = new xm3(vo3Var, context, b);
        this.h = xm3Var;
        xm3Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        xm3Var.setClipToPadding(false);
        xm3Var.setClipChildren(false);
        de1Var.h = new um3(vo3Var, b);
        wd wdVar = new wd(vo3Var, (byte) 27);
        de1Var.l = true;
        de1Var.j = wdVar;
        xm3Var.l(new bt2(vo3Var, (byte) 7));
        th3 th3Var = new th3();
        this.V = th3Var;
        th3Var.C = false;
        th3Var.n(150L);
        th3Var.m = false;
        xm3Var.setItemAnimator(th3Var);
        di6 di6Var = new di6(0, false);
        this.W = di6Var;
        xm3Var.setLayoutManager(di6Var);
        xm3Var.setOnItemClickListener(new t(vo3Var, (byte) 21));
        xm3Var.setOnItemLongClickListener(new wq2(vo3Var, (byte) 23));
        xm3Var.setAdapter(an3Var);
        addView(xm3Var, mgf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        kp kpVar = new kp(getContext(), true, true, false);
        this.a0 = kpVar;
        kpVar.setGravity(3);
        kpVar.setTextColor(getTextLogoColor());
        kpVar.setTypeface(cn.o());
        kpVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        kpVar.setTextSize(cn.M((cn.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        kpVar.setImportantForAccessibility(1);
        kpVar.setFocusableInTouchMode(true);
        addView(kpVar, mgf.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(xo6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, mgf.c(22.0f, 90));
        pn pnVar = new pn(cn.M(26.0f), null);
        this.e0 = pnVar;
        pnVar.a = true;
        pnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(pnVar);
        addView(imageView2, mgf.c(40.0f, 40));
        c6 c6Var = new c6(vo3Var, context, vq4Var);
        this.b0 = c6Var;
        addView(c6Var, mgf.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        xm3 xm3Var2 = new xm3(vo3Var, getContext(), b2);
        this.r = xm3Var2;
        getContext();
        xm3Var2.setLayoutManager(new di6(0, false));
        xm3Var2.i(new ym3(b));
        zm3 zm3Var = new zm3();
        this.d = zm3Var;
        zm3Var.C = false;
        zm3Var.m = false;
        xm3Var2.setItemAnimator(zm3Var);
        xm3Var2.setAdapter(an3Var2);
        xm3Var2.setClipChildren(false);
        addView(xm3Var2, mgf.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(l8c.u8) : f(l8c.J8);
    }

    private int getTextLogoColor() {
        return f(l8c.Pl);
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
                cn.g3(new sm3(this, b));
            }
            int i2 = this.S;
            xm3 xm3Var = this.r;
            xm3 xm3Var2 = this.h;
            if (i2 == 0) {
                cn.e0(xm3Var2, new ap0((byte) 7));
                xm3Var.setVisibility(4);
                xm3Var2.setVisibility(0);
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
                        if (((bn3) arrayList2.get(i4)).c != hwc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((bn3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    xm3Var.setVisibility(4);
                    xm3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    xm3Var.setVisibility(0);
                    xm3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    ds7 ds7Var = pq7.v1(i3).R1().K;
                    cn.r(ds7Var);
                    ds7Var.run();
                    jy0 jy0Var = this.v0;
                    if (jy0Var != null) {
                        jy0Var.a();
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
        di6 di6Var = this.W;
        int M02 = di6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        upb upbVar = this.s;
        if (M02 > size || ((M0 = di6Var.M0() + 9) < arrayList.size() && upbVar.D(0, ((bn3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!upbVar.z) {
                    return;
                }
            } else if (!upbVar.p) {
                return;
            }
            upbVar.S(z);
        }
    }

    public final void d() {
        float a = qhf.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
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

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.E5 && this.p0) {
            p(getVisibility() == 0, false);
            cn.g3(new sm3(this, (byte) 2));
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
        xm3 xm3Var;
        float f3;
        float f4;
        xm3 xm3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        xm3 xm3Var3;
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
        xm3 xm3Var4 = this.h;
        xm3Var4.setTranslationY(V14);
        xm3 xm3Var5 = this.r;
        xm3Var5.setTranslationY(V14);
        xm3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((dn3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < xm3Var4.getChildCount(); i7++) {
                dn3 dn3Var = (dn3) xm3Var4.getChildAt(i7);
                i = dn3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(dn3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            xm3Var = xm3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < xm3Var5.getChildCount(); i9++) {
                float x = ((dn3) xm3Var5.getChildAt(i9)).getX() + xm3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                di6 di6Var = this.W;
                i = di6Var.H0();
                if (i == -1) {
                    i = di6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            xm3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < xm3Var4.getChildCount()) {
                    View childAt = xm3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((bn3) this.y.get(U)).c != hwc.h(this.f).n) {
                            this.t0 = (dn3) childAt;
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
            while (i12 < xm3Var4.getChildCount()) {
                dn3 dn3Var2 = (dn3) xm3Var4.getChildAt(i12);
                dn3Var2.setClipInParent(false);
                hqb hqbVar = dn3Var2.S;
                int U2 = RecyclerView.U(dn3Var2);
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
                        dn3Var2.d(f17, this.h0, this.r0, this.s0 != dn3Var2.b);
                        hqbVar.g = 0.0f;
                        RectF rectF = hqbVar.F;
                        hqbVar.h = 0.0f;
                        hqbVar.i = 0.0f;
                        hqbVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            xm3Var3 = xm3Var4;
                            hqbVar.k = false;
                        } else {
                            dn3 dn3Var3 = (dn3) xm3Var4.getChildAt(i12 - 1);
                            if (dn3Var3 != null) {
                                hqb hqbVar2 = dn3Var3.S;
                                float M2 = cn.M(48.0f);
                                float M3 = cn.M(26.33f);
                                z3 = z2;
                                float V15 = (cn.V1(M2, M3, dn3Var3.N) + cn.M(8.0f)) / f3;
                                float V16 = (cn.V1(M2, M3, dn3Var2.N) + cn.M(8.0f)) / f3;
                                float x2 = dn3Var3.getX() + hqbVar2.F.centerX();
                                float y = dn3Var3.getY() + hqbVar2.F.centerY();
                                float x3 = dn3Var2.getX() + rectF.centerX();
                                float y2 = dn3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    xm3Var3 = xm3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    hqbVar2.g = degrees2 - f21;
                                    hqbVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    hqbVar.i = f22;
                                    hqbVar.j = abs;
                                } else {
                                    f7 = f17;
                                    xm3Var3 = xm3Var4;
                                    hqbVar2.g = 0.0f;
                                    hqbVar2.h = 0.0f;
                                    hqbVar.i = 0.0f;
                                    hqbVar.j = 0.0f;
                                }
                                hqbVar2.k = false;
                                hqbVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                xm3Var3 = xm3Var4;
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
                                int i15 = dn3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = cn.V1(f24 - dn3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = cn.V1(f24 - dn3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = cn.V1(0.0f, f24 - dn3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = qhf.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = cn.V1(f9, f2 - f5, m93.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = cn.V1(f9, (f2 - f5) * 0.65f, m93.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (dn3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = cn.V1(i2 == 0 ? cn.V1(f25, f2 - f5, this.K0) : i2 == 1 ? cn.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        dn3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        dn3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        dn3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    dn3Var2.a = z4;
                                    dn3Var2.d = U2 == i;
                                    dn3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    dn3Var2.setTranslationX(V12);
                                    dn3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(dn3Var2);
                                    }
                                } else if (xm3Var3.getItemAnimator() == null || !xm3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = dn3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            dn3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            dn3Var2.setAlpha(f23);
                                        } else {
                                            dn3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        dn3Var2.setAlpha(1.0f);
                                    }
                                    dn3Var2.setTranslationX(V12);
                                    dn3Var2.setTranslationY(V17);
                                }
                                if (dn3Var2.a) {
                                    float M4 = (cn.M(70.0f) / f3) + (dn3Var2.getMeasuredWidth() / f3) + dn3Var2.getX() + xm3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        xm3Var4 = xm3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                xm3Var4 = xm3Var3;
                            }
                        }
                        f11 = V13;
                        if (dn3Var2.b == this.s0) {
                        }
                        float V172 = cn.V1(i2 == 0 ? cn.V1(f25, f2 - f5, this.K0) : i2 == 1 ? cn.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (dn3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        xm3Var4 = xm3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                dn3Var2.d(f17, this.h0, this.r0, this.s0 != dn3Var2.b);
                hqbVar.g = 0.0f;
                RectF rectF2 = hqbVar.F;
                hqbVar.h = 0.0f;
                hqbVar.i = 0.0f;
                hqbVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                xm3Var3 = xm3Var4;
                hqbVar.k = false;
                M = cn.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.w0;
                if (this.E0) {
                }
                float a2 = qhf.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (dn3Var2.b == this.s0) {
                }
                float V1722 = cn.V1(i2 == 0 ? cn.V1(f25, f2 - f5, this.K0) : i2 == 1 ? cn.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (dn3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                xm3Var4 = xm3Var3;
            }
            f4 = f16;
            xm3Var = xm3Var4;
        }
        if (this.N != null) {
            float Y1 = cn.Y1(m93.g.getInterpolation(this.R), 29, 74);
            xm3Var2 = xm3Var;
            z = false;
            if (xm3Var.getChildCount() > 0) {
                Y1 += xm3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, Y1);
        } else {
            xm3Var2 = xm3Var;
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
            float i19 = ax2.i(V18, f3, cn.V1((M6 / f3) - V18, 0.0f, f26), -M6) + cn.M(12.0f) + f4;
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
                dn3 dn3Var4 = (dn3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(dn3Var4.getX() + xm3Var2.getX(), dn3Var4.getY() + xm3Var2.getY());
                dn3Var4.draw(canvas2);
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

    public final dn3 e(long j) {
        xm3 xm3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < xm3Var.getChildCount(); i++) {
            View childAt = xm3Var.getChildAt(i);
            if (childAt instanceof dn3) {
                dn3 dn3Var = (dn3) childAt;
                if (dn3Var.I == j) {
                    return dn3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        gq3 gq3Var = this.i0;
        return (gq3Var == null || gq3Var.getResourceProvider() == null) ? l8c.v0(null, i, false) : gq3Var.getThemedColor(i);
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

    public ws5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(hwc.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, cqb.a(this.r), false);
        }
    }

    public final void i(dn3 dn3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || dn3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = dn3Var.J;
        upb upbVar = this.s;
        if (z2 && !upbVar.I()) {
            if (pq7.v1(this.f).p5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (upbVar.J(dn3Var.I) || upbVar.L(dn3Var.I)) {
            TL_stories.PeerStories x = upbVar.x(dn3Var.I);
            long j = dn3Var.I;
            jy0 jy0Var = this.v0;
            if (jy0Var != null) {
                jy0Var.a();
                this.v0 = null;
            }
            ij2 ij2Var = new ij2((Object) this, (Object) dn3Var, j, (byte) 21);
            if (z) {
                ij2Var.run();
                return;
            }
            jy0 n = kqb.n(x, ij2Var);
            dn3Var.e = n;
            this.v0 = n;
            if (n != null) {
                upbVar.g0(dn3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        dn3 dn3Var;
        zz n;
        gq3 gq3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = pq7.v1(i).R1().n()) != null && n.a(i, 1)) {
            gq3Var.showDialog(new rh6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            xm3 xm3Var = this.h;
            if (i2 >= xm3Var.getChildCount()) {
                dn3Var = null;
                break;
            }
            dn3Var = (dn3) xm3Var.getChildAt(i2);
            if (j != 0) {
                if (dn3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (dn3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (dn3Var == null) {
            return;
        }
        if (j == 0) {
            svb.D(gq3Var.getParentActivity(), i).R(ovb.c(dn3Var));
            return;
        }
        h8c resourceProvider = gq3Var != null ? gq3Var.getResourceProvider() : null;
        ef efVar = new ef(3, resourceProvider, getContext());
        efVar.r(500L);
        pq7.v1(i).R1().j(j, new xpc((Object) this, (Object) efVar, j, (Object) dn3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((bn3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            di6 di6Var = this.W;
            if (i < di6Var.H0()) {
                di6Var.g1(i, 0);
                return true;
            }
            if (i > di6Var.L0()) {
                di6Var.h1(i, 0, true);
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
                    cn.e0(this.h, new ap0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rm3
                    public final /* synthetic */ en3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        en3 en3Var = this.b;
                        switch (b4) {
                            case 0:
                                en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                en3Var.b();
                                break;
                            case 1:
                                en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                en3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(m93.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rm3
                    public final /* synthetic */ en3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        en3 en3Var = this.b;
                        switch (b4) {
                            case 0:
                                en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                en3Var.b();
                                break;
                            case 1:
                                en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                en3Var.invalidate();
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
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rm3
                        public final /* synthetic */ en3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            en3 en3Var = this.b;
                            switch (b4) {
                                case 0:
                                    en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.b();
                                    break;
                                case 1:
                                    en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.invalidate();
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
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rm3
                        public final /* synthetic */ en3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            en3 en3Var = this.b;
                            switch (b42) {
                                case 0:
                                    en3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.b();
                                    break;
                                case 1:
                                    en3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    en3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    en3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    en3Var.invalidate();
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
        long j = hwc.h(this.f).n;
        upb upbVar = this.s;
        if (upbVar.K(j)) {
            return true;
        }
        return upbVar.I() && upbVar.g.size() <= 3;
    }

    public final void n() {
        ws5 ws5Var = this.N;
        if (ws5Var == null) {
            ws5 ws5Var2 = new ws5(getContext(), 1);
            ws5Var2.i(f(l8c.oj));
            ws5Var2.r(true);
            ws5Var2.O = Layout.Alignment.ALIGN_CENTER;
            ws5Var2.p(0.0f, 29.0f);
            this.N = ws5Var2;
            SpannableStringBuilder R2 = cn.R2(xo6.N0("StoriesPremiumHint2").replace('\n', ' '), l8c.pj, 0, new sm3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) R2.getSpans(0, R2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                R2.setSpan(new etc(cn.o()), R2.getSpanStart(clickableSpanArr[0]), R2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ws5 ws5Var3 = this.N;
            ws5Var3.h = ws5.a(R2, ws5Var3.getTextPaint());
            this.N.v(R2);
            this.N.setPadding(cn.M(8.0f), cn.M(24.0f), cn.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, mgf.e(-1, j38.f2, 51));
            }
            ws5Var = this.N;
        }
        if (ws5Var != null) {
            if (ws5Var.c0) {
                tz0.H.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        jd5 jd5Var = kqb.b;
        byte b = 0;
        if (jd5Var != null) {
            jd5Var.d(l8c.v0(null, l8c.Uk, false), l8c.v0(null, l8c.Vk, false), 0, 0);
        }
        jd5 jd5Var2 = kqb.c;
        if (jd5Var2 != null) {
            jd5Var2.d(l8c.v0(null, l8c.Wk, false), l8c.v0(null, l8c.Xk, false), 0, 0);
        }
        jd5[] jd5VarArr = kqb.a;
        jd5 jd5Var3 = jd5VarArr[0];
        if (jd5Var3 != null) {
            jd5Var3.d(l8c.v0(null, l8c.Sk, false), l8c.v0(null, l8c.Tk, false), 0, 0);
        }
        jd5 jd5Var4 = jd5VarArr[1];
        if (jd5Var4 != null) {
            jd5Var4.d(l8c.v0(null, l8c.Qk, false), l8c.v0(null, l8c.Rk, false), 0, 0);
        }
        if (kqb.d != null) {
            int v0 = l8c.v0(null, l8c.gk, false);
            int v02 = l8c.v0(null, l8c.k7, false);
            kqb.d.d(or2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        c6 c6Var = this.b0;
        if (c6Var != null) {
            c6Var.b();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        cn.e0(this.h, new tm3(textColor, b));
        cn.e0(this.r, new ap0((byte) 9));
        try {
            pn pnVar = this.e0;
            if (pnVar != null) {
                pnVar.k(Integer.valueOf(f(l8c.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        j38.f(this.f).b(this, j38.E5);
        vq4 vq4Var = this.P0;
        vq4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) vq4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.f).n(this, j38.E5);
        vq4 vq4Var = this.P0;
        vq4Var.a = false;
        ((AnimatorSet) vq4Var.d).cancel();
        jy0 jy0Var = this.v0;
        if (jy0Var != null) {
            jy0Var.a();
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
            xm3 xm3Var = this.r;
            int x = (int) xm3Var.getX();
            int y = (int) xm3Var.getY();
            int x2 = (int) (xm3Var.getX() + M);
            int y2 = (int) (xm3Var.getY() + xm3Var.getHeight());
            de1 de1Var = this.M;
            de1Var.getClass();
            RectF rectF = cn.P;
            rectF.set(x, y, x2, y2);
            de1Var.i = false;
            de1Var.c = 0;
            de1Var.a(rectF);
            if (de1Var.b(motionEvent)) {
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
        upb upbVar = this.s;
        if (i != 1) {
            arrayList4.add(new bn3(hwc.h(i2).e()));
            arrayList = upbVar.g;
        } else {
            arrayList = upbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = km3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != hwc.h(i2).e()) {
                arrayList4.add(new bn3(n));
            }
        }
        int size = arrayList4.size();
        if (!upbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(upbVar.C(i == 1), size));
        this.j0 = null;
        boolean H = upbVar.H();
        kp kpVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (upbVar.L(hwc.h(i2).e())) {
                String M0 = xo6.M0(2131743246, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        zvc zvcVar = new zvc();
                        spannableStringBuilder.setSpan(zvcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        zvcVar.a = kpVar;
                        zvcVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) cn.M(50.0f)) ? null : xo6.M0(2131747932, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) cn.M(50.0f)) ? null : xo6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            kpVar.c(this.j0, z && !xo6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((bn3) arrayList2.get(i4)).c != hwc.h(i2).n || m()) {
                arrayList6.add((bn3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        xm3 xm3Var = this.h;
        xm3 xm3Var2 = this.r;
        if (!z) {
            xm3Var.setItemAnimator(null);
            xm3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            xm3Var2.setItemAnimator(this.d);
            xm3Var.setItemAnimator(null);
        } else {
            xm3Var.setItemAnimator(this.V);
            xm3Var2.setItemAnimator(null);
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
        ws5 ws5Var = this.N;
        if (ws5Var != null) {
            ws5Var.setTranslationY(f);
        }
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
