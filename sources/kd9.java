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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class kd9 extends FrameLayout implements ov7, xxb {
    public static final xy1 m1 = new xy1(Float.class, "transitionProgress", (byte) 3);
    public final id9 A0;
    public boolean B0;
    public float C0;
    public final HashSet D0;
    public float E;
    public final HashSet E0;
    public final float F;
    public boolean F0;
    public final float G;
    public boolean G0;
    public int H;
    public boolean H0;
    public bb7 I;
    public final Paint I0;
    public boolean J;
    public final Paint J0;
    public int K;
    public zf2 K0;
    public long L;
    public boolean L0;
    public boolean M;
    public final qo M0;
    public boolean N;
    public final byte N0;
    public boolean O;
    public boolean O0;
    public float P;
    public boolean P0;
    public long Q;
    public Runnable Q0;
    public ValueAnimator R;
    public boolean R0;
    public FrameLayout S;
    public gd6 S0;
    public n7a T;
    public int T0;
    public final ArrayList U;
    public int U0;
    public final ArrayList V;
    public float V0;
    public final ArrayList W;
    public float W0;
    public rm0 X0;
    public rm0 Y0;
    public rm0 Z0;
    public boolean a;
    public final wh2 a0;
    public tm0 a1;
    public final xc9 b;
    public final qb3 b0;
    public xm0 b1;
    public final float c;
    public final RectF c0;
    public int c1;
    public final ArrayList d;
    public boolean d0;
    public boolean d1;
    public final ArrayList e;
    public final HashSet e0;
    public boolean e1;
    public final Paint f;
    public final HashSet f0;
    public zf2 f1;
    public final int[] g0;
    public boolean g1;
    public final Paint h;
    public jd9 h0;
    public boolean h1;
    public final Rect i0;
    public boolean i1;
    public final Drawable j0;
    public Paint j1;
    public final boolean k0;
    public Matrix k1;
    public final ayb l0;
    public LinearGradient l1;
    public yd9 m0;
    public final Paint n;
    public int n0;
    public float o0;
    public float p0;
    public float q0;
    public float r;
    public float r0;
    public float s;
    public boolean s0;
    public long t0;
    public e u0;
    public xt8 v0;
    public float w;
    public d83 w0;
    public final RectF x;
    public float x0;
    private Path y;
    public z73 y0;
    public ValueAnimator z0;

    /* JADX WARN: Multi-variable type inference failed */
    public kd9(int i, int i2, ayb aybVar, Context context, e eVar) {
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
        this.E = bm.M(72.0f);
        float M = bm.M(8.0f);
        this.F = M;
        this.G = M / 2.0f;
        this.H = bm.M(36.0f);
        this.U = new ArrayList(20);
        this.V = new ArrayList(10);
        this.W = new ArrayList(20);
        this.c0 = new RectF();
        this.d0 = false;
        this.e0 = new HashSet();
        this.f0 = new HashSet();
        byte b3 = 2;
        this.g0 = new int[2];
        Rect rect = new Rect();
        this.i0 = rect;
        this.D0 = new HashSet();
        this.E0 = new HashSet();
        Paint paint2 = new Paint(1);
        this.I0 = paint2;
        Paint paint3 = new Paint(1);
        this.J0 = paint3;
        this.M0 = new qo((int[]) null);
        this.P0 = true;
        this.h1 = false;
        this.N0 = i;
        this.c = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        paint2.setColor(eyb.u0(eyb.c6, aybVar));
        paint3.setColor(eyb.u0(eyb.sk, aybVar));
        this.l0 = aybVar;
        this.K = i2;
        this.u0 = eVar;
        id9 id9Var = new id9(this, context);
        this.A0 = id9Var;
        id9Var.setVisibility(8);
        id9Var.P = false;
        id9Var.c.setVisibility(8);
        addView(id9Var);
        this.k0 = hoa.c() && hoa.o() != 0;
        Drawable mutate = context.getDrawable(R.drawable.reactions_bubble_shadow).mutate();
        this.j0 = mutate;
        int M2 = bm.M(7.0f);
        rect.bottom = M2;
        rect.right = M2;
        rect.top = M2;
        rect.left = M2;
        gzb.x(this, mutate, eyb.Ee, null, PorterDuff.Mode.MULTIPLY);
        xc9 xc9Var = new xc9(b, context, this);
        this.b = xc9Var;
        xc9Var.setClipChildren(false);
        xc9Var.setClipToPadding(false);
        wh2 wh2Var = new wh2((ViewGroup) this, (byte) 4);
        this.a0 = wh2Var;
        xc9Var.i(new yc9(this, b));
        xc9Var.setLayoutManager(wh2Var);
        xc9Var.setOverScrollMode(2);
        qb3 qb3Var = new qb3(this, b3);
        this.b0 = qb3Var;
        xc9Var.setAdapter(qb3Var);
        xc9Var.k(new ed9(this));
        xc9Var.k(new ap7(this, (byte) 11));
        xc9Var.i(new yc9(this, b2));
        xc9Var.setOnItemClickListener(new hc9(this, b2));
        xc9Var.setOnItemLongClickListener(new wc3(this, i));
        addView(xc9Var, j3f.c(-1.0f, -1));
        setClipChildren(false);
        setClipToPadding(false);
        h();
        int paddingTop = (xc9Var.getLayoutParams().height - xc9Var.getPaddingTop()) - xc9Var.getPaddingBottom();
        id9Var.getLayoutParams().width = paddingTop - bm.M(12.0f);
        id9Var.getLayoutParams().height = paddingTop;
        if (i == 2 || i == 4) {
            paint.setColor(hp2.f(0.13f, -16777216, -1));
        } else {
            paint.setColor(eyb.u0(eyb.A8, aybVar));
        }
        qy6.d0(i2).m1();
    }

    public static HashSet f(ArrayList arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        LongSparseArray longSparseArray = new LongSparseArray();
        HashSet hashSet = new HashSet();
        boolean z = true;
        int i = 0;
        while (i < arrayList.size()) {
            bb7 bb7Var = (bb7) arrayList.get(i);
            hashSet.clear();
            if (bb7Var != null && (tL_messageReactions = bb7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < bb7Var.k.reactions.results.size(); i2++) {
                    if (bb7Var.k.reactions.results.get(i2).chosen) {
                        yd9 d = yd9.d(bb7Var.k.reactions.results.get(i2).reaction);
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
                hashSet2.add((yd9) longSparseArray.valueAt(i4));
            }
        }
        return hashSet2;
    }

    public final void a(boolean z) {
        z73 z73Var = this.y0;
        if (z73Var != null) {
            if (!z73Var.r || !z) {
                z73Var.r = true;
                if (z) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    byte b = 0;
                    ofFloat.addUpdateListener(new u73(z73Var, b));
                    ofFloat.addListener(new x73(z73Var, b));
                    ofFloat.setDuration(150L);
                    ofFloat.start();
                } else {
                    z73Var.f();
                }
            }
            this.y0 = null;
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A8));
        hashSet.add(Integer.valueOf(eyb.z8));
        hashSet.add(Integer.valueOf(eyb.b5));
    }

    public final void b() {
        z73 z73Var = this.y0;
        if (z73Var != null) {
            z73Var.d();
        }
    }

    public final void c(float f, float f2, float f3, int i, Canvas canvas) {
        f73 f73Var;
        RectF rectF;
        Canvas canvas2;
        float f4;
        if (this.N0 == 1) {
            return;
        }
        canvas.save();
        boolean z = this.M;
        RectF rectF2 = this.x;
        if (z) {
            float measuredWidth = getMeasuredWidth();
            float f5 = rectF2.top;
            float measuredHeight = getMeasuredHeight();
            f73Var = f73.f;
            canvas.clipRect(0.0f, 0.0f, measuredWidth, (bm.U1(f5, measuredHeight, f73Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) + 1.0f);
        } else {
            float f6 = rectF2.bottom;
            f73Var = f73.f;
            canvas.clipRect(0.0f, (bm.U1(f6, 0.0f, f73Var.getInterpolation(this.P)) - ((int) Math.ceil((1.0f - this.w) * (rectF2.height() / 2.0f)))) - 1.0f, getMeasuredWidth(), bm.U1(bm.M(8.0f) + getMeasuredHeight(), getPaddingTop() - d(), f73Var.getInterpolation(this.P)));
        }
        float width = ((ii6.a0 || this.N) ? this.H : getWidth() - this.H) + this.V0;
        float paddingTop = this.M ? getPaddingTop() - d() : (getHeight() - getPaddingBottom()) + d();
        int M = bm.M(3.0f);
        Drawable drawable = this.j0;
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
        boolean y = this.h0.y();
        float f13 = paddingTop;
        RectF rectF3 = this.c0;
        if (y) {
            rectF3.set(f7, f10, f11, f12);
            this.h0.t(canvas, rectF3, f, getX(), getY(), i, false);
            rectF = rectF3;
            f4 = f;
            canvas2 = canvas;
        } else {
            rectF = rectF3;
            canvas2 = canvas;
            f4 = f;
            if (this.Y0 != null) {
                RectF rectF4 = bm.P;
                rectF4.set(f7, f10, f11, f12);
                Rect rect = bm.Q;
                rectF4.round(rect);
                rect.inset(-bm.M(8.0f), -bm.M(8.0f));
                this.Y0.setBounds(rect);
                this.Y0.setAlpha(paint.getAlpha());
                this.Y0.draw(canvas2);
            } else {
                canvas2.drawCircle(width, f13, f4, paint);
            }
        }
        boolean z2 = ii6.a0;
        float f14 = this.F;
        float width2 = this.V0 + this.W0 + ((z2 || this.N) ? this.H - f14 : (getWidth() - this.H) + f14);
        boolean z3 = this.M;
        float f15 = this.G;
        float U1 = bm.U1(z3 ? (getPaddingTop() - d()) - bm.M(16.0f) : ((getHeight() - f15) - f8) + d(), (f15 + f8) - d(), f73Var.getInterpolation(this.P));
        float f16 = (-bm.M(1.0f)) * f2;
        drawable.setBounds((int) ((width2 - f4) - f16), (int) ((U1 - f4) - f16), (int) (width2 + f4 + f16), (int) (f4 + U1 + f16));
        drawable.draw(canvas2);
        if (this.h0.y()) {
            rectF.set(width2 - f3, U1 - f3, width2 + f3, U1 + f3);
            Canvas canvas3 = canvas2;
            this.h0.t(canvas3, rectF, f3, getX(), getY(), i, false);
            canvas2 = canvas3;
        } else if (this.Z0 != null) {
            RectF rectF5 = bm.P;
            rectF5.set(width2 - f3, U1 - f3, width2 + f3, U1 + f3);
            Rect rect2 = bm.Q;
            rectF5.round(rect2);
            rect2.inset(-bm.M(8.0f), -bm.M(8.0f));
            this.Z0.setBounds(rect2);
            this.Z0.setAlpha(paint.getAlpha());
            this.Z0.draw(canvas2);
        } else {
            canvas2.drawCircle(width2, U1, f3, paint);
        }
        canvas2.restore();
        drawable.setAlpha(sv7.d4);
        paint.setAlpha(sv7.d4);
    }

    public final float d() {
        return (int) (getPullingLeftProgress() * bm.M(6.0f));
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id != this.L || getVisibility() == 0 || (chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) {
                return;
            }
            m(this.I, null, true);
            setVisibility(0);
            p(false);
            return;
        }
        if (i != sv7.n4) {
            if (i == sv7.x3) {
                m(this.I, null, true);
            }
        } else if (this.N0 == 4) {
            invalidate();
            xc9 xc9Var = this.b;
            xc9Var.invalidate();
            xc9Var.m1();
            for (int i3 = 0; i3 < xc9Var.getChildCount(); i3++) {
                View childAt = xc9Var.getChildAt(i3);
                if (childAt instanceof id9) {
                    id9 id9Var = (id9) childAt;
                    id9Var.a.invalidate();
                    id9Var.b.invalidate();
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
        int T;
        float f9;
        float f10;
        float x;
        float scaleX;
        float f11;
        float f12;
        qm qmVar;
        hm hmVar;
        int i5;
        jd9 jd9Var;
        Canvas canvas2 = canvas;
        long min = Math.min(16L, System.currentTimeMillis() - this.Q);
        this.Q = System.currentTimeMillis();
        boolean z = this.O;
        float f13 = this.P;
        if (z) {
            if (f13 != 1.0f) {
                this.P = e37.w(min, 220.0f, f13, 1.0f);
                invalidate();
            }
        } else if (f13 != 0.0f) {
            this.P = ds1.w(min, 220.0f, f13, 0.0f);
            invalidate();
        }
        gd6 gd6Var = this.S0;
        if (gd6Var != null) {
            gd6Var.setTranslationY(-d());
        }
        float max2 = (Math.max(0.25f, Math.min(this.w, 1.0f)) - 0.25f) / 0.75f;
        float f14 = this.F * max2;
        float f15 = this.G * max2;
        HashSet hashSet = this.E0;
        hashSet.clear();
        HashSet hashSet2 = this.D0;
        hashSet.addAll(hashSet2);
        hashSet2.clear();
        if (this.d1) {
            invalidate();
        }
        yd9 yd9Var = this.m0;
        byte b2 = this.N0;
        if (yd9Var != null && b2 != 5 && ((jd9Var = this.h0) == null || jd9Var.n())) {
            float f16 = this.o0;
            if (f16 != 1.0f) {
                float longPressTimeout = (16.0f / (this.m0.a ? ViewConfiguration.getLongPressTimeout() : 1500.0f)) + f16;
                this.o0 = longPressTimeout;
                if (longPressTimeout >= 1.0f) {
                    this.o0 = 1.0f;
                }
                invalidate();
            }
        }
        yd9 yd9Var2 = this.m0;
        if (yd9Var2 == null || !yd9Var2.a) {
            float f17 = this.o0;
            this.q0 = (f17 * 2.0f) + 1.0f;
            this.r0 = 1.0f - (f17 * 0.15f);
        } else {
            this.q0 = 1.0f;
            this.r0 = 1.0f;
        }
        int save = canvas2.save();
        if (ii6.a0 || this.N) {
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
        if (ii6.a0 || this.N) {
            max = Math.max(0.25f, this.w);
            f2 = 0.0f;
        } else {
            f2 = 1.0f - Math.max(0.25f, this.w);
            max = 1.0f;
        }
        float pullingLeftProgress = getPullingLeftProgress();
        float d = d();
        zf2 zf2Var = this.f1;
        if (zf2Var != null) {
            zf2Var.setExpandSize(d);
        }
        float width2 = (getWidth() - getPaddingRight()) * Math.min(1.0f, f2);
        float topOffset = getTopOffset();
        float paddingTop = getPaddingTop();
        xc9 xc9Var = this.b;
        float f20 = f2;
        float f21 = max;
        RectF rectF4 = this.x;
        rectF4.set(getPaddingLeft() + width2, (((1.0f - this.r0) * xc9Var.getMeasuredHeight()) + paddingTop) - d, (getWidth() - getPaddingRight()) * max, (getHeight() - getPaddingBottom()) + d);
        this.E = o40.c(d, 2.0f, rectF4.height() - topOffset, 2.0f);
        if (b2 != 1) {
            f3 = 255.0f;
            int i6 = (int) (Utilities.i(1.0f - (this.x0 / 0.05f), 1.0f, 0.0f) * 255.0f);
            Drawable drawable = this.j0;
            drawable.setAlpha(i6);
            float paddingLeft = getPaddingLeft();
            int width3 = getWidth() - getPaddingRight();
            Rect rect = this.i0;
            int i7 = (int) d;
            drawable.setBounds((int) ((((width3 + rect.right) * f20) + paddingLeft) - rect.left), (getPaddingTop() - rect.top) - i7, (int) (((getWidth() - getPaddingRight()) + rect.right) * f21), (getHeight() - getPaddingBottom()) + rect.bottom + i7);
            if (this.X0 == null) {
                drawable.draw(canvas2);
            }
        } else {
            f3 = 255.0f;
        }
        canvas2.restoreToCount(save);
        if (this.e1) {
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
            if (b2 == 1 || this.h0.y()) {
                i5 = save2;
                b = b2;
                rectF = rectF4;
                f4 = f18;
                i = 1;
                this.h0.t(canvas, rectF, this.E, getX(), getY(), sv7.d4, false);
                canvas2 = canvas;
            } else {
                rm0 rm0Var = this.X0;
                Paint paint = this.f;
                if (rm0Var != null) {
                    Rect rect2 = bm.Q;
                    rectF4.round(rect2);
                    rect2.inset(-bm.M(8.0f), -bm.M(8.0f));
                    this.X0.setBounds(rect2);
                    this.X0.setAlpha(paint.getAlpha());
                    this.X0.draw(canvas2);
                } else {
                    float f23 = this.E;
                    canvas2.drawRoundRect(rectF4, f23, f23, paint);
                }
                i5 = save2;
                b = b2;
                f4 = f18;
                rectF = rectF4;
                i = 1;
            }
            if (this.d0) {
                Iterator it = this.e0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        float f24 = this.E;
                        float l = Utilities.l(1.0f - getPullingLeftProgress());
                        if (this.j1 == null) {
                            this.j1 = new Paint(i);
                        }
                        if (this.k1 == null) {
                            this.k1 = new Matrix();
                        }
                        if (this.l1 == null) {
                            int u0 = eyb.u0(eyb.sk, this.l0);
                            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, bm.M(64.0f), 0.0f, new int[]{u0, eyb.p1(0.0f, u0)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                            this.l1 = linearGradient;
                            this.j1.setShader(linearGradient);
                        }
                        this.k1.reset();
                        this.k1.postTranslate(rectF.left, rectF.top);
                        this.l1.setLocalMatrix(this.k1);
                        this.j1.setAlpha((int) (l * f3));
                        canvas2.drawRoundRect(rectF, f24, f24, this.j1);
                    } else if (((yd9) it.next()).a) {
                        break;
                    }
                }
            }
            canvas2.restoreToCount(i5);
        }
        this.y.rewind();
        Path path = this.y;
        float f25 = this.E;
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
                while (i8 < xc9Var.getChildCount()) {
                    View childAt = xc9Var.getChildAt(i8);
                    boolean z2 = i;
                    if (this.w != 1.0f && hoa.j()) {
                        i10 = (int) (Math.abs((((childAt.getMeasuredWidth() / f5) + childAt.getLeft()) / xc9Var.getMeasuredWidth()) - 0.8f) * 200.0f);
                    }
                    RectF rectF5 = rectF;
                    if (childAt instanceof id9) {
                        id9 id9Var = (id9) xc9Var.getChildAt(i8);
                        if (this.C0 != 0.0f) {
                            i4 = i8;
                            f10 = bm.M(46.0f) * Utilities.i(id9Var.getLeft() / (getMeasuredWidth() - bm.M(34.0f)), 1.0f, 0.0f) * getPullingLeftProgress();
                        } else {
                            i4 = i8;
                            f10 = 0.0f;
                        }
                        yd9 yd9Var3 = id9Var.e;
                        hd9 hd9Var = id9Var.a;
                        float f27 = f10;
                        hd9 hd9Var2 = id9Var.b;
                        hd9 hd9Var3 = id9Var.c;
                        f7 = f15;
                        if (yd9Var3.equals(this.m0)) {
                            hd9 hd9Var4 = hd9Var2.getVisibility() == 0 ? hd9Var2 : hd9Var;
                            id9Var.setPivotX(id9Var.getMeasuredWidth() >> 1);
                            id9Var.setPivotY(hd9Var4.getY() + hd9Var4.getMeasuredHeight());
                            id9Var.setScaleX(this.q0);
                            id9Var.setScaleY(this.q0);
                            if (!this.s0) {
                                if (this.R == null) {
                                    hd9Var3.setVisibility(0);
                                    hd9Var3.setAlpha(1.0f);
                                    if (hd9Var3.getImageReceiver().B() || ((qmVar = hd9Var3.e) != null && (hmVar = qmVar.k) != null && hmVar.B())) {
                                        hd9Var4.setAlpha(0.0f);
                                    }
                                    f12 = 1.0f;
                                } else {
                                    f12 = 1.0f;
                                    hd9Var3.setAlpha(1.0f - this.p0);
                                    hd9Var4.setAlpha(this.p0);
                                }
                                if (this.o0 == f12) {
                                    this.s0 = z2;
                                    if (System.currentTimeMillis() - this.t0 > 300) {
                                        this.t0 = System.currentTimeMillis();
                                        i3 = save3;
                                        this.h0.m(id9Var, id9Var.e, true, false);
                                        canvas2.save();
                                        x = id9Var.getX() + xc9Var.getX();
                                        scaleX = ((id9Var.getScaleX() * id9Var.getMeasuredWidth()) - id9Var.getMeasuredWidth()) / f5;
                                        f11 = x - scaleX;
                                        if (f11 >= 0.0f && id9Var.getTranslationX() >= 0.0f) {
                                            id9Var.setTranslationX((-f11) - f27);
                                        } else if (id9Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth() || id9Var.getTranslationX() > 0.0f) {
                                            id9Var.setTranslationX(0.0f - f27);
                                        } else {
                                            id9Var.setTranslationX((((getMeasuredWidth() - x) - id9Var.getMeasuredWidth()) - scaleX) - f27);
                                        }
                                        canvas2.translate(id9Var.getX() + xc9Var.getX(), id9Var.getY() + xc9Var.getY());
                                        canvas2.scale(id9Var.getScaleX(), id9Var.getScaleY(), id9Var.getPivotX(), id9Var.getPivotY());
                                        id9Var.draw(canvas2);
                                        canvas2.restore();
                                    }
                                }
                            }
                            i3 = save3;
                            canvas2.save();
                            x = id9Var.getX() + xc9Var.getX();
                            scaleX = ((id9Var.getScaleX() * id9Var.getMeasuredWidth()) - id9Var.getMeasuredWidth()) / f5;
                            f11 = x - scaleX;
                            if (f11 >= 0.0f) {
                            }
                            if (id9Var.getMeasuredWidth() + x + scaleX > getMeasuredWidth()) {
                            }
                            id9Var.setTranslationX(0.0f - f27);
                            canvas2.translate(id9Var.getX() + xc9Var.getX(), id9Var.getY() + xc9Var.getY());
                            canvas2.scale(id9Var.getScaleX(), id9Var.getScaleY(), id9Var.getPivotX(), id9Var.getPivotY());
                            id9Var.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i3 = save3;
                            int T2 = RecyclerView.T(id9Var);
                            float measuredWidth = (((this.q0 - 1.0f) * id9Var.getMeasuredWidth()) / 3.0f) - ((Math.abs(this.n0 - T2) - 1) * ((1.0f - this.r0) * id9Var.getMeasuredWidth()));
                            if (T2 < this.n0) {
                                id9Var.setPivotX(0.0f);
                                id9Var.setTranslationX(-measuredWidth);
                            } else {
                                id9Var.setPivotX(id9Var.getMeasuredWidth() - f27);
                                id9Var.setTranslationX(measuredWidth - f27);
                            }
                            id9Var.setPivotY(hd9Var.getY() + hd9Var.getMeasuredHeight());
                            id9Var.setScaleX(this.r0);
                            id9Var.setScaleY(this.r0);
                            hd9Var3.setVisibility(4);
                            hd9Var.setAlpha(1.0f);
                        }
                        if (childAt.getLeft() > i9) {
                            i9 = childAt.getLeft();
                        }
                        if (!this.O0 && (!id9Var.r || hd9Var.getImageReceiver().y() != null)) {
                            if ((id9Var.getMeasuredWidth() / f5) + id9Var.getX() > 0.0f && (id9Var.getMeasuredWidth() / f5) + id9Var.getX() < xc9Var.getWidth()) {
                                if (!hashSet.contains(id9Var)) {
                                    id9Var.b(i10);
                                    i10 += 30;
                                }
                                hashSet2.add(id9Var);
                            } else if (!id9Var.n) {
                                id9Var.c();
                            }
                        }
                    } else {
                        i3 = save3;
                        i4 = i8;
                        f7 = f15;
                        if (childAt == this.S) {
                            if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= 0.0f || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= xc9Var.getWidth()) {
                                xt8 xt8Var = this.v0;
                                f8 = 0.0f;
                                xt8Var.setScaleX(0.0f);
                                xt8Var.setScaleY(0.0f);
                                if (childAt == this.T) {
                                    if ((childAt.getMeasuredWidth() / f5) + childAt.getX() <= f8 || (childAt.getMeasuredWidth() / f5) + childAt.getX() >= xc9Var.getWidth()) {
                                        d83 d83Var = this.w0;
                                        d83Var.setScaleX(0.0f);
                                        d83Var.setScaleY(0.0f);
                                        ((kd9) d83Var.c).T.invalidate();
                                        ValueAnimator valueAnimator = (ValueAnimator) d83Var.b;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                    } else {
                                        if (!hashSet.contains(childAt)) {
                                            if (this.w != 1.0f) {
                                                d83 d83Var2 = this.w0;
                                                d83Var2.setScaleX(0.0f);
                                                d83Var2.setScaleY(0.0f);
                                                ((kd9) d83Var2.c).T.invalidate();
                                                ValueAnimator valueAnimator2 = (ValueAnimator) d83Var2.b;
                                                if (valueAnimator2 != null) {
                                                    valueAnimator2.cancel();
                                                }
                                            }
                                            d83 d83Var3 = this.w0;
                                            boolean z3 = ze6.e(8200) || hoa.o() >= 1;
                                            d83Var3.invalidate();
                                            ValueAnimator valueAnimator3 = (ValueAnimator) d83Var3.b;
                                            if (valueAnimator3 != null) {
                                                valueAnimator3.removeAllListeners();
                                                ((ValueAnimator) d83Var3.b).cancel();
                                            }
                                            if (z3) {
                                                ValueAnimator ofFloat = ValueAnimator.ofFloat(d83Var3.getScaleX(), 1.0f);
                                                d83Var3.b = ofFloat;
                                                ofFloat.setInterpolator(bm.H);
                                                ((ValueAnimator) d83Var3.b).addUpdateListener(new f29(d83Var3, (byte) 9));
                                                ((ValueAnimator) d83Var3.b).setStartDelay((long) (i10 * ((kd9) d83Var3.c).c));
                                                ((ValueAnimator) d83Var3.b).setDuration(300L);
                                                ((ValueAnimator) d83Var3.b).start();
                                            } else {
                                                d83Var3.setScaleX(1.0f);
                                                d83Var3.setScaleY(1.0f);
                                            }
                                            i10 += 30;
                                        }
                                        hashSet2.add(childAt);
                                    }
                                }
                                T = RecyclerView.T(childAt);
                                float measuredWidth2 = (((this.q0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.r0) * childAt.getMeasuredWidth()) * (Math.abs(this.n0 - T) - 1));
                                if (T >= this.n0) {
                                    childAt.setPivotX(0.0f);
                                    childAt.setTranslationX(-measuredWidth2);
                                } else {
                                    childAt.setPivotX(childAt.getMeasuredWidth());
                                    childAt.setTranslationX(measuredWidth2);
                                }
                                childAt.setScaleX(this.r0);
                                childAt.setScaleY(this.r0);
                            } else {
                                if (!hashSet.contains(childAt)) {
                                    if (this.w != 1.0f) {
                                        xt8 xt8Var2 = this.v0;
                                        f9 = 0.0f;
                                        xt8Var2.setScaleX(0.0f);
                                        xt8Var2.setScaleY(0.0f);
                                    } else {
                                        f9 = 0.0f;
                                    }
                                    xt8 xt8Var3 = this.v0;
                                    tf1 tf1Var = xt8Var3.K;
                                    if (tf1Var != null) {
                                        tf1Var.g = f9;
                                        tf1Var.j = false;
                                    }
                                    xt8Var3.invalidate();
                                    xt8Var3.animate().scaleX(1.1f).scaleY(1.1f).setStartDelay(i10).setInterpolator(bm.H).setDuration(300L);
                                    i10 += 30;
                                }
                                hashSet2.add(childAt);
                            }
                        }
                        f8 = 0.0f;
                        if (childAt == this.T) {
                        }
                        T = RecyclerView.T(childAt);
                        float measuredWidth22 = (((this.q0 - 1.0f) * childAt.getMeasuredWidth()) / 3.0f) - (((1.0f - this.r0) * childAt.getMeasuredWidth()) * (Math.abs(this.n0 - T) - 1));
                        if (T >= this.n0) {
                        }
                        childAt.setScaleX(this.r0);
                        childAt.setScaleY(this.r0);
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
                id9 id9Var2 = this.A0;
                if (pullingLeftProgress > 0.0f) {
                    float pullingLeftProgress2 = getPullingLeftProgress();
                    int measuredWidth3 = id9Var2.getMeasuredWidth() - bm.M(f5);
                    float f28 = i9 + measuredWidth3;
                    float i11 = Utilities.i(f28 / (getMeasuredWidth() - id9Var2.getMeasuredWidth()), 1.0f, 0.0f) * pullingLeftProgress2 * measuredWidth3;
                    if (id9Var2.getTag() == null) {
                        id9Var2.setTag(Float.valueOf(1.0f));
                        id9Var2.c();
                        id9Var2.b(0);
                    }
                    float i12 = Utilities.i(pullingLeftProgress2, 1.0f, 0.0f);
                    id9Var2.setScaleX(i12);
                    id9Var2.setScaleY(i12);
                    i = 1;
                    id9Var2.setTranslationX(((xc9Var.getX() + f28) - i11) + (-((b3 == 1 || b3 == 2) ? bm.M(8.0f) : bm.M(20.0f))));
                    if (id9Var2.getVisibility() != 0) {
                        id9Var2.setVisibility(0);
                    }
                } else {
                    i = 1;
                    if (id9Var2.getVisibility() != 8 && this.P0) {
                        id9Var2.setVisibility(8);
                    }
                    if (id9Var2.getTag() != null) {
                        id9Var2.setTag(null);
                    }
                }
                if (!this.e1 && this.y0 != null) {
                    int y = (int) jo4.y(1.0f, this.x0, Utilities.i(1.0f - (this.x0 / 0.2f), 1.0f, 0.0f), f3);
                    canvas2.save();
                    c(f14, max2, f6, y, canvas2);
                    canvas2.restore();
                    return;
                }
                float f29 = f6;
                n = n();
                if (!n) {
                    canvas2.clipPath(this.y);
                }
                canvas2.translate((1.0f - this.w) * getWidth() * ((!ii6.a0 || this.N) ? -1 : i), 0.0f);
                xc9Var.setTranslationX(-width2);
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
                c(f14, max2, f29, sv7.d4, canvas2);
                invalidate();
            }
        }
        i2 = save3;
        rectF2 = rectF;
        f6 = f15;
        if (!this.e1) {
        }
        float f292 = f6;
        n = n();
        if (!n) {
        }
        canvas2.translate((1.0f - this.w) * getWidth() * ((!ii6.a0 || this.N) ? -1 : i), 0.0f);
        xc9Var.setTranslationX(-width2);
        super.dispatchDraw(canvas);
        if (!n) {
        }
        canvas2.restoreToCount(i2);
        c(f14, max2, f292, sv7.d4, canvas2);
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
        byte b = this.N0;
        if (b == 4) {
            Iterator it = this.e0.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                yd9 yd9Var = (yd9) it.next();
                if (!hashSet.contains(yd9Var)) {
                    hashSet.add(yd9Var);
                    arrayList.add(yd9Var);
                    i2++;
                    if (i2 >= 8) {
                        return;
                    }
                }
            }
            ArrayList arrayList2 = qy6.d0(this.K).n;
            while (i < arrayList2.size()) {
                yd9 c = yd9.c((TLRPC.TL_availableReaction) arrayList2.get(i));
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
        if (!this.F0 || b == 4) {
            int i3 = this.K;
            if (b != 3) {
                ArrayList arrayList3 = qy6.d0(i3).n;
                while (i < arrayList3.size()) {
                    arrayList.add(yd9.c((TLRPC.TL_availableReaction) arrayList3.get(i)));
                    i++;
                }
                return;
            }
            ArrayList arrayList4 = qy6.d0(i3).H1;
            int i4 = 0;
            while (i < arrayList4.size()) {
                yd9 d = yd9.d((TLRPC.Reaction) arrayList4.get(i));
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
        int i5 = this.K;
        if (b == 5) {
            TLRPC.messages_AvailableEffects E0 = mj7.s1(i5).E0();
            if (E0 != null) {
                while (i < E0.effects.size()) {
                    yd9 e = yd9.e(E0.effects.get(i));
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
        ArrayList arrayList5 = b == 3 ? qy6.d0(i5).H1 : qy6.d0(i5).G1;
        if (b == 3) {
            TLRPC.TL_messages_savedReactionsTags H1 = mj7.s1(this.K).H1(0L, false);
            if (H1 != null) {
                for (int i6 = 0; i6 < H1.tags.size(); i6++) {
                    yd9 d2 = yd9.d(H1.tags.get(i6).reaction);
                    if (!hashSet.contains(d2)) {
                        hashSet.add(d2);
                        arrayList.add(d2);
                    }
                }
            }
            for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                yd9 d3 = yd9.d((TLRPC.Reaction) arrayList5.get(i7));
                if (!hashSet.contains(d3)) {
                    hashSet.add(d3);
                    arrayList.add(d3);
                }
            }
        } else {
            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                yd9 d4 = yd9.d((TLRPC.Reaction) arrayList5.get(i8));
                if (!hashSet.contains(d4) && (b == 3 || glc.h(this.K).p() || d4.g == 0)) {
                    hashSet.add(d4);
                    arrayList.add(d4);
                }
            }
        }
        if (b != 3 || glc.h(this.K).p()) {
            ArrayList arrayList6 = qy6.d0(this.K).F1;
            for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                yd9 d5 = yd9.d((TLRPC.Reaction) arrayList6.get(i9));
                if (!hashSet.contains(d5)) {
                    hashSet.add(d5);
                    arrayList.add(d5);
                }
            }
            ArrayList arrayList7 = qy6.d0(this.K).n;
            while (i < arrayList7.size()) {
                yd9 c2 = yd9.c((TLRPC.TL_availableReaction) arrayList7.get(i));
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
            xc9 xc9Var = this.b;
            if (i >= xc9Var.getChildCount()) {
                return;
            }
            View childAt = xc9Var.getChildAt(i);
            if (childAt instanceof id9) {
                ((id9) childAt).b.invalidate();
            }
            i++;
        }
    }

    public jd9 getDelegate() {
        return this.h0;
    }

    public int getHintTextWidth() {
        return this.T0;
    }

    public int getItemsCount() {
        return (n() ? 1 : 0) + this.U.size() + 1;
    }

    public float getPullingLeftProgress() {
        return Utilities.i(this.C0 / bm.M(42.0f), 2.0f, 0.0f);
    }

    public z73 getReactionsWindow() {
        return this.y0;
    }

    public String getSelectedEmoji() {
        TLRPC.Document e;
        HashSet hashSet = this.e0;
        if (hashSet.isEmpty()) {
            return "";
        }
        yd9 yd9Var = (yd9) hashSet.iterator().next();
        long j = yd9Var.g;
        String str = null;
        if (j != 0 && (e = qm.e(this.K, j)) != null) {
            str = bb7.V(e, null, null);
        }
        if (TextUtils.isEmpty(str)) {
            str = yd9Var.f;
        }
        return TextUtils.isEmpty(str) ? "👍" : str;
    }

    public HashSet<yd9> getSelectedReactions() {
        return this.e0;
    }

    public float getTopOffset() {
        if (this.R0) {
            return ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin;
        }
        return 0.0f;
    }

    public int getTotalWidth() {
        int itemsCount = getItemsCount();
        if (n()) {
            return (bm.M(36.0f) * itemsCount) - bm.M(4.0f);
        }
        return bm.M(16.0f) + ds1.l(itemsCount, 1, bm.M(2.0f), bm.M(36.0f) * itemsCount);
    }

    public List<yd9> getVisibleReactionsList() {
        return this.U;
    }

    public int getWindowType() {
        byte b = this.N0;
        if (b == 4) {
            return 13;
        }
        if (b == 3) {
            return 11;
        }
        if (b == 5) {
            return 14;
        }
        return this.G0 ? 8 : 1;
    }

    public View getWindowView() {
        z73 z73Var = this.y0;
        if (z73Var == null) {
            return null;
        }
        return z73Var.c;
    }

    public final void h() {
        int M = bm.M(24.0f);
        float height = getHeight() / 2.0f;
        int v0 = eyb.v0(null, eyb.A8, false);
        this.c1 = v0;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.h.setShader(new LinearGradient(0.0f, height, M, height, v0, 0, tileMode));
        this.n.setShader(new LinearGradient(getWidth(), height, getWidth() - M, height, v0, 0, tileMode));
        invalidate();
    }

    public final void i(View view, yd9 yd9Var, boolean z) {
        jd9 jd9Var = this.h0;
        if (jd9Var != null) {
            jd9Var.m(view, yd9Var, z, true);
        }
        if (this.N0 == 5) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    public final void k() {
        this.P0 = true;
        this.n0 = 0;
        this.o0 = 0.0f;
        this.C0 = 0.0f;
        this.m0 = null;
        this.s0 = false;
        wc9 wc9Var = new wc9(this, (byte) 1);
        xc9 xc9Var = this.b;
        bm.e0(xc9Var, wc9Var);
        this.D0.clear();
        xc9Var.invalidate();
        n7a n7aVar = this.T;
        if (n7aVar != null) {
            n7aVar.invalidate();
        }
        invalidate();
    }

    public final void l(tm0 tm0Var, xm0 xm0Var) {
        this.a1 = tm0Var;
        this.b1 = xm0Var;
        rm0 c = tm0Var.c(this, null, true);
        c.q(xm0Var);
        dt8.s(c, bm.M(24.0f), 8.0f);
        this.X0 = c;
        rm0 c2 = tm0Var.c(this, null, true);
        c2.q(xm0Var);
        dt8.s(c2, bm.M(8.0f), 8.0f);
        this.Y0 = c2;
        rm0 c3 = tm0Var.c(this, null, true);
        c3.q(xm0Var);
        dt8.s(c3, bm.M(4.0f), 8.0f);
        this.Z0 = c3;
    }

    public final void m(bb7 bb7Var, TLRPC.ChatFull chatFull, boolean z) {
        int i;
        TLRPC.ChatFull chatFull2;
        TLRPC.TL_messageReactions tL_messageReactions;
        TLRPC.Message message;
        TLRPC.TL_messageReactions tL_messageReactions2;
        this.I = bb7Var;
        if (bb7Var == null || (message = bb7Var.k) == null || (tL_messageReactions2 = message.reactions) == null) {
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
        byte b = this.N0;
        this.J = b == 0 && this.I != null && i >= mj7.s1(this.K).O0(bb7.B0(this.I.k));
        this.B0 = b == 0 && this.I != null && bf2.V(mj7.s1(this.K).M0(Long.valueOf(-bb7.B0(this.I.k))));
        ArrayList arrayList2 = new ArrayList();
        if (bb7Var == null || !bb7Var.m3()) {
            chatFull2 = chatFull;
        } else {
            chatFull2 = mj7.s1(this.K).N0(-bb7Var.a1());
            if (chatFull2 == null) {
                this.L = -bb7Var.a1();
                mj7.s1(this.K).e3(0, -bb7Var.a1(), true);
                setVisibility(4);
                return;
            }
        }
        this.d0 = false;
        if (b == 3) {
            this.F0 = glc.h(this.K).p();
            e(arrayList2);
        } else if (b == 5) {
            this.F0 = true;
            e(arrayList2);
        } else if (this.J) {
            this.F0 = false;
            if (chatFull2 != null && chatFull2.paid_reactions_available) {
                this.d0 = true;
                yd9 yd9Var = new yd9();
                yd9Var.a = true;
                arrayList2.add(yd9Var);
            }
            ArrayList<TLRPC.ReactionCount> arrayList3 = this.I.k.reactions.results;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                TLRPC.ReactionCount reactionCount2 = arrayList3.get(i3);
                i3++;
                arrayList2.add(yd9.d(reactionCount2.reaction));
            }
        } else if (chatFull2 != null) {
            if (chatFull2.paid_reactions_available) {
                this.d0 = true;
                yd9 yd9Var2 = new yd9();
                yd9Var2.a = true;
                arrayList2.add(yd9Var2);
            }
            TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
            if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                TLRPC.Chat M0 = mj7.s1(this.K).M0(Long.valueOf(chatFull2.id));
                if (M0 == null || bf2.V(M0)) {
                    this.F0 = false;
                } else {
                    this.F0 = true;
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
                    ArrayList arrayList5 = qy6.d0(this.K).n;
                    int size4 = arrayList5.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 < size4) {
                            Object obj = arrayList5.get(i5);
                            i5++;
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                            if (!(reaction2 instanceof TLRPC.TL_reactionEmoji) || !tL_availableReaction.reaction.equals(((TLRPC.TL_reactionEmoji) reaction2).emoticon)) {
                                if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                    arrayList2.add(yd9.d(reaction2));
                                    break;
                                }
                            } else {
                                arrayList2.add(yd9.d(reaction2));
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            this.F0 = true;
            e(arrayList2);
        }
        HashSet hashSet = new HashSet();
        int i6 = 0;
        while (i6 < arrayList2.size()) {
            if (hashSet.contains(arrayList2.get(i6))) {
                i6--;
                arrayList2.remove(i6);
            } else {
                hashSet.add((yd9) arrayList2.get(i6));
            }
            i6++;
        }
        this.G0 = !this.J && ((!this.F0 && arrayList2.size() > 16) || (this.F0 && !glc.h(this.K).p() && mj7.s1(this.K).N3()));
        if (b == 3 && !glc.h(this.K).p()) {
            this.G0 = false;
        }
        if (b == 4) {
            this.G0 = true;
        }
        ArrayList arrayList6 = this.U;
        arrayList6.clear();
        if (n()) {
            int M = (bm.q.x - bm.M(36.0f)) / bm.M(34.0f);
            if (M > 7) {
                M = 7;
            }
            int i7 = 0;
            if (M < 1) {
                M = 1;
            }
            while (i7 < Math.min(arrayList2.size(), M)) {
                arrayList6.add((yd9) arrayList2.get(i7));
                i7++;
            }
            if (i7 < arrayList2.size()) {
                this.A0.d(-1, (yd9) arrayList2.get(i7));
            }
        } else {
            arrayList6.addAll(arrayList2);
        }
        this.H0 = true;
        for (int i8 = 0; i8 < arrayList6.size(); i8++) {
            if (((yd9) arrayList6.get(i8)).g != 0) {
                this.H0 = false;
            }
        }
        ArrayList arrayList7 = this.W;
        arrayList7.clear();
        arrayList7.addAll(arrayList2);
        if (arrayList2.size() * (((getLayoutParams().height - ((int) getTopOffset())) - getPaddingTop()) - getPaddingBottom()) < bm.M(200.0f)) {
            getLayoutParams().width = -2;
        }
        qb3 qb3Var = this.b0;
        kd9 kd9Var = (kd9) qb3Var.e;
        ArrayList arrayList8 = kd9Var.e;
        ArrayList arrayList9 = kd9Var.U;
        ArrayList arrayList10 = kd9Var.d;
        arrayList8.clear();
        arrayList8.addAll(arrayList10);
        arrayList10.clear();
        for (int i9 = 0; i9 < arrayList9.size(); i9++) {
            yd9 yd9Var3 = (yd9) arrayList9.get(i9);
            arrayList10.add(new bd9(yd9Var3.f == null ? 3 : 0, yd9Var3));
        }
        if (!kd9Var.V.isEmpty() && !mj7.s1(kd9Var.K).N3()) {
            arrayList10.add(new bd9(1, null));
        }
        if (kd9Var.n()) {
            arrayList10.add(new bd9(2, null));
        }
        if (z) {
            qb3Var.E(arrayList8, arrayList10);
        } else {
            qb3Var.f();
        }
        if (bb7Var == null || (tL_messageReactions = bb7Var.k.reactions) == null || tL_messageReactions.results == null) {
            return;
        }
        for (int i10 = 0; i10 < bb7Var.k.reactions.results.size(); i10++) {
            if (bb7Var.k.reactions.results.get(i10).chosen) {
                this.e0.add(yd9.d(bb7Var.k.reactions.results.get(i10).reaction));
            }
        }
    }

    public final boolean n() {
        return this.F0 || this.G0;
    }

    public final void o() {
        if (this.y0 != null) {
            return;
        }
        z73 z73Var = new z73(this.N0, this.u0, this.W, this.e0, this, this.l0, this.a);
        this.y0 = z73Var;
        tm0 tm0Var = this.a1;
        boolean z = true;
        if (tm0Var != null) {
            xm0 xm0Var = this.b1;
            d9a d9aVar = z73Var.m.g0;
            d9aVar.y = true;
            d9aVar.setBackground(null);
            d9aVar.updateColors();
            d9aVar.invalidate();
            rm0 c = tm0Var.c(z73Var.a, null, true);
            c.q(xm0Var);
            dt8.s(c, bm.M(12.0f), 8.0f);
            z73Var.A = c;
        }
        z73 z73Var2 = this.y0;
        jd9 jd9Var = this.h0;
        if (jd9Var != null && !jd9Var.n()) {
            z = false;
        }
        z73Var2.m.setLongPressEnabled(z);
        g();
        this.y0.q = new j49(this, (byte) 8);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.e().b(this, sv7.n4);
        sv7.f(this.K).b(this, sv7.V);
        if (this.N0 == 5) {
            sv7.f(this.K).b(this, sv7.x3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.e().n(this, sv7.n4);
        sv7.f(this.K).n(this, sv7.V);
        if (this.N0 == 5) {
            sv7.f(this.K).n(this, sv7.x3);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        h();
    }

    public final void p(boolean z) {
        ObjectAnimator duration;
        this.L0 = z;
        setTransitionProgress(0.0f);
        setAlpha(1.0f);
        this.M0.d();
        boolean j = hoa.j();
        xy1 xy1Var = m1;
        if (j) {
            duration = ObjectAnimator.ofFloat(this, xy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        } else {
            duration = ObjectAnimator.ofFloat(this, xy1Var, 0.0f, 1.0f).setDuration(250L);
            duration.setInterpolator(new OvershootInterpolator(0.5f));
        }
        duration.addListener(new e58(this, (byte) 1));
        duration.start();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (getAlpha() != f && f == 0.0f) {
            this.D0.clear();
            int i = 0;
            while (true) {
                xc9 xc9Var = this.b;
                if (i >= xc9Var.getChildCount()) {
                    break;
                }
                if (xc9Var.getChildAt(i) instanceof id9) {
                    ((id9) xc9Var.getChildAt(i)).c();
                }
                i++;
            }
        }
        super.setAlpha(f);
    }

    public void setBubbleOffset(float f) {
        this.V0 = f;
    }

    public void setChatScrimView(zf2 zf2Var) {
        this.f1 = zf2Var;
    }

    public void setCurrentAccount(int i) {
        this.K = i;
    }

    public void setCustomEmojiEnterProgress(float f) {
        this.x0 = f;
        zf2 zf2Var = this.f1;
        if (zf2Var != null) {
            zf2Var.setPopupAlpha(1.0f - f);
        }
        invalidate();
    }

    public void setCustomEmojiReactionsBackground(boolean z) {
        d83 d83Var = this.w0;
        if (!z) {
            d83Var.setBackground(null);
            return;
        }
        int M = bm.M(28.0f);
        int i = eyb.c6;
        gzb.R(d83Var, eyb.f0(M, 0, hp2.o(eyb.v0(null, i, false), 40)), null, gzb.g(i, 40), null);
    }

    public void setDelegate(jd9 jd9Var) {
        this.h0 = jd9Var;
    }

    public void setFlippedVertically(boolean z) {
        this.O = z;
        invalidate();
    }

    public void setFragment(e eVar) {
        this.u0 = eVar;
    }

    public void setHint(CharSequence charSequence) {
        this.R0 = true;
        if (this.S0 == null) {
            Context context = getContext();
            ayb aybVar = this.l0;
            gd6 gd6Var = new gd6(context, aybVar);
            this.S0 = gd6Var;
            gd6Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
            this.S0.setClickable(true);
            this.S0.setTextSize(1, 12.0f);
            byte b = this.N0;
            if (b == 1 || b == 2 || b == 4) {
                gzb.X(this.S0, eyb.A6, aybVar);
                this.S0.setAlpha(0.5f);
            } else {
                gzb.X(this.S0, eyb.t6, aybVar);
            }
            this.S0.setGravity(1);
            addView(this.S0, j3f.d(-1, -2.0f, 0, 0.0f, 6.0f, 0.0f, 0.0f));
        }
        this.S0.setText(charSequence);
        this.g1 = false;
        ((FrameLayout.LayoutParams) this.A0.getLayoutParams()).topMargin = bm.M(20.0f);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).topMargin = bm.M(20.0f);
    }

    public void setMiniBubblesOffset(float f) {
        this.W0 = f;
    }

    public void setMirrorX(boolean z) {
        this.N = z;
        invalidate();
    }

    public void setOnSwitchedToLoopView(Runnable runnable) {
        this.Q0 = runnable;
    }

    public void setParentLayout(zf2 zf2Var) {
        this.K0 = zf2Var;
    }

    public void setSelectedEmojis(ArrayList<String> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            yd9 b2 = yd9.b(str);
            hashSet.add(b2);
            this.f0.add(b2);
        }
        bm.e0(this.b, new wc9(this, b));
    }

    public void setSelectedReaction(yd9 yd9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (yd9Var != null) {
            hashSet.add(yd9Var);
        }
        this.b0.f();
    }

    public void setSelectedReactionAnimated(yd9 yd9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (yd9Var != null) {
            hashSet.add(yd9Var);
        }
        bm.e0(this.b, new wc9(this, (byte) 0));
    }

    public void setSelectedReactionInclusive(yd9 yd9Var) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (yd9Var != null) {
            hashSet.add(yd9Var);
        }
        bm.e0(this.b, new wc9(this, (byte) 0));
    }

    public void setSelectedReactions(ArrayList<bb7> arrayList) {
        TLRPC.TL_messageReactions tL_messageReactions;
        HashSet hashSet = this.e0;
        hashSet.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            bb7 bb7Var = arrayList.get(i);
            if (bb7Var != null && (tL_messageReactions = bb7Var.k.reactions) != null && tL_messageReactions.results != null) {
                for (int i2 = 0; i2 < bb7Var.k.reactions.results.size(); i2++) {
                    if (bb7Var.k.reactions.results.get(i2).chosen) {
                        hashSet.add(yd9.d(bb7Var.k.reactions.results.get(i2).reaction));
                    }
                }
            }
        }
        this.b0.f();
    }

    public void setSelectedReactionsInclusive(ArrayList<bb7> arrayList) {
        HashSet hashSet = this.e0;
        hashSet.clear();
        hashSet.addAll(f(arrayList));
        bm.e0(this.b, new wc9(this, (byte) 0));
    }

    public void setSkipDraw(boolean z) {
        if (this.e1 != z) {
            this.e1 = z;
            if (!z) {
                int i = 0;
                while (true) {
                    xc9 xc9Var = this.b;
                    if (i >= xc9Var.getChildCount()) {
                        break;
                    }
                    if (xc9Var.getChildAt(i) instanceof id9) {
                        id9 id9Var = (id9) xc9Var.getChildAt(i);
                        boolean z2 = id9Var.r;
                        hd9 hd9Var = id9Var.b;
                        if (z2 && (hd9Var.getImageReceiver().y() != null || hd9Var.getImageReceiver().m() != null)) {
                            hd9Var.setVisibility(0);
                            id9Var.a.setVisibility(4);
                            if (id9Var.s) {
                                id9Var.w = true;
                            }
                        }
                        id9Var.invalidate();
                    }
                    i++;
                }
            }
            invalidate();
        }
    }

    public void setStoryItem(TL_stories.StoryItem storyItem) {
        TLRPC.Reaction reaction;
        HashSet hashSet = this.e0;
        hashSet.clear();
        if (storyItem != null && (reaction = storyItem.sent_reaction) != null) {
            hashSet.add(yd9.d(reaction));
        }
        this.b0.f();
    }

    public void setTop(boolean z) {
        this.M = z;
    }

    public void setTransitionProgress(float f) {
        this.w = f;
        zf2 zf2Var = this.K0;
        if (zf2Var != null) {
            if (!this.L0 || !hoa.j()) {
                f = 1.0f;
            }
            zf2Var.setReactionsTransitionProgress(f);
        }
        invalidate();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (f != getTranslationX()) {
            super.setTranslationX(f);
        }
    }

    @Override // xxb
    public final void updateColors() {
        int u0;
        Paint paint = this.f;
        if (paint != null) {
            try {
                byte b = this.N0;
                if (b != 2 && b != 4 && paint.getColor() != (u0 = eyb.u0(eyb.A8, this.l0))) {
                    int alpha = paint.getAlpha();
                    paint.setColor(u0);
                    paint.setAlpha(alpha);
                    invalidate();
                }
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        xt8 xt8Var = this.v0;
        if (xt8Var != null) {
            xt8Var.setColor(hp2.f(0.7f, eyb.v0(null, eyb.z8, false), eyb.v0(null, eyb.b5, false)));
        }
        if (getWidth() <= 0 || getHeight() <= 0 || this.c1 == eyb.v0(null, eyb.A8, false)) {
            return;
        }
        h();
    }

    public void j() {
    }
}
