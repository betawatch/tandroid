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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class bh3 extends FrameLayout implements hq7, d94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final xg3 F;
    public float F0;
    public final xg3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final bb1 J;
    public float J0;
    public ni5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final zi4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final lc3 S;
    public final e76 T;
    public final in U;
    public final c6 V;
    public final ImageView W;
    public final fm0 a;
    public final ImageView a0;
    public final int b;
    public final ul b0;
    public final Drawable c;
    public final ArrayList c0;
    public final wg3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final gk3 f0;
    public CharSequence g0;
    public final vg3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public zg3 l0;
    public boolean m0;
    public u59 n;
    public boolean n0;
    public float o0;
    public int p0;
    public ah3 q0;
    public final vg3 r;
    public a r0;
    public final z9b s;
    public pv0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final p03 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public bh3(Context context, gk3 gk3Var, int i, int i2) {
        super(context);
        this.a = new fm0(1, this, v43.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        ui3 ui3Var = (ui3) this;
        byte b = 0;
        xg3 xg3Var = new xg3(ui3Var, false);
        this.F = xg3Var;
        byte b2 = 1;
        xg3 xg3Var2 = new xg3(ui3Var, true);
        this.G = xg3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        bb1 bb1Var = new bb1(this);
        this.J = bb1Var;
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
        this.x0 = new p03((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        zi4 zi4Var = new zi4(this);
        this.M0 = zi4Var;
        this.b = i2;
        this.f = i;
        this.f0 = gk3Var;
        this.t0 = hl.M(68.0f);
        this.s = ef7.s1(i).O1();
        vg3 vg3Var = new vg3(ui3Var, context, b);
        this.h = vg3Var;
        vg3Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        vg3Var.setClipToPadding(false);
        vg3Var.setClipChildren(false);
        bb1Var.h = new sg3(ui3Var, b);
        kc kcVar = new kc(ui3Var, (byte) 27);
        bb1Var.l = true;
        bb1Var.j = kcVar;
        vg3Var.j(new dp2(ui3Var, (byte) 5));
        lc3 lc3Var = new lc3();
        this.S = lc3Var;
        lc3Var.C = false;
        lc3Var.n(150L);
        lc3Var.m = false;
        vg3Var.setItemAnimator(lc3Var);
        e76 e76Var = new e76(0, false);
        this.T = e76Var;
        vg3Var.setLayoutManager(e76Var);
        vg3Var.setOnItemClickListener(new u(ui3Var, (byte) 20));
        vg3Var.setOnItemLongClickListener(new hu2(ui3Var, (byte) 21));
        vg3Var.setAdapter(xg3Var);
        addView(vg3Var, rwe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        in inVar = new in(getContext(), true, true, false);
        this.U = inVar;
        inVar.setGravity(3);
        inVar.setTextColor(getTextLogoColor());
        inVar.setTypeface(hl.o());
        inVar.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        inVar.setTextSize(hl.M((hl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        inVar.setImportantForAccessibility(1);
        inVar.setFocusableInTouchMode(true);
        addView(inVar, rwe.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(xd6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, rwe.c(22.0f, 90));
        ul ulVar = new ul(hl.M(26.0f), null);
        this.b0 = ulVar;
        ulVar.a = true;
        ulVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(ulVar);
        addView(imageView2, rwe.c(40.0f, 40));
        c6 c6Var = new c6(ui3Var, context, zi4Var);
        this.V = c6Var;
        addView(c6Var, rwe.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hl.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        vg3 vg3Var2 = new vg3(ui3Var, getContext(), b2);
        this.r = vg3Var2;
        getContext();
        vg3Var2.setLayoutManager(new e76(0, false));
        vg3Var2.i(new dr1(b2));
        wg3 wg3Var = new wg3();
        this.d = wg3Var;
        wg3Var.C = false;
        wg3Var.m = false;
        vg3Var2.setItemAnimator(wg3Var);
        vg3Var2.setAdapter(xg3Var2);
        vg3Var2.setClipChildren(false);
        addView(vg3Var2, rwe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(xrb.A8) : f(xrb.P8);
    }

    private int getTextLogoColor() {
        return f(xrb.Xl);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 1) {
            d();
        }
    }

    public final void b() {
        this.O = 1.0f - hl.S1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                hl.d3(new qg3(this, b));
            }
            int i2 = this.P;
            vg3 vg3Var = this.r;
            vg3 vg3Var2 = this.h;
            if (i2 == 0) {
                hl.e0(vg3Var2, new bm0((byte) 7));
                vg3Var.setVisibility(4);
                vg3Var2.setVisibility(0);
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
                        if (((yg3) arrayList2.get(i4)).c != wec.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((yg3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    vg3Var.setVisibility(4);
                    vg3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    vg3Var.setVisibility(0);
                    vg3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    yg7 yg7Var = ef7.s1(i3).O1().K;
                    hl.r(yg7Var);
                    yg7Var.run();
                    pv0 pv0Var = this.s0;
                    if (pv0Var != null) {
                        pv0Var.a();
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
        e76 e76Var = this.T;
        int M02 = e76Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        z9b z9bVar = this.s;
        if (M02 > size || ((M0 = e76Var.M0() + 9) < arrayList.size() && z9bVar.D(0, ((yg3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!z9bVar.z) {
                    return;
                }
            } else if (!z9bVar.p) {
                return;
            }
            z9bVar.S(z);
        }
    }

    public final void d() {
        float a = xxe.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        in inVar = this.U;
        if (inVar != null) {
            inVar.setAlpha(f3);
            inVar.setVisibility(f3 > 0.0f ? 0 : 8);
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

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.y5 && this.m0) {
            p(getVisibility() == 0, false);
            hl.d3(new qg3(this, (byte) 2));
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
        vg3 vg3Var;
        float f3;
        float f4;
        vg3 vg3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        vg3 vg3Var3;
        float M;
        float f8;
        float S1;
        float f9;
        float S12;
        int i2;
        float f10;
        float f11;
        float S13;
        float f12;
        float f13;
        int S;
        canvas.save();
        int i3 = this.M;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - hl.M(4.0f);
        float f14 = 0.0f;
        float S14 = hl.S1(0.0f, measuredHeight, this.d0);
        vg3 vg3Var4 = this.h;
        vg3Var4.setTranslationY(S14);
        vg3 vg3Var5 = this.r;
        vg3Var5.setTranslationY(S14);
        vg3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((ah3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < vg3Var4.getChildCount(); i7++) {
                ah3 ah3Var = (ah3) vg3Var4.getChildAt(i7);
                i = ah3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(ah3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = S14;
            vg3Var = vg3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < vg3Var5.getChildCount(); i9++) {
                float x = ((ah3) vg3Var5.getChildAt(i9)).getX() + vg3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                e76 e76Var = this.T;
                i = e76Var.H0();
                if (i == -1) {
                    i = e76Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            vg3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < vg3Var4.getChildCount()) {
                    View childAt = vg3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = S14;
                    } else {
                        f13 = S14;
                        if (((yg3) this.y.get(S)).c != wec.h(this.f).n) {
                            this.q0 = (ah3) childAt;
                            i10 = S;
                        }
                    }
                    i11++;
                    S14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = S14;
                this.p0 = i10;
            } else {
                f2 = S14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < vg3Var4.getChildCount()) {
                ah3 ah3Var2 = (ah3) vg3Var4.getChildAt(i12);
                ah3Var2.setClipInParent(false);
                mab mabVar = ah3Var2.P;
                int S2 = RecyclerView.S(ah3Var2);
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
                        ah3Var2.d(f17, this.e0, this.o0, this.p0 != ah3Var2.b);
                        mabVar.g = 0.0f;
                        RectF rectF = mabVar.F;
                        mabVar.h = 0.0f;
                        mabVar.i = 0.0f;
                        mabVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            vg3Var3 = vg3Var4;
                            mabVar.k = false;
                        } else {
                            ah3 ah3Var3 = (ah3) vg3Var4.getChildAt(i12 - 1);
                            if (ah3Var3 != null) {
                                mab mabVar2 = ah3Var3.P;
                                float M2 = hl.M(48.0f);
                                float M3 = hl.M(26.33f);
                                z3 = z2;
                                float S15 = (hl.S1(M2, M3, ah3Var3.K) + hl.M(8.0f)) / f3;
                                float S16 = (hl.S1(M2, M3, ah3Var2.K) + hl.M(8.0f)) / f3;
                                float x2 = ah3Var3.getX() + mabVar2.F.centerX();
                                float y = ah3Var3.getY() + mabVar2.F.centerY();
                                float x3 = ah3Var2.getX() + rectF.centerX();
                                float y2 = ah3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < S15 + S16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    vg3Var3 = vg3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    mabVar2.g = degrees2 - f21;
                                    mabVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    mabVar.i = f22;
                                    mabVar.j = abs;
                                } else {
                                    f7 = f17;
                                    vg3Var3 = vg3Var4;
                                    mabVar2.g = 0.0f;
                                    mabVar2.h = 0.0f;
                                    mabVar.i = 0.0f;
                                    mabVar.j = 0.0f;
                                }
                                mabVar2.k = false;
                                mabVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                vg3Var3 = vg3Var4;
                            }
                        }
                        M = hl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (S2 > i) {
                            f8 = 0.0f;
                            S1 = 0.0f;
                        } else if (S2 == i + 1) {
                            S1 = hl.S1(hl.M(16.0f), 0.0f, this.O) + ((hl.M(16.0f) * f7) - hl.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            S1 = hl.S1(hl.M(32.0f), 0.0f, this.O) + (((hl.M(16.0f) * f7) + hl.M(16.0f)) - hl.O(0.5f));
                        }
                        float f24 = S1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = ah3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                S12 = hl.S1(f24 - ah3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            S12 = hl.S1(f24 - ah3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            S12 = hl.S1(0.0f, f24 - ah3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = xxe.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            S13 = hl.S1(f9, f2 - f5, v43.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                S13 = hl.S1(f9, (f2 - f5) * 0.65f, v43.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (ah3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float S17 = hl.S1(i2 == 0 ? hl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? hl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        ah3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        ah3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        ah3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    ah3Var2.a = z4;
                                    ah3Var2.d = S2 == i;
                                    ah3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    ah3Var2.setTranslationX(S12);
                                    ah3Var2.setTranslationY(S17);
                                    if (z4) {
                                        arrayList.add(ah3Var2);
                                    }
                                } else if (vg3Var3.getItemAnimator() == null || !vg3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = ah3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            ah3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            ah3Var2.setAlpha(f23);
                                        } else {
                                            ah3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        ah3Var2.setAlpha(1.0f);
                                    }
                                    ah3Var2.setTranslationX(S12);
                                    ah3Var2.setTranslationY(S17);
                                }
                                if (ah3Var2.a) {
                                    float M4 = (hl.M(70.0f) / f3) + (ah3Var2.getMeasuredWidth() / f3) + ah3Var2.getX() + vg3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        vg3Var4 = vg3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                vg3Var4 = vg3Var3;
                            }
                        }
                        f11 = S13;
                        if (ah3Var2.b == this.p0) {
                        }
                        float S172 = hl.S1(i2 == 0 ? hl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? hl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (ah3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        vg3Var4 = vg3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                ah3Var2.d(f17, this.e0, this.o0, this.p0 != ah3Var2.b);
                mabVar.g = 0.0f;
                RectF rectF2 = mabVar.F;
                mabVar.h = 0.0f;
                mabVar.i = 0.0f;
                mabVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                vg3Var3 = vg3Var4;
                mabVar.k = false;
                M = hl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = S1 + this.t0;
                if (this.B0) {
                }
                float a2 = xxe.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = S13;
                if (ah3Var2.b == this.p0) {
                }
                float S1722 = hl.S1(i2 == 0 ? hl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? hl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (ah3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                vg3Var4 = vg3Var3;
            }
            f4 = f16;
            vg3Var = vg3Var4;
        }
        if (this.K != null) {
            float V1 = hl.V1(v43.g.getInterpolation(this.O), 29, 74);
            vg3Var2 = vg3Var;
            z = false;
            if (vg3Var.getChildCount() > 0) {
                V1 += vg3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, V1);
        } else {
            vg3Var2 = vg3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - hl.M(6.0f);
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
            float totalVisibility = c6Var.getTotalVisibility() * (-hl.M(10.0f));
            in inVar = this.U;
            inVar.setPivotX(0.0f);
            inVar.setScaleX(hl.S1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            inVar.setScaleY(hl.S1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((hl.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            inVar.setTranslationY((((hl.M(14.0f) + M5) - ((inVar.getMeasuredHeight() - inVar.getTextHeight()) / f3)) + hl.M(f)) - (c6Var.getTotalVisibility() * hl.M(6.0f)));
            int M6 = hl.M(72.0f);
            float f26 = this.O;
            float S18 = hl.S1(hl.M(48.0f), hl.M(26.33f), f26) / f3;
            float i19 = ls2.i(S18, f3, hl.S1((M6 / f3) - S18, 0.0f, f26), -M6) + hl.M(12.0f) + f4;
            inVar.setTranslationX(i19);
            hn drawable = inVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - hl.M(12.0f));
            drawable.invalidateSelf();
            float translationX = inVar.getTranslationX() + hl.M(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(hl.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (inVar.getTranslationX() - hl.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(hl.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(inVar.getTranslationX());
            c6Var.setTranslationY(M5 + hl.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.P;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                ah3 ah3Var4 = (ah3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(ah3Var4.getX() + vg3Var2.getX(), ah3Var4.getY() + vg3Var2.getY());
                ah3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = hl.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + hl.M(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final ah3 e(long j) {
        vg3 vg3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < vg3Var.getChildCount(); i++) {
            View childAt = vg3Var.getChildAt(i);
            if (childAt instanceof ah3) {
                ah3 ah3Var = (ah3) childAt;
                if (ah3Var.F == j) {
                    return ah3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        gk3 gk3Var = this.f0;
        return (gk3Var == null || gk3Var.getResourceProvider() == null) ? xrb.w0(null, i, false) : gk3Var.getThemedColor(i);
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

    public ni5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(wec.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, hab.a(this.r), false);
        }
    }

    public final void i(ah3 ah3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || ah3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = ah3Var.G;
        z9b z9bVar = this.s;
        if (z2 && !z9bVar.I()) {
            if (ef7.s1(this.f).k5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (z9bVar.J(ah3Var.F) || z9bVar.L(ah3Var.F)) {
            TL_stories.PeerStories x = z9bVar.x(ah3Var.F);
            long j = ah3Var.F;
            pv0 pv0Var = this.s0;
            if (pv0Var != null) {
                pv0Var.a();
                this.s0 = null;
            }
            ef2 ef2Var = new ef2((Object) this, (Object) ah3Var, j, (byte) 20);
            if (z) {
                ef2Var.run();
                return;
            }
            pv0 n = pab.n(x, ef2Var);
            ah3Var.e = n;
            this.s0 = n;
            if (n != null) {
                z9bVar.g0(ah3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        ah3 ah3Var;
        wx n;
        gk3 gk3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = ef7.s1(i).O1().n()) != null && n.a(i, 1)) {
            gk3Var.showDialog(new s66(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            vg3 vg3Var = this.h;
            if (i2 >= vg3Var.getChildCount()) {
                ah3Var = null;
                break;
            }
            ah3Var = (ah3) vg3Var.getChildAt(i2);
            if (j != 0) {
                if (ah3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (ah3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (ah3Var == null) {
            return;
        }
        if (j == 0) {
            qfb.D(gk3Var.getParentActivity(), i).R(lfb.c(ah3Var));
            return;
        }
        trb resourceProvider = gk3Var != null ? gk3Var.getResourceProvider() : null;
        id idVar = new id(3, resourceProvider, getContext());
        idVar.q(500L);
        ef7.s1(i).O1().j(j, new p8c((Object) this, (Object) idVar, j, (Object) ah3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((yg3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            e76 e76Var = this.T;
            if (i < e76Var.H0()) {
                e76Var.g1(i, 0);
                return true;
            }
            if (i > e76Var.L0()) {
                e76Var.h1(i, 0, true);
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
                    hl.e0(this.h, new bm0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pg3
                    public final /* synthetic */ bh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        bh3 bh3Var = this.b;
                        switch (b4) {
                            case 0:
                                bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bh3Var.b();
                                break;
                            case 1:
                                bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bh3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(v43.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pg3
                    public final /* synthetic */ bh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        bh3 bh3Var = this.b;
                        switch (b4) {
                            case 0:
                                bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bh3Var.b();
                                break;
                            case 1:
                                bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                bh3Var.invalidate();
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
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pg3
                        public final /* synthetic */ bh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            bh3 bh3Var = this.b;
                            switch (b4) {
                                case 0:
                                    bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.b();
                                    break;
                                case 1:
                                    bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.invalidate();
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pg3
                        public final /* synthetic */ bh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            bh3 bh3Var = this.b;
                            switch (b42) {
                                case 0:
                                    bh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.b();
                                    break;
                                case 1:
                                    bh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    bh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    bh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    bh3Var.invalidate();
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
        long j = wec.h(this.f).n;
        z9b z9bVar = this.s;
        if (z9bVar.K(j)) {
            return true;
        }
        return z9bVar.I() && z9bVar.g.size() <= 3;
    }

    public final void n() {
        ni5 ni5Var = this.K;
        if (ni5Var == null) {
            ni5 ni5Var2 = new ni5(getContext(), 1);
            ni5Var2.i(f(xrb.wj));
            ni5Var2.q(true);
            ni5Var2.L = Layout.Alignment.ALIGN_CENTER;
            ni5Var2.o(0.0f, 29.0f);
            this.K = ni5Var2;
            SpannableStringBuilder O2 = hl.O2(xd6.N0("StoriesPremiumHint2").replace('\n', ' '), xrb.xj, 0, new qg3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) O2.getSpans(0, O2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                O2.setSpan(new xbc(hl.o()), O2.getSpanStart(clickableSpanArr[0]), O2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            ni5 ni5Var3 = this.K;
            ni5Var3.h = ni5.a(O2, ni5Var3.getTextPaint());
            this.K.u(O2);
            this.K.setPadding(hl.M(8.0f), hl.M(24.0f), hl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, rwe.e(-1, lq7.f2, 51));
            }
            ni5Var = this.K;
        }
        if (ni5Var != null) {
            if (ni5Var.W) {
                yw0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        g35 g35Var = pab.b;
        byte b = 0;
        if (g35Var != null) {
            g35Var.d(xrb.w0(null, xrb.cl, false), xrb.w0(null, xrb.dl, false), 0, 0);
        }
        g35 g35Var2 = pab.c;
        if (g35Var2 != null) {
            g35Var2.d(xrb.w0(null, xrb.el, false), xrb.w0(null, xrb.fl, false), 0, 0);
        }
        g35[] g35VarArr = pab.a;
        g35 g35Var3 = g35VarArr[0];
        if (g35Var3 != null) {
            g35Var3.d(xrb.w0(null, xrb.al, false), xrb.w0(null, xrb.bl, false), 0, 0);
        }
        g35 g35Var4 = g35VarArr[1];
        if (g35Var4 != null) {
            g35Var4.d(xrb.w0(null, xrb.Yk, false), xrb.w0(null, xrb.Zk, false), 0, 0);
        }
        if (pab.d != null) {
            int w0 = xrb.w0(null, xrb.ok, false);
            int w02 = xrb.w0(null, xrb.q7, false);
            pab.d.d(fn2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        hl.e0(this.h, new rg3(textColor, b));
        hl.e0(this.r, new bm0((byte) 9));
        try {
            ul ulVar = this.b0;
            if (ulVar != null) {
                ulVar.k(Integer.valueOf(f(xrb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        lq7.f(this.f).b(this, lq7.y5);
        zi4 zi4Var = this.M0;
        zi4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) zi4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.f).n(this, lq7.y5);
        zi4 zi4Var = this.M0;
        zi4Var.a = false;
        ((AnimatorSet) zi4Var.d).cancel();
        pv0 pv0Var = this.s0;
        if (pv0Var != null) {
            pv0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(hl.M((hl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = hl.M(70.0f);
        hl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = hl.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            vg3 vg3Var = this.r;
            int x = (int) vg3Var.getX();
            int y = (int) vg3Var.getY();
            int x2 = (int) (vg3Var.getX() + M);
            int y2 = (int) (vg3Var.getY() + vg3Var.getHeight());
            bb1 bb1Var = this.J;
            bb1Var.getClass();
            RectF rectF = hl.P;
            rectF.set(x, y, x2, y2);
            bb1Var.i = false;
            bb1Var.c = 0;
            bb1Var.a(rectF);
            if (bb1Var.b(motionEvent)) {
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
        z9b z9bVar = this.s;
        if (i != 1) {
            arrayList4.add(new yg3(wec.h(i2).e()));
            arrayList = z9bVar.g;
        } else {
            arrayList = z9bVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = ig3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != wec.h(i2).e()) {
                arrayList4.add(new yg3(n));
            }
        }
        int size = arrayList4.size();
        if (!z9bVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(z9bVar.C(i == 1), size));
        this.g0 = null;
        boolean H = z9bVar.H();
        in inVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (z9bVar.L(wec.h(i2).e())) {
                String M0 = xd6.M0(2131743447, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        oec oecVar = new oec();
                        spannableStringBuilder.setSpan(oecVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        oecVar.a = inVar;
                        oecVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) hl.M(50.0f)) ? null : xd6.M0(2131748047, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) hl.M(50.0f)) ? null : xd6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            inVar.c(this.g0, z && !xd6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((yg3) arrayList2.get(i4)).c != wec.h(i2).n || m()) {
                arrayList6.add((yg3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        vg3 vg3Var = this.h;
        vg3 vg3Var2 = this.r;
        if (!z) {
            vg3Var.setItemAnimator(null);
            vg3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            vg3Var2.setItemAnimator(this.d);
            vg3Var.setItemAnimator(null);
        } else {
            vg3Var.setItemAnimator(this.S);
            vg3Var2.setItemAnimator(null);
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
        this.o0 = f / hl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        ni5 ni5Var = this.K;
        if (ni5Var != null) {
            ni5Var.setTranslationY(f);
        }
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
