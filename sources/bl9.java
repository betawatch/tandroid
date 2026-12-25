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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class bl9 extends FrameLayout implements r28, w6c {
    public static final q02 p1 = new q02(Float.class, "transitionProgress", (byte) 3);
    public float A0;
    public ea3 B0;
    public ValueAnimator C0;
    public final zk9 D0;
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
    public qh7 L;
    public final Paint L0;
    public boolean M;
    public final Paint M0;
    public int N;
    public di2 N0;
    public long O;
    public boolean O0;
    public boolean P;
    public final rp P0;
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
    public tj6 V0;
    public xfa W;
    public int W0;
    public int X0;
    public float Y0;
    public float Z0;
    public boolean a;
    public final ArrayList a0;
    public ho0 a1;
    public final ew b;
    public final ArrayList b0;
    public ho0 b1;
    public final float c;
    public final ArrayList c0;
    public ho0 c1;
    public final ArrayList d;
    public final bk2 d0;
    public jo0 d1;
    public final ArrayList e;
    public final yd3 e0;
    public mo0 e1;
    public final Paint f;
    public final RectF f0;
    public int f1;
    public boolean g0;
    public boolean g1;
    public final Paint h;
    public final HashSet h0;
    public boolean h1;
    public final HashSet i0;
    public di2 i1;
    public final int[] j0;
    public boolean j1;
    public al9 k0;
    public boolean k1;
    public final Rect l0;
    public boolean l1;
    public final Drawable m0;
    public Paint m1;
    public final Paint n;
    public final boolean n0;
    public Matrix n1;
    public final z6c o0;
    public LinearGradient o1;
    public pl9 p0;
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
    public f19 y0;
    public ia3 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public bl9(int i, int i2, z6c z6cVar, Context context, e eVar) {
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
        this.H = cn.M(72.0f);
        float M = cn.M(8.0f);
        this.I = M;
        this.J = M / 2.0f;
        this.K = cn.M(36.0f);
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
        this.P0 = new rp((int[]) null);
        this.S0 = true;
        this.k1 = false;
        this.Q0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(d7c.u0(d7c.c6, z6cVar));
        paint3.setColor(d7c.u0(d7c.sk, z6cVar));
        this.o0 = z6cVar;
        this.N = i2;
        this.x0 = eVar;
        zk9 zk9Var = new zk9(this, context);
        this.D0 = zk9Var;
        zk9Var.setVisibility(8);
        zk9Var.S = false;
        zk9Var.c.setVisibility(8);
        addView(zk9Var);
        this.n0 = xwa.c() && xwa.o() != 0;
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.m0 = mutate;
        int M2 = cn.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        f8c.x(this, mutate, d7c.Ee, null, PorterDuff.Mode.MULTIPLY);
        ew ewVar = new ew((byte) 29, context, (Object) this);
        this.b = ewVar;
        ewVar.setClipChildren(false);
        ewVar.setClipToPadding(false);
        bk2 bk2Var = new bk2((ViewGroup) this, (byte) 4);
        this.d0 = bk2Var;
        ewVar.i(new pk9(this, b));
        ewVar.setLayoutManager(bk2Var);
        ewVar.setOverScrollMode(2);
        yd3 yd3Var = new yd3(this, b3);
        this.e0 = yd3Var;
        ewVar.setAdapter(yd3Var);
        ewVar.l(new vk9(this));
        ewVar.l(new wj7(this, (byte) 12));
        ewVar.i(new pk9(this, b2));
        ewVar.setOnItemClickListener(new nf9(this, b3));
        ewVar.setOnItemLongClickListener(new if3(this, i));
        addView(ewVar, eff.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (ewVar.getLayoutParams().height - ewVar.getPaddingTop()) - ewVar.getPaddingBottom();
        zk9Var.getLayoutParams().width = paddingTop - cn.M(12.0f);
        zk9Var.getLayoutParams().height = paddingTop;
        if (i == 2 || i == 4) {
            paint.setColor(mr2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(d7c.u0(d7c.A8, z6cVar));
        }
        i57.e0(i2).n1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            qh7 qh7Var = (qh7) arrayList.get(i);
            hashSet.clear();
            if (qh7Var != null && (tL_messageReactions = qh7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < qh7Var.k.reactions.results.size(); i2++) {
                    if (qh7Var.k.reactions.results.get(i2).chosen) {
                        pl9 d = pl9.d(qh7Var.k.reactions.results.get(i2).reaction);
                        if (z || longSparseArray.indexOfKey(d.h) >= 0) {
                            hashSet.add(Long.valueOf(d.h));
                            longSparseArray.put(d.h, d);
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
                hashSet2.add((pl9) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        ea3 ea3Var = this.B0;
        if (ea3Var != null) {
            if (!ea3Var.r || !z) {
                ea3Var.r = true;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byte b = 0;
                    ofFloat.addUpdateListener(new z93(ea3Var, b));
                    ofFloat.addListener(new ca3(ea3Var, b));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                } else {
                    ea3Var.f();
                }
            }
            this.B0 = null;
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A8));
        hashSet.add(Integer.valueOf(d7c.z8));
        hashSet.add(Integer.valueOf(d7c.b5));
    }

    public final void b() {
        ea3 ea3Var = this.B0;
        if (ea3Var != null) {
            ea3Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        k93 k93Var;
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
            k93Var = k93.f;
            canvas.clipRect(0.0f, 0.0f, measuredWidth, (cn.V1(f5, measuredHeight, k93Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            k93Var = k93.f;
            canvas.clipRect(0.0f, (cn.V1(f6, 0.0f, k93Var.getInterpolation(this.S)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), cn.V1(cn.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), k93Var.getInterpolation(this.S)));
        }
        float width = ((uo6.a0 || this.Q) ? this.K : getWidth() - this.K) + this.Y0;
        float paddingTop = this.P ? getPaddingTop() - d() : (getHeight() - getPaddingBottom()) + d();
        int M = cn.M(3.0f);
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
        boolean Q = this.k0.Q();
        float f13 = paddingTop;
        RectF rectF3 = this.f0;
        if (Q) {
            rectF3.set(f7, f10, f11, f12);
            this.k0.H(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.b1 != null) {
                RectF rectF4 = cn.P;
                rectF4.set(f7, f10, f11, f12);
                Rect rect = cn.Q;
                rectF4.round(rect);
                rect.inset(-cn.M(8.0f), -cn.M(8.0f));
                this.b1.setBounds(rect);
                this.b1.setAlpha(paint.getAlpha());
                this.b1.draw(canvas2);
            } else {
                canvas2.drawCircle(width, f13, f4, paint);
            }
        }
        boolean z2 = uo6.a0;
        float f14 = this.I;
        float width2 = this.Y0 + this.Z0 + ((z2 || this.Q) ? this.K - f14 : (getWidth() - this.K) + f14);
        boolean z3 = this.P;
        float f15 = this.J;
        float V1 = cn.V1(z3 ? (getPaddingTop() - d()) - cn.M(16.0f) : ((getHeight() - f15) - f8) + d(), (f15 + f8) - d(), k93Var.getInterpolation(this.S));
        float f16 = (-cn.M(1.0f)) * f2;
        drawable.setBounds((int) ((width2 - f4) - f16), (int) ((V1 - f4) - f16), (int) (width2 + f4 + f16), (int) (f4 + V1 + f16));
        drawable.draw(canvas2);
        if (this.k0.Q()) {
            rectF.set(width2 - f3, V1 - f3, width2 + f3, V1 + f3);
            Canvas canvas3 = canvas2;
            this.k0.H(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.c1 != null) {
            RectF rectF5 = cn.P;
            rectF5.set(width2 - f3, V1 - f3, width2 + f3, V1 + f3);
            Rect rect2 = cn.Q;
            rectF5.round(rect2);
            rect2.inset(-cn.M(8.0f), -cn.M(8.0f));
            this.c1.setBounds(rect2);
            this.c1.setAlpha(paint.getAlpha());
            this.c1.draw(canvas2);
        } else {
            canvas2.drawCircle(width2, V1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(v28.d4);
        paint.setAlpha(v28.d4);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * cn.M(6.0f));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id != this.O || getVisibility() == 0 || (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                return;
            }
            m(this.L, null, true);
            setVisibility(0);
            p(false);
            return;
        }
        if (i != v28.r4) {
            if (i == v28.A3) {
                m(this.L, null, true);
            }
        } else if (this.Q0 == 4) {
            invalidate();
            ew ewVar = this.b;
            ewVar.invalidate();
            ewVar.n1();
            for (int i3 = 0; i3 < ewVar.getChildCount(); i3++) {
                View childAt = ewVar.getChildAt(i3);
                if (childAt instanceof zk9) {
                    zk9 zk9Var = (zk9) childAt;
                    zk9Var.a.invalidate();
                    zk9Var.b.invalidate();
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
        rn rnVar;
        in inVar;
        int i5;
        al9 al9Var;
        Canvas canvas2 = canvas;
        long min = Math.min(16L, System.currentTimeMillis() - this.T);
        this.T = System.currentTimeMillis();
        boolean z = this.R;
        float f13 = this.S;
        if (z) {
            if (f13 != 1.0f) {
                this.S = jz6.A(min, 220.0f, f13, 1.0f);
                invalidate();
            }
        } else if (f13 != 0.0f) {
            this.S = bs1.v(min, 220.0f, f13, 0.0f);
            invalidate();
        }
        tj6 tj6Var = this.V0;
        if (tj6Var != null) {
            tj6Var.setTranslationY(-d());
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
        pl9 pl9Var = this.p0;
        byte b2 = this.Q0;
        if (pl9Var != null && b2 != 5 && ((al9Var = this.k0) == null || al9Var.z())) {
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
        pl9 pl9Var2 = this.p0;
        if (pl9Var2 == null || !pl9Var2.a) {
            float f17 = this.r0;
            this.t0 = (f17 * 2.0f) + 1.0f;
            this.u0 = 1.0f - (f17 * 0.15f);
        } else {
            this.t0 = 1.0f;
            this.u0 = 1.0f;
        }
        int save = canvas2.save();
        if (uo6.a0 || this.Q) {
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
        if (uo6.a0 || this.Q) {
            max = Math.max(0.25f, this.w);
            f2 = 0.0f;
        } else {
            f2 = 1.0f - Math.max(0.25f, this.w);
            max = 1.0f;
        }
        float pullingLeftProgress = getPullingLeftProgress();
        float d = d();
        di2 di2Var = this.i1;
        if (di2Var != null) {
            di2Var.setExpandSize(d);
        }
        float width2 = (getWidth() - getPaddingRight()) * Math.min(1.0f, f2);
        float topOffset = getTopOffset();
        float paddingTop = getPaddingTop();
        ew ewVar = this.b;
        float f20 = f2;
        float f21 = max;
        RectF rectF4 = this.x;
        rectF4.set(getPaddingLeft() + width2, (((1.0f - this.u0) * ewVar.getMeasuredHeight()) + paddingTop) - d, (getWidth() - getPaddingRight()) * max, (getHeight() - getPaddingBottom()) + d);
        this.H = y50.c(d, 2.0f, rectF4.height() - topOffset, 2.0f);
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
            if (b2 == 1 || this.k0.Q()) {
                i5 = save2;
                b = b2;
                rectF = rectF4;
                f4 = f18;
                i = 1;
                this.k0.H(canvas, rectF, this.H, getX(), getY(), v28.d4, false);
                canvas2 = canvas;
            } else {
                ho0 ho0Var = this.a1;
                Paint paint = this.f;
                if (ho0Var != null) {
                    Rect rect2 = cn.Q;
                    rectF4.round(rect2);
                    rect2.inset(-cn.M(8.0f), -cn.M(8.0f));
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
                            int u0 = d7c.u0(d7c.sk, this.o0);
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, cn.M(64.0f), 0.0f, new int[]{u0, d7c.q1(0.0f, u0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            this.o1 = linearGradient;
                            this.m1.setShader(linearGradient);
                        }
                        this.n1.reset();
                        this.n1.postTranslate(rectF.left, rectF.top);
                        this.o1.setLocalMatrix(this.n1);
                        this.m1.setAlpha((int) (l * f3));
                        canvas2.drawRoundRect(rectF, f24, f24, this.m1);
                    } else if (((pl9) it.next()).a) {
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
                while (i8 < ewVar.getChildCount()) {
                    View childAt = ewVar.getChildAt(i8);
                    boolean z2 = i;
                    if (this.w != 1.0f && xwa.j()) {
                        i10 = (int) (Math.abs((((childAt.getMeasuredWidth() / f5) + childAt.getLeft()) / ewVar.getMeasuredWidth()) - 0.8f) * 200.0f);
                    }
                    RectF rectF5 = rectF;
                    if (childAt instanceof zk9) {
                        zk9 zk9Var = (zk9) ewVar.getChildAt(i8);
                        if (this.F0 != 0.0f) {
                            i4 = i8;
                            f10 = cn.M(46.0f) * Utilities.i(zk9Var.getLeft() / (getMeasuredWidth() - cn.M(34.0f)), 1.0f, 0.0f) * getPullingLeftProgress();
                        } else {
                            i4 = i8;
                            f10 = 0.0f;
                        }
                        pl9 pl9Var3 = zk9Var.e;
                        yk9 yk9Var = zk9Var.a;
                        float f27 = f10;
                        yk9 yk9Var2 = zk9Var.b;
                        yk9 yk9Var3 = zk9Var.c;
                        f7 = f15;
                        if (pl9Var3.equals(this.p0)) {
                            yk9 yk9Var4 = yk9Var2.getVisibility() == 0 ? yk9Var2 : yk9Var;
                            zk9Var.setPivotX(zk9Var.getMeasuredWidth() >> 1);
                            zk9Var.setPivotY(yk9Var4.getY() + yk9Var4.getMeasuredHeight());
                            zk9Var.setScaleX(this.t0);
                            zk9Var.setScaleY(this.t0);
                            if (!this.v0) {
                                if (this.U == null) {
                                    yk9Var3.setVisibility(0);
                                    yk9Var3.setAlpha(1.0f);
                                    if (yk9Var3.getImageReceiver().A() || ((rnVar = yk9Var3.e) != null && (inVar = rnVar.k) != null && inVar.A())) {
                                        yk9Var4.setAlpha(0.0f);
                                    }
                                    f12 = 1.0f;
                                } else {
                                    f12 = 1.0f;
                                    yk9Var3.setAlpha(1.0f - this.s0);
                                    yk9Var4.setAlpha(this.s0);
                                }
                                if (this.r0 == f12) {
                                    this.v0 = z2;
                                    if (System.currentTimeMillis() - this.w0 > 300) {
                                        this.w0 = System.currentTimeMillis();
                                        i3 = save3;
                                        this.k0.y(zk9Var, zk9Var.e, true, false);
                                        canvas2.save();
                                        x = zk9Var.getX() + ewVar.getX();
                                        scaleX = ((zk9Var.getScaleX() * zk9Var.getMeasuredWidth()) - zk9Var.getMeasuredWidth()) / f5;
                                        f11 = x - scaleX;
                                        if (f11 >= 0.0f && zk9Var.getTranslationX() >= 0.0f) {
                                            zk9Var.setTranslationX((-f11) - f27);
                                        } else if (zk9Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth() || zk9Var.getTranslationX() > 0.0f) {
                                            zk9Var.setTranslationX(0.0f - f27);
                                        } else {
                                            zk9Var.setTranslationX((((getMeasuredWidth() - x) - zk9Var.getMeasuredWidth()) - scaleX) - f27);
                                        }
                                        canvas2.translate(zk9Var.getX() + ewVar.getX(), zk9Var.getY() + ewVar.getY());
                                        canvas2.scale(zk9Var.getScaleX(), zk9Var.getScaleY(), zk9Var.getPivotX(), zk9Var.getPivotY());
                                        zk9Var.draw(canvas2);
                                        canvas2.restore();
                                    }
                                }
                            }
                            i3 = save3;
                            canvas2.save();
                            x = zk9Var.getX() + ewVar.getX();
                            scaleX = ((zk9Var.getScaleX() * zk9Var.getMeasuredWidth()) - zk9Var.getMeasuredWidth()) / f5;
                            f11 = x - scaleX;
                            if (f11 >= 0.0f) {
                            }
                            if (zk9Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth()) {
                            }
                            zk9Var.setTranslationX(0.0f - f27);
                            canvas2.translate(zk9Var.getX() + ewVar.getX(), zk9Var.getY() + ewVar.getY());
                            canvas2.scale(zk9Var.getScaleX(), zk9Var.getScaleY(), zk9Var.getPivotX(), zk9Var.getPivotY());
                            zk9Var.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = save3;
                            int U2 = RecyclerView.U(zk9Var);
                            float measuredWidth = (((this.t0 - 1.0f) * zk9Var.getMeasuredWidth()) / 3.0f) - ((Math.abs(this.q0 - U2) - 1) * ((1.0f - this.u0) * zk9Var.getMeasuredWidth()));
                            if (U2 < this.q0) {
                                zk9Var.setPivotX(0.0f);
                                zk9Var.setTranslationX(-measuredWidth);
                            } else {
                                zk9Var.setPivotX(zk9Var.getMeasuredWidth() - f27);
                                zk9Var.setTranslationX(measuredWidth - f27);
                            }
                            zk9Var.setPivotY(yk9Var.getY() + yk9Var.getMeasuredHeight());
                            zk9Var.setScaleX(this.u0);
                            zk9Var.setScaleY(this.u0);
                            yk9Var3.setVisibility(4);
                            yk9Var.setAlpha(1.0f);
                        }
                        if (childAt.getLeft() > i9) {
                            i9 = childAt.getLeft();
                        }
                        if (!this.R0 && (!zk9Var.r || yk9Var.getImageReceiver().x() != null)) {
                            if ((zk9Var.getMeasuredWidth() / f5) + zk9Var.getX() > 0.0f && (zk9Var.getMeasuredWidth() / f5) + zk9Var.getX() < ewVar.getWidth()) {
                                if (!hashSet.contains(zk9Var)) {
                                    zk9Var.b(i10);
                                    i10 += 30;
                                }
                                hashSet2.add(zk9Var);
                            } else if (!zk9Var.n) {
                                zk9Var.c();
                            }
                        }
                    } else {
                        i3 = save3;
                        i4 = i8;
                        f7 = f15;
                        if (childAt == this.V) {
                            if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= 0.0f || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= ewVar.getWidth()) {
                                f19 f19Var = this.y0;
                                f8 = 0.0f;
                                f19Var.setScaleX(0.0f);
                                f19Var.setScaleY(0.0f);
                                if (childAt == this.W) {
                                    if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= f8 || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= ewVar.getWidth()) {
                                        ia3 ia3Var = this.z0;
                                        ia3Var.setScaleX(0.0f);
                                        ia3Var.setScaleY(0.0f);
                                        ((bl9) ia3Var.c).W.invalidate();
                                        ValueAnimator valueAnimator = (ValueAnimator) ia3Var.b;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                    } else {
                                        if (!hashSet.contains(childAt)) {
                                            if (this.w != 1.0f) {
                                                ia3 ia3Var2 = this.z0;
                                                ia3Var2.setScaleX(0.0f);
                                                ia3Var2.setScaleY(0.0f);
                                                ((bl9) ia3Var2.c).W.invalidate();
                                                ValueAnimator valueAnimator2 = (ValueAnimator) ia3Var2.b;
                                                if (valueAnimator2 != null) {
                                                    valueAnimator2.cancel();
                                                }
                                            }
                                            ia3 ia3Var3 = this.z0;
                                            boolean z3 = ml6.e(8200) || xwa.o() >= 1;
                                            ia3Var3.invalidate();
                                            ValueAnimator valueAnimator3 = (ValueAnimator) ia3Var3.b;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.removeAllListeners();
                                                ((ValueAnimator) ia3Var3.b).cancel();
                                            }
                                            if (z3) {
                                                ValueAnimator ofFloat = ValueAnimator.ofFloat(ia3Var3.getScaleX(), 1.0f);
                                                ia3Var3.b = ofFloat;
                                                ofFloat.setInterpolator(cn.H);
                                                ((ValueAnimator) ia3Var3.b).addUpdateListener(new j69(ia3Var3, (byte) 12));
                                                ((ValueAnimator) ia3Var3.b).setStartDelay((long) (i10 * ((bl9) ia3Var3.c).c));
                                                ((ValueAnimator) ia3Var3.b).setDuration(300L);
                                                ((ValueAnimator) ia3Var3.b).start();
                                            } else {
                                                ia3Var3.setScaleX(1.0f);
                                                ia3Var3.setScaleY(1.0f);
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
                                        f19 f19Var2 = this.y0;
                                        f9 = 0.0f;
                                        f19Var2.setScaleX(0.0f);
                                        f19Var2.setScaleY(0.0f);
                                    } else {
                                        f9 = 0.0f;
                                    }
                                    f19 f19Var3 = this.y0;
                                    hh1 hh1Var = f19Var3.N;
                                    if (hh1Var != null) {
                                        hh1Var.g = f9;
                                        hh1Var.j = false;
                                    }
                                    f19Var3.invalidate();
                                    f19Var3.animate().scaleX(1.1f).scaleY(1.1f).setStartDelay(i10).setInterpolator(cn.H).setDuration(300L);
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
                zk9 zk9Var2 = this.D0;
                if (pullingLeftProgress > 0.0f) {
                    float pullingLeftProgress2 = getPullingLeftProgress();
                    int measuredWidth3 = zk9Var2.getMeasuredWidth() - cn.M(f5);
                    float f28 = i9 + measuredWidth3;
                    float i11 = Utilities.i(f28 / (getMeasuredWidth() - zk9Var2.getMeasuredWidth()), 1.0f, 0.0f) * pullingLeftProgress2 * measuredWidth3;
                    if (zk9Var2.getTag() == null) {
                        zk9Var2.setTag(Float.valueOf(1.0f));
                        zk9Var2.c();
                        zk9Var2.b(0);
                    }
                    float i12 = Utilities.i(pullingLeftProgress2, 1.0f, 0.0f);
                    zk9Var2.setScaleX(i12);
                    zk9Var2.setScaleY(i12);
                    i = 1;
                    zk9Var2.setTranslationX(((ewVar.getX() + f28) - i11) + (-((b3 == 1 || b3 == 2) ? cn.M(8.0f) : cn.M(20.0f))));
                    if (zk9Var2.getVisibility() != 0) {
                        zk9Var2.setVisibility(0);
                    }
                } else {
                    i = 1;
                    if (zk9Var2.getVisibility() != 8 && this.S0) {
                        zk9Var2.setVisibility(8);
                    }
                    if (zk9Var2.getTag() != null) {
                        zk9Var2.setTag(null);
                    }
                }
                if (!this.h1 && this.B0 != null) {
                    int h = (int) pl4.h(1.0f, this.A0, Utilities.i(1.0f - (this.A0 / 0.2f), 1.0f, 0.0f), f3);
                    canvas2.save();
                    c(f14, max2, f6, h, canvas2);
                    canvas2.restore();
                    return;
                }
                float f29 = f6;
                n = n();
                if (!n) {
                    canvas2.clipPath(this.y);
                }
                canvas2.translate((1.0f - this.w) * getWidth() * ((!uo6.a0 || this.Q) ? -1 : i), 0.0f);
                ewVar.setTranslationX(-width2);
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
                c(f14, max2, f29, v28.d4, canvas2);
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
        canvas2.translate((1.0f - this.w) * getWidth() * ((!uo6.a0 || this.Q) ? -1 : i), 0.0f);
        ewVar.setTranslationX(-width2);
        super.dispatchDraw(canvas);
        if (!n) {
        }
        canvas2.restoreToCount(i2);
        c(f14, max2, f292, v28.d4, canvas2);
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
                pl9 pl9Var = (pl9) it.next();
                if (!hashSet.contains(pl9Var)) {
                    hashSet.add(pl9Var);
                    arrayList.add(pl9Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList2 = i57.e0(this.N).n;
            while (i < arrayList2.size()) {
                pl9 c = pl9.c((TLRPC.TL_availableReaction) arrayList2.get(i));
                if (!hashSet.contains(c)) {
                    hashSet.add(c);
                    arrayList.add(c);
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
                ArrayList arrayList3 = i57.e0(i3).n;
                while (i < arrayList3.size()) {
                    arrayList.add(pl9.c((TLRPC.TL_availableReaction) arrayList3.get(i)));
                    i++;
                }
                return;
            }
            ArrayList arrayList4 = i57.e0(i3).K1;
            int i4 = 0;
            while (i < arrayList4.size()) {
                pl9 d = pl9.d((TLRPC.Reaction) arrayList4.get(i));
                if (!hashSet.contains(d)) {
                    hashSet.add(d);
                    arrayList.add(d);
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
            TLRPC.messages_AvailableEffects G0 = cq7.w1(i5).G0();
            if (G0 != null) {
                while (i < G0.effects.size()) {
                    pl9 e = pl9.e(G0.effects.get(i));
                    if (!hashSet.contains(e)) {
                        hashSet.add(e);
                        arrayList.add(e);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        ArrayList arrayList5 = b == 3 ? i57.e0(i5).K1 : i57.e0(i5).J1;
        if (b == 3) {
            TLRPC.TL_messages_savedReactionsTags L1 = cq7.w1(this.N).L1(0L, false);
            if (L1 != null) {
                for (int i6 = 0; i6 < L1.tags.size(); i6++) {
                    pl9 d2 = pl9.d(L1.tags.get(i6).reaction);
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                pl9 d3 = pl9.d((TLRPC.Reaction) arrayList5.get(i7));
                if (!hashSet.contains(d3)) {
                    hashSet.add(d3);
                    arrayList.add(d3);
                }
            }
        } else {
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                pl9 d4 = pl9.d((TLRPC.Reaction) arrayList5.get(i8));
                if (!hashSet.contains(d4) && (b == 3 || yuc.h(this.N).p() || d4.g == 0)) {
                    hashSet.add(d4);
                    arrayList.add(d4);
                }
            }
        }
        if (b != 3 || yuc.h(this.N).p()) {
            ArrayList arrayList6 = i57.e0(this.N).I1;
            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                pl9 d5 = pl9.d((TLRPC.Reaction) arrayList6.get(i9));
                if (!hashSet.contains(d5)) {
                    hashSet.add(d5);
                    arrayList.add(d5);
                }
            }
            ArrayList arrayList7 = i57.e0(this.N).n;
            while (i < arrayList7.size()) {
                pl9 c2 = pl9.c((TLRPC.TL_availableReaction) arrayList7.get(i));
                if (!hashSet.contains(c2)) {
                    hashSet.add(c2);
                    arrayList.add(c2);
                }
                i++;
            }
        }
    }

    public void g() {
        int i = 0;
        while (true) {
            ew ewVar = this.b;
            if (i >= ewVar.getChildCount()) {
                return;
            }
            View childAt = ewVar.getChildAt(i);
            if (childAt instanceof zk9) {
                ((zk9) childAt).b.invalidate();
            }
            i++;
        }
    }

    public al9 getDelegate() {
        return this.k0;
    }

    public int getHintTextWidth() {
        return this.W0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.a0.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.F0 / cn.M(42.0f), 2.0f, 0.0f);
    }

    public ea3 getReactionsWindow() {
        return this.B0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.h0;
        if (hashSet.isEmpty()) {
            return "";
        }
        pl9 pl9Var = (pl9) hashSet.iterator().next();
        long j = pl9Var.g;
        String str = null;
        if (j != 0 && (e = rn.e(this.N, j)) != null) {
            str = qh7.W(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = pl9Var.f;
        }
        return TextUtils.isEmpty(str) ? "👍" : str;
    }

    public HashSet<pl9> getSelectedReactions() {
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
            return (cn.M(36.0f) * itemsCount) - cn.M(4.0f);
        }
        return cn.M(16.0f) + bs1.i(itemsCount, 1, cn.M(2.0f), cn.M(36.0f) * itemsCount);
    }

    public List<pl9> getVisibleReactionsList() {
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
        ea3 ea3Var = this.B0;
        if (ea3Var == null) {
            return null;
        }
        return ea3Var.c;
    }

    public final void h() {
        int M = cn.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = d7c.v0(null, d7c.A8, false);
        this.f1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, pl9 pl9Var, boolean z) {
        al9 al9Var = this.k0;
        if (al9Var != null) {
            al9Var.y(view, pl9Var, z, true);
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
        ok9 ok9Var = new ok9(this, (byte) 1);
        ew ewVar = this.b;
        cn.e0(ewVar, ok9Var);
        this.G0.clear();
        ewVar.invalidate();
        xfa xfaVar = this.W;
        if (xfaVar != null) {
            xfaVar.invalidate();
        }
        invalidate();
    }

    public final void l(jo0 jo0Var, mo0 mo0Var) {
        this.d1 = jo0Var;
        this.e1 = mo0Var;
        ho0 c = jo0Var.c(this, null, true);
        c.q(mo0Var);
        k09.s(c, cn.M(24.0f), 8.0f);
        this.a1 = c;
        ho0 c2 = jo0Var.c(this, null, true);
        c2.q(mo0Var);
        k09.s(c2, cn.M(8.0f), 8.0f);
        this.b1 = c2;
        ho0 c3 = jo0Var.c(this, null, true);
        c3.q(mo0Var);
        k09.s(c3, cn.M(4.0f), 8.0f);
        this.c1 = c3;
    }

    public final void m(qh7 qh7Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        TLRPC.ChatFull chatFull2;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.L = qh7Var;
        if (qh7Var == null || (message = qh7Var.k) == null || (tL_messageReactions2 = message.reactions) == null) {
            i = 0;
        } else {
            ArrayList<TLRPC.ReactionCount> arrayList = tL_messageReactions2.results;
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.ReactionCount reactionCount = arrayList.get(i2);
                i2++;
                if (!(reactionCount.reaction instanceof TLRPC.TL_reactionPaid)) {
                    i++;
                }
            }
        }
        byte b = this.Q0;
        this.M = b == 0 && this.L != null && i >= cq7.w1(this.N).Q0(qh7.E0(this.L.k));
        this.E0 = b == 0 && this.L != null && fh2.V(cq7.w1(this.N).O0(Long.valueOf(-qh7.E0(this.L.k))));
        ArrayList arrayList2 = new ArrayList();
        if (qh7Var == null || !qh7Var.w3()) {
            chatFull2 = chatFull;
        } else {
            chatFull2 = cq7.w1(this.N).P0(-qh7Var.d1());
            if (chatFull2 == null) {
                this.O = -qh7Var.d1();
                cq7.w1(this.N).j3(0, -qh7Var.d1(), true);
                setVisibility(4);
                return;
            }
        }
        this.g0 = false;
        if (b == 3) {
            this.I0 = yuc.h(this.N).p();
            e(arrayList2);
        } else if (b == 5) {
            this.I0 = true;
            e(arrayList2);
        } else if (this.M) {
            this.I0 = false;
            if (chatFull2 != null && chatFull2.paid_reactions_available) {
                this.g0 = true;
                pl9 pl9Var = new pl9();
                pl9Var.a = true;
                arrayList2.add(pl9Var);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.L.k.reactions.results;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i3);
                i3++;
                arrayList2.add(pl9.d(reactionCount2.reaction));
            }
        } else if (chatFull2 != null) {
            if (chatFull2.paid_reactions_available) {
                this.g0 = true;
                pl9 pl9Var2 = new pl9();
                pl9Var2.a = true;
                arrayList2.add(pl9Var2);
            }
            TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                TLRPC.Chat O0 = cq7.w1(this.N).O0(Long.valueOf(chatFull2.id));
                if (O0 == null || fh2.V(O0)) {
                    this.I0 = false;
                } else {
                    this.I0 = true;
                }
                e(arrayList2);
            } else if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                ArrayList<TLRPC.Reaction> arrayList4 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    TLRPC.Reaction reaction = arrayList4.get(i4);
                    i4++;
                    TLRPC.Reaction reaction2 = reaction;
                    ArrayList arrayList5 = i57.e0(this.N).n;
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size4) {
                            Object obj = arrayList5.get(i5);
                            i5++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                            if (!(reaction2 instanceof TLRPC.TL_reactionEmoji) || !tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                    arrayList2.add(pl9.d(reaction2));
                                    break;
                                }
                            } else {
                                arrayList2.add(pl9.d(reaction2));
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
                hashSet.add((pl9) arrayList2.get(i6));
            }
            i6++;
        }
        this.J0 = !this.M && ((!this.I0 && arrayList2.size() > 16) || (this.I0 && !yuc.h(this.N).p() && cq7.w1(this.N).S3()));
        if (b == 3 && !yuc.h(this.N).p()) {
            this.J0 = false;
        }
        if (b == 4) {
            this.J0 = true;
        }
        ArrayList arrayList6 = this.a0;
        arrayList6.clear();
        if (n()) {
            int M = (cn.q.x - cn.M(36.0f)) / cn.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i7 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i7 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((pl9) arrayList2.get(i7));
                i7++;
            }
            if (i7 < arrayList2.size()) {
                this.D0.d(-1, (pl9) arrayList2.get(i7));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.K0 = true;
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            if (((pl9) arrayList6.get(i8)).g != 0) {
                this.K0 = false;
            }
        }
        ArrayList arrayList7 = this.c0;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < cn.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        yd3 yd3Var = this.e0;
        bl9 bl9Var = (bl9) yd3Var.e;
        ArrayList arrayList8 = bl9Var.e;
        ArrayList arrayList9 = bl9Var.a0;
        ArrayList arrayList10 = bl9Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i9 = 0; i9 < arrayList9.size(); i9++) {
            pl9 pl9Var3 = (pl9) arrayList9.get(i9);
            arrayList10.add(new sk9(pl9Var3.f == null ? 3 : 0, pl9Var3));
        }
        if (!bl9Var.b0.isEmpty() && !cq7.w1(bl9Var.N).S3()) {
            arrayList10.add(new sk9(1, null));
        }
        if (bl9Var.n()) {
            arrayList10.add(new sk9(2, null));
        }
        if (z) {
            yd3Var.E(arrayList8, arrayList10);
        } else {
            yd3Var.f();
        }
        if (qh7Var == null || (tL_messageReactions = qh7Var.k.reactions) == null || tL_messageReactions.results == null) {
            return;
        }
        for (int i10 = 0; i10 < qh7Var.k.reactions.results.size(); i10++) {
            if (qh7Var.k.reactions.results.get(i10).chosen) {
                this.h0.add(pl9.d(qh7Var.k.reactions.results.get(i10).reaction));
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
        ea3 ea3Var = new ea3(this.Q0, this.x0, this.c0, this.h0, this, this.o0, this.a);
        this.B0 = ea3Var;
        jo0 jo0Var = this.d1;
        boolean z = true;
        if (jo0Var != null) {
            mo0 mo0Var = this.e1;
            oha ohaVar = ea3Var.m.j0;
            ohaVar.y = true;
            ohaVar.setBackground(null);
            ohaVar.updateColors();
            ohaVar.invalidate();
            ho0 c = jo0Var.c(ea3Var.a, null, true);
            c.q(mo0Var);
            k09.s(c, cn.M(12.0f), 8.0f);
            ea3Var.A = c;
        }
        ea3 ea3Var2 = this.B0;
        al9 al9Var = this.k0;
        if (al9Var != null && !al9Var.z()) {
            z = false;
        }
        ea3Var2.m.setLongPressEnabled(z);
        g();
        this.B0.q = new s69(this, (byte) 16);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
        v28.f(this.N).b(this, v28.V);
        if (this.Q0 == 5) {
            v28.f(this.N).b(this, v28.A3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
        v28.f(this.N).n(this, v28.V);
        if (this.Q0 == 5) {
            v28.f(this.N).n(this, v28.A3);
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
        boolean j = xwa.j();
        q02 q02Var = p1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, q02Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, q02Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new kc8(this, (byte) 1));
        duration.start();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.G0.clear();
            int i = 0;
            while (true) {
                ew ewVar = this.b;
                if (i >= ewVar.getChildCount()) {
                    break;
                }
                if (ewVar.getChildAt(i) instanceof zk9) {
                    ((zk9) ewVar.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.Y0 = f;
    }

    public void setChatScrimView(di2 di2Var) {
        this.i1 = di2Var;
    }

    public void setCurrentAccount(int i) {
        this.N = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.A0 = f;
        di2 di2Var = this.i1;
        if (di2Var != null) {
            di2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        ia3 ia3Var = this.z0;
        if (!z) {
            ia3Var.setBackground(null);
            return;
        }
        int M = cn.M(28.0f);
        int i = d7c.c6;
        f8c.R(ia3Var, d7c.g0(M, 0, mr2.p(d7c.v0(null, i, false), 40)), null, f8c.g(i, 40), null);
    }

    public void setDelegate(al9 al9Var) {
        this.k0 = al9Var;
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
            z6c z6cVar = this.o0;
            tj6 tj6Var = new tj6(context, z6cVar);
            this.V0 = tj6Var;
            tj6Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
            this.V0.setClickable(true);
            this.V0.setTextSize(1, 12.0f);
            byte b = this.Q0;
            if (b == 1 || b == 2 || b == 4) {
                f8c.X(this.V0, d7c.A6, z6cVar);
                this.V0.setAlpha(0.5f);
            } else {
                f8c.X(this.V0, d7c.t6, z6cVar);
            }
            this.V0.setGravity(1);
            addView(this.V0, eff.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.V0.setText(charSequence);
        this.j1 = false;
        ((FrameLayout.LayoutParams) this.D0.getLayoutParams()).topMargin = cn.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = cn.M(20.0f);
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

    public void setParentLayout(di2 di2Var) {
        this.N0 = di2Var;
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
            pl9 b2 = pl9.b(str);
            hashSet.add(b2);
            this.i0.add(b2);
        }
        cn.e0(this.b, new ok9(this, b));
    }

    public void setSelectedReaction(pl9 pl9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (pl9Var != null) {
            hashSet.add(pl9Var);
        }
        this.e0.f();
    }

    public void setSelectedReactionAnimated(pl9 pl9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (pl9Var != null) {
            hashSet.add(pl9Var);
        }
        cn.e0(this.b, new ok9(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(pl9 pl9Var) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (pl9Var != null) {
            hashSet.add(pl9Var);
        }
        cn.e0(this.b, new ok9(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<qh7> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.h0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            qh7 qh7Var = arrayList.get(i);
            if (qh7Var != null && (tL_messageReactions = qh7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < qh7Var.k.reactions.results.size(); i2++) {
                    if (qh7Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(pl9.d(qh7Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.e0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<qh7> arrayList) {
        HashSet hashSet = this.h0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        cn.e0(this.b, new ok9(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.h1 != z) {
            this.h1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    ew ewVar = this.b;
                    if (i >= ewVar.getChildCount()) {
                        break;
                    }
                    if (ewVar.getChildAt(i) instanceof zk9) {
                        zk9 zk9Var = (zk9) ewVar.getChildAt(i);
                        boolean z2 = zk9Var.r;
                        yk9 yk9Var = zk9Var.b;
                        if (z2 && (yk9Var.getImageReceiver().x() != null || yk9Var.getImageReceiver().l() != null)) {
                            yk9Var.setVisibility(0);
                            zk9Var.a.setVisibility(4);
                            if (zk9Var.s) {
                                zk9Var.w = true;
                            }
                        }
                        zk9Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(TL_stories.StoryItem storyItem) {
        TLRPC.Reaction reaction;
        HashSet hashSet = this.h0;
        hashSet.clear();
        if (storyItem != null && (reaction = storyItem.sent_reaction) != null) {
            hashSet.add(pl9.d(reaction));
        }
        this.e0.f();
    }

    public void setTop(boolean z) {
        this.P = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        di2 di2Var = this.N0;
        if (di2Var != null) {
            if (!this.O0 || !xwa.j()) {
                f = 1.0f;
            }
            di2Var.setReactionsTransitionProgress(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override // w6c
    public final void updateColors() {
        int u0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.Q0;
                if (b != 2 && b != 4 && paint.getColor() != (u0 = d7c.u0(d7c.A8, this.o0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
                return;
            }
        }
        f19 f19Var = this.y0;
        if (f19Var != null) {
            f19Var.setColor(mr2.f(0.7f, d7c.v0(null, d7c.z8, false), d7c.v0(null, d7c.b5, false)));
        }
        if (getWidth() <= 0 || getHeight() <= 0 || this.f1 == d7c.v0(null, d7c.A8, false)) {
            return;
        }
        h();
    }

    public void j() {
    }
}
