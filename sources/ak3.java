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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ak3 extends FrameLayout implements ax7, lc4 {
    public final b23 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final wj3 I;
    public float I0;
    public final wj3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final qc1 M;
    public float M0;
    public an5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final tm4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final re3 V;
    public final xb6 W;
    public final fo0 a;
    public final vo a0;
    public final int b;
    public final b6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final vj3 d;
    public final ImageView d0;
    public int e;
    public final an e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final tj3 h;
    public float h0;
    public final an3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public nc9 n;
    public ValueAnimator n0;
    public yj3 o0;
    public boolean p0;
    public boolean q0;
    public final tj3 r;
    public float r0;
    public final xfb s;
    public int s0;
    public zj3 t0;
    public a u0;
    public fx0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public ak3(Context context, an3 an3Var, int i, int i2) {
        super(context);
        this.a = new fo0(1, this, i63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        rl3 rl3Var = (rl3) this;
        byte b = 0;
        wj3 wj3Var = new wj3(rl3Var, false);
        this.I = wj3Var;
        byte b2 = 1;
        wj3 wj3Var2 = new wj3(rl3Var, true);
        this.J = wj3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        qc1 qc1Var = new qc1(this);
        this.M = qc1Var;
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
        this.A0 = new b23((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        tm4 tm4Var = new tm4(this);
        this.P0 = tm4Var;
        this.b = i2;
        this.f = i;
        this.i0 = an3Var;
        this.w0 = nm.M(68.0f);
        this.s = mk7.w1(i).S1();
        tj3 tj3Var = new tj3(rl3Var, context, b);
        this.h = tj3Var;
        tj3Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        tj3Var.setClipToPadding(false);
        tj3Var.setClipChildren(false);
        qc1Var.h = new qj3(rl3Var, b);
        sd sdVar = new sd(rl3Var, (byte) 26);
        qc1Var.l = true;
        qc1Var.j = sdVar;
        tj3Var.l(new fq2(rl3Var, (byte) 7));
        re3 re3Var = new re3();
        this.V = re3Var;
        re3Var.C = false;
        re3Var.n(150L);
        re3Var.m = false;
        tj3Var.setItemAnimator(re3Var);
        xb6 xb6Var = new xb6(0, false);
        this.W = xb6Var;
        tj3Var.setLayoutManager(xb6Var);
        tj3Var.setOnItemClickListener(new t(rl3Var, (byte) 21));
        tj3Var.setOnItemLongClickListener(new ao2(rl3Var, (byte) 23));
        tj3Var.setAdapter(wj3Var);
        addView(tj3Var, euh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        vo voVar = new vo(getContext(), true, true, false);
        this.a0 = voVar;
        voVar.setGravity(3);
        voVar.setTextColor(getTextLogoColor());
        voVar.setTypeface(nm.o());
        voVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        voVar.setTextSize(nm.M((nm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        voVar.setImportantForAccessibility(1);
        voVar.setFocusableInTouchMode(true);
        addView(voVar, euh.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(fj6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, euh.c(22.0f, 90));
        an anVar = new an(nm.M(26.0f), null);
        this.e0 = anVar;
        anVar.a = true;
        anVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(anVar);
        addView(imageView2, euh.c(40.0f, 40));
        b6 b6Var = new b6(rl3Var, context, tm4Var);
        this.b0 = b6Var;
        addView(b6Var, euh.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(nm.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        tj3 tj3Var2 = new tj3(rl3Var, getContext(), b2);
        this.r = tj3Var2;
        getContext();
        tj3Var2.setLayoutManager(new xb6(0, false));
        tj3Var2.i(new uj3(b));
        vj3 vj3Var = new vj3();
        this.d = vj3Var;
        vj3Var.C = false;
        vj3Var.m = false;
        tj3Var2.setItemAnimator(vj3Var);
        tj3Var2.setAdapter(wj3Var2);
        tj3Var2.setClipChildren(false);
        addView(tj3Var2, euh.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(yle.u8) : f(yle.J8);
    }

    private int getTextLogoColor() {
        return f(yle.Pl);
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.R = 1.0f - nm.V1(1.0f - this.g0, 1.0f, 1.0f - this.h0);
        d();
        float f = this.R;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.S != i) {
            this.S = i;
            if (i != 1 && this.O) {
                nm.h3(new oj3(this, b));
            }
            int i2 = this.S;
            tj3 tj3Var = this.r;
            tj3 tj3Var2 = this.h;
            if (i2 == 0) {
                nm.e0(tj3Var2, new ao0((byte) 7));
                tj3Var.setVisibility(4);
                tj3Var2.setVisibility(0);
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
                        if (((xj3) arrayList2.get(i4)).c != t9f.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((xj3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    tj3Var.setVisibility(4);
                    tj3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    tj3Var.setVisibility(0);
                    tj3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    yl7 yl7Var = mk7.w1(i3).S1().K;
                    nm.r(yl7Var);
                    yl7Var.run();
                    fx0 fx0Var = this.v0;
                    if (fx0Var != null) {
                        fx0Var.a();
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
        xb6 xb6Var = this.W;
        int M02 = xb6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        xfb xfbVar = this.s;
        if (M02 > size || ((M0 = xb6Var.M0() + 9) < arrayList.size() && xfbVar.D(0, ((xj3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!xfbVar.z) {
                    return;
                }
            } else if (!xfbVar.p) {
                return;
            }
            xfbVar.S(z);
        }
    }

    public final void d() {
        float a = mvh.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        vo voVar = this.a0;
        if (voVar != null) {
            voVar.setAlpha(f3);
            voVar.setVisibility(f3 > 0.0f ? 0 : 8);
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
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.setAlpha(a);
            b6Var.setVisibility(a > 0.0f ? 0 : 8);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.E5 && this.p0) {
            p(getVisibility() == 0, false);
            nm.h3(new oj3(this, (byte) 2));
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
        tj3 tj3Var;
        float f3;
        float f4;
        tj3 tj3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        tj3 tj3Var3;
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
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - nm.M(4.0f);
        float f14 = 0.0f;
        float V14 = nm.V1(0.0f, measuredHeight, this.g0);
        tj3 tj3Var4 = this.h;
        tj3Var4.setTranslationY(V14);
        tj3 tj3Var5 = this.r;
        tj3Var5.setTranslationY(V14);
        tj3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((zj3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < tj3Var4.getChildCount(); i7++) {
                zj3 zj3Var = (zj3) tj3Var4.getChildAt(i7);
                i = zj3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(zj3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            tj3Var = tj3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < tj3Var5.getChildCount(); i9++) {
                float x = ((zj3) tj3Var5.getChildAt(i9)).getX() + tj3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                xb6 xb6Var = this.W;
                i = xb6Var.H0();
                if (i == -1) {
                    i = xb6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            tj3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < tj3Var4.getChildCount()) {
                    View childAt = tj3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((xj3) this.y.get(U)).c != t9f.h(this.f).n) {
                            this.t0 = (zj3) childAt;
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
            while (i12 < tj3Var4.getChildCount()) {
                zj3 zj3Var2 = (zj3) tj3Var4.getChildAt(i12);
                zj3Var2.setClipInParent(false);
                jgb jgbVar = zj3Var2.S;
                int U2 = RecyclerView.U(zj3Var2);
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
                        zj3Var2.d(f17, this.h0, this.r0, this.s0 != zj3Var2.b);
                        jgbVar.g = 0.0f;
                        RectF rectF = jgbVar.F;
                        jgbVar.h = 0.0f;
                        jgbVar.i = 0.0f;
                        jgbVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            tj3Var3 = tj3Var4;
                            jgbVar.k = false;
                        } else {
                            zj3 zj3Var3 = (zj3) tj3Var4.getChildAt(i12 - 1);
                            if (zj3Var3 != null) {
                                jgb jgbVar2 = zj3Var3.S;
                                float M2 = nm.M(48.0f);
                                float M3 = nm.M(26.33f);
                                z3 = z2;
                                float V15 = (nm.V1(M2, M3, zj3Var3.N) + nm.M(8.0f)) / f3;
                                float V16 = (nm.V1(M2, M3, zj3Var2.N) + nm.M(8.0f)) / f3;
                                float x2 = zj3Var3.getX() + jgbVar2.F.centerX();
                                float y = zj3Var3.getY() + jgbVar2.F.centerY();
                                float x3 = zj3Var2.getX() + rectF.centerX();
                                float y2 = zj3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    tj3Var3 = tj3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    jgbVar2.g = degrees2 - f21;
                                    jgbVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    jgbVar.i = f22;
                                    jgbVar.j = abs;
                                } else {
                                    f7 = f17;
                                    tj3Var3 = tj3Var4;
                                    jgbVar2.g = 0.0f;
                                    jgbVar2.h = 0.0f;
                                    jgbVar.i = 0.0f;
                                    jgbVar.j = 0.0f;
                                }
                                jgbVar2.k = false;
                                jgbVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                tj3Var3 = tj3Var4;
                            }
                        }
                        M = nm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (U2 > i) {
                            f8 = 0.0f;
                            V1 = 0.0f;
                        } else if (U2 == i + 1) {
                            V1 = nm.V1(nm.M(16.0f), 0.0f, this.R) + ((nm.M(16.0f) * f7) - nm.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            V1 = nm.V1(nm.M(32.0f), 0.0f, this.R) + (((nm.M(16.0f) * f7) + nm.M(16.0f)) - nm.O(0.5f));
                        }
                        float f24 = V1 + this.w0;
                        if (this.E0) {
                            if (this.r0 > f8) {
                                int i15 = zj3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = nm.V1(f24 - zj3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = nm.V1(f24 - zj3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = nm.V1(0.0f, f24 - zj3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = mvh.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = nm.V1(f9, f2 - f5, i63.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = nm.V1(f9, (f2 - f5) * 0.65f, i63.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (zj3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = nm.V1(i2 == 0 ? nm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? nm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        zj3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        zj3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        zj3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    zj3Var2.a = z4;
                                    zj3Var2.d = U2 == i;
                                    zj3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    zj3Var2.setTranslationX(V12);
                                    zj3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(zj3Var2);
                                    }
                                } else if (tj3Var3.getItemAnimator() == null || !tj3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = zj3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            zj3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            zj3Var2.setAlpha(f23);
                                        } else {
                                            zj3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        zj3Var2.setAlpha(1.0f);
                                    }
                                    zj3Var2.setTranslationX(V12);
                                    zj3Var2.setTranslationY(V17);
                                }
                                if (zj3Var2.a) {
                                    float M4 = (nm.M(70.0f) / f3) + (zj3Var2.getMeasuredWidth() / f3) + zj3Var2.getX() + tj3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        tj3Var4 = tj3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                tj3Var4 = tj3Var3;
                            }
                        }
                        f11 = V13;
                        if (zj3Var2.b == this.s0) {
                        }
                        float V172 = nm.V1(i2 == 0 ? nm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? nm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (zj3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        tj3Var4 = tj3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                zj3Var2.d(f17, this.h0, this.r0, this.s0 != zj3Var2.b);
                jgbVar.g = 0.0f;
                RectF rectF2 = jgbVar.F;
                jgbVar.h = 0.0f;
                jgbVar.i = 0.0f;
                jgbVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                tj3Var3 = tj3Var4;
                jgbVar.k = false;
                M = nm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.w0;
                if (this.E0) {
                }
                float a2 = mvh.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (zj3Var2.b == this.s0) {
                }
                float V1722 = nm.V1(i2 == 0 ? nm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? nm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (zj3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                tj3Var4 = tj3Var3;
            }
            f4 = f16;
            tj3Var = tj3Var4;
        }
        if (this.N != null) {
            float Y1 = nm.Y1(i63.g.getInterpolation(this.R), 29, 74);
            tj3Var2 = tj3Var;
            z = false;
            if (tj3Var.getChildCount() > 0) {
                Y1 += tj3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, Y1);
        } else {
            tj3Var2 = tj3Var;
            z = false;
        }
        float min = Math.min(this.R, this.h0);
        float visibleItemsMeasuredWidthWithAlpha = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) - nm.M(6.0f);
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
            b6 b6Var = this.b0;
            float totalVisibility = b6Var.getTotalVisibility() * (-nm.M(10.0f));
            vo voVar = this.a0;
            voVar.setPivotX(0.0f);
            voVar.setScaleX(nm.V1(1.0f, 0.95f, b6Var.getTotalVisibility()));
            voVar.setScaleY(nm.V1(1.0f, 0.95f, b6Var.getTotalVisibility()));
            float M5 = f2 - ((nm.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            voVar.setTranslationY((((nm.M(14.0f) + M5) - ((voVar.getMeasuredHeight() - voVar.getTextHeight()) / f3)) + nm.M(f)) - (b6Var.getTotalVisibility() * nm.M(6.0f)));
            int M6 = nm.M(72.0f);
            float f26 = this.R;
            float V18 = nm.V1(nm.M(48.0f), nm.M(26.33f), f26) / f3;
            float i19 = eu2.i(V18, f3, nm.V1((M6 / f3) - V18, 0.0f, f26), -M6) + nm.M(12.0f) + f4;
            voVar.setTranslationX(i19);
            uo drawable = voVar.getDrawable();
            drawable.O = (this.u0.I.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - nm.M(12.0f));
            drawable.invalidateSelf();
            float translationX = voVar.getTranslationX() + nm.M(1.0f);
            ImageView imageView = this.c0;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(nm.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (voVar.getTranslationX() - nm.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.d0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(nm.M(11.333f) + M5 + totalVisibility);
            b6Var.setTranslationX(voVar.getTranslationX());
            b6Var.setTranslationY(M5 + nm.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.S;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.A0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                zj3 zj3Var4 = (zj3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(zj3Var4.getX() + tj3Var2.getX(), zj3Var4.getY() + tj3Var2.getY());
                zj3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = nm.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + nm.M(1.0f), getHeight(), this.D0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final zj3 e(long j) {
        tj3 tj3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < tj3Var.getChildCount(); i++) {
            View childAt = tj3Var.getChildAt(i);
            if (childAt instanceof zj3) {
                zj3 zj3Var = (zj3) childAt;
                if (zj3Var.I == j) {
                    return zj3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        an3 an3Var = this.i0;
        return (an3Var == null || an3Var.getResourceProvider() == null) ? yle.v0(null, i, false) : an3Var.getThemedColor(i);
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

    public an5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(t9f.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, fgb.a(this.r), false);
        }
    }

    public final void i(zj3 zj3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || zj3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = zj3Var.J;
        xfb xfbVar = this.s;
        if (z2 && !xfbVar.I()) {
            if (mk7.w1(this.f).p5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (xfbVar.J(zj3Var.I) || xfbVar.L(zj3Var.I)) {
            flc x = xfbVar.x(zj3Var.I);
            long j = zj3Var.I;
            fx0 fx0Var = this.v0;
            if (fx0Var != null) {
                fx0Var.a();
                this.v0 = null;
            }
            og2 og2Var = new og2((Object) this, (Object) zj3Var, j, (byte) 21);
            if (z) {
                og2Var.run();
                return;
            }
            fx0 n = mgb.n(x, og2Var);
            zj3Var.e = n;
            this.v0 = n;
            if (n != null) {
                xfbVar.g0(zj3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        zj3 zj3Var;
        iz n;
        an3 an3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = mk7.w1(i).S1().n()) != null && n.a(i, 1)) {
            an3Var.showDialog(new kb6(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            tj3 tj3Var = this.h;
            if (i2 >= tj3Var.getChildCount()) {
                zj3Var = null;
                break;
            }
            zj3Var = (zj3) tj3Var.getChildAt(i2);
            if (j != 0) {
                if (zj3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (zj3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (zj3Var == null) {
            return;
        }
        if (j == 0) {
            rlb.D(an3Var.getParentActivity(), i).R(nlb.c(zj3Var));
            return;
        }
        ule resourceProvider = an3Var != null ? an3Var.getResourceProvider() : null;
        ze zeVar = new ze(3, resourceProvider, getContext());
        zeVar.r(500L);
        mk7.w1(i).S1().j(j, new k3f((Object) this, (Object) zeVar, j, (Object) zj3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((xj3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            xb6 xb6Var = this.W;
            if (i < xb6Var.H0()) {
                xb6Var.g1(i, 0);
                return true;
            }
            if (i > xb6Var.L0()) {
                xb6Var.h1(i, 0, true);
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
                    nm.e0(this.h, new ao0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nj3
                    public final /* synthetic */ ak3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        ak3 ak3Var = this.b;
                        switch (b4) {
                            case 0:
                                ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ak3Var.b();
                                break;
                            case 1:
                                ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ak3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(i63.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nj3
                    public final /* synthetic */ ak3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        ak3 ak3Var = this.b;
                        switch (b4) {
                            case 0:
                                ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ak3Var.b();
                                break;
                            case 1:
                                ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ak3Var.invalidate();
                                break;
                        }
                    }
                });
                this.J0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.O0 = animatorSet2;
                animatorSet2.addListener(new y7((Object) this, z2, (byte) 27));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.G0);
                arrayList.add(this.J0);
                if (this.E0) {
                    this.O0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                    this.H0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nj3
                        public final /* synthetic */ ak3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            ak3 ak3Var = this.b;
                            switch (b4) {
                                case 0:
                                    ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.b();
                                    break;
                                case 1:
                                    ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.invalidate();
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
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: nj3
                        public final /* synthetic */ ak3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            ak3 ak3Var = this.b;
                            switch (b42) {
                                case 0:
                                    ak3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.b();
                                    break;
                                case 1:
                                    ak3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ak3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ak3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ak3Var.invalidate();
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
        long j = t9f.h(this.f).n;
        xfb xfbVar = this.s;
        if (xfbVar.K(j)) {
            return true;
        }
        return xfbVar.I() && xfbVar.g.size() <= 3;
    }

    public final void n() {
        an5 an5Var = this.N;
        if (an5Var == null) {
            an5 an5Var2 = new an5(getContext(), 1);
            an5Var2.i(f(yle.oj));
            an5Var2.r(true);
            an5Var2.O = Layout.Alignment.ALIGN_CENTER;
            an5Var2.p(0.0f, 29.0f);
            this.N = an5Var2;
            SpannableStringBuilder S2 = nm.S2(fj6.N0("StoriesPremiumHint2").replace('\n', ' '), yle.pj, 0, new oj3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new s6f(nm.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            an5 an5Var3 = this.N;
            an5Var3.h = an5.a(S2, an5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(nm.M(8.0f), nm.M(24.0f), nm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, euh.e(-1, ex7.f2, 51));
            }
            an5Var = this.N;
        }
        if (an5Var != null) {
            if (an5Var.c0) {
                oy0.H.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        b95 b95Var = mgb.b;
        byte b = 0;
        if (b95Var != null) {
            b95Var.d(yle.v0(null, yle.Uk, false), yle.v0(null, yle.Vk, false), 0, 0);
        }
        b95 b95Var2 = mgb.c;
        if (b95Var2 != null) {
            b95Var2.d(yle.v0(null, yle.Wk, false), yle.v0(null, yle.Xk, false), 0, 0);
        }
        b95[] b95VarArr = mgb.a;
        b95 b95Var3 = b95VarArr[0];
        if (b95Var3 != null) {
            b95Var3.d(yle.v0(null, yle.Sk, false), yle.v0(null, yle.Tk, false), 0, 0);
        }
        b95 b95Var4 = b95VarArr[1];
        if (b95Var4 != null) {
            b95Var4.d(yle.v0(null, yle.Qk, false), yle.v0(null, yle.Rk, false), 0, 0);
        }
        if (mgb.d != null) {
            int v0 = yle.v0(null, yle.gk, false);
            int v02 = yle.v0(null, yle.k7, false);
            mgb.d.d(so2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        b6 b6Var = this.b0;
        if (b6Var != null) {
            b6Var.c();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        nm.e0(this.h, new pj3(textColor, b));
        nm.e0(this.r, new ao0((byte) 9));
        try {
            an anVar = this.e0;
            if (anVar != null) {
                anVar.k(Integer.valueOf(f(yle.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        ex7.f(this.f).b(this, ex7.E5);
        tm4 tm4Var = this.P0;
        tm4Var.b = true;
        AnimatorSet animatorSet = (AnimatorSet) tm4Var.e;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.f).n(this, ex7.E5);
        tm4 tm4Var = this.P0;
        tm4Var.b = false;
        ((AnimatorSet) tm4Var.e).cancel();
        fx0 fx0Var = this.v0;
        if (fx0Var != null) {
            fx0Var.a();
            this.v0 = null;
        }
        this.e0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a0.setTextSize(nm.M((nm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.Q = nm.M(70.0f);
        nm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.S == 2) {
            int M = nm.M((this.H.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            tj3 tj3Var = this.r;
            int x = (int) tj3Var.getX();
            int y = (int) tj3Var.getY();
            int x2 = (int) (tj3Var.getX() + M);
            int y2 = (int) (tj3Var.getY() + tj3Var.getHeight());
            qc1 qc1Var = this.M;
            qc1Var.getClass();
            RectF rectF = nm.P;
            rectF.set(x, y, x2, y2);
            qc1Var.i = false;
            qc1Var.c = 0;
            qc1Var.a(rectF);
            if (qc1Var.b(motionEvent)) {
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
        xfb xfbVar = this.s;
        if (i != 1) {
            arrayList4.add(new xj3(t9f.h(i2).e()));
            arrayList = xfbVar.g;
        } else {
            arrayList = xfbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = gj3.n(((flc) arrayList.get(i3)).peer);
            if (n != t9f.h(i2).e()) {
                arrayList4.add(new xj3(n));
            }
        }
        int size = arrayList4.size();
        if (!xfbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(xfbVar.C(i == 1), size));
        this.j0 = null;
        boolean H = xfbVar.H();
        vo voVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (xfbVar.L(t9f.h(i2).e())) {
                String M0 = fj6.M0(2131743215, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        m9f m9fVar = new m9f();
                        spannableStringBuilder.setSpan(m9fVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        m9fVar.a = voVar;
                        m9fVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) nm.M(50.0f)) ? null : fj6.M0(2131747902, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) nm.M(50.0f)) ? null : fj6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            voVar.c(this.j0, z && !fj6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((xj3) arrayList2.get(i4)).c != t9f.h(i2).n || m()) {
                arrayList6.add((xj3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        tj3 tj3Var = this.h;
        tj3 tj3Var2 = this.r;
        if (!z) {
            tj3Var.setItemAnimator(null);
            tj3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            tj3Var2.setItemAnimator(this.d);
            tj3Var.setItemAnimator(null);
        } else {
            tj3Var.setItemAnimator(this.V);
            tj3Var2.setItemAnimator(null);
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
        this.r0 = f / nm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        an5 an5Var = this.N;
        if (an5Var != null) {
            an5Var.setTranslationY(f);
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
