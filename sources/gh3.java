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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class gh3 extends FrameLayout implements fq7, s84 {
    public final mz2 A0;
    public LinearGradient B0;
    public Matrix C0;
    public Paint D0;
    public boolean E0;
    public final float F0;
    public ValueAnimator G0;
    public final ArrayList H;
    public ValueAnimator H0;
    public final ch3 I;
    public float I0;
    public final ch3 J;
    public ValueAnimator J0;
    public final Paint K;
    public float K0;
    public final Paint L;
    public ValueAnimator L0;
    public final vb1 M;
    public float M0;
    public yh5 N;
    public OvershootInterpolator N0;
    public boolean O;
    public AnimatorSet O0;
    public int P;
    public final mi4 P0;
    public int Q;
    public long Q0;
    public float R;
    public Drawable R0;
    public int S;
    public final ArrayList T;
    public final ArrayList U;
    public final wb3 V;
    public final h66 W;
    public final wn0 a;
    public final xo a0;
    public final int b;
    public final d6 b0;
    public final Drawable c;
    public final ImageView c0;
    public final bh3 d;
    public final ImageView d0;
    public int e;
    public final cn e0;
    public final int f;
    public final ArrayList f0;
    public float g0;
    public final zg3 h;
    public float h0;
    public final dk3 i0;
    public CharSequence j0;
    public boolean k0;
    public int l0;
    public SpannableStringBuilder m0;
    public r39 n;
    public ValueAnimator n0;
    public eh3 o0;
    public boolean p0;
    public boolean q0;
    public final zg3 r;
    public float r0;
    public final o3b s;
    public int s0;
    public fh3 t0;
    public a u0;
    public qw0 v0;
    public final ArrayList w;
    public float w0;
    public final ArrayList x;
    public final float x0;
    public final ArrayList y;
    public final float y0;
    public final float z0;

    public gh3(Context context, dk3 dk3Var, int i, int i2) {
        super(context);
        this.a = new wn0(1, this, q33.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.H = new ArrayList();
        xi3 xi3Var = (xi3) this;
        byte b = 0;
        ch3 ch3Var = new ch3(xi3Var, false);
        this.I = ch3Var;
        byte b2 = 1;
        ch3 ch3Var2 = new ch3(xi3Var, true);
        this.J = ch3Var2;
        Paint paint = new Paint();
        this.K = new Paint(1);
        this.L = new Paint(1);
        vb1 vb1Var = new vb1(this);
        this.M = vb1Var;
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
        this.A0 = new mz2((byte) 11);
        this.F0 = 0.3f;
        this.I0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.N0 = new OvershootInterpolator(0.95f);
        mi4 mi4Var = new mi4(this);
        this.P0 = mi4Var;
        this.b = i2;
        this.f = i;
        this.i0 = dk3Var;
        this.w0 = pm.M(68.0f);
        this.s = rd7.w1(i).S1();
        zg3 zg3Var = new zg3(xi3Var, context, b);
        this.h = zg3Var;
        zg3Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        zg3Var.setClipToPadding(false);
        zg3Var.setClipChildren(false);
        vb1Var.h = new wg3(xi3Var, b);
        ud udVar = new ud(xi3Var, (byte) 26);
        vb1Var.l = true;
        vb1Var.j = udVar;
        zg3Var.l(new un2(xi3Var, (byte) 7));
        wb3 wb3Var = new wb3();
        this.V = wb3Var;
        wb3Var.C = false;
        wb3Var.n(150L);
        wb3Var.m = false;
        zg3Var.setItemAnimator(wb3Var);
        h66 h66Var = new h66(0, false);
        this.W = h66Var;
        zg3Var.setLayoutManager(h66Var);
        zg3Var.setOnItemClickListener(new t(xi3Var, (byte) 21));
        zg3Var.setOnItemLongClickListener(new ql2(xi3Var, (byte) 23));
        zg3Var.setAdapter(ch3Var);
        addView(zg3Var, f2i.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        xo xoVar = new xo(getContext(), true, true, false);
        this.a0 = xoVar;
        xoVar.setGravity(3);
        xoVar.setTextColor(getTextLogoColor());
        xoVar.setTypeface(pm.o());
        xoVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        xoVar.setTextSize(pm.M((pm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        xoVar.setImportantForAccessibility(1);
        xoVar.setFocusableInTouchMode(true);
        addView(xoVar, f2i.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.c0 = imageView;
        imageView.setContentDescription(md6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, f2i.c(22.0f, 90));
        cn cnVar = new cn(pm.M(26.0f), null);
        this.e0 = cnVar;
        cnVar.a = true;
        cnVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.d0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(cnVar);
        addView(imageView2, f2i.c(40.0f, 40));
        d6 d6Var = new d6(xi3Var, context, mi4Var);
        this.b0 = d6Var;
        addView(d6Var, f2i.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        zg3 zg3Var2 = new zg3(xi3Var, getContext(), b2);
        this.r = zg3Var2;
        getContext();
        zg3Var2.setLayoutManager(new h66(0, false));
        zg3Var2.i(new ah3(b));
        bh3 bh3Var = new bh3();
        this.d = bh3Var;
        bh3Var.C = false;
        bh3Var.m = false;
        zg3Var2.setItemAnimator(bh3Var);
        zg3Var2.setAdapter(ch3Var2);
        zg3Var2.setClipChildren(false);
        addView(zg3Var2, f2i.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(eve.u8) : f(eve.J8);
    }

    private int getTextLogoColor() {
        return f(eve.Pl);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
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
                pm.h3(new ug3(this, b));
            }
            int i2 = this.S;
            zg3 zg3Var = this.r;
            zg3 zg3Var2 = this.h;
            if (i2 == 0) {
                pm.e0(zg3Var2, new rn0((byte) 7));
                zg3Var.setVisibility(4);
                zg3Var2.setVisibility(0);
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
                        if (((dh3) arrayList2.get(i4)).c != yhf.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((dh3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    zg3Var.setVisibility(4);
                    zg3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    zg3Var.setVisibility(0);
                    zg3Var2.setVisibility(4);
                    this.W.g1(0, 0);
                    ff7 ff7Var = rd7.w1(i3).S1().K;
                    pm.r(ff7Var);
                    ff7Var.run();
                    qw0 qw0Var = this.v0;
                    if (qw0Var != null) {
                        qw0Var.a();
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
        h66 h66Var = this.W;
        int M02 = h66Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        o3b o3bVar = this.s;
        if (M02 > size || ((M0 = h66Var.M0() + 9) < arrayList.size() && o3bVar.D(0, ((dh3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!o3bVar.z) {
                    return;
                }
            } else if (!o3bVar.p) {
                return;
            }
            o3bVar.S(z);
        }
    }

    public final void d() {
        float a = s3i.a(Math.min(this.R, this.h0), 0.0f, 1.0f);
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.E5 && this.p0) {
            p(getVisibility() == 0, false);
            pm.h3(new ug3(this, (byte) 2));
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
        zg3 zg3Var;
        float f3;
        float f4;
        zg3 zg3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        zg3 zg3Var3;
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
        zg3 zg3Var4 = this.h;
        zg3Var4.setTranslationY(V14);
        zg3 zg3Var5 = this.r;
        zg3Var5.setTranslationY(V14);
        zg3Var5.setTranslationX(this.w0);
        int i4 = 0;
        while (true) {
            arrayList = this.T;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((fh3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.S;
        int i6 = -1;
        ArrayList arrayList2 = this.U;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < zg3Var4.getChildCount(); i7++) {
                fh3 fh3Var = (fh3) zg3Var4.getChildAt(i7);
                i = fh3Var.I == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(fh3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.S == 2 ? 0 : -1;
        }
        int i8 = this.S;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            zg3Var = zg3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < zg3Var5.getChildCount(); i9++) {
                float x = ((fh3) zg3Var5.getChildAt(i9)).getX() + zg3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                h66 h66Var = this.W;
                i = h66Var.H0();
                if (i == -1) {
                    i = h66Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            zg3Var4.setAlpha(1.0f - Utilities.i(this.R / this.F0, 1.0f, 0.0f));
            this.s0 = -1;
            if (this.r0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < zg3Var4.getChildCount()) {
                    View childAt = zg3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((dh3) this.y.get(U)).c != yhf.h(this.f).n) {
                            this.t0 = (fh3) childAt;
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
            while (i12 < zg3Var4.getChildCount()) {
                fh3 fh3Var2 = (fh3) zg3Var4.getChildAt(i12);
                fh3Var2.setClipInParent(false);
                a4b a4bVar = fh3Var2.S;
                int U2 = RecyclerView.U(fh3Var2);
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
                        fh3Var2.d(f17, this.h0, this.r0, this.s0 != fh3Var2.b);
                        a4bVar.g = 0.0f;
                        RectF rectF = a4bVar.F;
                        a4bVar.h = 0.0f;
                        a4bVar.i = 0.0f;
                        a4bVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            zg3Var3 = zg3Var4;
                            a4bVar.k = false;
                        } else {
                            fh3 fh3Var3 = (fh3) zg3Var4.getChildAt(i12 - 1);
                            if (fh3Var3 != null) {
                                a4b a4bVar2 = fh3Var3.S;
                                float M2 = pm.M(48.0f);
                                float M3 = pm.M(26.33f);
                                z3 = z2;
                                float V15 = (pm.V1(M2, M3, fh3Var3.N) + pm.M(8.0f)) / f3;
                                float V16 = (pm.V1(M2, M3, fh3Var2.N) + pm.M(8.0f)) / f3;
                                float x2 = fh3Var3.getX() + a4bVar2.F.centerX();
                                float y = fh3Var3.getY() + a4bVar2.F.centerY();
                                float x3 = fh3Var2.getX() + rectF.centerX();
                                float y2 = fh3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    zg3Var3 = zg3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    a4bVar2.g = degrees2 - f21;
                                    a4bVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    a4bVar.i = f22;
                                    a4bVar.j = abs;
                                } else {
                                    f7 = f17;
                                    zg3Var3 = zg3Var4;
                                    a4bVar2.g = 0.0f;
                                    a4bVar2.h = 0.0f;
                                    a4bVar.i = 0.0f;
                                    a4bVar.j = 0.0f;
                                }
                                a4bVar2.k = false;
                                a4bVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                zg3Var3 = zg3Var4;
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
                                int i15 = fh3Var2.b;
                                int i16 = this.s0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = pm.V1(f24 - fh3Var2.getLeft(), f12, 1.0f - this.M0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = pm.V1(f24 - fh3Var2.getLeft(), f12, 1.0f - this.M0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = pm.V1(0.0f, f24 - fh3Var2.getLeft(), this.N0.getInterpolation(this.I0));
                        }
                        float a = s3i.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = pm.V1(f9, f2 - f5, q33.h.getInterpolation(this.R));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = pm.V1(f9, (f2 - f5) * 0.65f, q33.h.getInterpolation(this.R));
                            } else {
                                f11 = f9;
                                float f25 = (fh3Var2.b == this.s0 || this.r0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = pm.V1(i2 == 0 ? pm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? pm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                                if (this.R > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        fh3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        fh3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        fh3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    fh3Var2.a = z4;
                                    fh3Var2.d = U2 == i;
                                    fh3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    fh3Var2.setTranslationX(V12);
                                    fh3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(fh3Var2);
                                    }
                                } else if (zg3Var3.getItemAnimator() == null || !zg3Var3.getItemAnimator().k()) {
                                    if (this.r0 > 0.0f) {
                                        int i17 = fh3Var2.b;
                                        int i18 = this.s0;
                                        if (i17 < i18) {
                                            fh3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            fh3Var2.setAlpha(f23);
                                        } else {
                                            fh3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        fh3Var2.setAlpha(1.0f);
                                    }
                                    fh3Var2.setTranslationX(V12);
                                    fh3Var2.setTranslationY(V17);
                                }
                                if (fh3Var2.a) {
                                    float M4 = (pm.M(70.0f) / f3) + (fh3Var2.getMeasuredWidth() / f3) + fh3Var2.getX() + zg3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        zg3Var4 = zg3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                zg3Var4 = zg3Var3;
                            }
                        }
                        f11 = V13;
                        if (fh3Var2.b == this.s0) {
                        }
                        float V172 = pm.V1(i2 == 0 ? pm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? pm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a);
                        if (this.R > 0.0f) {
                        }
                        if (fh3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        zg3Var4 = zg3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                fh3Var2.d(f17, this.h0, this.r0, this.s0 != fh3Var2.b);
                a4bVar.g = 0.0f;
                RectF rectF2 = a4bVar.F;
                a4bVar.h = 0.0f;
                a4bVar.i = 0.0f;
                a4bVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                zg3Var3 = zg3Var4;
                a4bVar.k = false;
                M = pm.M(16.0f) * Utilities.i((this.r0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.w0;
                if (this.E0) {
                }
                float a2 = s3i.a((this.g0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (fh3Var2.b == this.s0) {
                }
                float V1722 = pm.V1(i2 == 0 ? pm.V1(f25, f2 - f5, this.K0) : i2 == 1 ? pm.V1(f25, (f2 - f5) * f10, this.K0) : 0.0f, f11, a2);
                if (this.R > 0.0f) {
                }
                if (fh3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                zg3Var4 = zg3Var3;
            }
            f4 = f16;
            zg3Var = zg3Var4;
        }
        if (this.N != null) {
            float Y1 = pm.Y1(q33.g.getInterpolation(this.R), 29, 74);
            zg3Var2 = zg3Var;
            z = false;
            if (zg3Var.getChildCount() > 0) {
                Y1 += zg3Var2.getChildAt(0).getLeft();
            }
            this.N.p(0.0f, Y1);
        } else {
            zg3Var2 = zg3Var;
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
            float i19 = sr2.i(V18, f3, pm.V1((M6 / f3) - V18, 0.0f, f26), -M6) + pm.M(12.0f) + f4;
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
                fh3 fh3Var4 = (fh3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(fh3Var4.getX() + zg3Var2.getX(), fh3Var4.getY() + zg3Var2.getY());
                fh3Var4.draw(canvas2);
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

    public final fh3 e(long j) {
        zg3 zg3Var = this.S == 2 ? this.r : this.h;
        for (int i = 0; i < zg3Var.getChildCount(); i++) {
            View childAt = zg3Var.getChildAt(i);
            if (childAt instanceof fh3) {
                fh3 fh3Var = (fh3) childAt;
                if (fh3Var.I == j) {
                    return fh3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        dk3 dk3Var = this.i0;
        return (dk3Var == null || dk3Var.getResourceProvider() == null) ? eve.v0(null, i, false) : dk3Var.getThemedColor(i);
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

    public yh5 getPremiumHint() {
        return this.N;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(yhf.h(this.f).n));
            this.i0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, w3b.a(this.r), false);
        }
    }

    public final void i(fh3 fh3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.L0) != null && valueAnimator.isRunning()) || fh3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = fh3Var.J;
        o3b o3bVar = this.s;
        if (z2 && !o3bVar.I()) {
            if (rd7.w1(this.f).p5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (o3bVar.J(fh3Var.I) || o3bVar.L(fh3Var.I)) {
            nmc x = o3bVar.x(fh3Var.I);
            long j = fh3Var.I;
            qw0 qw0Var = this.v0;
            if (qw0Var != null) {
                qw0Var.a();
                this.v0 = null;
            }
            ge2 ge2Var = new ge2((Object) this, (Object) fh3Var, j, (byte) 21);
            if (z) {
                ge2Var.run();
                return;
            }
            qw0 n = c4b.n(x, ge2Var);
            fh3Var.e = n;
            this.v0 = n;
            if (n != null) {
                o3bVar.g0(fh3Var.I, true);
            }
        }
    }

    public final void j(long j) {
        fh3 fh3Var;
        dz n;
        dk3 dk3Var = this.i0;
        int i = this.f;
        if (j == 0 && (n = rd7.w1(i).S1().n()) != null && n.a(i, 1)) {
            dk3Var.showDialog(new u56(n.b(), this.f, null, getContext(), this.i0));
            return;
        }
        int i2 = 0;
        while (true) {
            zg3 zg3Var = this.h;
            if (i2 >= zg3Var.getChildCount()) {
                fh3Var = null;
                break;
            }
            fh3Var = (fh3) zg3Var.getChildAt(i2);
            if (j != 0) {
                if (fh3Var.I == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (fh3Var.J) {
                break;
            } else {
                i2++;
            }
        }
        if (fh3Var == null) {
            return;
        }
        if (j == 0) {
            e9b.D(dk3Var.getParentActivity(), i).R(a9b.c(fh3Var));
            return;
        }
        ave resourceProvider = dk3Var != null ? dk3Var.getResourceProvider() : null;
        bf bfVar = new bf(3, resourceProvider, getContext());
        bfVar.r(500L);
        rd7.w1(i).S1().j(j, new tbf((Object) this, (Object) bfVar, j, (Object) fh3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((dh3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            h66 h66Var = this.W;
            if (i < h66Var.H0()) {
                h66Var.g1(i, 0);
                return true;
            }
            if (i > h66Var.L0()) {
                h66Var.h1(i, 0, true);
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
                    pm.e0(this.h, new rn0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.h0, z2 ? 1.0f : 0.0f);
                this.G0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: tg3
                    public final /* synthetic */ gh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        gh3 gh3Var = this.b;
                        switch (b4) {
                            case 0:
                                gh3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gh3Var.b();
                                break;
                            case 1:
                                gh3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                gh3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                gh3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gh3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setInterpolator(q33.h);
                float f2 = this.g0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.J0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: tg3
                    public final /* synthetic */ gh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        gh3 gh3Var = this.b;
                        switch (b4) {
                            case 0:
                                gh3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gh3Var.b();
                                break;
                            case 1:
                                gh3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                gh3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                gh3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                gh3Var.invalidate();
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
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: tg3
                        public final /* synthetic */ gh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            gh3 gh3Var = this.b;
                            switch (b4) {
                                case 0:
                                    gh3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gh3Var.b();
                                    break;
                                case 1:
                                    gh3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    gh3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    gh3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gh3Var.invalidate();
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
                    this.L0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: tg3
                        public final /* synthetic */ gh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            gh3 gh3Var = this.b;
                            switch (b42) {
                                case 0:
                                    gh3Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gh3Var.b();
                                    break;
                                case 1:
                                    gh3Var.K0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    gh3Var.I0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    gh3Var.M0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    gh3Var.invalidate();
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
        long j = yhf.h(this.f).n;
        o3b o3bVar = this.s;
        if (o3bVar.K(j)) {
            return true;
        }
        return o3bVar.I() && o3bVar.g.size() <= 3;
    }

    public final void n() {
        yh5 yh5Var = this.N;
        if (yh5Var == null) {
            yh5 yh5Var2 = new yh5(getContext(), 1);
            yh5Var2.i(f(eve.oj));
            yh5Var2.r(true);
            yh5Var2.O = Layout.Alignment.ALIGN_CENTER;
            yh5Var2.p(0.0f, 29.0f);
            this.N = yh5Var2;
            SpannableStringBuilder S2 = pm.S2(md6.N0("StoriesPremiumHint2").replace('\n', ' '), eve.pj, 0, new ug3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) S2.getSpans(0, S2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                S2.setSpan(new wef(pm.o()), S2.getSpanStart(clickableSpanArr[0]), S2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            yh5 yh5Var3 = this.N;
            yh5Var3.h = yh5.a(S2, yh5Var3.getTextPaint());
            this.N.v(S2);
            this.N.setPadding(pm.M(8.0f), pm.M(24.0f), pm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.N, f2i.e(-1, jq7.f2, 51));
            }
            yh5Var = this.N;
        }
        if (yh5Var != null) {
            if (yh5Var.c0) {
                yx0.H.a();
            }
            this.N.y();
        }
    }

    public final void o() {
        k45 k45Var = c4b.b;
        byte b = 0;
        if (k45Var != null) {
            k45Var.d(eve.v0(null, eve.Uk, false), eve.v0(null, eve.Vk, false), 0, 0);
        }
        k45 k45Var2 = c4b.c;
        if (k45Var2 != null) {
            k45Var2.d(eve.v0(null, eve.Wk, false), eve.v0(null, eve.Xk, false), 0, 0);
        }
        k45[] k45VarArr = c4b.a;
        k45 k45Var3 = k45VarArr[0];
        if (k45Var3 != null) {
            k45Var3.d(eve.v0(null, eve.Sk, false), eve.v0(null, eve.Tk, false), 0, 0);
        }
        k45 k45Var4 = k45VarArr[1];
        if (k45Var4 != null) {
            k45Var4.d(eve.v0(null, eve.Qk, false), eve.v0(null, eve.Rk, false), 0, 0);
        }
        if (c4b.d != null) {
            int v0 = eve.v0(null, eve.gk, false);
            int v02 = eve.v0(null, eve.k7, false);
            c4b.d.d(im2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.a0.setTextColor(getTextLogoColor());
        d6 d6Var = this.b0;
        if (d6Var != null) {
            d6Var.b();
        }
        this.c0.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        pm.e0(this.h, new vg3(textColor, b));
        pm.e0(this.r, new rn0((byte) 9));
        try {
            cn cnVar = this.e0;
            if (cnVar != null) {
                cnVar.k(Integer.valueOf(f(eve.ii)));
            }
            ImageView imageView = this.d0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        jq7.f(this.f).b(this, jq7.E5);
        mi4 mi4Var = this.P0;
        mi4Var.b = true;
        AnimatorSet animatorSet = (AnimatorSet) mi4Var.e;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.e0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.f).n(this, jq7.E5);
        mi4 mi4Var = this.P0;
        mi4Var.b = false;
        ((AnimatorSet) mi4Var.e).cancel();
        qw0 qw0Var = this.v0;
        if (qw0Var != null) {
            qw0Var.a();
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
            zg3 zg3Var = this.r;
            int x = (int) zg3Var.getX();
            int y = (int) zg3Var.getY();
            int x2 = (int) (zg3Var.getX() + M);
            int y2 = (int) (zg3Var.getY() + zg3Var.getHeight());
            vb1 vb1Var = this.M;
            vb1Var.getClass();
            RectF rectF = pm.P;
            rectF.set(x, y, x2, y2);
            vb1Var.i = false;
            vb1Var.c = 0;
            vb1Var.a(rectF);
            if (vb1Var.b(motionEvent)) {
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
        o3b o3bVar = this.s;
        if (i != 1) {
            arrayList4.add(new dh3(yhf.h(i2).e()));
            arrayList = o3bVar.g;
        } else {
            arrayList = o3bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = pth.n(((nmc) arrayList.get(i3)).peer);
            if (n != yhf.h(i2).e()) {
                arrayList4.add(new dh3(n));
            }
        }
        int size = arrayList4.size();
        if (!o3bVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(o3bVar.C(i == 1), size));
        this.j0 = null;
        boolean H = o3bVar.H();
        xo xoVar = this.a0;
        if (H) {
            arrayList2 = arrayList4;
            if (o3bVar.L(yhf.h(i2).e())) {
                String M0 = md6.M0(2131743151, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.m0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        phf phfVar = new phf();
                        spannableStringBuilder.setSpan(phfVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        phfVar.a = xoVar;
                        phfVar.n = true;
                        this.m0 = spannableStringBuilder;
                    }
                    this.j0 = spannableStringBuilder;
                } else {
                    this.j0 = M0;
                }
            } else {
                this.j0 = this.w0 < ((float) pm.M(50.0f)) ? null : md6.M0(2131747902, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.j0 = this.w0 < ((float) pm.M(50.0f)) ? null : md6.G(max, "Stories", new Object[0]);
        }
        if (this.k0) {
            z3 = true;
        } else {
            z3 = true;
            xoVar.c(this.j0, z && !md6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.j0) || this.k0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((dh3) arrayList2.get(i4)).c != yhf.h(i2).n || m()) {
                arrayList6.add((dh3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        zg3 zg3Var = this.h;
        zg3 zg3Var2 = this.r;
        if (!z) {
            zg3Var.setItemAnimator(null);
            zg3Var2.setItemAnimator(null);
        } else if (this.S == 2) {
            zg3Var2.setItemAnimator(this.d);
            zg3Var.setItemAnimator(null);
        } else {
            zg3Var.setItemAnimator(this.V);
            zg3Var2.setItemAnimator(null);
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
        yh5 yh5Var = this.N;
        if (yh5Var != null) {
            yh5Var.setTranslationY(f);
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
