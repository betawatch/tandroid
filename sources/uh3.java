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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class uh3 extends FrameLayout implements kr7, y94 {
    public Paint A0;
    public boolean B0;
    public final float C0;
    public ValueAnimator D0;
    public final ArrayList E;
    public ValueAnimator E0;
    public final qh3 F;
    public float F0;
    public final qh3 G;
    public ValueAnimator G0;
    public final Paint H;
    public float H0;
    public final Paint I;
    public ValueAnimator I0;
    public final nb1 J;
    public float J0;
    public kj5 K;
    public OvershootInterpolator K0;
    public boolean L;
    public AnimatorSet L0;
    public int M;
    public final wj4 M0;
    public int N;
    public long N0;
    public float O;
    public Drawable O0;
    public int P;
    public final ArrayList Q;
    public final ArrayList R;
    public final fd3 S;
    public final a86 T;
    public final hn U;
    public final c6 V;
    public final ImageView W;
    public final qm0 a;
    public final ImageView a0;
    public final int b;
    public final tl b0;
    public final Drawable c;
    public final ArrayList c0;
    public final ph3 d;
    public float d0;
    public int e;
    public float e0;
    public final int f;
    public final yk3 f0;
    public CharSequence g0;
    public final oh3 h;
    public boolean h0;
    public int i0;
    public SpannableStringBuilder j0;
    public ValueAnimator k0;
    public sh3 l0;
    public boolean m0;
    public y69 n;
    public boolean n0;
    public float o0;
    public int p0;
    public th3 q0;
    public final oh3 r;
    public a r0;
    public final ebb s;
    public aw0 s0;
    public float t0;
    public final float u0;
    public final float v0;
    public final ArrayList w;
    public final float w0;
    public final ArrayList x;
    public final i13 x0;
    public final ArrayList y;
    public LinearGradient y0;
    public Matrix z0;

    public uh3(Context context, yk3 yk3Var, int i, int i2) {
        super(context);
        this.a = new qm0(1, this, q53.h, 380L, false);
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.E = new ArrayList();
        nj3 nj3Var = (nj3) this;
        byte b = 0;
        qh3 qh3Var = new qh3(nj3Var, false);
        this.F = qh3Var;
        byte b2 = 1;
        qh3 qh3Var2 = new qh3(nj3Var, true);
        this.G = qh3Var2;
        Paint paint = new Paint();
        this.H = new Paint(1);
        this.I = new Paint(1);
        nb1 nb1Var = new nb1(this);
        this.J = nb1Var;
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
        this.x0 = new i13((byte) 11);
        this.C0 = 0.3f;
        this.F0 = 1.0f;
        new OvershootInterpolator(0.9f);
        this.K0 = new OvershootInterpolator(0.95f);
        wj4 wj4Var = new wj4(this);
        this.M0 = wj4Var;
        this.b = i2;
        this.f = i;
        this.f0 = yk3Var;
        this.t0 = gl.M(68.0f);
        this.s = fg7.s1(i).O1();
        oh3 oh3Var = new oh3(nj3Var, context, b);
        this.h = oh3Var;
        oh3Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        oh3Var.setClipToPadding(false);
        oh3Var.setClipChildren(false);
        nb1Var.h = new lh3(nj3Var, b);
        jc jcVar = new jc(nj3Var, (byte) 27);
        nb1Var.l = true;
        nb1Var.j = jcVar;
        oh3Var.j(new tp2(nj3Var, (byte) 6));
        fd3 fd3Var = new fd3();
        this.S = fd3Var;
        fd3Var.C = false;
        fd3Var.n(150L);
        fd3Var.m = false;
        oh3Var.setItemAnimator(fd3Var);
        a86 a86Var = new a86(0, false);
        this.T = a86Var;
        oh3Var.setLayoutManager(a86Var);
        oh3Var.setOnItemClickListener(new u(nj3Var, (byte) 20));
        oh3Var.setOnItemLongClickListener(new ku2(nj3Var, (byte) 22));
        oh3Var.setAdapter(qh3Var);
        addView(oh3Var, vxe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        hn hnVar = new hn(getContext(), true, true, false);
        this.U = hnVar;
        hnVar.setGravity(3);
        hnVar.setTextColor(getTextLogoColor());
        hnVar.setTypeface(gl.o());
        hnVar.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        hnVar.setTextSize(gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        hnVar.setImportantForAccessibility(1);
        hnVar.setFocusableInTouchMode(true);
        addView(hnVar, vxe.c(-2.0f, -1));
        ImageView imageView = new ImageView(context);
        this.W = imageView;
        imageView.setContentDescription(ue6.M0(R.string.AppName, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.telegram_logo_2);
        imageView.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        imageView.setImportantForAccessibility(1);
        imageView.setFocusableInTouchMode(true);
        addView(imageView, vxe.c(22.0f, 90));
        tl tlVar = new tl(gl.M(26.0f), null);
        this.b0 = tlVar;
        tlVar.a = true;
        tlVar.setCallback(this);
        ImageView imageView2 = new ImageView(context);
        this.a0 = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageDrawable(tlVar);
        addView(imageView2, vxe.c(40.0f, 40));
        c6 c6Var = new c6(nj3Var, context, wj4Var);
        this.V = c6Var;
        addView(c6Var, vxe.c(-2.0f, -2));
        paint.setColor(-2762018);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(gl.M(1.0f));
        this.c = getContext().getDrawable(R.drawable.msg_mini_addstory);
        oh3 oh3Var2 = new oh3(nj3Var, getContext(), b2);
        this.r = oh3Var2;
        getContext();
        oh3Var2.setLayoutManager(new a86(0, false));
        oh3Var2.i(new or1(b2));
        ph3 ph3Var = new ph3();
        this.d = ph3Var;
        ph3Var.C = false;
        ph3Var.m = false;
        oh3Var2.setItemAnimator(ph3Var);
        oh3Var2.setAdapter(qh3Var2);
        oh3Var2.setClipChildren(false);
        addView(oh3Var2, vxe.d(-1, -2.0f, 0, 0.0f, 4.0f, 0.0f, 0.0f));
        setClipChildren(false);
        setClipToPadding(false);
        d();
        p(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        return this.b == 0 ? f(etb.A8) : f(etb.P8);
    }

    private int getTextLogoColor() {
        return f(etb.Xl);
    }

    public final void b() {
        this.O = 1.0f - gl.S1(1.0f - this.d0, 1.0f, 1.0f - this.e0);
        d();
        float f = this.O;
        byte b = 0;
        int i = f == 1.0f ? 2 : f != 0.0f ? 1 : 0;
        if (this.P != i) {
            this.P = i;
            if (i != 1 && this.L) {
                gl.d3(new jh3(this, b));
            }
            int i2 = this.P;
            oh3 oh3Var = this.r;
            oh3 oh3Var2 = this.h;
            if (i2 == 0) {
                gl.e0(oh3Var2, new mm0((byte) 7));
                oh3Var.setVisibility(4);
                oh3Var2.setVisibility(0);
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
                        if (((rh3) arrayList2.get(i4)).c != dgc.h(i3).e() || m()) {
                            arrayList.add(Long.valueOf(((rh3) arrayList2.get(i4)).c));
                            if (arrayList.size() == 3) {
                                break;
                            }
                        }
                        i4++;
                    }
                    oh3Var.setVisibility(4);
                    oh3Var2.setVisibility(0);
                } else if (i2 == 2) {
                    oh3Var.setVisibility(0);
                    oh3Var2.setVisibility(4);
                    this.T.g1(0, 0);
                    xh7 xh7Var = fg7.s1(i3).O1().K;
                    gl.r(xh7Var);
                    xh7Var.run();
                    aw0 aw0Var = this.s0;
                    if (aw0Var != null) {
                        aw0Var.a();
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
        a86 a86Var = this.T;
        int M02 = a86Var.M0() + 10;
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        ebb ebbVar = this.s;
        if (M02 > size || ((M0 = a86Var.M0() + 9) < arrayList.size() && ebbVar.D(0, ((rh3) arrayList.get(M0)).c) == 0)) {
            boolean z = this.b == 1;
            if (z) {
                if (!ebbVar.z) {
                    return;
                }
            } else if (!ebbVar.p) {
                return;
            }
            ebbVar.S(z);
        }
    }

    public final void d() {
        float a = bze.a(Math.min(this.O, this.e0), 0.0f, 1.0f);
        float f = this.a.e;
        float f2 = 1.0f - f;
        float f3 = f * a;
        float f4 = f2 * a;
        hn hnVar = this.U;
        if (hnVar != null) {
            hnVar.setAlpha(f3);
            hnVar.setVisibility(f3 > 0.0f ? 0 : 8);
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

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.y5 && this.m0) {
            p(getVisibility() == 0, false);
            gl.d3(new jh3(this, (byte) 2));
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
        oh3 oh3Var;
        float f3;
        float f4;
        oh3 oh3Var2;
        boolean z;
        Canvas canvas2;
        boolean z2;
        float f5;
        double d;
        boolean z3;
        float f6;
        float f7;
        oh3 oh3Var3;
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
        float measuredHeight = (getMeasuredHeight() - a.getCurrentActionBarHeight()) - gl.M(4.0f);
        float f14 = 0.0f;
        float S14 = gl.S1(0.0f, measuredHeight, this.d0);
        oh3 oh3Var4 = this.h;
        oh3Var4.setTranslationY(S14);
        oh3 oh3Var5 = this.r;
        oh3Var5.setTranslationY(S14);
        oh3Var5.setTranslationX(this.t0);
        int i4 = 0;
        while (true) {
            arrayList = this.Q;
            if (i4 >= arrayList.size()) {
                break;
            }
            ((th3) arrayList.get(i4)).a = false;
            i4++;
        }
        arrayList.clear();
        int i5 = this.P;
        int i6 = -1;
        ArrayList arrayList2 = this.R;
        if ((i5 == 1 || i5 == 0) && !arrayList2.isEmpty()) {
            i = -1;
            f = 4.0f;
            for (int i7 = 0; i7 < oh3Var4.getChildCount(); i7++) {
                th3 th3Var = (th3) oh3Var4.getChildAt(i7);
                i = th3Var.F == ((Long) arrayList2.get(0)).longValue() ? RecyclerView.S(th3Var) : i;
            }
        } else {
            f = 4.0f;
            i = this.P == 2 ? 0 : -1;
        }
        int i8 = this.P;
        if (i8 < 0 || i8 == 2) {
            f2 = S14;
            oh3Var = oh3Var4;
            f3 = 2.0f;
            float f15 = 0.0f;
            for (int i9 = 0; i9 < oh3Var5.getChildCount(); i9++) {
                float x = ((th3) oh3Var5.getChildAt(i9)).getX() + oh3Var5.getX() + r4.getMeasuredWidth();
                if (f15 == 0.0f || x > f15) {
                    f15 = x;
                }
            }
            f4 = f15;
        } else {
            if (i == -1) {
                a86 a86Var = this.T;
                i = a86Var.H0();
                if (i == -1) {
                    i = a86Var.K0();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            oh3Var4.setAlpha(1.0f - Utilities.i(this.O / this.C0, 1.0f, 0.0f));
            this.p0 = -1;
            if (this.o0 != 0.0f) {
                int i10 = -1;
                int i11 = 0;
                f3 = 2.0f;
                while (i11 < oh3Var4.getChildCount()) {
                    View childAt = oh3Var4.getChildAt(i11);
                    if (childAt.getX() < f14 || childAt.getX() + childAt.getMeasuredWidth() > getMeasuredWidth() || (S = RecyclerView.S(childAt)) < 0 || (i10 != i6 && S >= i10)) {
                        f13 = S14;
                    } else {
                        f13 = S14;
                        if (((rh3) this.y.get(S)).c != dgc.h(this.f).n) {
                            this.q0 = (th3) childAt;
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
            while (i12 < oh3Var4.getChildCount()) {
                th3 th3Var2 = (th3) oh3Var4.getChildAt(i12);
                th3Var2.setClipInParent(false);
                sbb sbbVar = th3Var2.P;
                int S2 = RecyclerView.S(th3Var2);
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
                        th3Var2.d(f17, this.e0, this.o0, this.p0 != th3Var2.b);
                        sbbVar.g = 0.0f;
                        RectF rectF = sbbVar.F;
                        sbbVar.h = 0.0f;
                        sbbVar.i = 0.0f;
                        sbbVar.j = 0.0f;
                        if (S2 > i || S2 >= arrayList2.size() + i) {
                            z3 = z2;
                            f6 = f16;
                            f7 = f17;
                            oh3Var3 = oh3Var4;
                            sbbVar.k = false;
                        } else {
                            th3 th3Var3 = (th3) oh3Var4.getChildAt(i12 - 1);
                            if (th3Var3 != null) {
                                sbb sbbVar2 = th3Var3.P;
                                float M2 = gl.M(48.0f);
                                float M3 = gl.M(26.33f);
                                z3 = z2;
                                float S15 = (gl.S1(M2, M3, th3Var3.K) + gl.M(8.0f)) / f3;
                                float S16 = (gl.S1(M2, M3, th3Var2.K) + gl.M(8.0f)) / f3;
                                float x2 = th3Var3.getX() + sbbVar2.F.centerX();
                                float y = th3Var3.getY() + sbbVar2.F.centerY();
                                float x3 = th3Var2.getX() + rectF.centerX();
                                float y2 = th3Var2.getY() + rectF.centerY();
                                float f19 = x3 - x2;
                                float f20 = y2 - y;
                                f6 = f16;
                                if (((float) Math.sqrt((f20 * f20) + (f19 * f19))) < S15 + S16) {
                                    float degrees = (float) Math.toDegrees(Math.acos(r1 / r3) * 2.0d);
                                    f7 = f17;
                                    oh3Var3 = oh3Var4;
                                    float degrees2 = (float) Math.toDegrees(Math.atan2(f20, f19));
                                    float f21 = degrees / f3;
                                    sbbVar2.g = degrees2 - f21;
                                    sbbVar2.h = degrees2 + f21;
                                    float degrees3 = (float) Math.toDegrees(Math.atan2(-f20, -f19));
                                    float f22 = -Math.abs(degrees3 - f21);
                                    float abs = Math.abs(degrees3 + f21);
                                    sbbVar.i = f22;
                                    sbbVar.j = abs;
                                } else {
                                    f7 = f17;
                                    oh3Var3 = oh3Var4;
                                    sbbVar2.g = 0.0f;
                                    sbbVar2.h = 0.0f;
                                    sbbVar.i = 0.0f;
                                    sbbVar.j = 0.0f;
                                }
                                sbbVar2.k = false;
                                sbbVar.k = false;
                            } else {
                                z3 = z2;
                                f6 = f16;
                                f7 = f17;
                                oh3Var3 = oh3Var4;
                            }
                        }
                        M = gl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                        float f23 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                        if (S2 > i) {
                            f8 = 0.0f;
                            S1 = 0.0f;
                        } else if (S2 == i + 1) {
                            S1 = gl.S1(gl.M(16.0f), 0.0f, this.O) + ((gl.M(16.0f) * f7) - gl.O(0.5f));
                            f8 = 0.0f;
                        } else {
                            f8 = 0.0f;
                            S1 = gl.S1(gl.M(32.0f), 0.0f, this.O) + (((gl.M(16.0f) * f7) + gl.M(16.0f)) - gl.O(0.5f));
                        }
                        float f24 = S1 + this.t0;
                        if (this.B0) {
                            if (this.o0 > f8) {
                                int i15 = th3Var2.b;
                                int i16 = this.p0;
                                if (i15 < i16) {
                                    f12 = -M;
                                } else if (i15 > i16) {
                                    f12 = M;
                                }
                                S12 = gl.S1(f24 - th3Var2.getLeft(), f12, 1.0f - this.J0);
                                f9 = 0.0f;
                            }
                            f12 = 0.0f;
                            S12 = gl.S1(f24 - th3Var2.getLeft(), f12, 1.0f - this.J0);
                            f9 = 0.0f;
                        } else {
                            f9 = 0.0f;
                            S12 = gl.S1(0.0f, f24 - th3Var2.getLeft(), this.K0.getInterpolation(this.F0));
                        }
                        float a = bze.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                        i2 = S2 - i;
                        if (i2 != 0) {
                            f10 = 0.65f;
                            S13 = gl.S1(f9, f2 - f5, q53.h.getInterpolation(this.O));
                        } else {
                            f10 = 0.65f;
                            if (i2 == 1) {
                                S13 = gl.S1(f9, (f2 - f5) * 0.65f, q53.h.getInterpolation(this.O));
                            } else {
                                f11 = f9;
                                float f25 = (th3Var2.b == this.p0 || this.o0 <= f9) ? 0.0f : (-M) / f3;
                                float S17 = gl.S1(i2 == 0 ? gl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? gl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                                if (this.O > 0.0f) {
                                    boolean z4 = S2 >= i && S2 <= i + 2;
                                    if (!z3) {
                                        th3Var2.setCrossfadeTo(-1L);
                                    } else if (i2 < 0 || i2 >= arrayList2.size()) {
                                        th3Var2.setCrossfadeTo(-1L);
                                    } else {
                                        th3Var2.setCrossfadeTo(((Long) arrayList2.get(i2)).longValue());
                                    }
                                    th3Var2.a = z4;
                                    th3Var2.d = S2 == i;
                                    th3Var2.c = S2 >= (arrayList2.size() + i) + (-1);
                                    th3Var2.setTranslationX(S12);
                                    th3Var2.setTranslationY(S17);
                                    if (z4) {
                                        arrayList.add(th3Var2);
                                    }
                                } else if (oh3Var3.getItemAnimator() == null || !oh3Var3.getItemAnimator().k()) {
                                    if (this.o0 > 0.0f) {
                                        int i17 = th3Var2.b;
                                        int i18 = this.p0;
                                        if (i17 < i18) {
                                            th3Var2.setAlpha(f23);
                                        } else if (i17 > i18) {
                                            th3Var2.setAlpha(f23);
                                        } else {
                                            th3Var2.setAlpha(1.0f);
                                        }
                                    } else {
                                        th3Var2.setAlpha(1.0f);
                                    }
                                    th3Var2.setTranslationX(S12);
                                    th3Var2.setTranslationY(S17);
                                }
                                if (th3Var2.a) {
                                    float M4 = (gl.M(70.0f) / f3) + (th3Var2.getMeasuredWidth() / f3) + th3Var2.getX() + oh3Var3.getX();
                                    if (f6 == 0.0f || M4 > f6) {
                                        f16 = M4;
                                        i12++;
                                        measuredHeight = f5;
                                        z2 = z3;
                                        oh3Var4 = oh3Var3;
                                    }
                                }
                                f16 = f6;
                                i12++;
                                measuredHeight = f5;
                                z2 = z3;
                                oh3Var4 = oh3Var3;
                            }
                        }
                        f11 = S13;
                        if (th3Var2.b == this.p0) {
                        }
                        float S172 = gl.S1(i2 == 0 ? gl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? gl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a);
                        if (this.O > 0.0f) {
                        }
                        if (th3Var2.a) {
                        }
                        f16 = f6;
                        i12++;
                        measuredHeight = f5;
                        z2 = z3;
                        oh3Var4 = oh3Var3;
                    }
                }
                d = 0.25d;
                if (S2 < i) {
                }
                th3Var2.d(f17, this.e0, this.o0, this.p0 != th3Var2.b);
                sbbVar.g = 0.0f;
                RectF rectF2 = sbbVar.F;
                sbbVar.h = 0.0f;
                sbbVar.i = 0.0f;
                sbbVar.j = 0.0f;
                if (S2 > i) {
                }
                z3 = z2;
                f6 = f16;
                f7 = f17;
                oh3Var3 = oh3Var4;
                sbbVar.k = false;
                M = gl.M(16.0f) * Utilities.i((this.o0 - 0.5f) / 0.5f, 1.0f, 0.0f);
                float f232 = (float) (((1.0f - r1) * 0.5f) + 0.5d);
                if (S2 > i) {
                }
                float f242 = S1 + this.t0;
                if (this.B0) {
                }
                float a2 = bze.a((this.d0 - 0.2f) / 0.1f, f9, 1.0f);
                i2 = S2 - i;
                if (i2 != 0) {
                }
                f11 = S13;
                if (th3Var2.b == this.p0) {
                }
                float S1722 = gl.S1(i2 == 0 ? gl.S1(f25, f2 - f5, this.H0) : i2 == 1 ? gl.S1(f25, (f2 - f5) * f10, this.H0) : 0.0f, f11, a2);
                if (this.O > 0.0f) {
                }
                if (th3Var2.a) {
                }
                f16 = f6;
                i12++;
                measuredHeight = f5;
                z2 = z3;
                oh3Var4 = oh3Var3;
            }
            f4 = f16;
            oh3Var = oh3Var4;
        }
        if (this.K != null) {
            float V1 = gl.V1(q53.g.getInterpolation(this.O), 29, 74);
            oh3Var2 = oh3Var;
            z = false;
            if (oh3Var.getChildCount() > 0) {
                V1 += oh3Var2.getChildAt(0).getLeft();
            }
            this.K.o(0.0f, V1);
        } else {
            oh3Var2 = oh3Var;
            z = false;
        }
        float min = Math.min(this.O, this.e0);
        float visibleItemsMeasuredWidthWithAlpha = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) - gl.M(6.0f);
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
            float totalVisibility = c6Var.getTotalVisibility() * (-gl.M(10.0f));
            hn hnVar = this.U;
            hnVar.setPivotX(0.0f);
            hnVar.setScaleX(gl.S1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            hnVar.setScaleY(gl.S1(1.0f, 0.95f, c6Var.getTotalVisibility()));
            float M5 = f2 - ((gl.M(56.0f) - a.getCurrentActionBarHeight()) / f3);
            hnVar.setTranslationY((((gl.M(14.0f) + M5) - ((hnVar.getMeasuredHeight() - hnVar.getTextHeight()) / f3)) + gl.M(f)) - (c6Var.getTotalVisibility() * gl.M(6.0f)));
            int M6 = gl.M(72.0f);
            float f26 = this.O;
            float S18 = gl.S1(gl.M(48.0f), gl.M(26.33f), f26) / f3;
            float i19 = et2.i(S18, f3, gl.S1((M6 / f3) - S18, 0.0f, f26), -M6) + gl.M(12.0f) + f4;
            hnVar.setTranslationX(i19);
            gn drawable = hnVar.getDrawable();
            drawable.O = (this.r0.F.getVisibleItemsMeasuredWidthWithAlpha() * min) + (i19 - gl.M(12.0f));
            drawable.invalidateSelf();
            float translationX = hnVar.getTranslationX() + gl.M(1.0f);
            ImageView imageView = this.W;
            imageView.setTranslationX(translationX);
            imageView.setTranslationY(gl.M(22.333f) + M5 + totalVisibility);
            float translationX2 = (hnVar.getTranslationX() - gl.O(3.33f)) + imageView.getMeasuredWidth();
            ImageView imageView2 = this.a0;
            imageView2.setTranslationX(translationX2);
            imageView2.setTranslationY(gl.M(11.333f) + M5 + totalVisibility);
            c6Var.setTranslationX(hnVar.getTranslationX());
            c6Var.setTranslationY(M5 + gl.M(31.333f));
        }
        super.dispatchDraw(canvas);
        int i20 = this.P;
        if (i20 >= 0 && i20 != 2) {
            Collections.sort(arrayList, this.x0);
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                th3 th3Var4 = (th3) arrayList.get(i21);
                canvas2.save();
                canvas2.translate(th3Var4.getX() + oh3Var2.getX(), th3Var4.getY() + oh3Var2.getY());
                th3Var4.draw(canvas2);
                canvas2.restore();
            }
        }
        if (z5) {
            float M7 = gl.M(16.0f);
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
            canvas.drawRect((getWidth() - visibleItemsMeasuredWidthWithAlpha) - M7, 0.0f, (getWidth() - visibleItemsMeasuredWidthWithAlpha) + gl.M(1.0f), getHeight(), this.A0);
            canvas.restore();
            canvas.restore();
        }
        canvas.restore();
    }

    public final th3 e(long j) {
        oh3 oh3Var = this.P == 2 ? this.r : this.h;
        for (int i = 0; i < oh3Var.getChildCount(); i++) {
            View childAt = oh3Var.getChildAt(i);
            if (childAt instanceof th3) {
                th3 th3Var = (th3) childAt;
                if (th3Var.F == j) {
                    return th3Var;
                }
            }
        }
        return null;
    }

    public final int f(int i) {
        yk3 yk3Var = this.f0;
        return (yk3Var == null || yk3Var.getResourceProvider() == null) ? etb.w0(null, i, false) : yk3Var.getThemedColor(i);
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

    public kj5 getPremiumHint() {
        return this.K;
    }

    public final void h() {
        if (this.s.I()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(dgc.h(this.f).n));
            this.f0.getOrCreateStoryViewer().K(getContext(), null, arrayList, 0, null, null, mbb.a(this.r), false);
        }
    }

    public final void i(th3 th3Var, boolean z) {
        ValueAnimator valueAnimator;
        if ((z && (valueAnimator = this.I0) != null && valueAnimator.isRunning()) || th3Var == null) {
            return;
        }
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        boolean z2 = th3Var.G;
        ebb ebbVar = this.s;
        if (z2 && !ebbVar.I()) {
            if (fg7.s1(this.f).k5()) {
                j(0L);
                return;
            } else {
                n();
                return;
            }
        }
        if (ebbVar.J(th3Var.F) || ebbVar.L(th3Var.F)) {
            TL_stories.PeerStories x = ebbVar.x(th3Var.F);
            long j = th3Var.F;
            aw0 aw0Var = this.s0;
            if (aw0Var != null) {
                aw0Var.a();
                this.s0 = null;
            }
            xf2 xf2Var = new xf2((Object) this, (Object) th3Var, j, (byte) 20);
            if (z) {
                xf2Var.run();
                return;
            }
            aw0 n = vbb.n(x, xf2Var);
            th3Var.e = n;
            this.s0 = n;
            if (n != null) {
                ebbVar.g0(th3Var.F, true);
            }
        }
    }

    public final void j(long j) {
        th3 th3Var;
        vx n;
        yk3 yk3Var = this.f0;
        int i = this.f;
        if (j == 0 && (n = fg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            yk3Var.showDialog(new o76(n.b(), this.f, null, getContext(), this.f0));
            return;
        }
        int i2 = 0;
        while (true) {
            oh3 oh3Var = this.h;
            if (i2 >= oh3Var.getChildCount()) {
                th3Var = null;
                break;
            }
            th3Var = (th3) oh3Var.getChildAt(i2);
            if (j != 0) {
                if (th3Var.F == j) {
                    break;
                } else {
                    i2++;
                }
            } else if (th3Var.G) {
                break;
            } else {
                i2++;
            }
        }
        if (th3Var == null) {
            return;
        }
        if (j == 0) {
            vgb.D(yk3Var.getParentActivity(), i).R(qgb.c(th3Var));
            return;
        }
        atb resourceProvider = yk3Var != null ? yk3Var.getResourceProvider() : null;
        hd hdVar = new hd(3, resourceProvider, getContext());
        hdVar.q(500L);
        fg7.s1(i).O1().j(j, new x9c((Object) this, (Object) hdVar, j, (Object) th3Var, (byte) 2), true, resourceProvider);
    }

    public final boolean k(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((rh3) arrayList.get(i)).c == j) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            a86 a86Var = this.T;
            if (i < a86Var.H0()) {
                a86Var.g1(i, 0);
                return true;
            }
            if (i > a86Var.L0()) {
                a86Var.h1(i, 0, true);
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
                    gl.e0(this.h, new mm0((byte) 8));
                    return;
                }
                final byte b3 = 2;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, z2 ? 1.0f : 0.0f);
                this.D0 = ofFloat;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ih3
                    public final /* synthetic */ uh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b;
                        uh3 uh3Var = this.b;
                        switch (b4) {
                            case 0:
                                uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                uh3Var.b();
                                break;
                            case 1:
                                uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                uh3Var.invalidate();
                                break;
                        }
                    }
                });
                this.D0.setInterpolator(q53.h);
                float f2 = this.d0;
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, z2 ? f2 : 0.0f);
                this.G0 = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ih3
                    public final /* synthetic */ uh3 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b4 = b2;
                        uh3 uh3Var = this.b;
                        switch (b4) {
                            case 0:
                                uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                uh3Var.b();
                                break;
                            case 1:
                                uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            case 2:
                                uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                break;
                            default:
                                uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                uh3Var.invalidate();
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
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ih3
                        public final /* synthetic */ uh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b4 = b3;
                            uh3 uh3Var = this.b;
                            switch (b4) {
                                case 0:
                                    uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.b();
                                    break;
                                case 1:
                                    uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.invalidate();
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
                    this.I0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ih3
                        public final /* synthetic */ uh3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b42 = b4;
                            uh3 uh3Var = this.b;
                            switch (b42) {
                                case 0:
                                    uh3Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.b();
                                    break;
                                case 1:
                                    uh3Var.H0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                case 2:
                                    uh3Var.F0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    break;
                                default:
                                    uh3Var.J0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                    uh3Var.invalidate();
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
        long j = dgc.h(this.f).n;
        ebb ebbVar = this.s;
        if (ebbVar.K(j)) {
            return true;
        }
        return ebbVar.I() && ebbVar.g.size() <= 3;
    }

    public final void n() {
        kj5 kj5Var = this.K;
        if (kj5Var == null) {
            kj5 kj5Var2 = new kj5(getContext(), 1);
            kj5Var2.i(f(etb.wj));
            kj5Var2.q(true);
            kj5Var2.L = Layout.Alignment.ALIGN_CENTER;
            kj5Var2.o(0.0f, 29.0f);
            this.K = kj5Var2;
            SpannableStringBuilder O2 = gl.O2(ue6.N0("StoriesPremiumHint2").replace('\n', ' '), etb.xj, 0, new jh3(this, (byte) 1), null);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) O2.getSpans(0, O2.length(), ClickableSpan.class);
            if (clickableSpanArr != null && clickableSpanArr.length >= 1) {
                O2.setSpan(new edc(gl.o()), O2.getSpanStart(clickableSpanArr[0]), O2.getSpanEnd(clickableSpanArr[0]), 33);
            }
            kj5 kj5Var3 = this.K;
            kj5Var3.h = kj5.a(O2, kj5Var3.getTextPaint());
            this.K.u(O2);
            this.K.setPadding(gl.M(8.0f), gl.M(24.0f), gl.M(8.0f), 0);
            if (getParent() instanceof FrameLayout) {
                ((FrameLayout) getParent()).addView(this.K, vxe.e(-1, or7.f2, 51));
            }
            kj5Var = this.K;
        }
        if (kj5Var != null) {
            if (kj5Var.W) {
                jx0.E.a();
            }
            this.K.w();
        }
    }

    public final void o() {
        d45 d45Var = vbb.b;
        byte b = 0;
        if (d45Var != null) {
            d45Var.d(etb.w0(null, etb.cl, false), etb.w0(null, etb.dl, false), 0, 0);
        }
        d45 d45Var2 = vbb.c;
        if (d45Var2 != null) {
            d45Var2.d(etb.w0(null, etb.el, false), etb.w0(null, etb.fl, false), 0, 0);
        }
        d45[] d45VarArr = vbb.a;
        d45 d45Var3 = d45VarArr[0];
        if (d45Var3 != null) {
            d45Var3.d(etb.w0(null, etb.al, false), etb.w0(null, etb.bl, false), 0, 0);
        }
        d45 d45Var4 = d45VarArr[1];
        if (d45Var4 != null) {
            d45Var4.d(etb.w0(null, etb.Yk, false), etb.w0(null, etb.Zk, false), 0, 0);
        }
        if (vbb.d != null) {
            int w0 = etb.w0(null, etb.ok, false);
            int w02 = etb.w0(null, etb.q7, false);
            vbb.d.d(yn2.f(0.25f, w0, w02), w02, 0, 0);
        }
        int textColor = getTextColor();
        this.U.setTextColor(getTextLogoColor());
        c6 c6Var = this.V;
        if (c6Var != null) {
            c6Var.b();
        }
        this.W.setColorFilter(getTextLogoColor(), PorterDuff.Mode.MULTIPLY);
        gl.e0(this.h, new kh3(textColor, b));
        gl.e0(this.r, new mm0((byte) 9));
        try {
            tl tlVar = this.b0;
            if (tlVar != null) {
                tlVar.k(Integer.valueOf(f(etb.qi)));
            }
            ImageView imageView = this.a0;
            if (imageView != null) {
                imageView.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p(false, false);
        or7.f(this.f).b(this, or7.y5);
        wj4 wj4Var = this.M0;
        wj4Var.a = true;
        AnimatorSet animatorSet = (AnimatorSet) wj4Var.d;
        if (!animatorSet.isRunning()) {
            animatorSet.start();
        }
        this.b0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.f).n(this, or7.y5);
        wj4 wj4Var = this.M0;
        wj4Var.a = false;
        ((AnimatorSet) wj4Var.d).cancel();
        aw0 aw0Var = this.s0;
        if (aw0Var != null) {
            aw0Var.a();
            this.s0 = null;
        }
        this.b0.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.U.setTextSize(gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        this.N = gl.M(70.0f);
        gl.P.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(89.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.P == 2) {
            int M = gl.M((this.E.size() * 26.33f) - (Math.max(0, r0 - 1) * 16.0f));
            oh3 oh3Var = this.r;
            int x = (int) oh3Var.getX();
            int y = (int) oh3Var.getY();
            int x2 = (int) (oh3Var.getX() + M);
            int y2 = (int) (oh3Var.getY() + oh3Var.getHeight());
            nb1 nb1Var = this.J;
            nb1Var.getClass();
            RectF rectF = gl.P;
            rectF.set(x, y, x2, y2);
            nb1Var.i = false;
            nb1Var.c = 0;
            nb1Var.a(rectF);
            if (nb1Var.b(motionEvent)) {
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
        ebb ebbVar = this.s;
        if (i != 1) {
            arrayList4.add(new rh3(dgc.h(i2).e()));
            arrayList = ebbVar.g;
        } else {
            arrayList = ebbVar.h;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            long n = bh3.n(((TL_stories.PeerStories) arrayList.get(i3)).peer);
            if (n != dgc.h(i2).e()) {
                arrayList4.add(new rh3(n));
            }
        }
        int size = arrayList4.size();
        if (!ebbVar.I()) {
            size--;
        }
        int max = Math.max(1, Math.max(ebbVar.C(i == 1), size));
        this.g0 = null;
        boolean H = ebbVar.H();
        hn hnVar = this.U;
        if (H) {
            arrayList2 = arrayList4;
            if (ebbVar.L(dgc.h(i2).e())) {
                String M0 = ue6.M0(2131743442, null);
                if (M0.indexOf("…") > 0) {
                    SpannableStringBuilder spannableStringBuilder = this.j0;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = SpannableStringBuilder.valueOf(M0);
                        vfc vfcVar = new vfc();
                        spannableStringBuilder.setSpan(vfcVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        vfcVar.a = hnVar;
                        vfcVar.n = true;
                        this.j0 = spannableStringBuilder;
                    }
                    this.g0 = spannableStringBuilder;
                } else {
                    this.g0 = M0;
                }
            } else {
                this.g0 = this.t0 < ((float) gl.M(50.0f)) ? null : ue6.M0(2131748044, null);
            }
        } else {
            arrayList2 = arrayList4;
            this.g0 = this.t0 < ((float) gl.M(50.0f)) ? null : ue6.G(max, "Stories", new Object[0]);
        }
        if (this.h0) {
            z3 = true;
        } else {
            z3 = true;
            hnVar.c(this.g0, z && !ue6.a0, true);
        }
        this.a.a((!TextUtils.isEmpty(this.g0) || this.h0) ? z3 : false, z);
        arrayList6.clear();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (((rh3) arrayList2.get(i4)).c != dgc.h(i2).n || m()) {
                arrayList6.add((rh3) arrayList2.get(i4));
                if (arrayList6.size() >= 3) {
                    break;
                }
            }
        }
        oh3 oh3Var = this.h;
        oh3 oh3Var2 = this.r;
        if (!z) {
            oh3Var.setItemAnimator(null);
            oh3Var2.setItemAnimator(null);
        } else if (this.P == 2) {
            oh3Var2.setItemAnimator(this.d);
            oh3Var.setItemAnimator(null);
        } else {
            oh3Var.setItemAnimator(this.S);
            oh3Var2.setItemAnimator(null);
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
        this.o0 = f / gl.M(90.0f);
        invalidate();
        this.h.invalidate();
    }

    public void setProgressToCollapse(float f) {
        l(true, f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        kj5 kj5Var = this.K;
        if (kj5Var != null) {
            kj5Var.setTranslationY(f);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 1) {
            d();
        }
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
