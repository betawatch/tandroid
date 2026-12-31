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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ln9 extends gj9 implements tue, zse, qj9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final k45 M;
    public final ojh N;
    public final ArrayList O;
    public final HashMap P;
    public rsa Q;
    public hm9 R;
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
    public final wue n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final gk4 w;
    public final ImageView x;
    public final ImageView y;

    public ln9(Context context, wue wueVar) {
        super(context);
        byte b = 1;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        boolean z = i >= 31 && oia.f();
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new un(this, 0L, 320L, t43.h);
        this.n0 = new ArrayList();
        this.o0 = bwe.b;
        this.p0 = new Path();
        this.n = wueVar;
        setWillNotDraw(false);
        g(0, pm.M(6.0f), 0, pm.M(4.0f));
        gk4 gk4Var = new gk4(context, wueVar, new je8(this, (byte) 13));
        this.w = gk4Var;
        addView((gk9) gk4Var.c, g2i.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            k45 k45Var = new k45(new g45());
            this.M = k45Var;
            k45Var.m(pm.M(24.0f));
            this.N = new ojh((byte) 26);
        }
        ImageView h = h();
        this.x = h;
        h.setImageResource(R.drawable.iv_media_add);
        addView(h, g2i.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        h.setOnClickListener(new in9(this, b));
        ImageView h2 = h();
        this.y = h2;
        h2.setVisibility(8);
        addView(h2, g2i.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        h2.setOnClickListener(new in9(this, (byte) 2));
        updateColors();
    }

    private rsa getSpoilerEffect() {
        rsa rsaVar = null;
        if (this.S) {
            rsa rsaVar2 = this.Q;
            if (rsaVar2 == null || !rsaVar2.i) {
                rsaVar = rsaVar2;
            } else {
                this.Q = null;
            }
            if (rsaVar == null) {
                rsa e = rsa.e(this);
                this.Q = e;
                return e;
            }
        }
        return rsaVar;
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
            this.m0.setInterpolator(t43.h);
            this.m0.addUpdateListener(new gv8(this, (byte) 16));
            this.m0.addListener(new so(this, i2, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i22 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i22 - r7);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(t43.h);
        this.m0.addUpdateListener(new gv8(this, (byte) 16));
        this.m0.addListener(new so(this, i22, (byte) 9));
        this.m0.start();
    }

    @Override // qj9
    public final boolean a(int i, int i2) {
        return this.w.E(i, i2);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.re));
        hashSet.add(Integer.valueOf(ave.fg));
    }

    @Override // qj9
    public final void b() {
        this.w.L();
    }

    @Override // gj9
    public final int d() {
        return pm.M(16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.n0;
        wue wueVar = this.n;
        int i = this.o0;
        int i2 = bwe.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = ave.u0(ave.X5, wueVar);
                if (getBackground() instanceof wk9) {
                    ((wk9) getBackground()).a(u0);
                }
                int s = ave.s(u0, ave.u0(ave.c6, wueVar));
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
                qe4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.n(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.I.contains(view)) {
            hm0 hm0Var = this.a;
            if ((hm0Var == null ? 0 : hm0Var.k.size()) > 0) {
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

    @Override // zse
    public final void f(ArrayList arrayList) {
        this.w.s(arrayList);
    }

    @Override // qj9
    public gk9 getCaptionEditText() {
        return (gk9) this.w.c;
    }

    @Override // qj9
    public hm0 getRow() {
        return this.a;
    }

    public final ImageView h() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (!this.L || Build.VERSION.SDK_INT < 31) {
            int i = ave.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            wue wueVar = this.n;
            bwe.s(imageView, i, wueVar, mode);
            int i2 = ave.X5;
            rq9 X = ave.X(ave.u0(i2, wueVar), ave.s(ave.u0(i2, wueVar), ave.u0(ave.c6, wueVar)), 20, 20);
            this.n0.add(X);
            imageView.setBackground(new yk9(X));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            k45 k45Var = this.M;
            cn0 cn0Var = new cn0(k45Var, k45Var, k45Var);
            cn0Var.q(this.N);
            cn0Var.s(pm.M(16.0f));
            this.P.put(imageView, cn0Var);
        }
        u8i.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    public final void j(Canvas canvas, ImageView imageView) {
        cn0 cn0Var;
        if (imageView.getVisibility() != 0 || (cn0Var = (cn0) this.P.get(imageView)) == null) {
            return;
        }
        cn0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        cn0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        an0 an0Var = cn0Var.k0;
        if (an0Var != null) {
            an0Var.h = true;
        }
        cn0Var.draw(canvas);
    }

    public final void k(Canvas canvas) {
        char c;
        int i;
        int i2;
        ln9 ln9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = ln9Var.getPaddingTop();
        int paddingLeft = ln9Var.getPaddingLeft();
        int i3 = 0;
        int max = Math.max(0, (ln9Var.getWidth() - paddingLeft) - ln9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        hm0 hm0Var = ln9Var.a;
        if ((hm0Var == null ? 0 : hm0Var.k.size()) > 0) {
            ln9Var.p0.rewind();
            ln9Var.p0.addRoundRect(0.0f, paddingTop, max, ln9Var.T + paddingTop, pm.M(8.0f), pm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(ln9Var.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, ln9Var.T + paddingTop);
        }
        boolean n = ln9Var.n();
        char c2 = 2;
        int i4 = 1;
        ArrayList arrayList = ln9Var.H;
        boolean z = n && arrayList.size() >= 2;
        hm0 hm0Var2 = ln9Var.a;
        int M = (hm0Var2 == null ? 0 : hm0Var2.k.size()) > 0 ? pm.M(8.0f) : 0;
        Paint paint = ln9Var.r;
        if (z && (((i2 = ln9Var.d0) == 0 && ln9Var.e0 < 0.0f) || (i2 == arrayList.size() - 1 && ln9Var.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, ln9Var.T + paddingTop, paint);
        }
        int size = arrayList.size();
        ArrayList arrayList2 = ln9Var.K;
        if (size == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = pm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + ln9Var.T);
                on9 on9Var = (on9) arrayList.get(0);
                ImageReceiver imageReceiver = on9Var.b;
                if (on9Var.b()) {
                    imageReceiver.i0(rectF2);
                    imageReceiver.setAlpha(on9Var.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i5 = 0;
        while (i5 < arrayList.size() && i5 < arrayList2.size()) {
            on9 on9Var2 = (on9) arrayList.get(i5);
            RectF rectF3 = (RectF) arrayList2.get(i5);
            if (z) {
                int i6 = i5 == 0 ? M : i3;
                int i7 = i5 == arrayList.size() - i4 ? M : i3;
                int i8 = i5 == arrayList.size() - i4 ? M : i3;
                int i9 = i5 == 0 ? M : i3;
                c = c2;
                on9Var2.a.p0(i6, i7, i8, i9);
                on9Var2.b.p0(i6, i7, i8, i9);
            } else {
                c = c2;
                on9Var2.a.p0(i3, i3, i3, i3);
                on9Var2.b.p0(i3, i3, i3, i3);
            }
            boolean c3 = on9Var2.c();
            ImageReceiver imageReceiver2 = on9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.g0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (on9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = on9Var2.d;
            f47 f47Var = on9Var2.e;
            if (f47Var == null || !f47Var.a()) {
                i = i4;
            } else {
                int M2 = pm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i10 = M2 / 2;
                radialProgress2.o(round - i10, round2 - i10, round + i10, round2 + i10);
                i = 1;
                radialProgress2.n(true, on9Var2.e.f);
                radialProgress2.draw(canvas2);
            }
            f47 f47Var2 = on9Var2.e;
            if (f47Var2 != null && f47Var2.n && on9Var2.c()) {
                rsa spoilerEffect = ln9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = on9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (on9Var2.b()) {
                    imageReceiver3.i0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, ln9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i5++;
            ln9Var = this;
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
        List o = o();
        if (o.isEmpty() || (o.size() == 1 && ((f47) o.get(0)).a == 0)) {
            hm9 hm9Var = this.R;
            hm0 hm0Var = this.a;
            om9 om9Var = hm9Var.a;
            om9Var.m4 = hm0Var;
            om9Var.s3.u(0);
            return;
        }
        if (i < 0 || i >= o.size() || !((f47) o.get(i)).a()) {
            return;
        }
        hm9 hm9Var2 = this.R;
        hm9Var2.a.w2(this.a, (f47) o.get(i));
    }

    public final boolean n() {
        hm0 hm0Var = this.a;
        return hm0Var != null && (hm0Var.b instanceof olc);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List o() {
        boolean z;
        hm0 hm0Var = this.a;
        if (hm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if ((wjcVar instanceof jkc) || (wjcVar instanceof olc)) {
                z = true;
                if (z) {
                    f47 f47Var = hm0Var.g;
                    return f47Var != null ? Collections.singletonList(f47Var) : Collections.EMPTY_LIST;
                }
                ArrayList arrayList = hm0Var.h;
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
            on9 on9Var = (on9) arrayList.get(i);
            on9Var.a.H();
            on9Var.b.H();
            on9Var.a();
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
            on9 on9Var = (on9) arrayList.get(i);
            on9Var.a.J();
            on9Var.b.J();
            on9Var.c = null;
            i++;
        }
        rsa rsaVar = this.Q;
        if (rsaVar != null) {
            rsaVar.b(this);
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
        k45 k45Var;
        ImageView imageView;
        ImageView imageView2;
        ate textSelectionHelper;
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
            int M2 = pm.M(4.0f) + dd8.x(6.0f, size - 1, pm.M(7.0f) * size);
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
                q0.setAlpha((int) loa.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(pm.M(f2) + i + (pm.M(13.0f) * i2), M, (pm.M(1.0f) * max2) + pm.M(2.0f), q0);
            }
            canvas.restore();
        }
        hm9 hm9Var = this.R;
        if (hm9Var != null && (textSelectionHelper = hm9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (k45Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !k45Var.r) {
                    try {
                        k(k45Var.j(width, height));
                    } finally {
                        k45Var.k();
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
        int M = a8i.b(this.a) > 0 ? pm.M(16.0f) : 0;
        this.w.F(paddingLeft - M, paddingRight - M, i5, getPaddingTop() + this.T);
        int M2 = pm.M(6.0f);
        int i7 = i6 - M2;
        ImageView imageView = this.x;
        imageView.layout(i7 - imageView.getMeasuredWidth(), getPaddingTop() + M2, i7, imageView.getMeasuredHeight() + getPaddingTop() + M2);
        int i8 = i7 - M2;
        int measuredWidth = i8 - imageView.getMeasuredWidth();
        ImageView imageView2 = this.y;
        imageView2.layout(measuredWidth - imageView2.getMeasuredWidth(), getPaddingTop() + M2, i8 - imageView.getMeasuredWidth(), imageView.getMeasuredHeight() + getPaddingTop() + M2);
        List o = o();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i9 >= arrayList.size()) {
                return;
            }
            ImageView imageView3 = (ImageView) arrayList.get(i9);
            if (i9 < o.size() && ((f47) o.get(i9)).a != 0) {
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
                                f = vp1.v(r9 - left, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        r77[] r77VarArr;
        int round;
        int i10;
        r77[] r77VarArr2;
        int i11;
        float[] fArr;
        int i12;
        f47 f47Var;
        int i13;
        int i14;
        f47 f47Var2;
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
        float f = n() ? 1.0f : 0.0f;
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
                    on9 on9Var = (on9) arrayList3.get(i21);
                    f47 f47Var3 = on9Var.e;
                    if (f47Var3 == null) {
                        i12 = i20;
                        f47Var = f47Var3;
                        i13 = 0;
                    } else {
                        boolean d = on9Var.d();
                        i12 = i20;
                        f47Var = on9Var.e;
                        i13 = d ? f47Var.k : f47Var.j;
                    }
                    if (f47Var == null) {
                        i14 = 0;
                    } else {
                        boolean d2 = on9Var.d();
                        f47 f47Var4 = on9Var.e;
                        i14 = d2 ? f47Var4.j : f47Var4.k;
                    }
                    fArr2[i21] = (i13 <= 0 || i14 <= 0) ? 1.0f : i13 / i14;
                    i21++;
                    i20 = i12;
                }
                i3 = i20;
                r77[] e = fp9.e(fArr2);
                int i22 = 0;
                for (r77 r77Var : e) {
                    i22 = Math.max(i22, (int) r77Var.d);
                }
                int i23 = i22 + 1;
                float[] fArr3 = new float[i23];
                int length = e.length;
                i4 = paddingLeft;
                int i24 = 0;
                while (i24 < length) {
                    int i25 = i24;
                    r77 r77Var2 = e[i25];
                    int i26 = paddingRight;
                    byte b = r77Var2.c;
                    int i27 = i23;
                    if (b == r77Var2.d) {
                        fArr3[b] = Math.max(fArr3[b], r77Var2.f);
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
                    r77 r77Var3 = e[i29];
                    int i30 = r77Var3.c;
                    int i31 = length2;
                    byte b2 = r77Var3.d;
                    if (i30 != b2) {
                        int i32 = (b2 - i30) + 1;
                        i11 = i29;
                        float[] fArr4 = r77Var3.m;
                        if (fArr4 == null || fArr4.length != i32) {
                            fArr = fArr3;
                            float f3 = r77Var3.f / i32;
                            while (i30 <= r77Var3.d) {
                                fArr[i30] = Math.max(fArr[i30], f3);
                                i30++;
                            }
                            i29 = i11 + 1;
                            length2 = i31;
                            fArr3 = fArr;
                        } else {
                            int i33 = 0;
                            while (i33 < i32) {
                                int i34 = r77Var3.c + i33;
                                int i35 = i33;
                                float[] fArr5 = fArr3;
                                fArr5[i34] = Math.max(fArr3[i34], r77Var3.m[i35]);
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
                    r77 r77Var4 = e[i37];
                    int i38 = iArr[r77Var4.c];
                    int i39 = iArr[r77Var4.d + 1] - i38;
                    int i40 = M2;
                    if (r77Var4.j > 0) {
                        round = Math.round((r2 * max) / 1000.0f);
                        i9 = i39;
                        r77VarArr = e;
                    } else {
                        i9 = i39;
                        int i41 = 0;
                        int i42 = 0;
                        while (i41 < e.length) {
                            if (i41 == i37) {
                                i10 = i41;
                                r77VarArr2 = e;
                            } else {
                                r77 r77Var5 = e[i41];
                                i10 = i41;
                                byte b3 = r77Var5.c;
                                r77VarArr2 = e;
                                byte b4 = r77Var4.c;
                                if (b3 <= b4 && r77Var5.d >= b4 && r77Var5.a < r77Var4.a) {
                                    i42 += r77Var5.e;
                                }
                            }
                            i41 = i10 + 1;
                            e = r77VarArr2;
                        }
                        r77VarArr = e;
                        round = Math.round((i42 * max) / 1000.0f);
                    }
                    arrayList2.add(new RectF(round, i38 + paddingTop, Math.max(0, (r77Var4.l & 2) != 0 ? max - round : Math.round((r77Var4.e * max) / 1000.0f) - i40) + round, Math.max(0, (r77Var4.l & 8) == 0 ? i9 - i40 : i9) + r15));
                    i37++;
                    M2 = i40;
                    iArr = iArr;
                    e = r77VarArr;
                }
                this.U = iArr[i28];
                this.V = max;
                float f5 = 0.0f;
                for (int i43 = 0; i43 < size3; i43++) {
                    on9 on9Var2 = (on9) arrayList3.get(i43);
                    f47 f47Var5 = on9Var2.e;
                    if (f47Var5 == null) {
                        i7 = 0;
                    } else {
                        boolean d3 = on9Var2.d();
                        f47 f47Var6 = on9Var2.e;
                        i7 = d3 ? f47Var6.k : f47Var6.j;
                        f47Var5 = f47Var6;
                    }
                    if (f47Var5 == null) {
                        i8 = 0;
                    } else {
                        boolean d4 = on9Var2.d();
                        f47 f47Var7 = on9Var2.e;
                        i8 = d4 ? f47Var7.j : f47Var7.k;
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
                int M3 = a8i.b(this.a) <= 0 ? pm.M(16.0f) : 0;
                setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.G(i4 - M3, i5 - M3, size2));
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
            on9 on9Var3 = (on9) arrayList3.get(0);
            f47 f47Var8 = on9Var3.e;
            if (f47Var8 == null) {
                f47Var2 = f47Var8;
                i15 = 0;
            } else {
                boolean d5 = on9Var3.d();
                f47Var2 = on9Var3.e;
                i15 = d5 ? f47Var2.k : f47Var2.j;
            }
            if (f47Var2 == null) {
                i16 = 0;
            } else {
                boolean d6 = on9Var3.d();
                f47 f47Var9 = on9Var3.e;
                i16 = d6 ? f47Var9.j : f47Var9.k;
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
        if (a8i.b(this.a) <= 0) {
        }
        setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.G(i4 - M3, i5 - M3, size2));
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
        if (n() && !this.b0.i) {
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
        List o = o();
        while (true) {
            arrayList = this.H;
            if (arrayList.size() >= o.size()) {
                break;
            }
            on9 on9Var = new on9(this, this.n);
            if (this.S) {
                on9Var.a.H();
                on9Var.b.H();
                on9Var.a();
            }
            arrayList.add(on9Var);
        }
        while (arrayList.size() > o.size()) {
            on9 on9Var2 = (on9) of4.o(1, arrayList);
            on9Var2.a.J();
            on9Var2.b.J();
            on9Var2.c = null;
        }
        Object[] objArr = 0;
        for (int i = 0; i < o.size(); i++) {
            on9 on9Var3 = (on9) arrayList.get(i);
            on9Var3.e = (f47) o.get(i);
            on9Var3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView h = h();
            h.setImageResource(R.drawable.iv_media_dots);
            h.setOnClickListener(new in9(this, objArr == true ? 1 : 0));
            addView(h, g2i.e(32, 32, 51));
            arrayList2.add(h);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            ImageView imageView = (ImageView) of4.o(1, arrayList2);
            removeView(imageView);
            this.O.remove(imageView);
            this.P.remove(imageView);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                f47 f47Var = ((on9) arrayList.get(i2)).e;
                if (f47Var != null && f47Var.n) {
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
            int i2 = n() ? R.drawable.iv_media_slideshow : R.drawable.iv_media_collage;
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

    @Override // tue
    public final void updateColors() {
        int i = ave.re;
        wue wueVar = this.n;
        this.r.setColor(ave.u0(i, wueVar));
        this.s.setColor(ave.u0(ave.fg, wueVar));
        gk4 gk4Var = this.w;
        if (gk4Var != null) {
            gk4Var.d();
        }
    }
}
