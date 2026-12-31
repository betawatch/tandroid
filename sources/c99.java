// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class c99 extends FrameLayout implements ss7, tue {
    public static final qx1 p1 = new qx1(Float.class, "transitionProgress", (byte) 3);
    public float A0;
    public n53 B0;
    public ValueAnimator C0;
    public final a99 D0;
    public boolean E0;
    public float F0;
    public final HashSet G0;
    public float H;
    public final HashSet H0;
    public final float I;
    public boolean I0;
    public final float J;
    public boolean J0;
    public int K;
    public boolean K0;
    public z77 L;
    public final Paint L0;
    public boolean M;
    public final Paint M0;
    public int N;
    public ee2 N0;
    public long O;
    public boolean O0;
    public boolean P;
    public final ep P0;
    public boolean Q;
    public final byte Q0;
    public boolean R;
    public boolean R0;
    public float S;
    public boolean S0;
    public long T;
    public Runnable T0;
    public ValueAnimator U;
    public boolean U0;
    public FrameLayout V;
    public aa6 V0;
    public o2a W;
    public int W0;
    public int X0;
    public float Y0;
    public float Z0;
    public boolean a;
    public final ArrayList a0;
    public cn0 a1;
    public final u98 b;
    public final ArrayList b0;
    public cn0 b1;
    public final float c;
    public final ArrayList c0;
    public cn0 c1;
    public final ArrayList d;
    public final wf2 d0;
    public en0 d1;
    public final ArrayList e;
    public final i93 e0;
    public hn0 e1;
    public final Paint f;
    public final RectF f0;
    public int f1;
    public boolean g0;
    public boolean g1;
    public final Paint h;
    public final HashSet h0;
    public boolean h1;
    public final HashSet i0;
    public ee2 i1;
    public final int[] j0;
    public boolean j1;
    public b99 k0;
    public boolean k1;
    public final Rect l0;
    public boolean l1;
    public final Drawable m0;
    public Paint m1;
    public final Paint n;
    public final boolean n0;
    public Matrix n1;
    public final wue o0;
    public LinearGradient o1;
    public p99 p0;
    public int q0;
    public float r;
    public float r0;
    public float s;
    public float s0;
    public float t0;
    public float u0;
    public boolean v0;
    public float w;
    public long w0;
    public final RectF x;
    public e x0;
    private Path y;
    public lq8 y0;
    public q53 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public c99(int i, int i2, wue wueVar, Context context, e eVar) {
        super(context);
        byte b = 0;
        this.a = false;
        this.d = new ArrayList();
        this.e = new ArrayList();
        byte b2 = 1;
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new Paint(1);
        this.n = new Paint(1);
        this.w = 1.0f;
        this.x = new RectF();
        this.y = new Path();
        this.H = pm.M(72.0f);
        float M = pm.M(8.0f);
        this.I = M;
        this.J = M / 2.0f;
        this.K = pm.M(36.0f);
        this.a0 = new ArrayList(20);
        this.b0 = new ArrayList(10);
        this.c0 = new ArrayList(20);
        this.f0 = new RectF();
        this.g0 = false;
        this.h0 = new HashSet();
        this.i0 = new HashSet();
        byte b3 = 2;
        this.j0 = new int[2];
        Rect rect = new Rect();
        this.l0 = rect;
        this.G0 = new HashSet();
        this.H0 = new HashSet();
        Paint paint2 = new Paint(1);
        this.L0 = paint2;
        Paint paint3 = new Paint(1);
        this.M0 = paint3;
        this.P0 = new ep((int[]) null);
        this.S0 = true;
        this.k1 = false;
        this.Q0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(ave.u0(ave.c6, wueVar));
        paint3.setColor(ave.u0(ave.sk, wueVar));
        this.o0 = wueVar;
        this.N = i2;
        this.x0 = eVar;
        a99 a99Var = new a99(this, context);
        this.D0 = a99Var;
        a99Var.setVisibility(8);
        a99Var.S = false;
        a99Var.c.setVisibility(8);
        addView(a99Var);
        this.n0 = oia.c() && oia.o() != 0;
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.m0 = mutate;
        int M2 = pm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        bwe.x(this, mutate, ave.Ee, null, PorterDuff.Mode.MULTIPLY);
        u98 u98Var = new u98(b3, context, this);
        this.b = u98Var;
        u98Var.setClipChildren(false);
        u98Var.setClipToPadding(false);
        wf2 wf2Var = new wf2((ViewGroup) this, (byte) 4);
        this.d0 = wf2Var;
        u98Var.i(new q89(this, b));
        u98Var.setLayoutManager(wf2Var);
        u98Var.setOverScrollMode(2);
        i93 i93Var = new i93(this, (byte) 6);
        this.e0 = i93Var;
        u98Var.setAdapter(i93Var);
        u98Var.l(new w89(this));
        u98Var.l(new q87(this, (byte) 14));
        u98Var.i(new q89(this, b2));
        u98Var.setOnItemClickListener(new t39(this, b3));
        u98Var.setOnItemLongClickListener(new ra3(this, i));
        addView(u98Var, g2i.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (u98Var.getLayoutParams().height - u98Var.getPaddingTop()) - u98Var.getPaddingBottom();
        a99Var.getLayoutParams().width = paddingTop - pm.M(12.0f);
        a99Var.getLayoutParams().height = paddingTop;
        if (i == 2 || i == 4) {
            paint.setColor(en2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(ave.u0(ave.A8, wueVar));
        }
        cw6.e0(i2).n1();
    }

    public static HashSet f(ArrayList arrayList) {
        ygc ygcVar;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            z77 z77Var = (z77) arrayList.get(i);
            hashSet.clear();
            if (z77Var != null && (ygcVar = z77Var.k.reactions) != null && ygcVar.results != null) {
                for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                    if (z77Var.k.reactions.results.get(i2).chosen) {
                        p99 e = p99.e(z77Var.k.reactions.results.get(i2).reaction);
                        if (z || longSparseArray.indexOfKey(e.h) >= 0) {
                            hashSet.add(Long.valueOf(e.h));
                            longSparseArray.put(e.h, e);
                        }
                    }
                }
            }
            int i3 = 0;
            while (i3 < longSparseArray.size()) {
                if (!hashSet.contains(Long.valueOf(longSparseArray.keyAt(i3)))) {
                    longSparseArray.removeAt(i3);
                    i3--;
                }
                i3++;
            }
            i++;
            z = false;
        }
        HashSet hashSet2 = new HashSet();
        for (int i4 = 0; i4 < longSparseArray.size(); i4++) {
            if (longSparseArray.valueAt(i4) != null) {
                hashSet2.add((p99) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        n53 n53Var = this.B0;
        if (n53Var != null) {
            if (!n53Var.r || !z) {
                n53Var.r = true;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byte b = 0;
                    ofFloat.addUpdateListener(new i53(n53Var, b));
                    ofFloat.addListener(new l53(n53Var, b));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                } else {
                    n53Var.f();
                }
            }
            this.B0 = null;
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A8));
        hashSet.add(Integer.valueOf(ave.z8));
        hashSet.add(Integer.valueOf(ave.b5));
    }

    public final void b() {
        n53 n53Var = this.B0;
        if (n53Var != null) {
            n53Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        t43 t43Var;
        RectF rectF;
        Canvas canvas2;
        float f4;
        if (this.Q0 == 1) {
            return;
        }
        canvas.save();
        boolean z = this.P;
        RectF rectF2 = this.x;
        if (z) {
            float measuredWidth = getMeasuredWidth();
            float f5 = rectF2.top;
            float measuredHeight = getMeasuredHeight();
            t43Var = t43.f;
            canvas.clipRect(0.0f, 0.0f, measuredWidth, (pm.V1(f5, measuredHeight, t43Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            t43Var = t43.f;
            canvas.clipRect(0.0f, (pm.V1(f6, 0.0f, t43Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), pm.V1(pm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), t43Var.getInterpolation(this.S)));
        }
        float width = ((rf6.a0 || this.Q) ? this.K : getWidth() - this.K) + this.Y0;
        float paddingTop = this.P ? getPaddingTop() - d() : (getHeight() - getPaddingBottom()) + d();
        int M = pm.M(3.0f);
        Drawable drawable = this.m0;
        drawable.setAlpha(i);
        Paint paint = this.f;
        paint.setAlpha(i);
        float f7 = width - f;
        float f8 = M;
        float f9 = f8 * f2;
        int i2 = (int) (f7 - f9);
        float f10 = paddingTop - f;
        int i3 = (int) (f10 - f9);
        float f11 = width + f;
        int i4 = (int) (f11 + f9);
        float f12 = paddingTop + f;
        drawable.setBounds(i2, i3, i4, (int) (f12 + f9));
        drawable.draw(canvas);
        boolean O1 = this.k0.O1();
        float f13 = paddingTop;
        RectF rectF3 = this.f0;
        if (O1) {
            rectF3.set(f7, f10, f11, f12);
            this.k0.o1(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.b1 != null) {
                RectF rectF4 = pm.P;
                rectF4.set(f7, f10, f11, f12);
                Rect rect = pm.Q;
                rectF4.round(rect);
                rect.inset(-pm.M(8.0f), -pm.M(8.0f));
                this.b1.setBounds(rect);
                this.b1.setAlpha(paint.getAlpha());
                this.b1.draw(canvas2);
            } else {
                canvas2.drawCircle(width, f13, f4, paint);
            }
        }
        boolean z2 = rf6.a0;
        float f14 = this.I;
        float width2 = this.Y0 + this.Z0 + ((z2 || this.Q) ? this.K - f14 : (getWidth() - this.K) + f14);
        boolean z3 = this.P;
        float f15 = this.J;
        float V1 = pm.V1(z3 ? (getPaddingTop() - d()) - pm.M(16.0f) : ((getHeight() - f15) - f8) + d(), (f15 + f8) - d(), t43Var.getInterpolation(this.S));
        float f16 = (-pm.M(1.0f)) * f2;
        drawable.setBounds((int) ((width2 - f4) - f16), (int) ((V1 - f4) - f16), (int) (width2 + f4 + f16), (int) (f4 + V1 + f16));
        drawable.draw(canvas2);
        if (this.k0.O1()) {
            rectF.set(width2 - f3, V1 - f3, width2 + f3, V1 + f3);
            Canvas canvas3 = canvas2;
            this.k0.o1(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.c1 != null) {
            RectF rectF5 = pm.P;
            rectF5.set(width2 - f3, V1 - f3, width2 + f3, V1 + f3);
            Rect rect2 = pm.Q;
            rectF5.round(rect2);
            rect2.inset(-pm.M(8.0f), -pm.M(8.0f));
            this.c1.setBounds(rect2);
            this.c1.setAlpha(paint.getAlpha());
            this.c1.draw(canvas2);
        } else {
            canvas2.drawCircle(width2, V1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(ws7.d4);
        paint.setAlpha(ws7.d4);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * pm.M(6.0f));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id != this.O || getVisibility() == 0 || (lqbVar.available_reactions instanceof btb)) {
                return;
            }
            m(this.L, null, true);
            setVisibility(0);
            p(false);
            return;
        }
        if (i != ws7.r4) {
            if (i == ws7.A3) {
                m(this.L, null, true);
            }
        } else if (this.Q0 == 4) {
            invalidate();
            u98 u98Var = this.b;
            u98Var.invalidate();
            u98Var.n1();
            for (int i3 = 0; i3 < u98Var.getChildCount(); i3++) {
                View childAt = u98Var.getChildAt(i3);
                if (childAt instanceof a99) {
                    a99 a99Var = (a99) childAt;
                    a99Var.a.invalidate();
                    a99Var.b.invalidate();
                } else {
                    childAt.invalidate();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x08af  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x08d9  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        float max;
        float f2;
        float f3;
        byte b;
        float f4;
        RectF rectF;
        int i;
        float f5;
        int i2;
        RectF rectF2;
        float f6;
        boolean n;
        RectF rectF3;
        int i3;
        int i4;
        float f7;
        float f8;
        int U;
        float f9;
        float f10;
        float x;
        float scaleX;
        float f11;
        float f12;
        en enVar;
        vm vmVar;
        int i5;
        b99 b99Var;
        Canvas canvas2 = canvas;
        long min = Math.min(16L, System.currentTimeMillis() - this.T);
        this.T = System.currentTimeMillis();
        boolean z = this.R;
        float f13 = this.S;
        if (z) {
            if (f13 != 1.0f) {
                this.S = dd8.d(min, 220.0f, f13, 1.0f);
                invalidate();
            }
        } else if (f13 != 0.0f) {
            this.S = vp1.v(min, 220.0f, f13, 0.0f);
            invalidate();
        }
        aa6 aa6Var = this.V0;
        if (aa6Var != null) {
            aa6Var.setTranslationY(-d());
        }
        float max2 = (Math.max(0.25f, Math.min(this.w, 1.0f)) - 0.25f) / 0.75f;
        float f14 = this.I * max2;
        float f15 = this.J * max2;
        HashSet hashSet = this.H0;
        hashSet.clear();
        HashSet hashSet2 = this.G0;
        hashSet.addAll(hashSet2);
        hashSet2.clear();
        if (this.g1) {
            invalidate();
        }
        p99 p99Var = this.p0;
        byte b2 = this.Q0;
        if (p99Var != null && b2 != 5 && ((b99Var = this.k0) == null || b99Var.p0())) {
            float f16 = this.r0;
            if (f16 != 1.0f) {
                float longPressTimeout = (16.0f / (this.p0.a ? ViewConfiguration.getLongPressTimeout() : 1500.0f)) + f16;
                this.r0 = longPressTimeout;
                if (longPressTimeout >= 1.0f) {
                    this.r0 = 1.0f;
                }
                invalidate();
            }
        }
        p99 p99Var2 = this.p0;
        if (p99Var2 == null || !p99Var2.a) {
            float f17 = this.r0;
            this.t0 = (f17 * 2.0f) + 1.0f;
            this.u0 = 1.0f - (f17 * 0.15f);
        } else {
            this.t0 = 1.0f;
            this.u0 = 1.0f;
        }
        int save = canvas2.save();
        if (rf6.a0 || this.Q) {
            width = getWidth();
            f = 0.125f;
        } else {
            width = getWidth();
            f = 0.875f;
        }
        float f18 = width * f;
        float f19 = this.w;
        if (f19 != 1.0f) {
            canvas2.scale(f19, f19, f18, getHeight() / 2.0f);
        }
        if (rf6.a0 || this.Q) {
            max = Math.max(0.25f, this.w);
            f2 = 0.0f;
        } else {
            f2 = 1.0f - Math.max(0.25f, this.w);
            max = 1.0f;
        }
        float pullingLeftProgress = getPullingLeftProgress();
        float d = d();
        ee2 ee2Var = this.i1;
        if (ee2Var != null) {
            ee2Var.setExpandSize(d);
        }
        float width2 = (getWidth() - getPaddingRight()) * Math.min(1.0f, f2);
        float topOffset = getTopOffset();
        float paddingTop = getPaddingTop();
        u98 u98Var = this.b;
        float f20 = f2;
        float f21 = max;
        RectF rectF4 = this.x;
        rectF4.set(getPaddingLeft() + width2, (((1.0f - this.u0) * u98Var.getMeasuredHeight()) + paddingTop) - d, (getWidth() - getPaddingRight()) * max, (getHeight() - getPaddingBottom()) + d);
        this.H = c50.c(d, 2.0f, rectF4.height() - topOffset, 2.0f);
        if (b2 != 1) {
            f3 = 255.0f;
            int i6 = (int) (Utilities.i(1.0f - (this.A0 / 0.05f), 1.0f, 0.0f) * 255.0f);
            Drawable drawable = this.m0;
            drawable.setAlpha(i6);
            float paddingLeft = getPaddingLeft();
            int width3 = getWidth() - getPaddingRight();
            Rect rect = this.l0;
            int i7 = (int) d;
            drawable.setBounds((int) ((((width3 + rect.right) * f20) + paddingLeft) - rect.left), (getPaddingTop() - rect.top) - i7, (int) (((getWidth() - getPaddingRight()) + rect.right) * f21), (getHeight() - getPaddingBottom()) + rect.bottom + i7);
            if (this.a1 == null) {
                drawable.draw(canvas2);
            }
        } else {
            f3 = 255.0f;
        }
        canvas2.restoreToCount(save);
        if (this.h1) {
            b = b2;
            f4 = f18;
            rectF = rectF4;
            i = 1;
            f5 = 2.0f;
        } else {
            int save2 = canvas2.save();
            float f22 = this.w;
            if (f22 != 1.0f) {
                f5 = 2.0f;
                canvas2.scale(f22, f22, f18, getHeight() / 2.0f);
            } else {
                f5 = 2.0f;
            }
            if (b2 == 1 || this.k0.O1()) {
                i5 = save2;
                b = b2;
                rectF = rectF4;
                f4 = f18;
                i = 1;
                this.k0.o1(canvas, rectF, this.H, getX(), getY(), ws7.d4, false);
                canvas2 = canvas;
            } else {
                cn0 cn0Var = this.a1;
                Paint paint = this.f;
                if (cn0Var != null) {
                    Rect rect2 = pm.Q;
                    rectF4.round(rect2);
                    rect2.inset(-pm.M(8.0f), -pm.M(8.0f));
                    this.a1.setBounds(rect2);
                    this.a1.setAlpha(paint.getAlpha());
                    this.a1.draw(canvas2);
                } else {
                    float f23 = this.H;
                    canvas2.drawRoundRect(rectF4, f23, f23, paint);
                }
                i5 = save2;
                b = b2;
                f4 = f18;
                rectF = rectF4;
                i = 1;
            }
            if (this.g0) {
                Iterator it = this.h0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        float f24 = this.H;
                        float l = Utilities.l(1.0f - getPullingLeftProgress());
                        if (this.m1 == null) {
                            this.m1 = new Paint(i);
                        }
                        if (this.n1 == null) {
                            this.n1 = new Matrix();
                        }
                        if (this.o1 == null) {
                            int u0 = ave.u0(ave.sk, this.o0);
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pm.M(64.0f), 0.0f, new int[]{u0, ave.q1(0.0f, u0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            this.o1 = linearGradient;
                            this.m1.setShader(linearGradient);
                        }
                        this.n1.reset();
                        this.n1.postTranslate(rectF.left, rectF.top);
                        this.o1.setLocalMatrix(this.n1);
                        this.m1.setAlpha((int) (l * f3));
                        canvas2.drawRoundRect(rectF, f24, f24, this.m1);
                    } else if (((p99) it.next()).a) {
                        break;
                    }
                }
            }
            canvas2.restoreToCount(i5);
        }
        this.y.rewind();
        Path path = this.y;
        float f25 = this.H;
        path.addRoundRect(rectF, f25, f25, Path.Direction.CW);
        int save3 = canvas2.save();
        float f26 = this.w;
        if (f26 != 1.0f) {
            canvas2.scale(f26, f26, f4, getHeight() / f5);
        }
        if (this.w != 0.0f) {
            byte b3 = b;
            if (getAlpha() == 1.0f || b3 == 5) {
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i8 < u98Var.getChildCount()) {
                    View childAt = u98Var.getChildAt(i8);
                    boolean z2 = i;
                    if (this.w != 1.0f && oia.j()) {
                        i10 = (int) (Math.abs((((childAt.getMeasuredWidth() / f5) + childAt.getLeft()) / u98Var.getMeasuredWidth()) - 0.8f) * 200.0f);
                    }
                    RectF rectF5 = rectF;
                    if (childAt instanceof a99) {
                        a99 a99Var = (a99) u98Var.getChildAt(i8);
                        if (this.F0 != 0.0f) {
                            i4 = i8;
                            f10 = pm.M(46.0f) * Utilities.i(a99Var.getLeft() / (getMeasuredWidth() - pm.M(34.0f)), 1.0f, 0.0f) * getPullingLeftProgress();
                        } else {
                            i4 = i8;
                            f10 = 0.0f;
                        }
                        p99 p99Var3 = a99Var.e;
                        z89 z89Var = a99Var.a;
                        float f27 = f10;
                        z89 z89Var2 = a99Var.b;
                        z89 z89Var3 = a99Var.c;
                        f7 = f15;
                        if (p99Var3.equals(this.p0)) {
                            z89 z89Var4 = z89Var2.getVisibility() == 0 ? z89Var2 : z89Var;
                            a99Var.setPivotX(a99Var.getMeasuredWidth() >> 1);
                            a99Var.setPivotY(z89Var4.getY() + z89Var4.getMeasuredHeight());
                            a99Var.setScaleX(this.t0);
                            a99Var.setScaleY(this.t0);
                            if (!this.v0) {
                                if (this.U == null) {
                                    z89Var3.setVisibility(0);
                                    z89Var3.setAlpha(1.0f);
                                    if (z89Var3.getImageReceiver().A() || ((enVar = z89Var3.e) != null && (vmVar = enVar.k) != null && vmVar.A())) {
                                        z89Var4.setAlpha(0.0f);
                                    }
                                    f12 = 1.0f;
                                } else {
                                    f12 = 1.0f;
                                    z89Var3.setAlpha(1.0f - this.s0);
                                    z89Var4.setAlpha(this.s0);
                                }
                                if (this.r0 == f12) {
                                    this.v0 = z2;
                                    if (System.currentTimeMillis() - this.w0 > 300) {
                                        this.w0 = System.currentTimeMillis();
                                        i3 = save3;
                                        this.k0.o0(a99Var, a99Var.e, true, false);
                                        canvas2.save();
                                        x = a99Var.getX() + u98Var.getX();
                                        scaleX = ((a99Var.getScaleX() * a99Var.getMeasuredWidth()) - a99Var.getMeasuredWidth()) / f5;
                                        f11 = x - scaleX;
                                        if (f11 >= 0.0f && a99Var.getTranslationX() >= 0.0f) {
                                            a99Var.setTranslationX((-f11) - f27);
                                        } else if (a99Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth() || a99Var.getTranslationX() > 0.0f) {
                                            a99Var.setTranslationX(0.0f - f27);
                                        } else {
                                            a99Var.setTranslationX((((getMeasuredWidth() - x) - a99Var.getMeasuredWidth()) - scaleX) - f27);
                                        }
                                        canvas2.translate(a99Var.getX() + u98Var.getX(), a99Var.getY() + u98Var.getY());
                                        canvas2.scale(a99Var.getScaleX(), a99Var.getScaleY(), a99Var.getPivotX(), a99Var.getPivotY());
                                        a99Var.draw(canvas2);
                                        canvas2.restore();
                                    }
                                }
                            }
                            i3 = save3;
                            canvas2.save();
                            x = a99Var.getX() + u98Var.getX();
                            scaleX = ((a99Var.getScaleX() * a99Var.getMeasuredWidth()) - a99Var.getMeasuredWidth()) / f5;
                            f11 = x - scaleX;
                            if (f11 >= 0.0f) {
                            }
                            if (a99Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth()) {
                            }
                            a99Var.setTranslationX(0.0f - f27);
                            canvas2.translate(a99Var.getX() + u98Var.getX(), a99Var.getY() + u98Var.getY());
                            canvas2.scale(a99Var.getScaleX(), a99Var.getScaleY(), a99Var.getPivotX(), a99Var.getPivotY());
                            a99Var.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = save3;
                            int U2 = RecyclerView.U(a99Var);
                            float measuredWidth = (((this.t0 - 1.0f) * a99Var.getMeasuredWidth()) / 3.0f) - ((Math.abs(this.q0 - U2) - 1) * ((1.0f - this.u0) * a99Var.getMeasuredWidth()));
                            if (U2 < this.q0) {
                                a99Var.setPivotX(0.0f);
                                a99Var.setTranslationX(-measuredWidth);
                            } else {
                                a99Var.setPivotX(a99Var.getMeasuredWidth() - f27);
                                a99Var.setTranslationX(measuredWidth - f27);
                            }
                            a99Var.setPivotY(z89Var.getY() + z89Var.getMeasuredHeight());
                            a99Var.setScaleX(this.u0);
                            a99Var.setScaleY(this.u0);
                            z89Var3.setVisibility(4);
                            z89Var.setAlpha(1.0f);
                        }
                        if (childAt.getLeft() > i9) {
                            i9 = childAt.getLeft();
                        }
                        if (!this.R0 && (!a99Var.r || z89Var.getImageReceiver().x() != null)) {
                            if ((a99Var.getMeasuredWidth() / f5) + a99Var.getX() > 0.0f && (a99Var.getMeasuredWidth() / f5) + a99Var.getX() < u98Var.getWidth()) {
                                if (!hashSet.contains(a99Var)) {
                                    a99Var.b(i10);
                                    i10 += 30;
                                }
                                hashSet2.add(a99Var);
                            } else if (!a99Var.n) {
                                a99Var.c();
                            }
                        }
                    } else {
                        i3 = save3;
                        i4 = i8;
                        f7 = f15;
                        if (childAt == this.V) {
                            if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= 0.0f || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= u98Var.getWidth()) {
                                lq8 lq8Var = this.y0;
                                f8 = 0.0f;
                                lq8Var.setScaleX(0.0f);
                                lq8Var.setScaleY(0.0f);
                                if (childAt == this.W) {
                                    if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= f8 || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= u98Var.getWidth()) {
                                        q53 q53Var = this.z0;
                                        q53Var.setScaleX(0.0f);
                                        q53Var.setScaleY(0.0f);
                                        ((c99) q53Var.c).W.invalidate();
                                        ValueAnimator valueAnimator = (ValueAnimator) q53Var.b;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                    } else {
                                        if (!hashSet.contains(childAt)) {
                                            if (this.w != 1.0f) {
                                                q53 q53Var2 = this.z0;
                                                q53Var2.setScaleX(0.0f);
                                                q53Var2.setScaleY(0.0f);
                                                ((c99) q53Var2.c).W.invalidate();
                                                ValueAnimator valueAnimator2 = (ValueAnimator) q53Var2.b;
                                                if (valueAnimator2 != null) {
                                                    valueAnimator2.cancel();
                                                }
                                            }
                                            q53 q53Var3 = this.z0;
                                            boolean z3 = a3i.e(8200) || oia.o() >= 1;
                                            q53Var3.invalidate();
                                            ValueAnimator valueAnimator3 = (ValueAnimator) q53Var3.b;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.removeAllListeners();
                                                ((ValueAnimator) q53Var3.b).cancel();
                                            }
                                            if (z3) {
                                                ValueAnimator ofFloat = ValueAnimator.ofFloat(q53Var3.getScaleX(), 1.0f);
                                                q53Var3.b = ofFloat;
                                                ofFloat.setInterpolator(pm.H);
                                                ((ValueAnimator) q53Var3.b).addUpdateListener(new gv8(q53Var3, (byte) 12));
                                                ((ValueAnimator) q53Var3.b).setStartDelay((long) (i10 * ((c99) q53Var3.c).c));
                                                ((ValueAnimator) q53Var3.b).setDuration(300L);
                                                ((ValueAnimator) q53Var3.b).start();
                                            } else {
                                                q53Var3.setScaleX(1.0f);
                                                q53Var3.setScaleY(1.0f);
                                            }
                                            i10 += 30;
                                        }
                                        hashSet2.add(childAt);
                                    }
                                }
                                U = RecyclerView.U(childAt);
                                float measuredWidth2 = (((this.t0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.u0) * childAt.getMeasuredWidth()) * (Math.abs(this.q0 - U) - 1));
                                if (U >= this.q0) {
                                    childAt.setPivotX(0.0f);
                                    childAt.setTranslationX(-measuredWidth2);
                                } else {
                                    childAt.setPivotX(childAt.getMeasuredWidth());
                                    childAt.setTranslationX(measuredWidth2);
                                }
                                childAt.setScaleX(this.u0);
                                childAt.setScaleY(this.u0);
                            } else {
                                if (!hashSet.contains(childAt)) {
                                    if (this.w != 1.0f) {
                                        lq8 lq8Var2 = this.y0;
                                        f9 = 0.0f;
                                        lq8Var2.setScaleX(0.0f);
                                        lq8Var2.setScaleY(0.0f);
                                    } else {
                                        f9 = 0.0f;
                                    }
                                    lq8 lq8Var3 = this.y0;
                                    gf1 gf1Var = lq8Var3.N;
                                    if (gf1Var != null) {
                                        gf1Var.g = f9;
                                        gf1Var.j = false;
                                    }
                                    lq8Var3.invalidate();
                                    lq8Var3.animate().scaleX(1.1f).scaleY(1.1f).setStartDelay(i10).setInterpolator(pm.H).setDuration(300L);
                                    i10 += 30;
                                }
                                hashSet2.add(childAt);
                            }
                        }
                        f8 = 0.0f;
                        if (childAt == this.W) {
                        }
                        U = RecyclerView.U(childAt);
                        float measuredWidth22 = (((this.t0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.u0) * childAt.getMeasuredWidth()) * (Math.abs(this.q0 - U) - 1));
                        if (U >= this.q0) {
                        }
                        childAt.setScaleX(this.u0);
                        childAt.setScaleY(this.u0);
                    }
                    i8 = i4 + 1;
                    rectF = rectF5;
                    save3 = i3;
                    f15 = f7;
                    i = 1;
                }
                i2 = save3;
                rectF2 = rectF;
                f6 = f15;
                a99 a99Var2 = this.D0;
                if (pullingLeftProgress > 0.0f) {
                    float pullingLeftProgress2 = getPullingLeftProgress();
                    int measuredWidth3 = a99Var2.getMeasuredWidth() - pm.M(f5);
                    float f28 = i9 + measuredWidth3;
                    float i11 = Utilities.i(f28 / (getMeasuredWidth() - a99Var2.getMeasuredWidth()), 1.0f, 0.0f) * pullingLeftProgress2 * measuredWidth3;
                    if (a99Var2.getTag() == null) {
                        a99Var2.setTag(Float.valueOf(1.0f));
                        a99Var2.c();
                        a99Var2.b(0);
                    }
                    float i12 = Utilities.i(pullingLeftProgress2, 1.0f, 0.0f);
                    a99Var2.setScaleX(i12);
                    a99Var2.setScaleY(i12);
                    i = 1;
                    a99Var2.setTranslationX(((u98Var.getX() + f28) - i11) + (-((b3 == 1 || b3 == 2) ? pm.M(8.0f) : pm.M(20.0f))));
                    if (a99Var2.getVisibility() != 0) {
                        a99Var2.setVisibility(0);
                    }
                } else {
                    i = 1;
                    if (a99Var2.getVisibility() != 8 && this.S0) {
                        a99Var2.setVisibility(8);
                    }
                    if (a99Var2.getTag() != null) {
                        a99Var2.setTag(null);
                    }
                }
                if (!this.h1 && this.B0 != null) {
                    int g = (int) of4.g(1.0f, this.A0, Utilities.i(1.0f - (this.A0 / 0.2f), 1.0f, 0.0f), f3);
                    canvas2.save();
                    c(f14, max2, f6, g, canvas2);
                    canvas2.restore();
                    return;
                }
                float f29 = f6;
                n = n();
                if (!n) {
                    canvas2.clipPath(this.y);
                }
                canvas2.translate((1.0f - this.w) * getWidth() * ((!rf6.a0 || this.Q) ? -1 : i), 0.0f);
                u98Var.setTranslationX(-width2);
                super.dispatchDraw(canvas);
                if (!n) {
                    Paint paint2 = this.h;
                    if (paint2 != null) {
                        paint2.setAlpha((int) (Utilities.i(this.r * this.w, 1.0f, 0.0f) * 255.0f));
                        rectF3 = rectF2;
                        canvas2.drawRect(rectF3, paint2);
                    } else {
                        rectF3 = rectF2;
                    }
                    Paint paint3 = this.n;
                    if (paint3 != null) {
                        paint3.setAlpha((int) (Utilities.i(this.s * this.w, 1.0f, 0.0f) * 255.0f));
                        canvas2.drawRect(rectF3, paint3);
                    }
                }
                canvas2.restoreToCount(i2);
                c(f14, max2, f29, ws7.d4, canvas2);
                invalidate();
            }
        }
        i2 = save3;
        rectF2 = rectF;
        f6 = f15;
        if (!this.h1) {
        }
        float f292 = f6;
        n = n();
        if (!n) {
        }
        canvas2.translate((1.0f - this.w) * getWidth() * ((!rf6.a0 || this.Q) ? -1 : i), 0.0f);
        u98Var.setTranslationX(-width2);
        super.dispatchDraw(canvas);
        if (!n) {
        }
        canvas2.restoreToCount(i2);
        c(f14, max2, f292, ws7.d4, canvas2);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        int i = 0;
        byte b = this.Q0;
        if (b == 4) {
            Iterator it = this.h0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                p99 p99Var = (p99) it.next();
                if (!hashSet.contains(p99Var)) {
                    hashSet.add(p99Var);
                    arrayList.add(p99Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList2 = cw6.e0(this.N).n;
            while (i < arrayList2.size()) {
                p99 b2 = p99.b((blb) arrayList2.get(i));
                if (!hashSet.contains(b2)) {
                    hashSet.add(b2);
                    arrayList.add(b2);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
                i++;
            }
            return;
        }
        if (!this.I0 || b == 4) {
            int i3 = this.N;
            if (b != 3) {
                ArrayList arrayList3 = cw6.e0(i3).n;
                while (i < arrayList3.size()) {
                    arrayList.add(p99.b((blb) arrayList3.get(i)));
                    i++;
                }
                return;
            }
            ArrayList arrayList4 = cw6.e0(i3).K1;
            int i4 = 0;
            while (i < arrayList4.size()) {
                p99 e = p99.e((qqc) arrayList4.get(i));
                if (!hashSet.contains(e)) {
                    hashSet.add(e);
                    arrayList.add(e);
                    i4++;
                }
                if (i4 == 16) {
                    return;
                } else {
                    i++;
                }
            }
            return;
        }
        int i5 = this.N;
        if (b == 5) {
            cld G0 = gg7.w1(i5).G0();
            if (G0 != null) {
                while (i < G0.effects.size()) {
                    p99 d = p99.d(G0.effects.get(i));
                    if (!hashSet.contains(d)) {
                        hashSet.add(d);
                        arrayList.add(d);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        ArrayList arrayList5 = b == 3 ? cw6.e0(i5).K1 : cw6.e0(i5).J1;
        if (b == 3) {
            sod L1 = gg7.w1(this.N).L1(0L, false);
            if (L1 != null) {
                for (int i6 = 0; i6 < L1.tags.size(); i6++) {
                    p99 e2 = p99.e(L1.tags.get(i6).reaction);
                    if (!hashSet.contains(e2)) {
                        hashSet.add(e2);
                        arrayList.add(e2);
                    }
                }
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                p99 e3 = p99.e((qqc) arrayList5.get(i7));
                if (!hashSet.contains(e3)) {
                    hashSet.add(e3);
                    arrayList.add(e3);
                }
            }
        } else {
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                p99 e4 = p99.e((qqc) arrayList5.get(i8));
                if (!hashSet.contains(e4) && (b == 3 || zhf.h(this.N).p() || e4.g == 0)) {
                    hashSet.add(e4);
                    arrayList.add(e4);
                }
            }
        }
        if (b != 3 || zhf.h(this.N).p()) {
            ArrayList arrayList6 = cw6.e0(this.N).I1;
            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                p99 e5 = p99.e((qqc) arrayList6.get(i9));
                if (!hashSet.contains(e5)) {
                    hashSet.add(e5);
                    arrayList.add(e5);
                }
            }
            ArrayList arrayList7 = cw6.e0(this.N).n;
            while (i < arrayList7.size()) {
                p99 b3 = p99.b((blb) arrayList7.get(i));
                if (!hashSet.contains(b3)) {
                    hashSet.add(b3);
                    arrayList.add(b3);
                }
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            u98 u98Var = this.b;
            if (i >= u98Var.getChildCount()) {
                return;
            }
            View childAt = u98Var.getChildAt(i);
            if (childAt instanceof a99) {
                ((a99) childAt).b.invalidate();
            }
            i++;
        }
    }

    public b99 getDelegate() {
        return this.k0;
    }

    public int getHintTextWidth() {
        return this.W0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.a0.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.F0 / pm.M(42.0f), 2.0f, 0.0f);
    }

    public n53 getReactionsWindow() {
        return this.B0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.h0;
        if (hashSet.isEmpty()) {
            return "";
        }
        p99 p99Var = (p99) hashSet.iterator().next();
        long j = p99Var.g;
        String str = null;
        if (j != 0 && (e = en.e(this.N, j)) != null) {
            str = z77.W(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = p99Var.f;
        }
        return TextUtils.isEmpty(str) ? "👍" : str;
    }

    public HashSet<p99> getSelectedReactions() {
        return this.h0;
    }

    public float getTopOffset() {
        if (this.U0) {
            return ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin;
        }
        return 0.0f;
    }

    public int getTotalWidth() {
        int itemsCount = getItemsCount();
        if (n()) {
            return (pm.M(36.0f) * itemsCount) - pm.M(4.0f);
        }
        return pm.M(16.0f) + vp1.i(itemsCount, 1, pm.M(2.0f), pm.M(36.0f) * itemsCount);
    }

    public List<p99> getVisibleReactionsList() {
        return this.a0;
    }

    public int getWindowType() {
        byte b = this.Q0;
        if (b == 4) {
            return 13;
        }
        if (b == 3) {
            return 11;
        }
        if (b == 5) {
            return 14;
        }
        return this.J0 ? 8 : 1;
    }

    public View getWindowView() {
        n53 n53Var = this.B0;
        if (n53Var == null) {
            return null;
        }
        return n53Var.c;
    }

    public final void h() {
        int M = pm.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = ave.v0(null, ave.A8, false);
        this.f1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, p99 p99Var, boolean z) {
        b99 b99Var = this.k0;
        if (b99Var != null) {
            b99Var.o0(view, p99Var, z, true);
        }
        if (this.Q0 == 5) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void k() {
        this.S0 = true;
        this.q0 = 0;
        this.r0 = 0.0f;
        this.F0 = 0.0f;
        this.p0 = null;
        this.v0 = false;
        p89 p89Var = new p89(this, (byte) 1);
        u98 u98Var = this.b;
        pm.e0(u98Var, p89Var);
        this.G0.clear();
        u98Var.invalidate();
        o2a o2aVar = this.W;
        if (o2aVar != null) {
            o2aVar.invalidate();
        }
        invalidate();
    }

    public final void l(en0 en0Var, hn0 hn0Var) {
        this.d1 = en0Var;
        this.e1 = hn0Var;
        cn0 c = en0Var.c(this, null, true);
        c.q(hn0Var);
        qp8.s(c, pm.M(24.0f), 8.0f);
        this.a1 = c;
        cn0 c2 = en0Var.c(this, null, true);
        c2.q(hn0Var);
        qp8.s(c2, pm.M(8.0f), 8.0f);
        this.b1 = c2;
        cn0 c3 = en0Var.c(this, null, true);
        c3.q(hn0Var);
        qp8.s(c3, pm.M(4.0f), 8.0f);
        this.c1 = c3;
    }

    public final void m(z77 z77Var, lqb lqbVar, boolean z) {
        int i;
        lqb lqbVar2;
        ygc ygcVar;
        fac facVar;
        ygc ygcVar2;
        this.L = z77Var;
        if (z77Var == null || (facVar = z77Var.k) == null || (ygcVar2 = facVar.reactions) == null) {
            i = 0;
        } else {
            ArrayList<rqc> arrayList = ygcVar2.results;
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                rqc rqcVar = arrayList.get(i2);
                i2++;
                if (!(rqcVar.reaction instanceof xqc)) {
                    i++;
                }
            }
        }
        byte b = this.Q0;
        this.M = b == 0 && this.L != null && i >= gg7.w1(this.N).Q0(z77.E0(this.L.k));
        this.E0 = b == 0 && this.L != null && gd2.V(gg7.w1(this.N).O0(Long.valueOf(-z77.E0(this.L.k))));
        ArrayList arrayList2 = new ArrayList();
        if (z77Var == null || !z77Var.y3()) {
            lqbVar2 = lqbVar;
        } else {
            lqbVar2 = gg7.w1(this.N).P0(-z77Var.d1());
            if (lqbVar2 == null) {
                this.O = -z77Var.d1();
                gg7.w1(this.N).h3(0, -z77Var.d1(), true);
                setVisibility(4);
                return;
            }
        }
        this.g0 = false;
        if (b == 3) {
            this.I0 = zhf.h(this.N).p();
            e(arrayList2);
        } else if (b == 5) {
            this.I0 = true;
            e(arrayList2);
        } else if (this.M) {
            this.I0 = false;
            if (lqbVar2 != null && lqbVar2.paid_reactions_available) {
                this.g0 = true;
                p99 p99Var = new p99();
                p99Var.a = true;
                arrayList2.add(p99Var);
            }
            ArrayList<rqc> arrayList3 = this.L.k.reactions.results;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                rqc rqcVar2 = arrayList3.get(i3);
                i3++;
                arrayList2.add(p99.e(rqcVar2.reaction));
            }
        } else if (lqbVar2 != null) {
            if (lqbVar2.paid_reactions_available) {
                this.g0 = true;
                p99 p99Var2 = new p99();
                p99Var2.a = true;
                arrayList2.add(p99Var2);
            }
            zsb zsbVar = lqbVar2.available_reactions;
            if (zsbVar instanceof atb) {
                iqb O0 = gg7.w1(this.N).O0(Long.valueOf(lqbVar2.id));
                if (O0 == null || gd2.V(O0)) {
                    this.I0 = false;
                } else {
                    this.I0 = true;
                }
                e(arrayList2);
            } else if (zsbVar instanceof ctb) {
                ArrayList<qqc> arrayList4 = ((ctb) zsbVar).reactions;
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    qqc qqcVar = arrayList4.get(i4);
                    i4++;
                    qqc qqcVar2 = qqcVar;
                    ArrayList arrayList5 = cw6.e0(this.N).n;
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size4) {
                            Object obj = arrayList5.get(i5);
                            i5++;
                            blb blbVar = (blb) obj;
                            if (!(qqcVar2 instanceof vqc) || !blbVar.reaction.equals(((vqc) qqcVar2).emoticon)) {
                                if (qqcVar2 instanceof uqc) {
                                    arrayList2.add(p99.e(qqcVar2));
                                    break;
                                }
                            } else {
                                arrayList2.add(p99.e(qqcVar2));
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.I0 = true;
            e(arrayList2);
        }
        HashSet hashSet = new HashSet();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            if (hashSet.contains(arrayList2.get(i6))) {
                i6--;
                arrayList2.remove(i6);
            } else {
                hashSet.add((p99) arrayList2.get(i6));
            }
            i6++;
        }
        this.J0 = !this.M && ((!this.I0 && arrayList2.size() > 16) || (this.I0 && !zhf.h(this.N).p() && gg7.w1(this.N).R3()));
        if (b == 3 && !zhf.h(this.N).p()) {
            this.J0 = false;
        }
        if (b == 4) {
            this.J0 = true;
        }
        ArrayList arrayList6 = this.a0;
        arrayList6.clear();
        if (n()) {
            int M = (pm.q.x - pm.M(36.0f)) / pm.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i7 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i7 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((p99) arrayList2.get(i7));
                i7++;
            }
            if (i7 < arrayList2.size()) {
                this.D0.d(-1, (p99) arrayList2.get(i7));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.K0 = true;
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            if (((p99) arrayList6.get(i8)).g != 0) {
                this.K0 = false;
            }
        }
        ArrayList arrayList7 = this.c0;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < pm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        i93 i93Var = this.e0;
        c99 c99Var = (c99) i93Var.e;
        ArrayList arrayList8 = c99Var.e;
        ArrayList arrayList9 = c99Var.a0;
        ArrayList arrayList10 = c99Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i9 = 0; i9 < arrayList9.size(); i9++) {
            p99 p99Var3 = (p99) arrayList9.get(i9);
            arrayList10.add(new t89(p99Var3.f == null ? 3 : 0, p99Var3));
        }
        if (!c99Var.b0.isEmpty() && !gg7.w1(c99Var.N).R3()) {
            arrayList10.add(new t89(1, null));
        }
        if (c99Var.n()) {
            arrayList10.add(new t89(2, null));
        }
        if (z) {
            i93Var.E(arrayList8, arrayList10);
        } else {
            i93Var.f();
        }
        if (z77Var == null || (ygcVar = z77Var.k.reactions) == null || ygcVar.results == null) {
            return;
        }
        for (int i10 = 0; i10 < z77Var.k.reactions.results.size(); i10++) {
            if (z77Var.k.reactions.results.get(i10).chosen) {
                this.h0.add(p99.e(z77Var.k.reactions.results.get(i10).reaction));
            }
        }
    }

    public final boolean n() {
        return this.I0 || this.J0;
    }

    public final void o() {
        if (this.B0 != null) {
            return;
        }
        n53 n53Var = new n53(this.Q0, this.x0, this.c0, this.h0, this, this.o0, this.a);
        this.B0 = n53Var;
        en0 en0Var = this.d1;
        boolean z = true;
        if (en0Var != null) {
            hn0 hn0Var = this.e1;
            h4a h4aVar = n53Var.m.j0;
            h4aVar.y = true;
            h4aVar.setBackground(null);
            h4aVar.updateColors();
            h4aVar.invalidate();
            cn0 c = en0Var.c(n53Var.a, null, true);
            c.q(hn0Var);
            qp8.s(c, pm.M(12.0f), 8.0f);
            n53Var.A = c;
        }
        n53 n53Var2 = this.B0;
        b99 b99Var = this.k0;
        if (b99Var != null && !b99Var.p0()) {
            z = false;
        }
        n53Var2.m.setLongPressEnabled(z);
        g();
        this.B0.q = new nv8(this, (byte) 16);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
        ws7.f(this.N).b(this, ws7.V);
        if (this.Q0 == 5) {
            ws7.f(this.N).b(this, ws7.A3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
        ws7.f(this.N).n(this, ws7.V);
        if (this.Q0 == 5) {
            ws7.f(this.N).n(this, ws7.A3);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h();
    }

    public final void p(boolean z) {
        ObjectAnimator duration;
        this.O0 = z;
        setTransitionProgress(0.0f);
        setAlpha(1.0f);
        this.P0.d();
        boolean j = oia.j();
        qx1 qx1Var = p1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, qx1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, qx1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new t28(this, (byte) 1));
        duration.start();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.G0.clear();
            int i = 0;
            while (true) {
                u98 u98Var = this.b;
                if (i >= u98Var.getChildCount()) {
                    break;
                }
                if (u98Var.getChildAt(i) instanceof a99) {
                    ((a99) u98Var.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.Y0 = f;
    }

    public void setChatScrimView(ee2 ee2Var) {
        this.i1 = ee2Var;
    }

    public void setCurrentAccount(int i) {
        this.N = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.A0 = f;
        ee2 ee2Var = this.i1;
        if (ee2Var != null) {
            ee2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        q53 q53Var = this.z0;
        if (!z) {
            q53Var.setBackground(null);
            return;
        }
        int M = pm.M(28.0f);
        int i = ave.c6;
        bwe.R(q53Var, ave.g0(M, 0, en2.p(ave.v0(null, i, false), 40)), null, bwe.g(i, 40), null);
    }

    public void setDelegate(b99 b99Var) {
        this.k0 = b99Var;
    }

    public void setFlippedVertically(boolean z) {
        this.R = z;
        invalidate();
    }

    public void setFragment(e eVar) {
        this.x0 = eVar;
    }

    public void setHint(CharSequence charSequence) {
        this.U0 = true;
        if (this.V0 == null) {
            Context context = getContext();
            wue wueVar = this.o0;
            aa6 aa6Var = new aa6(context, wueVar);
            this.V0 = aa6Var;
            aa6Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
            this.V0.setClickable(true);
            this.V0.setTextSize(1, 12.0f);
            byte b = this.Q0;
            if (b == 1 || b == 2 || b == 4) {
                bwe.X(this.V0, ave.A6, wueVar);
                this.V0.setAlpha(0.5f);
            } else {
                bwe.X(this.V0, ave.t6, wueVar);
            }
            this.V0.setGravity(1);
            addView(this.V0, g2i.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.V0.setText(charSequence);
        this.j1 = false;
        ((FrameLayout.LayoutParams) this.D0.getLayoutParams()).topMargin = pm.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = pm.M(20.0f);
    }

    public void setMiniBubblesOffset(float f) {
        this.Z0 = f;
    }

    public void setMirrorX(boolean z) {
        this.Q = z;
        invalidate();
    }

    public void setOnSwitchedToLoopView(Runnable runnable) {
        this.T0 = runnable;
    }

    public void setParentLayout(ee2 ee2Var) {
        this.N0 = ee2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            p99 c = p99.c(str);
            hashSet.add(c);
            this.i0.add(c);
        }
        pm.e0(this.b, new p89(this, b));
    }

    public void setSelectedReaction(p99 p99Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (p99Var != null) {
            hashSet.add(p99Var);
        }
        this.e0.f();
    }

    public void setSelectedReactionAnimated(p99 p99Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (p99Var != null) {
            hashSet.add(p99Var);
        }
        pm.e0(this.b, new p89(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(p99 p99Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (p99Var != null) {
            hashSet.add(p99Var);
        }
        pm.e0(this.b, new p89(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<z77> arrayList) {
        ygc ygcVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = arrayList.get(i);
            if (z77Var != null && (ygcVar = z77Var.k.reactions) != null && ygcVar.results != null) {
                for (int i2 = 0; i2 < z77Var.k.reactions.results.size(); i2++) {
                    if (z77Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(p99.e(z77Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.e0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<z77> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        pm.e0(this.b, new p89(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    u98 u98Var = this.b;
                    if (i >= u98Var.getChildCount()) {
                        break;
                    }
                    if (u98Var.getChildAt(i) instanceof a99) {
                        a99 a99Var = (a99) u98Var.getChildAt(i);
                        boolean z2 = a99Var.r;
                        z89 z89Var = a99Var.b;
                        if (z2 && (z89Var.getImageReceiver().x() != null || z89Var.getImageReceiver().l() != null)) {
                            z89Var.setVisibility(0);
                            a99Var.a.setVisibility(4);
                            if (a99Var.s) {
                                a99Var.w = true;
                            }
                        }
                        a99Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(e0d e0dVar) {
        qqc qqcVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (e0dVar != null && (qqcVar = e0dVar.sent_reaction) != null) {
            hashSet.add(p99.e(qqcVar));
        }
        this.e0.f();
    }

    public void setTop(boolean z) {
        this.P = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        ee2 ee2Var = this.N0;
        if (ee2Var != null) {
            if (!this.O0 || !oia.j()) {
                f = 1.0f;
            }
            ee2Var.setReactionsTransitionProgress(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override // tue
    public final void updateColors() {
        int u0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.Q0;
                if (b != 2 && b != 4 && paint.getColor() != (u0 = ave.u0(ave.A8, this.o0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        lq8 lq8Var = this.y0;
        if (lq8Var != null) {
            lq8Var.setColor(en2.f(0.7f, ave.v0(null, ave.z8, false), ave.v0(null, ave.b5, false)));
        }
        if (getWidth() <= 0 || getHeight() <= 0 || this.f1 == ave.v0(null, ave.A8, false)) {
            return;
        }
        h();
    }

    public void j() {
    }
}
