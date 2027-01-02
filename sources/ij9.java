// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ij9 extends lf9 implements xue, ete, tf9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final o25 M;
    public final hjh N;
    public final ArrayList O;
    public final HashMap P;
    public vna Q;
    public ii9 R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public final un b0;
    public int c0;
    public int d0;
    public float e0;
    public boolean f0;
    public float g0;
    public float h0;
    public int i0;
    public int j0;
    public int k0;
    public VelocityTracker l0;
    public ValueAnimator m0;
    public final ave n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final mi4 w;
    public final ImageView x;
    public final ImageView y;

    public ij9(Context context, ave aveVar) {
        super(context);
        byte b = 1;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        boolean z = i >= 31 && yda.f();
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new un(this, 0L, 320L, q33.h);
        this.n0 = new ArrayList();
        this.o0 = fwe.b;
        this.p0 = new Path();
        this.n = aveVar;
        setWillNotDraw(false);
        g(0, pm.M(6.0f), 0, pm.M(4.0f));
        mi4 mi4Var = new mi4(context, aveVar, new i88(this, (byte) 17));
        this.w = mi4Var;
        addView((kg9) mi4Var.c, f2i.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            o25 o25Var = new o25(new k25());
            this.M = o25Var;
            o25Var.m(pm.M(24.0f));
            this.N = new hjh((byte) 26);
        }
        ImageView h = h();
        this.x = h;
        h.setImageResource(R.drawable.iv_media_add);
        addView(h, f2i.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        h.setOnClickListener(new fj9(this, b));
        ImageView h2 = h();
        this.y = h2;
        h2.setVisibility(8);
        addView(h2, f2i.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        h2.setOnClickListener(new fj9(this, (byte) 2));
        updateColors();
    }

    private vna getSpoilerEffect() {
        vna vnaVar = null;
        if (this.S) {
            vna vnaVar2 = this.Q;
            if (vnaVar2 == null || !vnaVar2.i) {
                vnaVar = vnaVar2;
            } else {
                this.Q = null;
            }
            if (vnaVar == null) {
                vna e = vna.e(this);
                this.Q = e;
                return e;
            }
        }
        return vnaVar;
    }

    private void settle(float f) {
        int i;
        int size = this.H.size();
        if (f >= 0.0f || this.d0 >= size - 1) {
            i = -1;
            if (f <= 0.0f || this.d0 <= 0) {
                float f2 = this.e0;
                if (f2 <= 0.5f || this.d0 >= size - 1) {
                    if (f2 >= -0.5f || this.d0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i2 = i + this.d0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, i2 - r7);
            this.m0 = ofFloat;
            ofFloat.setDuration(220L);
            this.m0.setInterpolator(q33.h);
            this.m0.addUpdateListener(new ds8(this, (byte) 16));
            this.m0.addListener(new so(this, i2, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i22 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i22 - r7);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(q33.h);
        this.m0.addUpdateListener(new ds8(this, (byte) 16));
        this.m0.addListener(new so(this, i22, (byte) 9));
        this.m0.start();
    }

    @Override // tf9
    public final boolean a(int i, int i2) {
        return this.w.Q(i, i2);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.re));
        hashSet.add(Integer.valueOf(eve.fg));
    }

    @Override // tf9
    public final void b() {
        this.w.c0();
    }

    @Override // lf9
    public final int d() {
        return pm.M(16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.n0;
        ave aveVar = this.n;
        int i = this.o0;
        int i2 = fwe.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = eve.u0(eve.X5, aveVar);
                if (getBackground() instanceof zg9) {
                    ((zg9) getBackground()).a(u0);
                }
                int s = eve.s(u0, eve.u0(eve.c6, aveVar));
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    Drawable drawable = (Drawable) arrayList.get(i3);
                    if (drawable instanceof RippleDrawable) {
                        RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                        if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                            ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                            if (shapeDrawable.getPaint().getColor() != u0) {
                                shapeDrawable.getPaint().setColor(u0);
                                rippleDrawable.setColor(ColorStateList.valueOf(s));
                                rippleDrawable.invalidateSelf();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.w(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.I.contains(view)) {
            em0 em0Var = this.a;
            if ((em0Var == null ? 0 : em0Var.k.size()) > 0) {
                canvas.save();
                this.p0.rewind();
                this.p0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.T, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
                canvas.clipPath(this.p0);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // tf9
    public kg9 getCaptionEditText() {
        return (kg9) this.w.c;
    }

    @Override // tf9
    public em0 getRow() {
        return this.a;
    }

    public final ImageView h() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (!this.L || Build.VERSION.SDK_INT < 31) {
            int i = eve.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ave aveVar = this.n;
            fwe.s(imageView, i, aveVar, mode);
            int i2 = eve.X5;
            km9 X = eve.X(eve.u0(i2, aveVar), eve.s(eve.u0(i2, aveVar), eve.u0(eve.c6, aveVar)), 20, 20);
            this.n0.add(X);
            imageView.setBackground(new bh9(X));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            o25 o25Var = this.M;
            zm0 zm0Var = new zm0(o25Var, o25Var, o25Var);
            zm0Var.q(this.N);
            zm0Var.s(pm.M(16.0f));
            this.P.put(imageView, zm0Var);
        }
        bai.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        this.w.B(arrayList);
    }

    public final void j(Canvas canvas, ImageView imageView) {
        zm0 zm0Var;
        if (imageView.getVisibility() != 0 || (zm0Var = (zm0) this.P.get(imageView)) == null) {
            return;
        }
        zm0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        zm0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        xm0 xm0Var = zm0Var.k0;
        if (xm0Var != null) {
            xm0Var.h = true;
        }
        zm0Var.draw(canvas);
    }

    public final void k(Canvas canvas) {
        char c;
        int i;
        int i2;
        ij9 ij9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = ij9Var.getPaddingTop();
        int paddingLeft = ij9Var.getPaddingLeft();
        int i3 = 0;
        int max = Math.max(0, (ij9Var.getWidth() - paddingLeft) - ij9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        em0 em0Var = ij9Var.a;
        if ((em0Var == null ? 0 : em0Var.k.size()) > 0) {
            ij9Var.p0.rewind();
            ij9Var.p0.addRoundRect(0.0f, paddingTop, max, ij9Var.T + paddingTop, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(ij9Var.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, ij9Var.T + paddingTop);
        }
        boolean m = ij9Var.m();
        char c2 = 2;
        int i4 = 1;
        ArrayList arrayList = ij9Var.H;
        boolean z = m && arrayList.size() >= 2;
        em0 em0Var2 = ij9Var.a;
        int M = (em0Var2 == null ? 0 : em0Var2.k.size()) > 0 ? pm.M(8.0f) : 0;
        Paint paint = ij9Var.r;
        if (z && (((i2 = ij9Var.d0) == 0 && ij9Var.e0 < 0.0f) || (i2 == arrayList.size() - 1 && ij9Var.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, ij9Var.T + paddingTop, paint);
        }
        int size = arrayList.size();
        ArrayList arrayList2 = ij9Var.K;
        if (size == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = pm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + ij9Var.T);
                lj9 lj9Var = (lj9) arrayList.get(0);
                ImageReceiver imageReceiver = lj9Var.b;
                if (lj9Var.b()) {
                    imageReceiver.i0(rectF2);
                    imageReceiver.setAlpha(lj9Var.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i5 = 0;
        while (i5 < arrayList.size() && i5 < arrayList2.size()) {
            lj9 lj9Var2 = (lj9) arrayList.get(i5);
            RectF rectF3 = (RectF) arrayList2.get(i5);
            if (z) {
                int i6 = i5 == 0 ? M : i3;
                int i7 = i5 == arrayList.size() - i4 ? M : i3;
                int i8 = i5 == arrayList.size() - i4 ? M : i3;
                int i9 = i5 == 0 ? M : i3;
                c = c2;
                lj9Var2.a.p0(i6, i7, i8, i9);
                lj9Var2.b.p0(i6, i7, i8, i9);
            } else {
                c = c2;
                lj9Var2.a.p0(i3, i3, i3, i3);
                lj9Var2.b.p0(i3, i3, i3, i3);
            }
            boolean c3 = lj9Var2.c();
            ImageReceiver imageReceiver2 = lj9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.g0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (lj9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = lj9Var2.d;
            x17 x17Var = lj9Var2.e;
            if (x17Var == null || !x17Var.a()) {
                i = i4;
            } else {
                int M2 = pm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i10 = M2 / 2;
                radialProgress2.o(round - i10, round2 - i10, round + i10, round2 + i10);
                i = 1;
                radialProgress2.n(true, lj9Var2.e.f);
                radialProgress2.draw(canvas2);
            }
            x17 x17Var2 = lj9Var2.e;
            if (x17Var2 != null && x17Var2.n && lj9Var2.c()) {
                vna spoilerEffect = ij9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = lj9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (lj9Var2.b()) {
                    imageReceiver3.i0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, ij9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i5++;
            ij9Var = this;
            canvas2 = canvas;
            i4 = i;
            c2 = c;
            i3 = 0;
        }
        canvas.restore();
    }

    public final void l(int i) {
        if (this.R == null || this.a == null) {
            return;
        }
        List n = n();
        if (n.isEmpty() || (n.size() == 1 && ((x17) n.get(0)).a == 0)) {
            ii9 ii9Var = this.R;
            em0 em0Var = this.a;
            ni9 ni9Var = ii9Var.a;
            ni9Var.m4 = em0Var;
            ni9Var.s3.i(0);
            return;
        }
        if (i < 0 || i >= n.size() || !((x17) n.get(i)).a()) {
            return;
        }
        ii9 ii9Var2 = this.R;
        ii9Var2.a.w2(this.a, (x17) n.get(i));
    }

    public final boolean m() {
        em0 em0Var = this.a;
        return em0Var != null && (em0Var.b instanceof gkc);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List n() {
        boolean z;
        em0 em0Var = this.a;
        if (em0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (em0Var != null) {
            oic oicVar = em0Var.b;
            if ((oicVar instanceof bjc) || (oicVar instanceof gkc)) {
                z = true;
                if (z) {
                    x17 x17Var = em0Var.g;
                    return x17Var != null ? Collections.singletonList(x17Var) : Collections.EMPTY_LIST;
                }
                ArrayList arrayList = em0Var.h;
                return arrayList != null ? arrayList : Collections.EMPTY_LIST;
            }
        }
        z = false;
        if (z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return;
            }
            lj9 lj9Var = (lj9) arrayList.get(i);
            lj9Var.a.H();
            lj9Var.b.H();
            lj9Var.a();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.S = false;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        VelocityTracker velocityTracker = this.l0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l0 = null;
        }
        this.f0 = false;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            lj9 lj9Var = (lj9) arrayList.get(i);
            lj9Var.a.J();
            lj9Var.b.J();
            lj9Var.c = null;
            i++;
        }
        vna vnaVar = this.Q;
        if (vnaVar != null) {
            vnaVar.b(this);
            this.Q = null;
        }
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        o25 o25Var;
        ImageView imageView;
        ImageView imageView2;
        fte textSelectionHelper;
        float f;
        float f2;
        float i;
        int paddingTop = getPaddingTop();
        k(canvas);
        un unVar = this.b0;
        float f3 = unVar.c;
        ArrayList arrayList = this.H;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (q0 == null) {
                Paint paint = new Paint(1);
                q0 = paint;
                paint.setColor(-1);
                q0.setShadowLayer(pm.O(3.0f), 0.0f, pm.O(1.0f), TLObject.FLAG_31);
            }
            int size = arrayList.size();
            float M = pm.M(5.0f) + ((getPaddingTop() + this.T) - pm.M(23.0f));
            int M2 = pm.M(4.0f) + s98.w(6.0f, size - 1, pm.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.d0 + this.e0;
            if (M2 < max) {
                i = ((max - M2) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                float M3 = pm.M(4.0f) + paddingLeft;
                int M4 = pm.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                i = M3 - (Utilities.i(f4 - (((max - pm.M(8.0f)) / 2) / M4), Math.max(0, (size - (r12 << 1)) - 1), 0.0f) * M4);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.T) - pm.M(f), max + paddingLeft, getPaddingTop() + this.T);
            for (int i2 = 0; i2 < size; i2++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i2 - f4));
                q0.setAlpha((int) dja.z(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(pm.M(f2) + i + (pm.M(13.0f) * i2), M, (pm.M(1.0f) * max2) + pm.M(2.0f), q0);
            }
            canvas.restore();
        }
        ii9 ii9Var = this.R;
        if (ii9Var != null && (textSelectionHelper = ii9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (o25Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !o25Var.r) {
                    try {
                        k(o25Var.j(width, height));
                    } finally {
                        o25Var.k();
                    }
                }
                int i3 = 0;
                while (true) {
                    ArrayList arrayList2 = this.O;
                    int size2 = arrayList2.size();
                    imageView = this.y;
                    imageView2 = this.x;
                    if (i3 >= size2) {
                        break;
                    }
                    ImageView imageView3 = (ImageView) arrayList2.get(i3);
                    if (imageView3 != imageView2 && imageView3 != imageView) {
                        j(canvas, imageView3);
                    }
                    i3++;
                }
                j(canvas, imageView);
                j(canvas, imageView2);
            }
        }
        if (unVar.i) {
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int max = Math.max(0, (i5 - paddingLeft) - paddingRight);
        int i6 = i5 - paddingRight;
        int M = e8i.b(this.a) > 0 ? pm.M(16.0f) : 0;
        this.w.R(paddingLeft - M, paddingRight - M, i5, getPaddingTop() + this.T);
        int M2 = pm.M(6.0f);
        int i7 = i6 - M2;
        ImageView imageView = this.x;
        imageView.layout(i7 - imageView.getMeasuredWidth(), getPaddingTop() + M2, i7, imageView.getMeasuredHeight() + getPaddingTop() + M2);
        int i8 = i7 - M2;
        int measuredWidth = i8 - imageView.getMeasuredWidth();
        ImageView imageView2 = this.y;
        imageView2.layout(measuredWidth - imageView2.getMeasuredWidth(), getPaddingTop() + M2, i8 - imageView.getMeasuredWidth(), imageView.getMeasuredHeight() + getPaddingTop() + M2);
        List n = n();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i9 >= arrayList.size()) {
                return;
            }
            ImageView imageView3 = (ImageView) arrayList.get(i9);
            if (i9 < n.size() && ((x17) n.get(i9)).a != 0) {
                ArrayList arrayList2 = this.K;
                if (i9 < arrayList2.size()) {
                    RectF rectF = (RectF) arrayList2.get(i9);
                    if (rectF.right <= 0.0f || rectF.left >= max || rectF.bottom <= getPaddingTop() || rectF.top >= getPaddingTop() + this.T) {
                        imageView3.setVisibility(8);
                    } else {
                        int i10 = ((int) rectF.left) + M2 + paddingLeft;
                        int i11 = ((int) rectF.top) + M2;
                        imageView3.layout(i10, i11, imageView3.getMeasuredWidth() + i10, imageView3.getMeasuredHeight() + i11);
                        float f = 1.0f;
                        if (this.L) {
                            int left = (imageView2.getVisibility() == 0 ? imageView2.getLeft() : imageView.getLeft()) - pm.M(4.0f);
                            if (imageView3.getMeasuredWidth() + i10 > left) {
                                f = op1.v(r9 - left, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
                            }
                        }
                        imageView3.setAlpha(f);
                        imageView3.setVisibility(f > 0.01f ? 0 : 8);
                    }
                    i9++;
                }
            }
            imageView3.setVisibility(8);
            i9++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03ec A[LOOP:1: B:24:0x03e4->B:26:0x03ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0408 A[EDGE_INSN: B:27:0x0408->B:28:0x0408 BREAK  A[LOOP:1: B:24:0x03e4->B:26:0x03ec], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x039a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        f57[] f57VarArr;
        int round;
        int i10;
        f57[] f57VarArr2;
        int i11;
        float[] fArr;
        int i12;
        x17 x17Var;
        int i13;
        int i14;
        x17 x17Var2;
        int i15;
        int i16;
        int M;
        int i17;
        int i18;
        int size;
        int i19;
        ArrayList arrayList;
        int size2 = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size2 - paddingLeft) - paddingRight);
        float f = m() ? 1.0f : 0.0f;
        un unVar = this.b0;
        float f2 = unVar.f(false, f);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        int paddingTop = getPaddingTop();
        ArrayList arrayList3 = this.H;
        int size3 = arrayList3.size();
        int i20 = 1;
        if (size3 == 0) {
            i6 = (pm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
            this.W = i6;
            this.U = i6;
            this.V = max;
            i4 = paddingLeft;
            i5 = paddingRight;
        } else {
            if (size3 != 1) {
                float[] fArr2 = new float[size3];
                int i21 = 0;
                while (i21 < size3) {
                    lj9 lj9Var = (lj9) arrayList3.get(i21);
                    x17 x17Var3 = lj9Var.e;
                    if (x17Var3 == null) {
                        i12 = i20;
                        x17Var = x17Var3;
                        i13 = 0;
                    } else {
                        boolean d = lj9Var.d();
                        i12 = i20;
                        x17Var = lj9Var.e;
                        i13 = d ? x17Var.k : x17Var.j;
                    }
                    if (x17Var == null) {
                        i14 = 0;
                    } else {
                        boolean d2 = lj9Var.d();
                        x17 x17Var4 = lj9Var.e;
                        i14 = d2 ? x17Var4.j : x17Var4.k;
                    }
                    fArr2[i21] = (i13 <= 0 || i14 <= 0) ? 1.0f : i13 / i14;
                    i21++;
                    i20 = i12;
                }
                i3 = i20;
                f57[] e = al9.e(fArr2);
                int i22 = 0;
                for (f57 f57Var : e) {
                    i22 = Math.max(i22, (int) f57Var.d);
                }
                int i23 = i22 + 1;
                float[] fArr3 = new float[i23];
                int length = e.length;
                i4 = paddingLeft;
                int i24 = 0;
                while (i24 < length) {
                    int i25 = i24;
                    f57 f57Var2 = e[i25];
                    int i26 = paddingRight;
                    byte b = f57Var2.c;
                    int i27 = i23;
                    if (b == f57Var2.d) {
                        fArr3[b] = Math.max(fArr3[b], f57Var2.f);
                    }
                    i24 = i25 + 1;
                    paddingRight = i26;
                    i23 = i27;
                }
                i5 = paddingRight;
                int i28 = i23;
                int length2 = e.length;
                int i29 = 0;
                while (i29 < length2) {
                    f57 f57Var3 = e[i29];
                    int i30 = f57Var3.c;
                    int i31 = length2;
                    byte b2 = f57Var3.d;
                    if (i30 != b2) {
                        int i32 = (b2 - i30) + 1;
                        i11 = i29;
                        float[] fArr4 = f57Var3.m;
                        if (fArr4 == null || fArr4.length != i32) {
                            fArr = fArr3;
                            float f3 = f57Var3.f / i32;
                            while (i30 <= f57Var3.d) {
                                fArr[i30] = Math.max(fArr[i30], f3);
                                i30++;
                            }
                            i29 = i11 + 1;
                            length2 = i31;
                            fArr3 = fArr;
                        } else {
                            int i33 = 0;
                            while (i33 < i32) {
                                int i34 = f57Var3.c + i33;
                                int i35 = i33;
                                float[] fArr5 = fArr3;
                                fArr5[i34] = Math.max(fArr3[i34], f57Var3.m[i35]);
                                i33 = i35 + 1;
                                fArr3 = fArr5;
                            }
                        }
                    } else {
                        i11 = i29;
                    }
                    fArr = fArr3;
                    i29 = i11 + 1;
                    length2 = i31;
                    fArr3 = fArr;
                }
                float[] fArr6 = fArr3;
                Point point = pm.q;
                float max2 = Math.max(point.x, point.y) * 0.5f;
                int[] iArr = new int[i22 + 2];
                float f4 = 0.0f;
                for (int i36 = 0; i36 <= i22; i36++) {
                    iArr[i36] = Math.round(f4 * max2);
                    f4 += fArr6[i36];
                }
                iArr[i28] = Math.round(f4 * max2);
                int M2 = pm.M(2.0f);
                int i37 = 0;
                while (i37 < e.length) {
                    f57 f57Var4 = e[i37];
                    int i38 = iArr[f57Var4.c];
                    int i39 = iArr[f57Var4.d + 1] - i38;
                    int i40 = M2;
                    if (f57Var4.j > 0) {
                        round = Math.round((r2 * max) / 1000.0f);
                        i9 = i39;
                        f57VarArr = e;
                    } else {
                        i9 = i39;
                        int i41 = 0;
                        int i42 = 0;
                        while (i41 < e.length) {
                            if (i41 == i37) {
                                i10 = i41;
                                f57VarArr2 = e;
                            } else {
                                f57 f57Var5 = e[i41];
                                i10 = i41;
                                byte b3 = f57Var5.c;
                                f57VarArr2 = e;
                                byte b4 = f57Var4.c;
                                if (b3 <= b4 && f57Var5.d >= b4 && f57Var5.a < f57Var4.a) {
                                    i42 += f57Var5.e;
                                }
                            }
                            i41 = i10 + 1;
                            e = f57VarArr2;
                        }
                        f57VarArr = e;
                        round = Math.round((i42 * max) / 1000.0f);
                    }
                    arrayList2.add(new RectF(round, i38 + paddingTop, Math.max(0, (f57Var4.l & 2) != 0 ? max - round : Math.round((f57Var4.e * max) / 1000.0f) - i40) + round, Math.max(0, (f57Var4.l & 8) == 0 ? i9 - i40 : i9) + r15));
                    i37++;
                    M2 = i40;
                    iArr = iArr;
                    e = f57VarArr;
                }
                this.U = iArr[i28];
                this.V = max;
                float f5 = 0.0f;
                for (int i43 = 0; i43 < size3; i43++) {
                    lj9 lj9Var2 = (lj9) arrayList3.get(i43);
                    x17 x17Var5 = lj9Var2.e;
                    if (x17Var5 == null) {
                        i7 = 0;
                    } else {
                        boolean d3 = lj9Var2.d();
                        x17 x17Var6 = lj9Var2.e;
                        i7 = d3 ? x17Var6.k : x17Var6.j;
                        x17Var5 = x17Var6;
                    }
                    if (x17Var5 == null) {
                        i8 = 0;
                    } else {
                        boolean d4 = lj9Var2.d();
                        x17 x17Var7 = lj9Var2.e;
                        i8 = d4 ? x17Var7.j : x17Var7.k;
                    }
                    f5 = ((i7 <= 0 || i8 <= 0) ? 1.0f : i7 / i8) + f5;
                }
                int max3 = (int) (this.V / Math.max(0.5f, f5 / size3));
                Point point2 = pm.q;
                int max4 = (int) (Math.max(point2.x, point2.y) * 0.55f);
                i6 = max3 > max4 ? max4 : max3;
                this.W = i6;
                this.T = Math.round(pm.Y1(f2, this.U, i6));
                ArrayList arrayList4 = this.K;
                arrayList4.clear();
                size = arrayList3.size();
                if (size != 0) {
                    int paddingTop2 = getPaddingTop();
                    if (size == i3) {
                        arrayList4.add(new RectF((RectF) arrayList2.get(0)));
                    } else {
                        float f6 = (-this.e0) * this.V;
                        int i44 = 0;
                        while (i44 < size && i44 < arrayList2.size()) {
                            RectF rectF = (RectF) arrayList2.get(i44);
                            float f7 = ((i44 - this.d0) * this.V) + f6;
                            arrayList4.add(new RectF(pm.V1(rectF.left, f7, f2), pm.V1(rectF.top, paddingTop2, f2), pm.V1(rectF.right, f7 + this.V, f2), pm.V1(rectF.bottom, this.W + paddingTop2, f2)));
                            i44++;
                            size = size;
                        }
                    }
                }
                int M3 = e8i.b(this.a) <= 0 ? pm.M(16.0f) : 0;
                setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.T(i4 - M3, i5 - M3, size2));
                this.x.measure(View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                this.y.measure(View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                i19 = 0;
                while (true) {
                    arrayList = this.I;
                    if (i19 < arrayList.size()) {
                        break;
                    }
                    ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
                    i19++;
                }
                if (unVar.i) {
                    return;
                }
                requestLayout();
                return;
            }
            lj9 lj9Var3 = (lj9) arrayList3.get(0);
            x17 x17Var8 = lj9Var3.e;
            if (x17Var8 == null) {
                x17Var2 = x17Var8;
                i15 = 0;
            } else {
                boolean d5 = lj9Var3.d();
                x17Var2 = lj9Var3.e;
                i15 = d5 ? x17Var2.k : x17Var2.j;
            }
            if (x17Var2 == null) {
                i16 = 0;
            } else {
                boolean d6 = lj9Var3.d();
                x17 x17Var9 = lj9Var3.e;
                i16 = d6 ? x17Var9.j : x17Var9.k;
            }
            if (i15 <= 0 || i16 <= 0) {
                M = (pm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
                i17 = max;
            } else {
                i18 = (int) ((max / Math.max(1, i15)) * i16);
                Point point3 = pm.q;
                M = (int) (Math.max(point3.x, point3.y) * 0.55f);
                if (i18 > M) {
                    i17 = (int) ((M / Math.max(1, i16)) * i15);
                } else {
                    i17 = max;
                    arrayList2.add(new RectF((max - i17) / 2, paddingTop, r4 + i17, paddingTop + i18));
                    this.U = i18;
                    this.V = i17;
                    this.W = i18;
                    i4 = paddingLeft;
                    i5 = paddingRight;
                    i6 = i18;
                }
            }
            i18 = M;
            arrayList2.add(new RectF((max - i17) / 2, paddingTop, r4 + i17, paddingTop + i18));
            this.U = i18;
            this.V = i17;
            this.W = i18;
            i4 = paddingLeft;
            i5 = paddingRight;
            i6 = i18;
        }
        i3 = 1;
        this.T = Math.round(pm.Y1(f2, this.U, i6));
        ArrayList arrayList42 = this.K;
        arrayList42.clear();
        size = arrayList3.size();
        if (size != 0) {
        }
        if (e8i.b(this.a) <= 0) {
        }
        setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.T(i4 - M3, i5 - M3, size2));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
        this.y.measure(View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
        i19 = 0;
        while (true) {
            arrayList = this.I;
            if (i19 < arrayList.size()) {
            }
            ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
            i19++;
        }
        if (unVar.i) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f4, code lost:
    
        if (r2 == 3) goto L70;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        int i = 0;
        boolean z = y >= ((float) getPaddingTop()) && y < ((float) (getPaddingTop() + this.T));
        int i2 = -1;
        if (m() && !this.b0.i) {
            ArrayList arrayList = this.H;
            if (arrayList.size() >= 2) {
                if (actionMasked == 0) {
                    if (!z) {
                        return super.onTouchEvent(motionEvent);
                    }
                    if (this.i0 == 0) {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                        this.i0 = viewConfiguration.getScaledTouchSlop();
                        this.j0 = viewConfiguration.getScaledMinimumFlingVelocity();
                        this.k0 = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                    this.g0 = x;
                    this.h0 = y;
                    this.f0 = false;
                    VelocityTracker velocityTracker = this.l0;
                    if (velocityTracker == null) {
                        this.l0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    this.l0.addMovement(motionEvent);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ValueAnimator valueAnimator = this.m0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.m0 = null;
                    }
                    this.a0 = this.d0;
                    return true;
                }
                float f = 0.0f;
                if (actionMasked != 2) {
                    if (actionMasked == 1) {
                        VelocityTracker velocityTracker2 = this.l0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            this.l0.computeCurrentVelocity(1000, this.k0);
                            float xVelocity = this.l0.getXVelocity();
                            float yVelocity = this.l0.getYVelocity();
                            if (Math.abs(xVelocity) >= this.j0 && Math.abs(xVelocity) > Math.abs(yVelocity)) {
                                f = xVelocity;
                            }
                        }
                    }
                    VelocityTracker velocityTracker3 = this.l0;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.l0 = null;
                    }
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (this.f0) {
                        this.f0 = false;
                        settle(f);
                    } else if (actionMasked == 1) {
                        int i3 = this.a0;
                        int i4 = this.d0;
                        if (i3 == i4) {
                            l(i4);
                        }
                    }
                    this.a0 = -1;
                    return true;
                }
                VelocityTracker velocityTracker4 = this.l0;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                float f2 = x - this.g0;
                float f3 = y - this.h0;
                if (!this.f0 && Math.abs(f2) > this.i0 && Math.abs(f2) > Math.abs(f3)) {
                    this.f0 = true;
                    this.a0 = -1;
                }
                if (this.f0) {
                    float f4 = (-f2) / this.V;
                    int i5 = this.d0;
                    if (i5 == 0 && f4 < 0.0f) {
                        f4 *= 0.3f;
                    }
                    if (i5 == arrayList.size() - 1 && f4 > 0.0f) {
                        f4 *= 0.3f;
                    }
                    this.e0 = f4;
                    requestLayout();
                    invalidate();
                    return true;
                }
            }
        }
        ArrayList arrayList2 = this.K;
        if (actionMasked == 0) {
            if (!z) {
                return super.onTouchEvent(motionEvent);
            }
            while (true) {
                if (i >= arrayList2.size()) {
                    break;
                }
                if (((RectF) arrayList2.get(i)).contains(x, y)) {
                    i2 = i;
                    break;
                }
                i++;
            }
            this.a0 = i2;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.a0 = -1;
            }
            return super.onTouchEvent(motionEvent);
        }
        if (z) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList2.size()) {
                    i6 = -1;
                    break;
                }
                if (((RectF) arrayList2.get(i6)).contains(x, y)) {
                    break;
                }
                i6++;
            }
            int i7 = this.a0;
            if (i6 == i7) {
                l(i7);
            }
        }
        boolean z2 = this.a0 != -1 || z;
        this.a0 = -1;
        return z2 || super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List n = n();
        while (true) {
            arrayList = this.H;
            if (arrayList.size() >= n.size()) {
                break;
            }
            lj9 lj9Var = new lj9(this, this.n);
            if (this.S) {
                lj9Var.a.H();
                lj9Var.b.H();
                lj9Var.a();
            }
            arrayList.add(lj9Var);
        }
        while (arrayList.size() > n.size()) {
            lj9 lj9Var2 = (lj9) vd4.o(1, arrayList);
            lj9Var2.a.J();
            lj9Var2.b.J();
            lj9Var2.c = null;
        }
        Object[] objArr = 0;
        for (int i = 0; i < n.size(); i++) {
            lj9 lj9Var3 = (lj9) arrayList.get(i);
            lj9Var3.e = (x17) n.get(i);
            lj9Var3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= n.size()) {
                break;
            }
            ImageView h = h();
            h.setImageResource(R.drawable.iv_media_dots);
            h.setOnClickListener(new fj9(this, objArr == true ? 1 : 0));
            addView(h, f2i.e(32, 32, 51));
            arrayList2.add(h);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > n.size()) {
            ImageView imageView = (ImageView) vd4.o(1, arrayList2);
            removeView(imageView);
            this.O.remove(imageView);
            this.P.remove(imageView);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                x17 x17Var = ((lj9) arrayList.get(i2)).e;
                if (x17Var != null && x17Var.n) {
                    return;
                }
            }
            this.Q.b(this);
            this.Q = null;
        }
    }

    public final void q(boolean z) {
        boolean z2 = this.H.size() >= 2;
        int i = z2 ? 0 : 8;
        ImageView imageView = this.y;
        imageView.setVisibility(i);
        if (z2) {
            int i2 = m() ? R.drawable.iv_media_slideshow : R.drawable.iv_media_collage;
            if (i2 == this.c0) {
                return;
            }
            this.c0 = i2;
            if (z) {
                pm.Q3(imageView, i2);
            } else {
                imageView.setImageResource(i2);
            }
        }
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.re;
        ave aveVar = this.n;
        this.r.setColor(eve.u0(i, aveVar));
        this.s.setColor(eve.u0(eve.fg, aveVar));
        mi4 mi4Var = this.w;
        if (mi4Var != null) {
            mi4Var.d();
        }
    }
}
