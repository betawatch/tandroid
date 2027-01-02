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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class o59 extends FrameLayout implements fq7, xue {
    public static final ex1 p1 = new ex1(Float.class, "transitionProgress", (byte) 3);
    public float A0;
    public j43 B0;
    public ValueAnimator C0;
    public final m59 D0;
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
    public n57 L;
    public final Paint L0;
    public boolean M;
    public final Paint M0;
    public int N;
    public jd2 N0;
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
    public x76 V0;
    public ey9 W;
    public int W0;
    public int X0;
    public float Y0;
    public float Z0;
    public boolean a;
    public final ArrayList a0;
    public zm0 a1;
    public final b78 b;
    public final ArrayList b0;
    public zm0 b1;
    public final float c;
    public final ArrayList c0;
    public zm0 c1;
    public final ArrayList d;
    public final bf2 d0;
    public bn0 d1;
    public final ArrayList e;
    public final d83 e0;
    public en0 e1;
    public final Paint f;
    public final RectF f0;
    public int f1;
    public boolean g0;
    public boolean g1;
    public final Paint h;
    public final HashSet h0;
    public boolean h1;
    public final HashSet i0;
    public jd2 i1;
    public final int[] j0;
    public boolean j1;
    public n59 k0;
    public boolean k1;
    public final Rect l0;
    public boolean l1;
    public final Drawable m0;
    public Paint m1;
    public final Paint n;
    public final boolean n0;
    public Matrix n1;
    public final ave o0;
    public LinearGradient o1;
    public a69 p0;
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
    public ln8 y0;
    public m43 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public o59(int i, int i2, ave aveVar, Context context, e eVar) {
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
        paint2.setColor(eve.u0(eve.c6, aveVar));
        paint3.setColor(eve.u0(eve.sk, aveVar));
        this.o0 = aveVar;
        this.N = i2;
        this.x0 = eVar;
        m59 m59Var = new m59(this, context);
        this.D0 = m59Var;
        m59Var.setVisibility(8);
        m59Var.S = false;
        m59Var.c.setVisibility(8);
        addView(m59Var);
        this.n0 = yda.c() && yda.o() != 0;
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.m0 = mutate;
        int M2 = pm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        fwe.x(this, mutate, eve.Ee, null, PorterDuff.Mode.MULTIPLY);
        b78 b78Var = new b78(b3, context, this);
        this.b = b78Var;
        b78Var.setClipChildren(false);
        b78Var.setClipToPadding(false);
        bf2 bf2Var = new bf2((ViewGroup) this, (byte) 4);
        this.d0 = bf2Var;
        b78Var.i(new c59(this, b));
        b78Var.setLayoutManager(bf2Var);
        b78Var.setOverScrollMode(2);
        d83 d83Var = new d83(this, (byte) 6);
        this.e0 = d83Var;
        b78Var.setAdapter(d83Var);
        b78Var.l(new i59(this));
        b78Var.l(new d67(this, (byte) 14));
        b78Var.i(new c59(this, b2));
        b78Var.setOnItemClickListener(new k09(this, b3));
        b78Var.setOnItemLongClickListener(new m93(this, i));
        addView(b78Var, f2i.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (b78Var.getLayoutParams().height - b78Var.getPaddingTop()) - b78Var.getPaddingBottom();
        m59Var.getLayoutParams().width = paddingTop - pm.M(12.0f);
        m59Var.getLayoutParams().height = paddingTop;
        if (i == 2 || i == 4) {
            paint.setColor(im2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(eve.u0(eve.A8, aveVar));
        }
        ut6.e0(i2).n1();
    }

    public static HashSet f(ArrayList arrayList) {
        sfc sfcVar;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            n57 n57Var = (n57) arrayList.get(i);
            hashSet.clear();
            if (n57Var != null && (sfcVar = n57Var.k.reactions) != null && sfcVar.results != null) {
                for (int i2 = 0; i2 < n57Var.k.reactions.results.size(); i2++) {
                    if (n57Var.k.reactions.results.get(i2).chosen) {
                        a69 e = a69.e(n57Var.k.reactions.results.get(i2).reaction);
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
                hashSet2.add((a69) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        j43 j43Var = this.B0;
        if (j43Var != null) {
            if (!j43Var.r || !z) {
                j43Var.r = true;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byte b = 0;
                    ofFloat.addUpdateListener(new f43(j43Var, b));
                    ofFloat.addListener(new h43(j43Var, b));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                } else {
                    j43Var.f();
                }
            }
            this.B0 = null;
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A8));
        hashSet.add(Integer.valueOf(eve.z8));
        hashSet.add(Integer.valueOf(eve.b5));
    }

    public final void b() {
        j43 j43Var = this.B0;
        if (j43Var != null) {
            j43Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        q33 q33Var;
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
            q33Var = q33.f;
            canvas.clipRect(0.0f, 0.0f, measuredWidth, (pm.V1(f5, measuredHeight, q33Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            q33Var = q33.f;
            canvas.clipRect(0.0f, (pm.V1(f6, 0.0f, q33Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), pm.V1(pm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), q33Var.getInterpolation(this.S)));
        }
        float width = ((md6.a0 || this.Q) ? this.K : getWidth() - this.K) + this.Y0;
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
        boolean e1 = this.k0.e1();
        float f13 = paddingTop;
        RectF rectF3 = this.f0;
        if (e1) {
            rectF3.set(f7, f10, f11, f12);
            this.k0.z0(canvas, rectF3, f, getX(), getY(), i, false);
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
        boolean z2 = md6.a0;
        float f14 = this.I;
        float width2 = this.Y0 + this.Z0 + ((z2 || this.Q) ? this.K - f14 : (getWidth() - this.K) + f14);
        boolean z3 = this.P;
        float f15 = this.J;
        float V1 = pm.V1(z3 ? (getPaddingTop() - d()) - pm.M(16.0f) : ((getHeight() - f15) - f8) + d(), (f15 + f8) - d(), q33Var.getInterpolation(this.S));
        float f16 = (-pm.M(1.0f)) * f2;
        drawable.setBounds((int) ((width2 - f4) - f16), (int) ((V1 - f4) - f16), (int) (width2 + f4 + f16), (int) (f4 + V1 + f16));
        drawable.draw(canvas2);
        if (this.k0.e1()) {
            rectF.set(width2 - f3, V1 - f3, width2 + f3, V1 + f3);
            Canvas canvas3 = canvas2;
            this.k0.z0(canvas3, rectF, f3, getX(), getY(), i, false);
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
        drawable.setAlpha(jq7.d4);
        paint.setAlpha(jq7.d4);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * pm.M(6.0f));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            if (nlbVar.id != this.O || getVisibility() == 0 || (nlbVar.available_reactions instanceof hob)) {
                return;
            }
            m(this.L, null, true);
            setVisibility(0);
            p(false);
            return;
        }
        if (i != jq7.r4) {
            if (i == jq7.A3) {
                m(this.L, null, true);
            }
        } else if (this.Q0 == 4) {
            invalidate();
            b78 b78Var = this.b;
            b78Var.invalidate();
            b78Var.n1();
            for (int i3 = 0; i3 < b78Var.getChildCount(); i3++) {
                View childAt = b78Var.getChildAt(i3);
                if (childAt instanceof m59) {
                    m59 m59Var = (m59) childAt;
                    m59Var.a.invalidate();
                    m59Var.b.invalidate();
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
        n59 n59Var;
        Canvas canvas2 = canvas;
        long min = Math.min(16L, System.currentTimeMillis() - this.T);
        this.T = System.currentTimeMillis();
        boolean z = this.R;
        float f13 = this.S;
        if (z) {
            if (f13 != 1.0f) {
                this.S = s98.d(min, 220.0f, f13, 1.0f);
                invalidate();
            }
        } else if (f13 != 0.0f) {
            this.S = op1.v(min, 220.0f, f13, 0.0f);
            invalidate();
        }
        x76 x76Var = this.V0;
        if (x76Var != null) {
            x76Var.setTranslationY(-d());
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
        a69 a69Var = this.p0;
        byte b2 = this.Q0;
        if (a69Var != null && b2 != 5 && ((n59Var = this.k0) == null || n59Var.a0())) {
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
        a69 a69Var2 = this.p0;
        if (a69Var2 == null || !a69Var2.a) {
            float f17 = this.r0;
            this.t0 = (f17 * 2.0f) + 1.0f;
            this.u0 = 1.0f - (f17 * 0.15f);
        } else {
            this.t0 = 1.0f;
            this.u0 = 1.0f;
        }
        int save = canvas2.save();
        if (md6.a0 || this.Q) {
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
        if (md6.a0 || this.Q) {
            max = Math.max(0.25f, this.w);
            f2 = 0.0f;
        } else {
            f2 = 1.0f - Math.max(0.25f, this.w);
            max = 1.0f;
        }
        float pullingLeftProgress = getPullingLeftProgress();
        float d = d();
        jd2 jd2Var = this.i1;
        if (jd2Var != null) {
            jd2Var.setExpandSize(d);
        }
        float width2 = (getWidth() - getPaddingRight()) * Math.min(1.0f, f2);
        float topOffset = getTopOffset();
        float paddingTop = getPaddingTop();
        b78 b78Var = this.b;
        float f20 = f2;
        float f21 = max;
        RectF rectF4 = this.x;
        rectF4.set(getPaddingLeft() + width2, (((1.0f - this.u0) * b78Var.getMeasuredHeight()) + paddingTop) - d, (getWidth() - getPaddingRight()) * max, (getHeight() - getPaddingBottom()) + d);
        this.H = b50.c(d, 2.0f, rectF4.height() - topOffset, 2.0f);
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
            if (b2 == 1 || this.k0.e1()) {
                i5 = save2;
                b = b2;
                rectF = rectF4;
                f4 = f18;
                i = 1;
                this.k0.z0(canvas, rectF, this.H, getX(), getY(), jq7.d4, false);
                canvas2 = canvas;
            } else {
                zm0 zm0Var = this.a1;
                Paint paint = this.f;
                if (zm0Var != null) {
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
                            int u0 = eve.u0(eve.sk, this.o0);
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, pm.M(64.0f), 0.0f, new int[]{u0, eve.q1(0.0f, u0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            this.o1 = linearGradient;
                            this.m1.setShader(linearGradient);
                        }
                        this.n1.reset();
                        this.n1.postTranslate(rectF.left, rectF.top);
                        this.o1.setLocalMatrix(this.n1);
                        this.m1.setAlpha((int) (l * f3));
                        canvas2.drawRoundRect(rectF, f24, f24, this.m1);
                    } else if (((a69) it.next()).a) {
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
                while (i8 < b78Var.getChildCount()) {
                    View childAt = b78Var.getChildAt(i8);
                    boolean z2 = i;
                    if (this.w != 1.0f && yda.j()) {
                        i10 = (int) (Math.abs((((childAt.getMeasuredWidth() / f5) + childAt.getLeft()) / b78Var.getMeasuredWidth()) - 0.8f) * 200.0f);
                    }
                    RectF rectF5 = rectF;
                    if (childAt instanceof m59) {
                        m59 m59Var = (m59) b78Var.getChildAt(i8);
                        if (this.F0 != 0.0f) {
                            i4 = i8;
                            f10 = pm.M(46.0f) * Utilities.i(m59Var.getLeft() / (getMeasuredWidth() - pm.M(34.0f)), 1.0f, 0.0f) * getPullingLeftProgress();
                        } else {
                            i4 = i8;
                            f10 = 0.0f;
                        }
                        a69 a69Var3 = m59Var.e;
                        l59 l59Var = m59Var.a;
                        float f27 = f10;
                        l59 l59Var2 = m59Var.b;
                        l59 l59Var3 = m59Var.c;
                        f7 = f15;
                        if (a69Var3.equals(this.p0)) {
                            l59 l59Var4 = l59Var2.getVisibility() == 0 ? l59Var2 : l59Var;
                            m59Var.setPivotX(m59Var.getMeasuredWidth() >> 1);
                            m59Var.setPivotY(l59Var4.getY() + l59Var4.getMeasuredHeight());
                            m59Var.setScaleX(this.t0);
                            m59Var.setScaleY(this.t0);
                            if (!this.v0) {
                                if (this.U == null) {
                                    l59Var3.setVisibility(0);
                                    l59Var3.setAlpha(1.0f);
                                    if (l59Var3.getImageReceiver().A() || ((enVar = l59Var3.e) != null && (vmVar = enVar.k) != null && vmVar.A())) {
                                        l59Var4.setAlpha(0.0f);
                                    }
                                    f12 = 1.0f;
                                } else {
                                    f12 = 1.0f;
                                    l59Var3.setAlpha(1.0f - this.s0);
                                    l59Var4.setAlpha(this.s0);
                                }
                                if (this.r0 == f12) {
                                    this.v0 = z2;
                                    if (System.currentTimeMillis() - this.w0 > 300) {
                                        this.w0 = System.currentTimeMillis();
                                        i3 = save3;
                                        this.k0.R(m59Var, m59Var.e, true, false);
                                        canvas2.save();
                                        x = m59Var.getX() + b78Var.getX();
                                        scaleX = ((m59Var.getScaleX() * m59Var.getMeasuredWidth()) - m59Var.getMeasuredWidth()) / f5;
                                        f11 = x - scaleX;
                                        if (f11 >= 0.0f && m59Var.getTranslationX() >= 0.0f) {
                                            m59Var.setTranslationX((-f11) - f27);
                                        } else if (m59Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth() || m59Var.getTranslationX() > 0.0f) {
                                            m59Var.setTranslationX(0.0f - f27);
                                        } else {
                                            m59Var.setTranslationX((((getMeasuredWidth() - x) - m59Var.getMeasuredWidth()) - scaleX) - f27);
                                        }
                                        canvas2.translate(m59Var.getX() + b78Var.getX(), m59Var.getY() + b78Var.getY());
                                        canvas2.scale(m59Var.getScaleX(), m59Var.getScaleY(), m59Var.getPivotX(), m59Var.getPivotY());
                                        m59Var.draw(canvas2);
                                        canvas2.restore();
                                    }
                                }
                            }
                            i3 = save3;
                            canvas2.save();
                            x = m59Var.getX() + b78Var.getX();
                            scaleX = ((m59Var.getScaleX() * m59Var.getMeasuredWidth()) - m59Var.getMeasuredWidth()) / f5;
                            f11 = x - scaleX;
                            if (f11 >= 0.0f) {
                            }
                            if (m59Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth()) {
                            }
                            m59Var.setTranslationX(0.0f - f27);
                            canvas2.translate(m59Var.getX() + b78Var.getX(), m59Var.getY() + b78Var.getY());
                            canvas2.scale(m59Var.getScaleX(), m59Var.getScaleY(), m59Var.getPivotX(), m59Var.getPivotY());
                            m59Var.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = save3;
                            int U2 = RecyclerView.U(m59Var);
                            float measuredWidth = (((this.t0 - 1.0f) * m59Var.getMeasuredWidth()) / 3.0f) - ((Math.abs(this.q0 - U2) - 1) * ((1.0f - this.u0) * m59Var.getMeasuredWidth()));
                            if (U2 < this.q0) {
                                m59Var.setPivotX(0.0f);
                                m59Var.setTranslationX(-measuredWidth);
                            } else {
                                m59Var.setPivotX(m59Var.getMeasuredWidth() - f27);
                                m59Var.setTranslationX(measuredWidth - f27);
                            }
                            m59Var.setPivotY(l59Var.getY() + l59Var.getMeasuredHeight());
                            m59Var.setScaleX(this.u0);
                            m59Var.setScaleY(this.u0);
                            l59Var3.setVisibility(4);
                            l59Var.setAlpha(1.0f);
                        }
                        if (childAt.getLeft() > i9) {
                            i9 = childAt.getLeft();
                        }
                        if (!this.R0 && (!m59Var.r || l59Var.getImageReceiver().x() != null)) {
                            if ((m59Var.getMeasuredWidth() / f5) + m59Var.getX() > 0.0f && (m59Var.getMeasuredWidth() / f5) + m59Var.getX() < b78Var.getWidth()) {
                                if (!hashSet.contains(m59Var)) {
                                    m59Var.b(i10);
                                    i10 += 30;
                                }
                                hashSet2.add(m59Var);
                            } else if (!m59Var.n) {
                                m59Var.c();
                            }
                        }
                    } else {
                        i3 = save3;
                        i4 = i8;
                        f7 = f15;
                        if (childAt == this.V) {
                            if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= 0.0f || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= b78Var.getWidth()) {
                                ln8 ln8Var = this.y0;
                                f8 = 0.0f;
                                ln8Var.setScaleX(0.0f);
                                ln8Var.setScaleY(0.0f);
                                if (childAt == this.W) {
                                    if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= f8 || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= b78Var.getWidth()) {
                                        m43 m43Var = this.z0;
                                        m43Var.setScaleX(0.0f);
                                        m43Var.setScaleY(0.0f);
                                        ((o59) m43Var.c).W.invalidate();
                                        ValueAnimator valueAnimator = (ValueAnimator) m43Var.b;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                    } else {
                                        if (!hashSet.contains(childAt)) {
                                            if (this.w != 1.0f) {
                                                m43 m43Var2 = this.z0;
                                                m43Var2.setScaleX(0.0f);
                                                m43Var2.setScaleY(0.0f);
                                                ((o59) m43Var2.c).W.invalidate();
                                                ValueAnimator valueAnimator2 = (ValueAnimator) m43Var2.b;
                                                if (valueAnimator2 != null) {
                                                    valueAnimator2.cancel();
                                                }
                                            }
                                            m43 m43Var3 = this.z0;
                                            boolean z3 = a3i.e(8200) || yda.o() >= 1;
                                            m43Var3.invalidate();
                                            ValueAnimator valueAnimator3 = (ValueAnimator) m43Var3.b;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.removeAllListeners();
                                                ((ValueAnimator) m43Var3.b).cancel();
                                            }
                                            if (z3) {
                                                ValueAnimator ofFloat = ValueAnimator.ofFloat(m43Var3.getScaleX(), 1.0f);
                                                m43Var3.b = ofFloat;
                                                ofFloat.setInterpolator(pm.H);
                                                ((ValueAnimator) m43Var3.b).addUpdateListener(new ds8(m43Var3, (byte) 12));
                                                ((ValueAnimator) m43Var3.b).setStartDelay((long) (i10 * ((o59) m43Var3.c).c));
                                                ((ValueAnimator) m43Var3.b).setDuration(300L);
                                                ((ValueAnimator) m43Var3.b).start();
                                            } else {
                                                m43Var3.setScaleX(1.0f);
                                                m43Var3.setScaleY(1.0f);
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
                                        ln8 ln8Var2 = this.y0;
                                        f9 = 0.0f;
                                        ln8Var2.setScaleX(0.0f);
                                        ln8Var2.setScaleY(0.0f);
                                    } else {
                                        f9 = 0.0f;
                                    }
                                    ln8 ln8Var3 = this.y0;
                                    af1 af1Var = ln8Var3.N;
                                    if (af1Var != null) {
                                        af1Var.g = f9;
                                        af1Var.j = false;
                                    }
                                    ln8Var3.invalidate();
                                    ln8Var3.animate().scaleX(1.1f).scaleY(1.1f).setStartDelay(i10).setInterpolator(pm.H).setDuration(300L);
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
                m59 m59Var2 = this.D0;
                if (pullingLeftProgress > 0.0f) {
                    float pullingLeftProgress2 = getPullingLeftProgress();
                    int measuredWidth3 = m59Var2.getMeasuredWidth() - pm.M(f5);
                    float f28 = i9 + measuredWidth3;
                    float i11 = Utilities.i(f28 / (getMeasuredWidth() - m59Var2.getMeasuredWidth()), 1.0f, 0.0f) * pullingLeftProgress2 * measuredWidth3;
                    if (m59Var2.getTag() == null) {
                        m59Var2.setTag(Float.valueOf(1.0f));
                        m59Var2.c();
                        m59Var2.b(0);
                    }
                    float i12 = Utilities.i(pullingLeftProgress2, 1.0f, 0.0f);
                    m59Var2.setScaleX(i12);
                    m59Var2.setScaleY(i12);
                    i = 1;
                    m59Var2.setTranslationX(((b78Var.getX() + f28) - i11) + (-((b3 == 1 || b3 == 2) ? pm.M(8.0f) : pm.M(20.0f))));
                    if (m59Var2.getVisibility() != 0) {
                        m59Var2.setVisibility(0);
                    }
                } else {
                    i = 1;
                    if (m59Var2.getVisibility() != 8 && this.S0) {
                        m59Var2.setVisibility(8);
                    }
                    if (m59Var2.getTag() != null) {
                        m59Var2.setTag(null);
                    }
                }
                if (!this.h1 && this.B0 != null) {
                    int g = (int) vd4.g(1.0f, this.A0, Utilities.i(1.0f - (this.A0 / 0.2f), 1.0f, 0.0f), f3);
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
                canvas2.translate((1.0f - this.w) * getWidth() * ((!md6.a0 || this.Q) ? -1 : i), 0.0f);
                b78Var.setTranslationX(-width2);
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
                c(f14, max2, f29, jq7.d4, canvas2);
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
        canvas2.translate((1.0f - this.w) * getWidth() * ((!md6.a0 || this.Q) ? -1 : i), 0.0f);
        b78Var.setTranslationX(-width2);
        super.dispatchDraw(canvas);
        if (!n) {
        }
        canvas2.restoreToCount(i2);
        c(f14, max2, f292, jq7.d4, canvas2);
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
                a69 a69Var = (a69) it.next();
                if (!hashSet.contains(a69Var)) {
                    hashSet.add(a69Var);
                    arrayList.add(a69Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList2 = ut6.e0(this.N).n;
            while (i < arrayList2.size()) {
                a69 b2 = a69.b((tfb) arrayList2.get(i));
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
                ArrayList arrayList3 = ut6.e0(i3).n;
                while (i < arrayList3.size()) {
                    arrayList.add(a69.b((tfb) arrayList3.get(i)));
                    i++;
                }
                return;
            }
            ArrayList arrayList4 = ut6.e0(i3).K1;
            int i4 = 0;
            while (i < arrayList4.size()) {
                a69 e = a69.e((zpc) arrayList4.get(i));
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
            gld G0 = rd7.w1(i5).G0();
            if (G0 != null) {
                while (i < G0.effects.size()) {
                    a69 d = a69.d(G0.effects.get(i));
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
        ArrayList arrayList5 = b == 3 ? ut6.e0(i5).K1 : ut6.e0(i5).J1;
        if (b == 3) {
            xod L1 = rd7.w1(this.N).L1(0L, false);
            if (L1 != null) {
                for (int i6 = 0; i6 < L1.tags.size(); i6++) {
                    a69 e2 = a69.e(L1.tags.get(i6).reaction);
                    if (!hashSet.contains(e2)) {
                        hashSet.add(e2);
                        arrayList.add(e2);
                    }
                }
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                a69 e3 = a69.e((zpc) arrayList5.get(i7));
                if (!hashSet.contains(e3)) {
                    hashSet.add(e3);
                    arrayList.add(e3);
                }
            }
        } else {
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                a69 e4 = a69.e((zpc) arrayList5.get(i8));
                if (!hashSet.contains(e4) && (b == 3 || yhf.h(this.N).p() || e4.g == 0)) {
                    hashSet.add(e4);
                    arrayList.add(e4);
                }
            }
        }
        if (b != 3 || yhf.h(this.N).p()) {
            ArrayList arrayList6 = ut6.e0(this.N).I1;
            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                a69 e5 = a69.e((zpc) arrayList6.get(i9));
                if (!hashSet.contains(e5)) {
                    hashSet.add(e5);
                    arrayList.add(e5);
                }
            }
            ArrayList arrayList7 = ut6.e0(this.N).n;
            while (i < arrayList7.size()) {
                a69 b3 = a69.b((tfb) arrayList7.get(i));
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
            b78 b78Var = this.b;
            if (i >= b78Var.getChildCount()) {
                return;
            }
            View childAt = b78Var.getChildAt(i);
            if (childAt instanceof m59) {
                ((m59) childAt).b.invalidate();
            }
            i++;
        }
    }

    public n59 getDelegate() {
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

    public j43 getReactionsWindow() {
        return this.B0;
    }

    public String getSelectedEmoji() {
        dsb e;
        HashSet hashSet = this.h0;
        if (hashSet.isEmpty()) {
            return "";
        }
        a69 a69Var = (a69) hashSet.iterator().next();
        long j = a69Var.g;
        String str = null;
        if (j != 0 && (e = en.e(this.N, j)) != null) {
            str = n57.W(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = a69Var.f;
        }
        return TextUtils.isEmpty(str) ? "👍" : str;
    }

    public HashSet<a69> getSelectedReactions() {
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
        return pm.M(16.0f) + op1.i(itemsCount, 1, pm.M(2.0f), pm.M(36.0f) * itemsCount);
    }

    public List<a69> getVisibleReactionsList() {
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
        j43 j43Var = this.B0;
        if (j43Var == null) {
            return null;
        }
        return j43Var.c;
    }

    public final void h() {
        int M = pm.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = eve.v0(null, eve.A8, false);
        this.f1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, a69 a69Var, boolean z) {
        n59 n59Var = this.k0;
        if (n59Var != null) {
            n59Var.R(view, a69Var, z, true);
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
        b59 b59Var = new b59(this, (byte) 1);
        b78 b78Var = this.b;
        pm.e0(b78Var, b59Var);
        this.G0.clear();
        b78Var.invalidate();
        ey9 ey9Var = this.W;
        if (ey9Var != null) {
            ey9Var.invalidate();
        }
        invalidate();
    }

    public final void l(bn0 bn0Var, en0 en0Var) {
        this.d1 = bn0Var;
        this.e1 = en0Var;
        zm0 c = bn0Var.c(this, null, true);
        c.q(en0Var);
        qm8.s(c, pm.M(24.0f), 8.0f);
        this.a1 = c;
        zm0 c2 = bn0Var.c(this, null, true);
        c2.q(en0Var);
        qm8.s(c2, pm.M(8.0f), 8.0f);
        this.b1 = c2;
        zm0 c3 = bn0Var.c(this, null, true);
        c3.q(en0Var);
        qm8.s(c3, pm.M(4.0f), 8.0f);
        this.c1 = c3;
    }

    public final void m(n57 n57Var, nlb nlbVar, boolean z) {
        int i;
        nlb nlbVar2;
        sfc sfcVar;
        a9c a9cVar;
        sfc sfcVar2;
        this.L = n57Var;
        if (n57Var == null || (a9cVar = n57Var.k) == null || (sfcVar2 = a9cVar.reactions) == null) {
            i = 0;
        } else {
            ArrayList<aqc> arrayList = sfcVar2.results;
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                aqc aqcVar = arrayList.get(i2);
                i2++;
                if (!(aqcVar.reaction instanceof gqc)) {
                    i++;
                }
            }
        }
        byte b = this.Q0;
        this.M = b == 0 && this.L != null && i >= rd7.w1(this.N).Q0(n57.E0(this.L.k));
        this.E0 = b == 0 && this.L != null && lc2.V(rd7.w1(this.N).O0(Long.valueOf(-n57.E0(this.L.k))));
        ArrayList arrayList2 = new ArrayList();
        if (n57Var == null || !n57Var.y3()) {
            nlbVar2 = nlbVar;
        } else {
            nlbVar2 = rd7.w1(this.N).P0(-n57Var.d1());
            if (nlbVar2 == null) {
                this.O = -n57Var.d1();
                rd7.w1(this.N).h3(0, -n57Var.d1(), true);
                setVisibility(4);
                return;
            }
        }
        this.g0 = false;
        if (b == 3) {
            this.I0 = yhf.h(this.N).p();
            e(arrayList2);
        } else if (b == 5) {
            this.I0 = true;
            e(arrayList2);
        } else if (this.M) {
            this.I0 = false;
            if (nlbVar2 != null && nlbVar2.paid_reactions_available) {
                this.g0 = true;
                a69 a69Var = new a69();
                a69Var.a = true;
                arrayList2.add(a69Var);
            }
            ArrayList<aqc> arrayList3 = this.L.k.reactions.results;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                aqc aqcVar2 = arrayList3.get(i3);
                i3++;
                arrayList2.add(a69.e(aqcVar2.reaction));
            }
        } else if (nlbVar2 != null) {
            if (nlbVar2.paid_reactions_available) {
                this.g0 = true;
                a69 a69Var2 = new a69();
                a69Var2.a = true;
                arrayList2.add(a69Var2);
            }
            fob fobVar = nlbVar2.available_reactions;
            if (fobVar instanceof gob) {
                jlb O0 = rd7.w1(this.N).O0(Long.valueOf(nlbVar2.id));
                if (O0 == null || lc2.V(O0)) {
                    this.I0 = false;
                } else {
                    this.I0 = true;
                }
                e(arrayList2);
            } else if (fobVar instanceof iob) {
                ArrayList<zpc> arrayList4 = ((iob) fobVar).reactions;
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    zpc zpcVar = arrayList4.get(i4);
                    i4++;
                    zpc zpcVar2 = zpcVar;
                    ArrayList arrayList5 = ut6.e0(this.N).n;
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size4) {
                            Object obj = arrayList5.get(i5);
                            i5++;
                            tfb tfbVar = (tfb) obj;
                            if (!(zpcVar2 instanceof eqc) || !tfbVar.reaction.equals(((eqc) zpcVar2).emoticon)) {
                                if (zpcVar2 instanceof dqc) {
                                    arrayList2.add(a69.e(zpcVar2));
                                    break;
                                }
                            } else {
                                arrayList2.add(a69.e(zpcVar2));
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
                hashSet.add((a69) arrayList2.get(i6));
            }
            i6++;
        }
        this.J0 = !this.M && ((!this.I0 && arrayList2.size() > 16) || (this.I0 && !yhf.h(this.N).p() && rd7.w1(this.N).R3()));
        if (b == 3 && !yhf.h(this.N).p()) {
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
                arrayList6.add((a69) arrayList2.get(i7));
                i7++;
            }
            if (i7 < arrayList2.size()) {
                this.D0.d(-1, (a69) arrayList2.get(i7));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.K0 = true;
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            if (((a69) arrayList6.get(i8)).g != 0) {
                this.K0 = false;
            }
        }
        ArrayList arrayList7 = this.c0;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < pm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        d83 d83Var = this.e0;
        o59 o59Var = (o59) d83Var.e;
        ArrayList arrayList8 = o59Var.e;
        ArrayList arrayList9 = o59Var.a0;
        ArrayList arrayList10 = o59Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i9 = 0; i9 < arrayList9.size(); i9++) {
            a69 a69Var3 = (a69) arrayList9.get(i9);
            arrayList10.add(new f59(a69Var3.f == null ? 3 : 0, a69Var3));
        }
        if (!o59Var.b0.isEmpty() && !rd7.w1(o59Var.N).R3()) {
            arrayList10.add(new f59(1, null));
        }
        if (o59Var.n()) {
            arrayList10.add(new f59(2, null));
        }
        if (z) {
            d83Var.E(arrayList8, arrayList10);
        } else {
            d83Var.f();
        }
        if (n57Var == null || (sfcVar = n57Var.k.reactions) == null || sfcVar.results == null) {
            return;
        }
        for (int i10 = 0; i10 < n57Var.k.reactions.results.size(); i10++) {
            if (n57Var.k.reactions.results.get(i10).chosen) {
                this.h0.add(a69.e(n57Var.k.reactions.results.get(i10).reaction));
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
        j43 j43Var = new j43(this.Q0, this.x0, this.c0, this.h0, this, this.o0, this.a);
        this.B0 = j43Var;
        bn0 bn0Var = this.d1;
        boolean z = true;
        if (bn0Var != null) {
            en0 en0Var = this.e1;
            wz9 wz9Var = j43Var.m.j0;
            wz9Var.y = true;
            wz9Var.setBackground(null);
            wz9Var.updateColors();
            wz9Var.invalidate();
            zm0 c = bn0Var.c(j43Var.a, null, true);
            c.q(en0Var);
            qm8.s(c, pm.M(12.0f), 8.0f);
            j43Var.A = c;
        }
        j43 j43Var2 = this.B0;
        n59 n59Var = this.k0;
        if (n59Var != null && !n59Var.a0()) {
            z = false;
        }
        j43Var2.m.setLongPressEnabled(z);
        g();
        this.B0.q = new xs8(this, (byte) 15);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.r4);
        jq7.f(this.N).b(this, jq7.V);
        if (this.Q0 == 5) {
            jq7.f(this.N).b(this, jq7.A3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
        jq7.f(this.N).n(this, jq7.V);
        if (this.Q0 == 5) {
            jq7.f(this.N).n(this, jq7.A3);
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
        boolean j = yda.j();
        ex1 ex1Var = p1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, ex1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, ex1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new e08(this, (byte) 1));
        duration.start();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.G0.clear();
            int i = 0;
            while (true) {
                b78 b78Var = this.b;
                if (i >= b78Var.getChildCount()) {
                    break;
                }
                if (b78Var.getChildAt(i) instanceof m59) {
                    ((m59) b78Var.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.Y0 = f;
    }

    public void setChatScrimView(jd2 jd2Var) {
        this.i1 = jd2Var;
    }

    public void setCurrentAccount(int i) {
        this.N = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.A0 = f;
        jd2 jd2Var = this.i1;
        if (jd2Var != null) {
            jd2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        m43 m43Var = this.z0;
        if (!z) {
            m43Var.setBackground(null);
            return;
        }
        int M = pm.M(28.0f);
        int i = eve.c6;
        fwe.R(m43Var, eve.g0(M, 0, im2.p(eve.v0(null, i, false), 40)), null, fwe.g(i, 40), null);
    }

    public void setDelegate(n59 n59Var) {
        this.k0 = n59Var;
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
            ave aveVar = this.o0;
            x76 x76Var = new x76(context, aveVar);
            this.V0 = x76Var;
            x76Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
            this.V0.setClickable(true);
            this.V0.setTextSize(1, 12.0f);
            byte b = this.Q0;
            if (b == 1 || b == 2 || b == 4) {
                fwe.X(this.V0, eve.A6, aveVar);
                this.V0.setAlpha(0.5f);
            } else {
                fwe.X(this.V0, eve.t6, aveVar);
            }
            this.V0.setGravity(1);
            addView(this.V0, f2i.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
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

    public void setParentLayout(jd2 jd2Var) {
        this.N0 = jd2Var;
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
            a69 c = a69.c(str);
            hashSet.add(c);
            this.i0.add(c);
        }
        pm.e0(this.b, new b59(this, b));
    }

    public void setSelectedReaction(a69 a69Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (a69Var != null) {
            hashSet.add(a69Var);
        }
        this.e0.f();
    }

    public void setSelectedReactionAnimated(a69 a69Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (a69Var != null) {
            hashSet.add(a69Var);
        }
        pm.e0(this.b, new b59(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(a69 a69Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (a69Var != null) {
            hashSet.add(a69Var);
        }
        pm.e0(this.b, new b59(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<n57> arrayList) {
        sfc sfcVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            n57 n57Var = arrayList.get(i);
            if (n57Var != null && (sfcVar = n57Var.k.reactions) != null && sfcVar.results != null) {
                for (int i2 = 0; i2 < n57Var.k.reactions.results.size(); i2++) {
                    if (n57Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(a69.e(n57Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.e0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<n57> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        pm.e0(this.b, new b59(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    b78 b78Var = this.b;
                    if (i >= b78Var.getChildCount()) {
                        break;
                    }
                    if (b78Var.getChildAt(i) instanceof m59) {
                        m59 m59Var = (m59) b78Var.getChildAt(i);
                        boolean z2 = m59Var.r;
                        l59 l59Var = m59Var.b;
                        if (z2 && (l59Var.getImageReceiver().x() != null || l59Var.getImageReceiver().l() != null)) {
                            l59Var.setVisibility(0);
                            m59Var.a.setVisibility(4);
                            if (m59Var.s) {
                                m59Var.w = true;
                            }
                        }
                        m59Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(i0d i0dVar) {
        zpc zpcVar;
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (i0dVar != null && (zpcVar = i0dVar.sent_reaction) != null) {
            hashSet.add(a69.e(zpcVar));
        }
        this.e0.f();
    }

    public void setTop(boolean z) {
        this.P = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        jd2 jd2Var = this.N0;
        if (jd2Var != null) {
            if (!this.O0 || !yda.j()) {
                f = 1.0f;
            }
            jd2Var.setReactionsTransitionProgress(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.Q0;
                if (b != 2 && b != 4 && paint.getColor() != (u0 = eve.u0(eve.A8, this.o0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        ln8 ln8Var = this.y0;
        if (ln8Var != null) {
            ln8Var.setColor(im2.f(0.7f, eve.v0(null, eve.z8, false), eve.v0(null, eve.b5, false)));
        }
        if (getWidth() <= 0 || getHeight() <= 0 || this.f1 == eve.v0(null, eve.A8, false)) {
            return;
        }
        h();
    }

    public void j() {
    }
}
