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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ti3 extends FrameLayout implements ut7, wa4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final pi3 F;
    public float F0;
    public final pi3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final fc1 J;
    public float J0;
    public uk5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final dl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ee3 S;
    public final l96 T;
    public final ao U;
    public final c6 V;
    public final ImageView W;
    public final in0 a;
    public final ImageView a0;
    public final int b;
    public final hm b0;
    public final Drawable c;
    public final ArrayList c0;
    public final oi3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final xl3 f0;
    public CharSequence g0;
    public final ni3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public ri3 l0;
    public boolean m0;
    public i99 n;
    public boolean n0;
    public float o0;
    public int p0;
    public si3 q0;
    public final ni3 r;
    public a r0;
    public final vdb s;
    public sw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final g23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public ti3(Context context, xl3 xl3Var, int i, int i2) {
        super(context);
        this.a = new in0(1, this, n63.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        mk3 mk3Var = (mk3) this;
        byte b = 0;
        pi3 pi3Var = new pi3(mk3Var, false);
        this.F = pi3Var;
        byte b2 = 1;
        pi3 pi3Var2 = new pi3(mk3Var, true);
        this.G = pi3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        fc1 fc1Var = new fc1(this);
        this.J = fc1Var;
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
        this.x0 = new g23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        dl4 dl4Var = new dl4(this);
        this.M0 = dl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = xl3Var;
        this.t0 = ul.M(68.0f);
        this.s = qh7.s1(i).O1();
        ni3 ni3Var = new ni3(mk3Var, context, b);
        this.h = ni3Var;
        ni3Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        ni3Var.setClipToPadding(false);
        ni3Var.setClipChildren(false);
        fc1Var.h = new ki3(mk3Var, b);
        uc ucVar = new uc(mk3Var, (byte) 27);
        fc1Var.l = true;
        fc1Var.j = ucVar;
        ni3Var.j(new lq2(mk3Var, (byte) 6));
        ee3 ee3Var = new ee3();
        this.S = ee3Var;
        ee3Var.C = false;
        ee3Var.n(150L);
        ee3Var.m = false;
        ni3Var.setItemAnimator(ee3Var);
        l96 l96Var = new l96(0, false);
        this.T = l96Var;
        ni3Var.setLayoutManager(l96Var);
        ni3Var.setOnItemClickListener(new u(mk3Var, (byte) 20));
        ni3Var.setOnItemLongClickListener(new yv2(mk3Var, (byte) 21));
        ni3Var.setAdapter(pi3Var);
        addView(ni3Var, n0f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        ao aoVar = new ao(getContext(), true, true, false);
        this.U = aoVar;
        aoVar.setGravity(3);
        aoVar.setTextColor(getTextLogoColor());
        aoVar.setTypeface(ul.o());
        aoVar.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        aoVar.setTextSize(ul.M((ul.Q1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        aoVar.setImportantForAccessibility(1);
        aoVar.setFocusableInTouchMode(true);
        addView(aoVar, n0f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(fg6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, n0f.c(22.0f, 90));
        hm hmVar = new hm(ul.M(26.0f), null);
        this.b0 = hmVar;
        hmVar.a = true;
        hmVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(hmVar);
        addView(imageView2, n0f.c(40.0f, 40));
        c6 c6Var = new c6(mk3Var, context, dl4Var);
        this.V = c6Var;
        addView(c6Var, n0f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(ul.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        ni3 ni3Var2 = new ni3(mk3Var, getContext(), b2);
        this.r = ni3Var2;
        getContext();
        ni3Var2.setLayoutManager(new l96(0, false));
        ni3Var2.i(new hs1(b2));
        oi3 oi3Var = new oi3();
        this.d = oi3Var;
        oi3Var.C = false;
        oi3Var.m = false;
        ni3Var2.setItemAnimator(oi3Var);
        ni3Var2.setAdapter(pi3Var2);
        ni3Var2.setClipChildren(false);
        addView(ni3Var2, n0f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(svb.A8) : f(svb.P8);
    }

    private int getTextLogoColor() {
        return f(svb.Vl);
    }

    public final void b() {
        this.O = 1.0f - ul.T1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                ul.e3(new ii3(this, b));
            }
            int i2 = this.P;
            ni3 ni3Var = this.r;
            ni3 ni3Var2 = this.h;
            if (i2 == 0) {
                ul.e0(ni3Var2, new en0((byte) 7));
                ni3Var.setVisibility(4);
                ni3Var2.setVisibility(0);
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
                        if (((qi3) arrayList2.get(i4)).c != uic.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((qi3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ni3Var.setVisibility(4);
                    ni3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ni3Var.setVisibility(0);
                    ni3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    ej7 ej7Var = qh7.s1(i3).O1().K;
                    ul.r(ej7Var);
                    ej7Var.run();
                    sw0 sw0Var = this.s0;
                    if (sw0Var != null) {
                        sw0Var.a();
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
        l96 l96Var = this.T;
        int M02 = l96Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        vdb vdbVar = this.s;
        if (M02 > size || ((M0 = l96Var.M0() + 9) < arrayList.size() && vdbVar.D(0, ((qi3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!vdbVar.z) {
                    return;
                }
            } else if (!vdbVar.p) {
                return;
            }
            vdbVar.S(z);
        }
    }

    public final void d() {
        float a = t1f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        ao aoVar = this.U;
        if (aoVar != null) {
            aoVar.setAlpha(f3);
            aoVar.setVisibility(f3 > 0.0f ? 0 : 8);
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A5 && this.m0) {
            p(getVisibility() == 0, false);
            ul.e3(new ii3(this, (byte) 2));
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
        ni3 ni3Var;
        float f3;
        float f4;
        ni3 ni3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        ni3 ni3Var3;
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
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - ul.M(4.0f);
        float f14 = 0.0f;
        float T14 = ul.T1(0.0f, measuredHeight, this.d0);
        ni3 ni3Var4 = this.h;
        ni3Var4.setTranslationY(T14);
        ni3 ni3Var5 = this.r;
        ni3Var5.setTranslationY(T14);
        ni3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((si3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < ni3Var4.getChildCount(); i7++) {
                si3 si3Var = (si3) ni3Var4.getChildAt(i7);
                i = si3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(si3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = T14;
            ni3Var = ni3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < ni3Var5.getChildCount(); i9++) {
                float x = ((si3) ni3Var5.getChildAt(i9)).getX() + ni3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                l96 l96Var = this.T;
                i = l96Var.H0();
                if (i == -1) {
                    i = l96Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            ni3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < ni3Var4.getChildCount()) {
                    View childAt = ni3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = T14;
                    } else {
                        f13 = T14;
                        if (((qi3) this.y.get(S)).c != uic.h(this.f).n) {
                            this.q0 = (si3) childAt;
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
            while (i12 < ni3Var4.getChildCount()) {
                si3 si3Var2 = (si3) ni3Var4.getChildAt(i12);
                si3Var2.setClipInParent(false);
                jeb jebVar = si3Var2.P;
                int S2 = RecyclerView.S(si3Var2);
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
                        si3Var2.d(f17, this.e0, this.o0, this.p0 != si3Var2.b);
                        jebVar.g = 0.0f;
                        RectF rectF = jebVar.F;
                        jebVar.h = 0.0f;
                        jebVar.i = 0.0f;
                        jebVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            ni3Var3 = ni3Var4;
                            jebVar.k = false;
                        } else {
                            si3 si3Var3 = (si3) ni3Var4.getChildAt(i12 - 1);
                            if (si3Var3 != null) {
                                jeb jebVar2 = si3Var3.P;
                                float M2 = ul.M(48.0f);
                                float M3 = ul.M(26.33f);
                                z3 = z2;
                                float T15 = (ul.T1(M2, M3, si3Var3.K) + ul.M(8.0f)) / f3;
                                float T16 = (ul.T1(M2, M3, si3Var2.K) + ul.M(8.0f)) / f3;
                                float x2 = si3Var3.getX() + jebVar2.F.centerX();
                                float y = si3Var3.getY() + jebVar2.F.centerY();
                                float x3 = si3Var2.getX() + rectF.centerX();
                                float y2 = si3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < T15 + T16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    ni3Var3 = ni3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    jebVar2.g = degrees2 - f21;
                                    jebVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    jebVar.i = f22;
                                    jebVar.j = abs;
                                } else {
                                    f7 = f17;
                                    ni3Var3 = ni3Var4;
                                    jebVar2.g = 0.0f;
                                    jebVar2.h = 0.0f;
                                    jebVar.i = 0.0f;
                                    jebVar.j = 0.0f;
                                }
                                jebVar2.k = false;
                                jebVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                ni3Var3 = ni3Var4;
                            }
                        }
                        M = ul.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (S2 > i) {
                            f8 = 0.0f;
                            T1 = 0.0f;
                        } else if (S2 == i + 1) {
                            T1 = ul.T1(ul.M(16.0f), 0.0f, this.O) + ((ul.M(16.0f) * f7) - ul.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            T1 = ul.T1(ul.M(32.0f), 0.0f, this.O) + (((ul.M(16.0f) * f7) + ul.M(16.0f)) - ul.O(0.5f));
                        }
                        float f24 = T1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = si3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                T12 = ul.T1(f24 - si3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            T12 = ul.T1(f24 - si3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            T12 = ul.T1(0.0f, f24 - si3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = t1f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            T13 = ul.T1(f9, f2 - f5, n63.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                T13 = ul.T1(f9, (f2 - f5) * 0.65f, n63.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (si3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float T17 = ul.T1(i2 == 0 ? ul.T1(f25, f2 - f5, this.H0) : i2 == 1 ? ul.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        si3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        si3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        si3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    si3Var2.a = z4;
                                    si3Var2.d = S2 == i;
                                    si3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    si3Var2.setTranslationX(T12);
                                    si3Var2.setTranslationY(T17);
                                    if (z4) {
                                        arrayList.add(si3Var2);
                                    }
                                } else if (ni3Var3.getItemAnimator() == null || !ni3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = si3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            si3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            si3Var2.setAlpha(f23);
                                        } else {
                                            si3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        si3Var2.setAlpha(1.0f);
                                    }
                                    si3Var2.setTranslationX(T12);
                                    si3Var2.setTranslationY(T17);
                                }
                                if (si3Var2.a) {
                                    float M4 = (ul.M(70.0f) / f3) + (si3Var2.getMeasuredWidth() / f3) + si3Var2.getX() + ni3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        ni3Var4 = ni3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                ni3Var4 = ni3Var3;
                            }
                        }
                        f11 = T13;
                        if (si3Var2.b == this.p0) {
                        }
                        float T172 = ul.T1(i2 == 0 ? ul.T1(f25, f2 - f5, this.H0) : i2 == 1 ? ul.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (si3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        ni3Var4 = ni3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                si3Var2.d(f17, this.e0, this.o0, this.p0 != si3Var2.b);
                jebVar.g = 0.0f;
                RectF rectF2 = jebVar.F;
                jebVar.h = 0.0f;
                jebVar.i = 0.0f;
                jebVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                ni3Var3 = ni3Var4;
                jebVar.k = false;
                M = ul.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = T1 + this.t0;
                if (this.B0) {
                }
                float a2 = t1f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = T13;
                if (si3Var2.b == this.p0) {
                }
                float T1722 = ul.T1(i2 == 0 ? ul.T1(f25, f2 - f5, this.H0) : i2 == 1 ? ul.T1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (si3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                ni3Var4 = ni3Var3;
            }
            f4 = f16;
            ni3Var = ni3Var4;
        }
        if (this.K != null) {
            float W1 = ul.W1(n63.g.getInterpolation(this.O), 29, 74);
            ni3Var2 = ni3Var;
            z = false;
            if (ni3Var.getChildCount() > 0) {
                W1 += ni3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, W1);
        } else {
            ni3Var2 = ni3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - ul.M(6.0f);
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
            float totalVisibility = c6Var.getTotalVisibility() * (-ul.M(10.0f));
            ao aoVar = this.U;
            aoVar.setPivotX(0.0f);
            aoVar.setScaleX(ul.T1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            aoVar.setScaleY(ul.T1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((ul.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            aoVar.setTranslationY((((ul.M(14.0f) + M5) - ((aoVar.getMeasuredHeight() - aoVar.getTextHeight()) / f3)) + ul.M(f)) - (c6Var.getTotalVisibility() * ul.M(6.0f)));
            int M6 = ul.M(72.0f);
            float f26 = this.O;
            float T18 = ul.T1(ul.M(48.0f), ul.M(26.33f), f26) / f3;
            float g = gu2.g(T18, f3, ul.T1((M6 / f3) - T18, 0.0f, f26), -M6) + ul.M(12.0f) + f4;
            aoVar.setTranslationX(g);
            zn drawable = aoVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (g - ul.M(12.0f));
            drawable.invalidateSelf();
            float translationX = aoVar.getTranslationX() + ul.M(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(ul.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (aoVar.getTranslationX() - ul.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(ul.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(aoVar.getTranslationX());
            c6Var.setTranslationY(M5 + ul.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i19 = this.P;
        if (i19 >= 0 && i19 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i20 = 0; i20 < arrayList.size(); i20++) {
                si3 si3Var4 = (si3) arrayList.get(i20);
                canvas2.save();
                canvas2.translate(si3Var4.getX() + ni3Var2.getX(), si3Var4.getY() + ni3Var2.getY());
                si3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = ul.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + ul.M(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final si3 e(long j) {
        ni3 ni3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < ni3Var.getChildCount(); i++) {
            View childAt = ni3Var.getChildAt(i);
            if (childAt instanceof si3) {
                si3 si3Var = (si3) childAt;
                if (si3Var.F == j) {
                    return si3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        xl3 xl3Var = this.f0;
        return (xl3Var == null || xl3Var.getResourceProvider() == null) ? svb.x0(null, i, false) : xl3Var.getThemedColor(i);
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

    public uk5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(uic.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, deb.a(this.r), false);
        }
    }

    public final void i(si3 si3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || si3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = si3Var.G;
        vdb vdbVar = this.s;
        if (z2 && !vdbVar.I()) {
            if (qh7.s1(this.f).l5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (vdbVar.J(si3Var.F) || vdbVar.L(si3Var.F)) {
            TL_stories.PeerStories x = vdbVar.x(si3Var.F);
            long j = si3Var.F;
            sw0 sw0Var = this.s0;
            if (sw0Var != null) {
                sw0Var.a();
                this.s0 = null;
            }
            pg2 pg2Var = new pg2((Object) this, (Object) si3Var, j, (byte) 20);
            if (z) {
                pg2Var.run();
                return;
            }
            sw0 n = meb.n(x, pg2Var);
            si3Var.e = n;
            this.s0 = n;
            if (n != null) {
                vdbVar.g0(si3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        si3 si3Var;
        py n;
        xl3 xl3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = qh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            xl3Var.showDialog(new z86(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            ni3 ni3Var = this.h;
            if (i2 >= ni3Var.getChildCount()) {
                si3Var = null;
                break;
            }
            si3Var = (si3) ni3Var.getChildAt(i2);
            if (j != 0) {
                if (si3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (si3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (si3Var == null) {
            return;
        }
        if (j == 0) {
            kjb.D(xl3Var.getParentActivity(), i).R(fjb.c(si3Var));
            return;
        }
        nvb resourceProvider = xl3Var != null ? xl3Var.getResourceProvider() : null;
        wd wdVar = new wd(3, resourceProvider, getContext());
        wdVar.t(500L);
        qh7.s1(i).O1().j(j, new jcc((Object) this, (Object) wdVar, j, (Object) si3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((qi3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            l96 l96Var = this.T;
            if (i < l96Var.H0()) {
                l96Var.g1(i, 0);
                return true;
            }
            if (i > l96Var.L0()) {
                l96Var.h1(i, 0, true);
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
                    ul.e0(this.h, new en0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hi3
                    public final /* synthetic */ ti3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        ti3 ti3Var = this.b;
                        switch (b4) {
                            case 0:
                                ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ti3Var.b();
                                break;
                            case 1:
                                ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ti3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(n63.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hi3
                    public final /* synthetic */ ti3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        ti3 ti3Var = this.b;
                        switch (b4) {
                            case 0:
                                ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ti3Var.b();
                                break;
                            case 1:
                                ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ti3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L0 = animatorSet2;
                animatorSet2.addListener(new a8((byte) 28, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D0);
                arrayList.add(this.G0);
                if (this.B0) {
                    this.L0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.E0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hi3
                        public final /* synthetic */ ti3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            ti3 ti3Var = this.b;
                            switch (b4) {
                                case 0:
                                    ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.b();
                                    break;
                                case 1:
                                    ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.invalidate();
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: hi3
                        public final /* synthetic */ ti3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            ti3 ti3Var = this.b;
                            switch (b42) {
                                case 0:
                                    ti3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.b();
                                    break;
                                case 1:
                                    ti3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    ti3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    ti3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    ti3Var.invalidate();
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
        long j = uic.h(this.f).n;
        vdb vdbVar = this.s;
        if (vdbVar.K(j)) {
            return true;
        }
        return vdbVar.I() && vdbVar.g.size() <= 3;
    }

    public final void n() {
        uk5 uk5Var = this.K;
        if (uk5Var == null) {
            uk5 uk5Var2 = new uk5(getContext(), 1);
            uk5Var2.i(f(svb.uj));
            uk5Var2.q(true);
            uk5Var2.L = Layout.Alignment.ALIGN_CENTER;
            uk5Var2.o(0.0f, 29.0f);
            this.K = uk5Var2;
            SpannableStringBuilder P2 = ul.P2(fg6.N0("StoriesPremiumHint2").replace('\n', ' '), svb.vj, 0, new ii3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) P2.getSpans(0, P2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                P2.setSpan(new vfc(ul.o()), P2.getSpanStart(clickableSpanArr[0]), P2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            uk5 uk5Var3 = this.K;
            uk5Var3.h = uk5.a(P2, uk5Var3.getTextPaint());
            this.K.u(P2);
            this.K.setPadding(ul.M(8.0f), ul.M(24.0f), ul.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, n0f.e(-1, yt7.f2, 51));
            }
            uk5Var = this.K;
        }
        if (uk5Var != null) {
            if (uk5Var.W) {
                by0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        n55 n55Var = meb.b;
        byte b = 0;
        if (n55Var != null) {
            n55Var.d(svb.x0(null, svb.al, false), svb.x0(null, svb.bl, false), 0, 0);
        }
        n55 n55Var2 = meb.c;
        if (n55Var2 != null) {
            n55Var2.d(svb.x0(null, svb.cl, false), svb.x0(null, svb.dl, false), 0, 0);
        }
        n55[] n55VarArr = meb.a;
        n55 n55Var3 = n55VarArr[0];
        if (n55Var3 != null) {
            n55Var3.d(svb.x0(null, svb.Yk, false), svb.x0(null, svb.Zk, false), 0, 0);
        }
        n55 n55Var4 = n55VarArr[1];
        if (n55Var4 != null) {
            n55Var4.d(svb.x0(null, svb.Wk, false), svb.x0(null, svb.Xk, false), 0, 0);
        }
        if (meb.d != null) {
            int x0 = svb.x0(null, svb.mk, false);
            int x02 = svb.x0(null, svb.q7, false);
            meb.d.d(qo2.f(0.25f, x0, x02), x02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.c();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        ul.e0(this.h, new ji3(textColor, b));
        ul.e0(this.r, new en0((byte) 9));
        try {
            hm hmVar = this.b0;
            if (hmVar != null) {
                hmVar.k(Integer.valueOf(f(svb.oi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        yt7.f(this.f).b(this, yt7.A5);
        dl4 dl4Var = this.M0;
        dl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) dl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.f).n(this, yt7.A5);
        dl4 dl4Var = this.M0;
        dl4Var.a = false;
        ((AnimatorSet) dl4Var.d).cancel();
        sw0 sw0Var = this.s0;
        if (sw0Var != null) {
            sw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(ul.M((ul.Q1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = ul.M(70.0f);
        ul.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = ul.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            ni3 ni3Var = this.r;
            int x = (int) ni3Var.getX();
            int y = (int) ni3Var.getY();
            int x2 = (int) (ni3Var.getX() + M);
            int y2 = (int) (ni3Var.getY() + ni3Var.getHeight());
            fc1 fc1Var = this.J;
            fc1Var.getClass();
            RectF rectF = ul.P;
            rectF.set(x, y, x2, y2);
            fc1Var.i = false;
            fc1Var.c = 0;
            fc1Var.a(rectF);
            if (fc1Var.b(motionEvent)) {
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
        vdb vdbVar = this.s;
        if (i != 1) {
            arrayList4.add(new qi3(uic.h(i2).e()));
            arrayList = vdbVar.g;
        } else {
            arrayList = vdbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = ai3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != uic.h(i2).e()) {
                arrayList4.add(new qi3(n));
            }
        }
        int size = arrayList4.size();
        if (!vdbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(vdbVar.C(i == 1), size));
        this.g0 = null;
        boolean H = vdbVar.H();
        ao aoVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (vdbVar.L(uic.h(i2).e())) {
                String M0 = fg6.M0(2131743397, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        mic micVar = new mic();
                        spannableStringBuilder.setSpan(micVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        micVar.a = aoVar;
                        micVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) ul.M(50.0f)) ? null : fg6.M0(2131748045, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) ul.M(50.0f)) ? null : fg6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            aoVar.c(this.g0, z && !fg6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((qi3) arrayList2.get(i4)).c != uic.h(i2).n || m()) {
                arrayList6.add((qi3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ni3 ni3Var = this.h;
        ni3 ni3Var2 = this.r;
        if (!z) {
            ni3Var.setItemAnimator(null);
            ni3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            ni3Var2.setItemAnimator(this.d);
            ni3Var.setItemAnimator(null);
        } else {
            ni3Var.setItemAnimator(this.S);
            ni3Var2.setItemAnimator(null);
        }
        this.F.E(arrayList3, arrayList2);
        this.G.E(arrayList5, arrayList6);
        arrayList3.clear();
        invalidate();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 1) {
            d();
        }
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
        this.o0 = f / ul.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        uk5 uk5Var = this.K;
        if (uk5Var != null) {
            uk5Var.setTranslationY(f);
        }
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
