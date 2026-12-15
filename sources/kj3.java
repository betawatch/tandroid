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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class kj3 extends FrameLayout implements kv7, nb4 {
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
    public final nc1 J;
    public float J0;
    public sm5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final tl4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final ve3 S;
    public final lb6 T;
    public final jo U;
    public final c6 V;
    public final ImageView W;
    public final on0 a;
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
    public final nm3 f0;
    public CharSequence g0;
    public final ej3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public ij3 l0;
    public boolean m0;
    public fb9 n;
    public boolean n0;
    public float o0;
    public int p0;
    public jj3 q0;
    public final ej3 r;
    public a r0;
    public final yfb s;
    public ww0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final v23 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public kj3(Context context, nm3 nm3Var, int i, int i2) {
        super(context);
        this.a = new on0(1, this, f73.h, 380L, false);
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
        nc1 nc1Var = new nc1(this);
        this.J = nc1Var;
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
        this.x0 = new v23((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        tl4 tl4Var = new tl4(this);
        this.M0 = tl4Var;
        this.b = i2;
        this.f = i;
        this.f0 = nm3Var;
        this.t0 = bm.M(68.0f);
        this.s = ij7.s1(i).O1();
        ej3 ej3Var = new ej3(cl3Var, context, b);
        this.h = ej3Var;
        ej3Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        ej3Var.setClipToPadding(false);
        ej3Var.setClipChildren(false);
        nc1Var.h = new bj3(cl3Var, b);
        vc vcVar = new vc(cl3Var, (byte) 27);
        nc1Var.l = true;
        nc1Var.j = vcVar;
        ej3Var.k(new br2(cl3Var, (byte) 6));
        ve3 ve3Var = new ve3();
        this.S = ve3Var;
        ve3Var.C = false;
        ve3Var.n(150L);
        ve3Var.m = false;
        ej3Var.setItemAnimator(ve3Var);
        lb6 lb6Var = new lb6(0, false);
        this.T = lb6Var;
        ej3Var.setLayoutManager(lb6Var);
        ej3Var.setOnItemClickListener(new u(cl3Var, (byte) 20));
        ej3Var.setOnItemLongClickListener(new ow2(cl3Var, (byte) 21));
        ej3Var.setAdapter(gj3Var);
        addView(ej3Var, x2f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        jo joVar = new jo(getContext(), true, true, false);
        this.U = joVar;
        joVar.setGravity(3);
        joVar.setTextColor(getTextLogoColor());
        joVar.setTypeface(bm.o());
        joVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        joVar.setTextSize(bm.M((bm.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        joVar.setImportantForAccessibility(1);
        joVar.setFocusableInTouchMode(true);
        addView(joVar, x2f.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(fi6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, x2f.c(22.0f, 90));
        om omVar = new om(bm.M(26.0f), null);
        this.b0 = omVar;
        omVar.a = true;
        omVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(omVar);
        addView(imageView2, x2f.c(40.0f, 40));
        c6 c6Var = new c6(cl3Var, context, tl4Var);
        this.V = c6Var;
        addView(c6Var, x2f.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        ej3 ej3Var2 = new ej3(cl3Var, getContext(), b2);
        this.r = ej3Var2;
        getContext();
        ej3Var2.setLayoutManager(new lb6(0, false));
        ej3Var2.i(new js1(b2));
        fj3 fj3Var = new fj3();
        this.d = fj3Var;
        fj3Var.C = false;
        fj3Var.m = false;
        ej3Var2.setItemAnimator(fj3Var);
        ej3Var2.setAdapter(gj3Var2);
        ej3Var2.setClipChildren(false);
        addView(ej3Var2, x2f.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(vxb.u8) : f(vxb.J8);
    }

    private int getTextLogoColor() {
        return f(vxb.Pl);
    }

    public final void b() {
        this.O = 1.0f - bm.U1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                bm.f3(new zi3(this, b));
            }
            int i2 = this.P;
            ej3 ej3Var = this.r;
            ej3 ej3Var2 = this.h;
            if (i2 == 0) {
                bm.e0(ej3Var2, new jn0((byte) 7));
                ej3Var.setVisibility(4);
                ej3Var2.setVisibility(0);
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
                        if (((hj3) arrayList2.get(i4)).c != wkc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((hj3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    ej3Var.setVisibility(4);
                    ej3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    ej3Var.setVisibility(0);
                    ej3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    gi7 gi7Var = ij7.s1(i3).O1().K;
                    bm.r(gi7Var);
                    gi7Var.run();
                    ww0 ww0Var = this.s0;
                    if (ww0Var != null) {
                        ww0Var.a();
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
        lb6 lb6Var = this.T;
        int M02 = lb6Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        yfb yfbVar = this.s;
        if (M02 > size || ((M0 = lb6Var.M0() + 9) < arrayList.size() && yfbVar.D(0, ((hj3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!yfbVar.z) {
                    return;
                }
            } else if (!yfbVar.p) {
                return;
            }
            yfbVar.S(z);
        }
    }

    public final void d() {
        float a = c4f.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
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

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.A5 && this.m0) {
            p(getVisibility() == 0, false);
            bm.f3(new zi3(this, (byte) 2));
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
        ej3 ej3Var;
        float f3;
        float f4;
        ej3 ej3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        ej3 ej3Var3;
        float M;
        float f8;
        float U1;
        float f9;
        float U12;
        int i2;
        float f10;
        float f11;
        float U13;
        float f12;
        float f13;
        int T;
        canvas.save();
        int i3 = this.M;
        if (i3 > 0) {
            canvas.clipRect(0, i3, getMeasuredWidth(), getMeasuredHeight());
        }
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - bm.M(4.0f);
        float f14 = 0.0f;
        float U14 = bm.U1(0.0f, measuredHeight, this.d0);
        ej3 ej3Var4 = this.h;
        ej3Var4.setTranslationY(U14);
        ej3 ej3Var5 = this.r;
        ej3Var5.setTranslationY(U14);
        ej3Var5.setTranslationX(this.t0);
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
            for (int i7 = 0; i7 < ej3Var4.getChildCount(); i7++) {
                jj3 jj3Var = (jj3) ej3Var4.getChildAt(i7);
                i = jj3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.T(jj3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = U14;
            ej3Var = ej3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < ej3Var5.getChildCount(); i9++) {
                float x = ((jj3) ej3Var5.getChildAt(i9)).getX() + ej3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                lb6 lb6Var = this.T;
                i = lb6Var.H0();
                if (i == -1) {
                    i = lb6Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            ej3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < ej3Var4.getChildCount()) {
                    View childAt = ej3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (T = RecyclerView.T(childAt)) < 0 || (i10 != i6 && T >= i10)) {
                        f13 = U14;
                    } else {
                        f13 = U14;
                        if (((hj3) this.y.get(T)).c != wkc.h(this.f).n) {
                            this.q0 = (jj3) childAt;
                            i10 = T;
                        }
                    }
                    i11++;
                    U14 = f13;
                    i6 = -1;
                    f14 = 0.0f;
                }
                f2 = U14;
                this.p0 = i10;
            } else {
                f2 = U14;
                f3 = 2.0f;
            }
            float f16 = 0.0f;
            int i12 = 0;
            while (i12 < ej3Var4.getChildCount()) {
                jj3 jj3Var2 = (jj3) ej3Var4.getChildAt(i12);
                jj3Var2.setClipInParent(false);
                lgb lgbVar = jj3Var2.P;
                int T2 = RecyclerView.T(jj3Var2);
                float f17 = this.O;
                if (T2 < i || T2 >= arrayList2.size() + i) {
                    f5 = measuredHeight;
                } else {
                    int i13 = T2 - i;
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
                        if (T2 < i) {
                            f17 = (float) Math.pow(this.O, d);
                        }
                        jj3Var2.d(f17, this.e0, this.o0, this.p0 != jj3Var2.b);
                        lgbVar.g = 0.0f;
                        RectF rectF = lgbVar.F;
                        lgbVar.h = 0.0f;
                        lgbVar.i = 0.0f;
                        lgbVar.j = 0.0f;
                        if (T2 > i || T2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            ej3Var3 = ej3Var4;
                            lgbVar.k = false;
                        } else {
                            jj3 jj3Var3 = (jj3) ej3Var4.getChildAt(i12 - 1);
                            if (jj3Var3 != null) {
                                lgb lgbVar2 = jj3Var3.P;
                                float M2 = bm.M(48.0f);
                                float M3 = bm.M(26.33f);
                                z3 = z2;
                                float U15 = (bm.U1(M2, M3, jj3Var3.K) + bm.M(8.0f)) / f3;
                                float U16 = (bm.U1(M2, M3, jj3Var2.K) + bm.M(8.0f)) / f3;
                                float x2 = jj3Var3.getX() + lgbVar2.F.centerX();
                                float y = jj3Var3.getY() + lgbVar2.F.centerY();
                                float x3 = jj3Var2.getX() + rectF.centerX();
                                float y2 = jj3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < U15 + U16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    ej3Var3 = ej3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    lgbVar2.g = degrees2 - f21;
                                    lgbVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    lgbVar.i = f22;
                                    lgbVar.j = abs;
                                } else {
                                    f7 = f17;
                                    ej3Var3 = ej3Var4;
                                    lgbVar2.g = 0.0f;
                                    lgbVar2.h = 0.0f;
                                    lgbVar.i = 0.0f;
                                    lgbVar.j = 0.0f;
                                }
                                lgbVar2.k = false;
                                lgbVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                ej3Var3 = ej3Var4;
                            }
                        }
                        M = bm.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (T2 > i) {
                            f8 = 0.0f;
                            U1 = 0.0f;
                        } else if (T2 == i + 1) {
                            U1 = bm.U1(bm.M(16.0f), 0.0f, this.O) + ((bm.M(16.0f) * f7) - bm.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            U1 = bm.U1(bm.M(32.0f), 0.0f, this.O) + (((bm.M(16.0f) * f7) + bm.M(16.0f)) - bm.O(0.5f));
                        }
                        float f24 = U1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = jj3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                U12 = bm.U1(f24 - jj3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            U12 = bm.U1(f24 - jj3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            U12 = bm.U1(0.0f, f24 - jj3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = c4f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = T2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            U13 = bm.U1(f9, f2 - f5, f73.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                U13 = bm.U1(f9, (f2 - f5) * 0.65f, f73.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (jj3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float U17 = bm.U1(i2 == 0 ? bm.U1(f25, f2 - f5, this.H0) : i2 == 1 ? bm.U1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = T2 >= i && T2 <= i + 2;
                                    if (!z3) {
                                        jj3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        jj3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        jj3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    jj3Var2.a = z4;
                                    jj3Var2.d = T2 == i;
                                    jj3Var2.c = T2 >= (arrayList2.size() + i) + (-1);
                                    jj3Var2.setTranslationX(U12);
                                    jj3Var2.setTranslationY(U17);
                                    if (z4) {
                                        arrayList.add(jj3Var2);
                                    }
                                } else if (ej3Var3.getItemAnimator() == null || !ej3Var3.getItemAnimator().k()) {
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
                                    jj3Var2.setTranslationX(U12);
                                    jj3Var2.setTranslationY(U17);
                                }
                                if (jj3Var2.a) {
                                    float M4 = (bm.M(70.0f) / f3) + (jj3Var2.getMeasuredWidth() / f3) + jj3Var2.getX() + ej3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        ej3Var4 = ej3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                ej3Var4 = ej3Var3;
                            }
                        }
                        f11 = U13;
                        if (jj3Var2.b == this.p0) {
                        }
                        float U172 = bm.U1(i2 == 0 ? bm.U1(f25, f2 - f5, this.H0) : i2 == 1 ? bm.U1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (jj3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        ej3Var4 = ej3Var3;
                    }
                }
                d = 0.25d;
                if (T2 < i) {
                }
                jj3Var2.d(f17, this.e0, this.o0, this.p0 != jj3Var2.b);
                lgbVar.g = 0.0f;
                RectF rectF2 = lgbVar.F;
                lgbVar.h = 0.0f;
                lgbVar.i = 0.0f;
                lgbVar.j = 0.0f;
                if (T2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                ej3Var3 = ej3Var4;
                lgbVar.k = false;
                M = bm.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (T2 > i) {
                }
                float f242 = U1 + this.t0;
                if (this.B0) {
                }
                float a2 = c4f.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = T2 - i;
                if (i2 != 0) {
                }
                f11 = U13;
                if (jj3Var2.b == this.p0) {
                }
                float U1722 = bm.U1(i2 == 0 ? bm.U1(f25, f2 - f5, this.H0) : i2 == 1 ? bm.U1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (jj3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                ej3Var4 = ej3Var3;
            }
            f4 = f16;
            ej3Var = ej3Var4;
        }
        if (this.K != null) {
            float X1 = bm.X1(f73.g.getInterpolation(this.O), 29, 74);
            ej3Var2 = ej3Var;
            z = false;
            if (ej3Var.getChildCount() > 0) {
                X1 += ej3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, X1);
        } else {
            ej3Var2 = ej3Var;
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
            joVar.setScaleX(bm.U1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            joVar.setScaleY(bm.U1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((bm.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            joVar.setTranslationY((((bm.M(14.0f) + M5) - ((joVar.getMeasuredHeight() - joVar.getTextHeight()) / f3)) + bm.M(f)) - (c6Var.getTotalVisibility() * bm.M(6.0f)));
            int M6 = bm.M(72.0f);
            float f26 = this.O;
            float U18 = bm.U1(bm.M(48.0f), bm.M(26.33f), f26) / f3;
            float f27 = zu2.f(U18, f3, bm.U1((M6 / f3) - U18, 0.0f, f26), -M6) + bm.M(12.0f) + f4;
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
                canvas2.translate(jj3Var4.getX() + ej3Var2.getX(), jj3Var4.getY() + ej3Var2.getY());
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
        ej3 ej3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < ej3Var.getChildCount(); i++) {
            View childAt = ej3Var.getChildAt(i);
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
        nm3 nm3Var = this.f0;
        return (nm3Var == null || nm3Var.getResourceProvider() == null) ? vxb.v0(null, i, false) : nm3Var.getThemedColor(i);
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

    public sm5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(wkc.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, ggb.a(this.r), false);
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
        yfb yfbVar = this.s;
        if (z2 && !yfbVar.I()) {
            if (ij7.s1(this.f).l5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (yfbVar.J(jj3Var.F) || yfbVar.L(jj3Var.F)) {
            TL_stories.PeerStories x = yfbVar.x(jj3Var.F);
            long j = jj3Var.F;
            ww0 ww0Var = this.s0;
            if (ww0Var != null) {
                ww0Var.a();
                this.s0 = null;
            }
            bh2 bh2Var = new bh2((Object) this, (Object) jj3Var, j, (byte) 20);
            if (z) {
                bh2Var.run();
                return;
            }
            ww0 n = ogb.n(x, bh2Var);
            jj3Var.e = n;
            this.s0 = n;
            if (n != null) {
                yfbVar.g0(jj3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        jj3 jj3Var;
        uy n;
        nm3 nm3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = ij7.s1(i).O1().n()) != null && n.a(i, 1)) {
            nm3Var.showDialog(new za6(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            ej3 ej3Var = this.h;
            if (i2 >= ej3Var.getChildCount()) {
                jj3Var = null;
                break;
            }
            jj3Var = (jj3) ej3Var.getChildAt(i2);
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
            nlb.D(nm3Var.getParentActivity(), i).R(ilb.c(jj3Var));
            return;
        }
        rxb resourceProvider = nm3Var != null ? nm3Var.getResourceProvider() : null;
        de deVar = new de(3, resourceProvider, getContext());
        deVar.r(500L);
        ij7.s1(i).O1().j(j, new qec((Object) this, (Object) deVar, j, (Object) jj3Var, (byte) 2), true, resourceProvider);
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
            lb6 lb6Var = this.T;
            if (i < lb6Var.H0()) {
                lb6Var.g1(i, 0);
                return true;
            }
            if (i > lb6Var.L0()) {
                lb6Var.h1(i, 0, true);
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
                    bm.e0(this.h, new jn0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yi3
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
                this.D0.setInterpolator(f73.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yi3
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
                animatorSet2.addListener(new a8((byte) 28, (Object) this, z2));
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.D0);
                arrayList.add(this.G0);
                if (this.B0) {
                    this.L0.setDuration(1000L);
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                    this.E0 = ofFloat3;
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yi3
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: yi3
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
        long j = wkc.h(this.f).n;
        yfb yfbVar = this.s;
        if (yfbVar.K(j)) {
            return true;
        }
        return yfbVar.I() && yfbVar.g.size() <= 3;
    }

    public final void n() {
        sm5 sm5Var = this.K;
        if (sm5Var == null) {
            sm5 sm5Var2 = new sm5(getContext(), 1);
            sm5Var2.i(f(vxb.oj));
            sm5Var2.q(true);
            sm5Var2.L = Layout.Alignment.ALIGN_CENTER;
            sm5Var2.o(0.0f, 29.0f);
            this.K = sm5Var2;
            SpannableStringBuilder Q2 = bm.Q2(fi6.N0("StoriesPremiumHint2").replace('\n', ' '), vxb.pj, 0, new zi3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) Q2.getSpans(0, Q2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                Q2.setSpan(new whc(bm.o()), Q2.getSpanStart(clickableSpanArr[0]), Q2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            sm5 sm5Var3 = this.K;
            sm5Var3.h = sm5.a(Q2, sm5Var3.getTextPaint());
            this.K.u(Q2);
            this.K.setPadding(bm.M(8.0f), bm.M(24.0f), bm.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, x2f.e(-1, ov7.f2, 51));
            }
            sm5Var = this.K;
        }
        if (sm5Var != null) {
            if (sm5Var.W) {
                gy0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        h75 h75Var = ogb.b;
        byte b = 0;
        if (h75Var != null) {
            h75Var.d(vxb.v0(null, vxb.Uk, false), vxb.v0(null, vxb.Vk, false), 0, 0);
        }
        h75 h75Var2 = ogb.c;
        if (h75Var2 != null) {
            h75Var2.d(vxb.v0(null, vxb.Wk, false), vxb.v0(null, vxb.Xk, false), 0, 0);
        }
        h75[] h75VarArr = ogb.a;
        h75 h75Var3 = h75VarArr[0];
        if (h75Var3 != null) {
            h75Var3.d(vxb.v0(null, vxb.Sk, false), vxb.v0(null, vxb.Tk, false), 0, 0);
        }
        h75 h75Var4 = h75VarArr[1];
        if (h75Var4 != null) {
            h75Var4.d(vxb.v0(null, vxb.Qk, false), vxb.v0(null, vxb.Rk, false), 0, 0);
        }
        if (ogb.d != null) {
            int v0 = vxb.v0(null, vxb.gk, false);
            int v02 = vxb.v0(null, vxb.k7, false);
            ogb.d.d(hp2.f(0.25f, v0, v02), v02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        bm.e0(this.h, new aj3(textColor, b));
        bm.e0(this.r, new jn0((byte) 9));
        try {
            om omVar = this.b0;
            if (omVar != null) {
                omVar.k(Integer.valueOf(f(vxb.ii)));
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
        ov7.f(this.f).b(this, ov7.A5);
        tl4 tl4Var = this.M0;
        tl4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) tl4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.f).n(this, ov7.A5);
        tl4 tl4Var = this.M0;
        tl4Var.a = false;
        ((AnimatorSet) tl4Var.d).cancel();
        ww0 ww0Var = this.s0;
        if (ww0Var != null) {
            ww0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(bm.M((bm.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = bm.M(70.0f);
        bm.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = bm.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            ej3 ej3Var = this.r;
            int x = (int) ej3Var.getX();
            int y = (int) ej3Var.getY();
            int x2 = (int) (ej3Var.getX() + M);
            int y2 = (int) (ej3Var.getY() + ej3Var.getHeight());
            nc1 nc1Var = this.J;
            nc1Var.getClass();
            RectF rectF = bm.P;
            rectF.set(x, y, x2, y2);
            nc1Var.i = false;
            nc1Var.c = 0;
            nc1Var.a(rectF);
            if (nc1Var.b(motionEvent)) {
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
        yfb yfbVar = this.s;
        if (i != 1) {
            arrayList4.add(new hj3(wkc.h(i2).e()));
            arrayList = yfbVar.g;
        } else {
            arrayList = yfbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = ri3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != wkc.h(i2).e()) {
                arrayList4.add(new hj3(n));
            }
        }
        int size = arrayList4.size();
        if (!yfbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(yfbVar.C(i == 1), size));
        this.g0 = null;
        boolean H = yfbVar.H();
        jo joVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (yfbVar.L(wkc.h(i2).e())) {
                String M0 = fi6.M0(2131743358, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        okc okcVar = new okc();
                        spannableStringBuilder.setSpan(okcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        okcVar.a = joVar;
                        okcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) bm.M(50.0f)) ? null : fi6.M0(2131748012, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) bm.M(50.0f)) ? null : fi6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            joVar.c(this.g0, z && !fi6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((hj3) arrayList2.get(i4)).c != wkc.h(i2).n || m()) {
                arrayList6.add((hj3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        ej3 ej3Var = this.h;
        ej3 ej3Var2 = this.r;
        if (!z) {
            ej3Var.setItemAnimator(null);
            ej3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            ej3Var2.setItemAnimator(this.d);
            ej3Var.setItemAnimator(null);
        } else {
            ej3Var.setItemAnimator(this.S);
            ej3Var2.setItemAnimator(null);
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
        sm5 sm5Var = this.K;
        if (sm5Var != null) {
            sm5Var.setTranslationY(f);
        }
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 1) {
            d();
        }
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
