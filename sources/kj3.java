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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class kj3 extends FrameLayout implements tw7, nb4 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final gj3 F;
    public float F0;
    public final gj3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final kc1 J;
    public float J0;
    public in5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final sl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final qe3 S;
    public final cc6 T;
    public final jo U;
    public final c6 V;
    public final ImageView W;
    public final mn0 a;
    public final ImageView a0;
    public final int b;
    public final om b0;
    public final Drawable c;
    public final ArrayList c0;
    public final fj3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final om3 f0;
    public CharSequence g0;
    public final dj3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public ij3 l0;
    public boolean m0;
    public hd9 n;
    public boolean n0;
    public float o0;
    public int p0;
    public jj3 q0;
    public final dj3 r;
    public a r0;
    public final yhb s;
    public sw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final t23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public kj3(Context context, om3 om3Var, int i, int i2) {
        super(context);
        this.a = new mn0(1, this, a73.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        cl3 cl3Var = (cl3) this;
        byte b = 0;
        gj3 gj3Var = new gj3(cl3Var, false);
        this.F = gj3Var;
        byte b2 = 1;
        gj3 gj3Var2 = new gj3(cl3Var, true);
        this.G = gj3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        kc1 kc1Var = new kc1(this);
        this.J = kc1Var;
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
        this.x0 = new t23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        sl4 sl4Var = new sl4(this);
        this.M0 = sl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = om3Var;
        this.t0 = bm.M(68.0f);
        this.s = pk7.u1(i).Q1();
        dj3 dj3Var = new dj3(cl3Var, context, b);
        this.h = dj3Var;
        dj3Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        dj3Var.setClipToPadding(false);
        dj3Var.setClipChildren(false);
        kc1Var.h = new aj3(cl3Var, b);
        vc vcVar = new vc(cl3Var, (byte) 27);
        kc1Var.l = true;
        kc1Var.j = vcVar;
        dj3Var.l(new zq2(cl3Var, (byte) 6));
        qe3 qe3Var = new qe3();
        this.S = qe3Var;
        qe3Var.C = false;
        qe3Var.n(150L);
        qe3Var.m = false;
        dj3Var.setItemAnimator(qe3Var);
        cc6 cc6Var = new cc6(0, false);
        this.T = cc6Var;
        dj3Var.setLayoutManager(cc6Var);
        dj3Var.setOnItemClickListener(new u(cl3Var, (byte) 20));
        dj3Var.setOnItemLongClickListener(new uv2(cl3Var, (byte) 22));
        dj3Var.setAdapter(gj3Var);
        addView(dj3Var, n6f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), true, true, false);
        this.U = joVar;
        joVar.setGravity(3);
        joVar.setTextColor(getTextLogoColor());
        joVar.setTypeface(bm.o());
        joVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        joVar.setTextSize(bm.M((bm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        joVar.setImportantForAccessibility(1);
        joVar.setFocusableInTouchMode(true);
        addView(joVar, n6f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(wi6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, n6f.c(22.0f, 90));
        om omVar = new om(bm.M(26.0f), null);
        this.b0 = omVar;
        omVar.a = true;
        omVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(omVar);
        addView(imageView2, n6f.c(40.0f, 40));
        c6 c6Var = new c6(cl3Var, context, sl4Var);
        this.V = c6Var;
        addView(c6Var, n6f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        dj3 dj3Var2 = new dj3(cl3Var, getContext(), b2);
        this.r = dj3Var2;
        getContext();
        dj3Var2.setLayoutManager(new cc6(0, false));
        dj3Var2.i(new ej3(b));
        fj3 fj3Var = new fj3();
        this.d = fj3Var;
        fj3Var.C = false;
        fj3Var.m = false;
        dj3Var2.setItemAnimator(fj3Var);
        dj3Var2.setAdapter(gj3Var2);
        dj3Var2.setClipChildren(false);
        addView(dj3Var2, n6f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(p0c.u8) : f(p0c.J8);
    }

    private int getTextLogoColor() {
        return f(p0c.Pl);
    }

    public final void b() {
        this.O = 1.0f - bm.V1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                bm.g3(new yi3(this, b));
            }
            int i2 = this.P;
            dj3 dj3Var = this.r;
            dj3 dj3Var2 = this.h;
            if (i2 == 0) {
                bm.e0(dj3Var2, new hn0((byte) 7));
                dj3Var.setVisibility(4);
                dj3Var2.setVisibility(0);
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
                        if (((hj3) arrayList2.get(i4)).c != znc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((hj3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    dj3Var.setVisibility(4);
                    dj3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    dj3Var.setVisibility(0);
                    dj3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    cm7 cm7Var = pk7.u1(i3).Q1().K;
                    bm.r(cm7Var);
                    cm7Var.run();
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
        cc6 cc6Var = this.T;
        int M02 = cc6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        yhb yhbVar = this.s;
        if (M02 > size || ((M0 = cc6Var.M0() + 9) < arrayList.size() && yhbVar.D(0, ((hj3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!yhbVar.z) {
                    return;
                }
            } else if (!yhbVar.p) {
                return;
            }
            yhbVar.S(z);
        }
    }

    public final void d() {
        float a = t7f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        jo joVar = this.U;
        if (joVar != null) {
            joVar.setAlpha(f3);
            joVar.setVisibility(f3 > 0.0f ? 0 : 8);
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.D5 && this.m0) {
            p(getVisibility() == 0, false);
            bm.g3(new yi3(this, (byte) 2));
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
        dj3 dj3Var;
        float f3;
        float f4;
        dj3 dj3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        dj3 dj3Var3;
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
        int i3 = this.M;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - bm.M(4.0f);
        float f14 = 0.0f;
        float V14 = bm.V1(0.0f, measuredHeight, this.d0);
        dj3 dj3Var4 = this.h;
        dj3Var4.setTranslationY(V14);
        dj3 dj3Var5 = this.r;
        dj3Var5.setTranslationY(V14);
        dj3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((jj3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < dj3Var4.getChildCount(); i7++) {
                jj3 jj3Var = (jj3) dj3Var4.getChildAt(i7);
                i = jj3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.U(jj3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = V14;
            dj3Var = dj3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < dj3Var5.getChildCount(); i9++) {
                float x = ((jj3) dj3Var5.getChildAt(i9)).getX() + dj3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                cc6 cc6Var = this.T;
                i = cc6Var.H0();
                if (i == -1) {
                    i = cc6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            dj3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < dj3Var4.getChildCount()) {
                    View childAt = dj3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (U = RecyclerView.U(childAt)) < 0 || (i10 != i6 && U >= i10)) {
                        f13 = V14;
                    } else {
                        f13 = V14;
                        if (((hj3) this.y.get(U)).c != znc.h(this.f).n) {
                            this.q0 = (jj3) childAt;
                            i10 = U;
                        }
                    }
                    i11++;
                    V14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = V14;
                this.p0 = i10;
            } else {
                f2 = V14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < dj3Var4.getChildCount()) {
                jj3 jj3Var2 = (jj3) dj3Var4.getChildAt(i12);
                jj3Var2.setClipInParent(false);
                lib libVar = jj3Var2.P;
                int U2 = RecyclerView.U(jj3Var2);
                float f17 = this.O;
                if (U2 < i || U2 >= arrayList2.size() + i) {
                    f5 = measuredHeight;
                } else {
                    int i13 = U2 - i;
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
                        if (U2 < i) {
                            f17 = (float) Math.pow(this.O, d);
                        }
                        jj3Var2.d(f17, this.e0, this.o0, this.p0 != jj3Var2.b);
                        libVar.g = 0.0f;
                        RectF rectF = libVar.F;
                        libVar.h = 0.0f;
                        libVar.i = 0.0f;
                        libVar.j = 0.0f;
                        if (U2 > i || U2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            dj3Var3 = dj3Var4;
                            libVar.k = false;
                        } else {
                            jj3 jj3Var3 = (jj3) dj3Var4.getChildAt(i12 - 1);
                            if (jj3Var3 != null) {
                                lib libVar2 = jj3Var3.P;
                                float M2 = bm.M(48.0f);
                                float M3 = bm.M(26.33f);
                                z3 = z2;
                                float V15 = (bm.V1(M2, M3, jj3Var3.K) + bm.M(8.0f)) / f3;
                                float V16 = (bm.V1(M2, M3, jj3Var2.K) + bm.M(8.0f)) / f3;
                                float x2 = jj3Var3.getX() + libVar2.F.centerX();
                                float y = jj3Var3.getY() + libVar2.F.centerY();
                                float x3 = jj3Var2.getX() + rectF.centerX();
                                float y2 = jj3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < V15 + V16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    dj3Var3 = dj3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    libVar2.g = degrees2 - f21;
                                    libVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    libVar.i = f22;
                                    libVar.j = abs;
                                } else {
                                    f7 = f17;
                                    dj3Var3 = dj3Var4;
                                    libVar2.g = 0.0f;
                                    libVar2.h = 0.0f;
                                    libVar.i = 0.0f;
                                    libVar.j = 0.0f;
                                }
                                libVar2.k = false;
                                libVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                dj3Var3 = dj3Var4;
                            }
                        }
                        M = bm.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (U2 > i) {
                            f8 = 0.0f;
                            V1 = 0.0f;
                        } else if (U2 == i + 1) {
                            V1 = bm.V1(bm.M(16.0f), 0.0f, this.O) + ((bm.M(16.0f) * f7) - bm.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            V1 = bm.V1(bm.M(32.0f), 0.0f, this.O) + (((bm.M(16.0f) * f7) + bm.M(16.0f)) - bm.O(0.5f));
                        }
                        float f24 = V1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = jj3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                V12 = bm.V1(f24 - jj3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            V12 = bm.V1(f24 - jj3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            V12 = bm.V1(0.0f, f24 - jj3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = t7f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = U2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            V13 = bm.V1(f9, f2 - f5, a73.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                V13 = bm.V1(f9, (f2 - f5) * 0.65f, a73.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (jj3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float V17 = bm.V1(i2 == 0 ? bm.V1(f25, f2 - f5, this.H0) : i2 == 1 ? bm.V1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = U2 >= i && U2 <= i + 2;
                                    if (!z3) {
                                        jj3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        jj3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        jj3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    jj3Var2.a = z4;
                                    jj3Var2.d = U2 == i;
                                    jj3Var2.c = U2 >= (arrayList2.size() + i) + (-1);
                                    jj3Var2.setTranslationX(V12);
                                    jj3Var2.setTranslationY(V17);
                                    if (z4) {
                                        arrayList.add(jj3Var2);
                                    }
                                } else if (dj3Var3.getItemAnimator() == null || !dj3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = jj3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            jj3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            jj3Var2.setAlpha(f23);
                                        } else {
                                            jj3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        jj3Var2.setAlpha(1.0f);
                                    }
                                    jj3Var2.setTranslationX(V12);
                                    jj3Var2.setTranslationY(V17);
                                }
                                if (jj3Var2.a) {
                                    float M4 = (bm.M(70.0f) / f3) + (jj3Var2.getMeasuredWidth() / f3) + jj3Var2.getX() + dj3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        dj3Var4 = dj3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                dj3Var4 = dj3Var3;
                            }
                        }
                        f11 = V13;
                        if (jj3Var2.b == this.p0) {
                        }
                        float V172 = bm.V1(i2 == 0 ? bm.V1(f25, f2 - f5, this.H0) : i2 == 1 ? bm.V1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (jj3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        dj3Var4 = dj3Var3;
                    }
                }
                d = 0.25d;
                if (U2 < i) {
                }
                jj3Var2.d(f17, this.e0, this.o0, this.p0 != jj3Var2.b);
                libVar.g = 0.0f;
                RectF rectF2 = libVar.F;
                libVar.h = 0.0f;
                libVar.i = 0.0f;
                libVar.j = 0.0f;
                if (U2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                dj3Var3 = dj3Var4;
                libVar.k = false;
                M = bm.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (U2 > i) {
                }
                float f242 = V1 + this.t0;
                if (this.B0) {
                }
                float a2 = t7f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = U2 - i;
                if (i2 != 0) {
                }
                f11 = V13;
                if (jj3Var2.b == this.p0) {
                }
                float V1722 = bm.V1(i2 == 0 ? bm.V1(f25, f2 - f5, this.H0) : i2 == 1 ? bm.V1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (jj3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                dj3Var4 = dj3Var3;
            }
            f4 = f16;
            dj3Var = dj3Var4;
        }
        if (this.K != null) {
            float Y1 = bm.Y1(a73.g.getInterpolation(this.O), 29, 74);
            dj3Var2 = dj3Var;
            z = false;
            if (dj3Var.getChildCount() > 0) {
                Y1 += dj3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, Y1);
        } else {
            dj3Var2 = dj3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - bm.M(6.0f);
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
            float totalVisibility = c6Var.getTotalVisibility() * (-bm.M(10.0f));
            jo joVar = this.U;
            joVar.setPivotX(0.0f);
            joVar.setScaleX(bm.V1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            joVar.setScaleY(bm.V1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((bm.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            joVar.setTranslationY((((bm.M(14.0f) + M5) - ((joVar.getMeasuredHeight() - joVar.getTextHeight()) / f3)) + bm.M(f)) - (c6Var.getTotalVisibility() * bm.M(6.0f)));
            int M6 = bm.M(72.0f);
            float f26 = this.O;
            float V18 = bm.V1(bm.M(48.0f), bm.M(26.33f), f26) / f3;
            float f27 = xu2.f(V18, f3, bm.V1((M6 / f3) - V18, 0.0f, f26), -M6) + bm.M(12.0f) + f4;
            joVar.setTranslationX(f27);
            io drawable = joVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (f27 - bm.M(12.0f));
            drawable.invalidateSelf();
            float translationX = joVar.getTranslationX() + bm.M(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(bm.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (joVar.getTranslationX() - bm.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(bm.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(joVar.getTranslationX());
            c6Var.setTranslationY(M5 + bm.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i19 = this.P;
        if (i19 >= 0 && i19 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i20 = 0; i20 < arrayList.size(); i20++) {
                jj3 jj3Var4 = (jj3) arrayList.get(i20);
                canvas2.save();
                canvas2.translate(jj3Var4.getX() + dj3Var2.getX(), jj3Var4.getY() + dj3Var2.getY());
                jj3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = bm.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + bm.M(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final jj3 e(long j) {
        dj3 dj3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < dj3Var.getChildCount(); i++) {
            View childAt = dj3Var.getChildAt(i);
            if (childAt instanceof jj3) {
                jj3 jj3Var = (jj3) childAt;
                if (jj3Var.F == j) {
                    return jj3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        om3 om3Var = this.f0;
        return (om3Var == null || om3Var.getResourceProvider() == null) ? p0c.v0(null, i, false) : om3Var.getThemedColor(i);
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

    public in5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(znc.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, gib.a(this.r), false);
        }
    }

    public final void i(jj3 jj3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || jj3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = jj3Var.G;
        yhb yhbVar = this.s;
        if (z2 && !yhbVar.I()) {
            if (pk7.u1(this.f).n5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (yhbVar.J(jj3Var.F) || yhbVar.L(jj3Var.F)) {
            TL_stories.PeerStories x = yhbVar.x(jj3Var.F);
            long j = jj3Var.F;
            sw0 sw0Var = this.s0;
            if (sw0Var != null) {
                sw0Var.a();
                this.s0 = null;
            }
            bh2 bh2Var = new bh2((Object) this, (Object) jj3Var, j, (byte) 20);
            if (z) {
                bh2Var.run();
                return;
            }
            sw0 n = oib.n(x, bh2Var);
            jj3Var.e = n;
            this.s0 = n;
            if (n != null) {
                yhbVar.g0(jj3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        jj3 jj3Var;
        uy n;
        om3 om3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = pk7.u1(i).Q1().n()) != null && n.a(i, 1)) {
            om3Var.showDialog(new qb6(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            dj3 dj3Var = this.h;
            if (i2 >= dj3Var.getChildCount()) {
                jj3Var = null;
                break;
            }
            jj3Var = (jj3) dj3Var.getChildAt(i2);
            if (j != 0) {
                if (jj3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (jj3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (jj3Var == null) {
            return;
        }
        if (j == 0) {
            xnb.D(om3Var.getParentActivity(), i).R(tnb.c(jj3Var));
            return;
        }
        k0c resourceProvider = om3Var != null ? om3Var.getResourceProvider() : null;
        de deVar = new de(3, resourceProvider, getContext());
        deVar.r(500L);
        pk7.u1(i).Q1().j(j, new qhc((Object) this, (Object) deVar, j, (Object) jj3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((hj3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            cc6 cc6Var = this.T;
            if (i < cc6Var.H0()) {
                cc6Var.g1(i, 0);
                return true;
            }
            if (i > cc6Var.L0()) {
                cc6Var.h1(i, 0, true);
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
                    bm.e0(this.h, new hn0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xi3
                    public final /* synthetic */ kj3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        kj3 kj3Var = this.b;
                        switch (b4) {
                            case 0:
                                kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kj3Var.b();
                                break;
                            case 1:
                                kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kj3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(a73.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xi3
                    public final /* synthetic */ kj3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        kj3 kj3Var = this.b;
                        switch (b4) {
                            case 0:
                                kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kj3Var.b();
                                break;
                            case 1:
                                kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                kj3Var.invalidate();
                                break;
                        }
                    }
                });
                this.G0.setDuration(100L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L0 = animatorSet2;
                animatorSet2.addListener(new a8((byte) 27, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D0);
                arrayList.add(this.G0);
                if (this.B0) {
                    this.L0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.E0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xi3
                        public final /* synthetic */ kj3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            kj3 kj3Var = this.b;
                            switch (b4) {
                                case 0:
                                    kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.b();
                                    break;
                                case 1:
                                    kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.invalidate();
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xi3
                        public final /* synthetic */ kj3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            kj3 kj3Var = this.b;
                            switch (b42) {
                                case 0:
                                    kj3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.b();
                                    break;
                                case 1:
                                    kj3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    kj3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    kj3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    kj3Var.invalidate();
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
        long j = znc.h(this.f).n;
        yhb yhbVar = this.s;
        if (yhbVar.K(j)) {
            return true;
        }
        return yhbVar.I() && yhbVar.g.size() <= 3;
    }

    public final void n() {
        in5 in5Var = this.K;
        if (in5Var == null) {
            in5 in5Var2 = new in5(getContext(), 1);
            in5Var2.i(f(p0c.oj));
            in5Var2.q(true);
            in5Var2.L = Layout.Alignment.ALIGN_CENTER;
            in5Var2.o(0.0f, 29.0f);
            this.K = in5Var2;
            SpannableStringBuilder R2 = bm.R2(wi6.N0("StoriesPremiumHint2").replace('\n', ' '), p0c.pj, 0, new yi3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) R2.getSpans(0, R2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                R2.setSpan(new vkc(bm.o()), R2.getSpanStart(clickableSpanArr[0]), R2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            in5 in5Var3 = this.K;
            in5Var3.h = in5.a(R2, in5Var3.getTextPaint());
            this.K.u(R2);
            this.K.setPadding(bm.M(8.0f), bm.M(24.0f), bm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, n6f.e(-1, xw7.f2, 51));
            }
            in5Var = this.K;
        }
        if (in5Var != null) {
            if (in5Var.W) {
                cy0.E.a();
            }
            this.K.x();
        }
    }

    public final void o() {
        u75 u75Var = oib.b;
        byte b = 0;
        if (u75Var != null) {
            u75Var.d(p0c.v0(null, p0c.Uk, false), p0c.v0(null, p0c.Vk, false), 0, 0);
        }
        u75 u75Var2 = oib.c;
        if (u75Var2 != null) {
            u75Var2.d(p0c.v0(null, p0c.Wk, false), p0c.v0(null, p0c.Xk, false), 0, 0);
        }
        u75[] u75VarArr = oib.a;
        u75 u75Var3 = u75VarArr[0];
        if (u75Var3 != null) {
            u75Var3.d(p0c.v0(null, p0c.Sk, false), p0c.v0(null, p0c.Tk, false), 0, 0);
        }
        u75 u75Var4 = u75VarArr[1];
        if (u75Var4 != null) {
            u75Var4.d(p0c.v0(null, p0c.Qk, false), p0c.v0(null, p0c.Rk, false), 0, 0);
        }
        if (oib.d != null) {
            int v0 = p0c.v0(null, p0c.gk, false);
            int v02 = p0c.v0(null, p0c.k7, false);
            oib.d.d(fp2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.c();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        bm.e0(this.h, new zi3(textColor, b));
        bm.e0(this.r, new hn0((byte) 9));
        try {
            om omVar = this.b0;
            if (omVar != null) {
                omVar.k(Integer.valueOf(f(p0c.ii)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        xw7.f(this.f).b(this, xw7.D5);
        sl4 sl4Var = this.M0;
        sl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) sl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.f).n(this, xw7.D5);
        sl4 sl4Var = this.M0;
        sl4Var.a = false;
        ((AnimatorSet) sl4Var.d).cancel();
        sw0 sw0Var = this.s0;
        if (sw0Var != null) {
            sw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(bm.M((bm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = bm.M(70.0f);
        bm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = bm.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            dj3 dj3Var = this.r;
            int x = (int) dj3Var.getX();
            int y = (int) dj3Var.getY();
            int x2 = (int) (dj3Var.getX() + M);
            int y2 = (int) (dj3Var.getY() + dj3Var.getHeight());
            kc1 kc1Var = this.J;
            kc1Var.getClass();
            RectF rectF = bm.P;
            rectF.set(x, y, x2, y2);
            kc1Var.i = false;
            kc1Var.c = 0;
            kc1Var.a(rectF);
            if (kc1Var.b(motionEvent)) {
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
        yhb yhbVar = this.s;
        if (i != 1) {
            arrayList4.add(new hj3(znc.h(i2).e()));
            arrayList = yhbVar.g;
        } else {
            arrayList = yhbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = qi3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != znc.h(i2).e()) {
                arrayList4.add(new hj3(n));
            }
        }
        int size = arrayList4.size();
        if (!yhbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(yhbVar.C(i == 1), size));
        this.g0 = null;
        boolean H = yhbVar.H();
        jo joVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (yhbVar.L(znc.h(i2).e())) {
                String M0 = wi6.M0(2131743277, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        rnc rncVar = new rnc();
                        spannableStringBuilder.setSpan(rncVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        rncVar.a = joVar;
                        rncVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) bm.M(50.0f)) ? null : wi6.M0(2131747963, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) bm.M(50.0f)) ? null : wi6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            joVar.c(this.g0, z && !wi6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((hj3) arrayList2.get(i4)).c != znc.h(i2).n || m()) {
                arrayList6.add((hj3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        dj3 dj3Var = this.h;
        dj3 dj3Var2 = this.r;
        if (!z) {
            dj3Var.setItemAnimator(null);
            dj3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            dj3Var2.setItemAnimator(this.d);
            dj3Var.setItemAnimator(null);
        } else {
            dj3Var.setItemAnimator(this.S);
            dj3Var2.setItemAnimator(null);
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
        this.o0 = f / bm.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        in5 in5Var = this.K;
        if (in5Var != null) {
            in5Var.setTranslationY(f);
        }
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
