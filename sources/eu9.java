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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class eu9 extends sp9 implements h0c, pyb, cq9 {
    public static Paint n0;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final boolean I;
    public final y55 J;
    public final bm2 K;
    public final ArrayList L;
    public final HashMap M;
    public c1b N;
    public at9 O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final gn V;
    public int W;
    public int a0;
    public float b0;
    public boolean c0;
    public float d0;
    public float e0;
    public int f0;
    public int g0;
    public int h0;
    public VelocityTracker i0;
    public ValueAnimator j0;
    public final ArrayList k0;
    public int l0;
    private final Path m0;
    public final k0c n;
    public final Paint r;
    public final Paint s;
    public final bq9 w;
    public final ImageView x;
    public final ImageView y;

    public eu9(Context context, k0c k0cVar) {
        super(context);
        byte b = 1;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        boolean z = i >= 31 && hqa.f();
        this.I = z;
        this.L = new ArrayList();
        this.M = new HashMap();
        this.U = -1;
        this.V = new gn(this, 0L, 320L, a73.h);
        this.k0 = new ArrayList();
        this.l0 = r1c.b;
        this.m0 = new Path();
        this.n = k0cVar;
        setWillNotDraw(false);
        f(0, bm.M(6.0f), 0, bm.M(4.0f));
        bq9 bq9Var = new bq9(context, k0cVar, new wh8(this, (byte) 11));
        this.w = bq9Var;
        addView(bq9Var.a, n6f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            y55 y55Var = new y55(new u55());
            this.J = y55Var;
            y55Var.m(bm.M(24.0f));
            this.K = new bm2((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(R.drawable.iv_media_add);
        addView(g, n6f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new bu9(this, b));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, n6f.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new bu9(this, (byte) 2));
        updateColors();
    }

    private c1b getSpoilerEffect() {
        c1b c1bVar = null;
        if (this.P) {
            c1b c1bVar2 = this.N;
            if (c1bVar2 == null || !c1bVar2.i) {
                c1bVar = c1bVar2;
            } else {
                this.N = null;
            }
            if (c1bVar == null) {
                c1b e = c1b.e(this);
                this.N = e;
                return e;
            }
        }
        return c1bVar;
    }

    private void settle(float f) {
        int i;
        int size = this.E.size();
        if (f >= 0.0f || this.a0 >= size - 1) {
            i = -1;
            if (f <= 0.0f || this.a0 <= 0) {
                float f2 = this.b0;
                if (f2 <= 0.5f || this.a0 >= size - 1) {
                    if (f2 >= -0.5f || this.a0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i2 = i + this.a0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, i2 - r7);
            this.j0 = ofFloat;
            ofFloat.setDuration(220L);
            this.j0.setInterpolator(a73.h);
            this.j0.addUpdateListener(new s39(this, (byte) 13));
            this.j0.addListener(new eo(this, i2, (byte) 9));
            this.j0.start();
        }
        i = 1;
        int i22 = i + this.a0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b0, i22 - r7);
        this.j0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.j0.setInterpolator(a73.h);
        this.j0.addUpdateListener(new s39(this, (byte) 13));
        this.j0.addListener(new eo(this, i22, (byte) 9));
        this.j0.start();
    }

    @Override // cq9
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.re));
        hashSet.add(Integer.valueOf(p0c.fg));
    }

    @Override // cq9
    public final void b() {
        this.w.i();
    }

    @Override // sp9
    public final int d() {
        return bm.M(16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.k0;
        k0c k0cVar = this.n;
        int i = this.l0;
        int i2 = r1c.b;
        if (i != i2) {
            this.l0 = i2;
            try {
                int u0 = p0c.u0(p0c.X5, k0cVar);
                if (getBackground() instanceof pr9) {
                    ((pr9) getBackground()).a(u0);
                }
                int s = p0c.s(u0, p0c.u0(p0c.c6, k0cVar));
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
                zf4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.F.contains(view)) {
            vl0 vl0Var = this.a;
            if ((vl0Var == null ? 0 : vl0Var.k.size()) > 0) {
                canvas.save();
                this.m0.rewind();
                this.m0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.Q, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
                canvas.clipPath(this.m0);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final ImageView g() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (!this.I || Build.VERSION.SDK_INT < 31) {
            int i = p0c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            k0c k0cVar = this.n;
            r1c.s(imageView, i, k0cVar, mode);
            int i2 = p0c.X5;
            tx9 X = p0c.X(p0c.u0(i2, k0cVar), p0c.s(p0c.u0(i2, k0cVar), p0c.u0(p0c.c6, k0cVar)), 20, 20);
            this.k0.add(X);
            imageView.setBackground(new rr9(X));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            y55 y55Var = this.J;
            qm0 qm0Var = new qm0(y55Var, y55Var, y55Var);
            qm0Var.q(this.K);
            qm0Var.s(bm.M(16.0f));
            this.M.put(imageView, qm0Var);
        }
        bdf.a(imageView);
        this.L.add(imageView);
        return imageView;
    }

    @Override // cq9
    public wq9 getCaptionEditText() {
        return this.w.a;
    }

    @Override // cq9
    public vl0 getRow() {
        return this.a;
    }

    public final void i(Canvas canvas, ImageView imageView) {
        qm0 qm0Var;
        if (imageView.getVisibility() != 0 || (qm0Var = (qm0) this.M.get(imageView)) == null) {
            return;
        }
        qm0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        qm0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        om0 om0Var = qm0Var.h0;
        if (om0Var != null) {
            om0Var.h = true;
        }
        qm0Var.draw(canvas);
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    public final void k(Canvas canvas) {
        char c;
        int i;
        int i2;
        eu9 eu9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = eu9Var.getPaddingTop();
        int paddingLeft = eu9Var.getPaddingLeft();
        int i3 = 0;
        int max = Math.max(0, (eu9Var.getWidth() - paddingLeft) - eu9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        vl0 vl0Var = eu9Var.a;
        if ((vl0Var == null ? 0 : vl0Var.k.size()) > 0) {
            eu9Var.m0.rewind();
            eu9Var.m0.addRoundRect(0.0f, paddingTop, max, eu9Var.Q + paddingTop, bm.M(8.0f), bm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(eu9Var.m0);
        } else {
            canvas2.clipRect(0, paddingTop, max, eu9Var.Q + paddingTop);
        }
        boolean n = eu9Var.n();
        char c2 = 2;
        int i4 = 1;
        ArrayList arrayList = eu9Var.E;
        boolean z = n && arrayList.size() >= 2;
        vl0 vl0Var2 = eu9Var.a;
        int M = (vl0Var2 == null ? 0 : vl0Var2.k.size()) > 0 ? bm.M(8.0f) : 0;
        Paint paint = eu9Var.r;
        if (z && (((i2 = eu9Var.a0) == 0 && eu9Var.b0 < 0.0f) || (i2 == arrayList.size() - 1 && eu9Var.b0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, eu9Var.Q + paddingTop, paint);
        }
        int size = arrayList.size();
        ArrayList arrayList2 = eu9Var.H;
        if (size == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + eu9Var.Q);
                hu9 hu9Var = (hu9) arrayList.get(0);
                ImageReceiver imageReceiver = hu9Var.b;
                if (hu9Var.b()) {
                    imageReceiver.i0(rectF2);
                    imageReceiver.setAlpha(hu9Var.a.i1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i5 = 0;
        while (i5 < arrayList.size() && i5 < arrayList2.size()) {
            hu9 hu9Var2 = (hu9) arrayList.get(i5);
            RectF rectF3 = (RectF) arrayList2.get(i5);
            if (z) {
                int i6 = i5 == 0 ? M : i3;
                int i7 = i5 == arrayList.size() - i4 ? M : i3;
                int i8 = i5 == arrayList.size() - i4 ? M : i3;
                int i9 = i5 == 0 ? M : i3;
                c = c2;
                hu9Var2.a.p0(i6, i7, i8, i9);
                hu9Var2.b.p0(i6, i7, i8, i9);
            } else {
                c = c2;
                hu9Var2.a.p0(i3, i3, i3, i3);
                hu9Var2.b.p0(i3, i3, i3, i3);
            }
            boolean c3 = hu9Var2.c();
            ImageReceiver imageReceiver2 = hu9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.g0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (hu9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = hu9Var2.d;
            a87 a87Var = hu9Var2.e;
            if (a87Var == null || !a87Var.a()) {
                i = i4;
            } else {
                int M2 = bm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i10 = M2 / 2;
                radialProgress2.o(round - i10, round2 - i10, round + i10, round2 + i10);
                i = 1;
                radialProgress2.n(true, hu9Var2.e.f);
                radialProgress2.draw(canvas2);
            }
            a87 a87Var2 = hu9Var2.e;
            if (a87Var2 != null && a87Var2.n && hu9Var2.c()) {
                c1b spoilerEffect = eu9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = hu9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (hu9Var2.b()) {
                    imageReceiver3.i0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.i1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, eu9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.i1, false);
                }
                canvas.restore();
            }
            i5++;
            eu9Var = this;
            canvas2 = canvas;
            i4 = i;
            c2 = c;
            i3 = 0;
        }
        canvas.restore();
    }

    public final void l(int i) {
        if (this.O == null || this.a == null) {
            return;
        }
        List o = o();
        if (o.isEmpty() || (o.size() == 1 && ((a87) o.get(0)).a == 0)) {
            at9 at9Var = this.O;
            vl0 vl0Var = this.a;
            ht9 ht9Var = at9Var.a;
            ht9Var.j4 = vl0Var;
            ht9Var.p3.i(0);
            return;
        }
        if (i < 0 || i >= o.size() || !((a87) o.get(i)).a()) {
            return;
        }
        at9 at9Var2 = this.O;
        at9Var2.a.v2(this.a, (a87) o.get(i));
    }

    public final boolean n() {
        vl0 vl0Var = this.a;
        return vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockSlideshow);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List o() {
        boolean z;
        vl0 vl0Var = this.a;
        if (vl0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow)) {
                z = true;
                if (z) {
                    a87 a87Var = vl0Var.g;
                    return a87Var != null ? Collections.singletonList(a87Var) : Collections.EMPTY_LIST;
                }
                ArrayList arrayList = vl0Var.h;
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
        this.P = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.E;
            if (i >= arrayList.size()) {
                return;
            }
            hu9 hu9Var = (hu9) arrayList.get(i);
            hu9Var.a.H();
            hu9Var.b.H();
            hu9Var.a();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.P = false;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        VelocityTracker velocityTracker = this.i0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.i0 = null;
        }
        this.c0 = false;
        while (true) {
            ArrayList arrayList = this.E;
            if (i >= arrayList.size()) {
                break;
            }
            hu9 hu9Var = (hu9) arrayList.get(i);
            hu9Var.a.J();
            hu9Var.b.J();
            hu9Var.c = null;
            i++;
        }
        c1b c1bVar = this.N;
        if (c1bVar != null) {
            c1bVar.b(this);
            this.N = null;
        }
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.j0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        y55 y55Var;
        ImageView imageView;
        ImageView imageView2;
        qyb textSelectionHelper;
        float f;
        float f2;
        float i;
        int paddingTop = getPaddingTop();
        k(canvas);
        gn gnVar = this.V;
        float f3 = gnVar.c;
        ArrayList arrayList = this.E;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (n0 == null) {
                Paint paint = new Paint(1);
                n0 = paint;
                paint.setColor(-1);
                n0.setShadowLayer(bm.O(3.0f), 0.0f, bm.O(1.0f), TLObject.FLAG_31);
            }
            int size = arrayList.size();
            float M = bm.M(5.0f) + ((getPaddingTop() + this.Q) - bm.M(23.0f));
            int M2 = bm.M(4.0f) + nu9.y(6.0f, size - 1, bm.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.a0 + this.b0;
            if (M2 < max) {
                i = ((max - M2) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                float M3 = bm.M(4.0f) + paddingLeft;
                int M4 = bm.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                i = M3 - (Utilities.i(f4 - (((max - bm.M(8.0f)) / 2) / M4), Math.max(0, (size - (r12 << 1)) - 1), 0.0f) * M4);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.Q) - bm.M(f), max + paddingLeft, getPaddingTop() + this.Q);
            for (int i2 = 0; i2 < size; i2++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i2 - f4));
                n0.setAlpha((int) m0c.z(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(bm.M(f2) + i + (bm.M(13.0f) * i2), M, (bm.M(1.0f) * max2) + bm.M(2.0f), n0);
            }
            canvas.restore();
        }
        at9 at9Var = this.O;
        if (at9Var != null && (textSelectionHelper = at9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.Q, this.s);
            }
        }
        if (this.I && (y55Var = this.J) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !y55Var.r) {
                    try {
                        k(y55Var.j(width, height));
                    } finally {
                        y55Var.k();
                    }
                }
                int i3 = 0;
                while (true) {
                    ArrayList arrayList2 = this.L;
                    int size2 = arrayList2.size();
                    imageView = this.y;
                    imageView2 = this.x;
                    if (i3 >= size2) {
                        break;
                    }
                    ImageView imageView3 = (ImageView) arrayList2.get(i3);
                    if (imageView3 != imageView2 && imageView3 != imageView) {
                        i(canvas, imageView3);
                    }
                    i3++;
                }
                i(canvas, imageView);
                i(canvas, imageView2);
            }
        }
        if (gnVar.i) {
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
        int M = lcf.b(this.a) > 0 ? bm.M(16.0f) : 0;
        this.w.g(paddingLeft - M, paddingRight - M, i5, getPaddingTop() + this.Q);
        int M2 = bm.M(6.0f);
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
            ArrayList arrayList = this.F;
            if (i9 >= arrayList.size()) {
                return;
            }
            ImageView imageView3 = (ImageView) arrayList.get(i9);
            if (i9 < o.size() && ((a87) o.get(i9)).a != 0) {
                ArrayList arrayList2 = this.H;
                if (i9 < arrayList2.size()) {
                    RectF rectF = (RectF) arrayList2.get(i9);
                    if (rectF.right <= 0.0f || rectF.left >= max || rectF.bottom <= getPaddingTop() || rectF.top >= getPaddingTop() + this.Q) {
                        imageView3.setVisibility(8);
                    } else {
                        int i10 = ((int) rectF.left) + M2 + paddingLeft;
                        int i11 = ((int) rectF.top) + M2;
                        imageView3.layout(i10, i11, imageView3.getMeasuredWidth() + i10, imageView3.getMeasuredHeight() + i11);
                        float f = 1.0f;
                        if (this.I) {
                            int left = (imageView2.getVisibility() == 0 ? imageView2.getLeft() : imageView.getLeft()) - bm.M(4.0f);
                            if (imageView3.getMeasuredWidth() + i10 > left) {
                                f = xr1.w(r9 - left, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        xb7[] xb7VarArr;
        int round;
        int i10;
        xb7[] xb7VarArr2;
        int i11;
        float[] fArr;
        int i12;
        a87 a87Var;
        int i13;
        int i14;
        a87 a87Var2;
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
        gn gnVar = this.V;
        float f2 = gnVar.f(false, f);
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        int paddingTop = getPaddingTop();
        ArrayList arrayList3 = this.E;
        int size3 = arrayList3.size();
        int i20 = 1;
        if (size3 == 0) {
            i6 = (bm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
            this.T = i6;
            this.R = i6;
            this.S = max;
            i4 = paddingLeft;
            i5 = paddingRight;
        } else {
            if (size3 != 1) {
                float[] fArr2 = new float[size3];
                int i21 = 0;
                while (i21 < size3) {
                    hu9 hu9Var = (hu9) arrayList3.get(i21);
                    a87 a87Var3 = hu9Var.e;
                    if (a87Var3 == null) {
                        i12 = i20;
                        a87Var = a87Var3;
                        i13 = 0;
                    } else {
                        boolean d = hu9Var.d();
                        i12 = i20;
                        a87Var = hu9Var.e;
                        i13 = d ? a87Var.k : a87Var.j;
                    }
                    if (a87Var == null) {
                        i14 = 0;
                    } else {
                        boolean d2 = hu9Var.d();
                        a87 a87Var4 = hu9Var.e;
                        i14 = d2 ? a87Var4.j : a87Var4.k;
                    }
                    fArr2[i21] = (i13 <= 0 || i14 <= 0) ? 1.0f : i13 / i14;
                    i21++;
                    i20 = i12;
                }
                i3 = i20;
                xb7[] e = aw9.e(fArr2);
                int i22 = 0;
                for (xb7 xb7Var : e) {
                    i22 = Math.max(i22, (int) xb7Var.d);
                }
                int i23 = i22 + 1;
                float[] fArr3 = new float[i23];
                int length = e.length;
                i4 = paddingLeft;
                int i24 = 0;
                while (i24 < length) {
                    int i25 = i24;
                    xb7 xb7Var2 = e[i25];
                    int i26 = paddingRight;
                    byte b = xb7Var2.c;
                    int i27 = i23;
                    if (b == xb7Var2.d) {
                        fArr3[b] = Math.max(fArr3[b], xb7Var2.f);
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
                    xb7 xb7Var3 = e[i29];
                    int i30 = xb7Var3.c;
                    int i31 = length2;
                    byte b2 = xb7Var3.d;
                    if (i30 != b2) {
                        int i32 = (b2 - i30) + 1;
                        i11 = i29;
                        float[] fArr4 = xb7Var3.m;
                        if (fArr4 == null || fArr4.length != i32) {
                            fArr = fArr3;
                            float f3 = xb7Var3.f / i32;
                            while (i30 <= xb7Var3.d) {
                                fArr[i30] = Math.max(fArr[i30], f3);
                                i30++;
                            }
                            i29 = i11 + 1;
                            length2 = i31;
                            fArr3 = fArr;
                        } else {
                            int i33 = 0;
                            while (i33 < i32) {
                                int i34 = xb7Var3.c + i33;
                                int i35 = i33;
                                float[] fArr5 = fArr3;
                                fArr5[i34] = Math.max(fArr3[i34], xb7Var3.m[i35]);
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
                Point point = bm.q;
                float max2 = Math.max(point.x, point.y) * 0.5f;
                int[] iArr = new int[i22 + 2];
                float f4 = 0.0f;
                for (int i36 = 0; i36 <= i22; i36++) {
                    iArr[i36] = Math.round(f4 * max2);
                    f4 += fArr6[i36];
                }
                iArr[i28] = Math.round(f4 * max2);
                int M2 = bm.M(2.0f);
                int i37 = 0;
                while (i37 < e.length) {
                    xb7 xb7Var4 = e[i37];
                    int i38 = iArr[xb7Var4.c];
                    int i39 = iArr[xb7Var4.d + 1] - i38;
                    int i40 = M2;
                    if (xb7Var4.j > 0) {
                        round = Math.round((r2 * max) / 1000.0f);
                        i9 = i39;
                        xb7VarArr = e;
                    } else {
                        i9 = i39;
                        int i41 = 0;
                        int i42 = 0;
                        while (i41 < e.length) {
                            if (i41 == i37) {
                                i10 = i41;
                                xb7VarArr2 = e;
                            } else {
                                xb7 xb7Var5 = e[i41];
                                i10 = i41;
                                byte b3 = xb7Var5.c;
                                xb7VarArr2 = e;
                                byte b4 = xb7Var4.c;
                                if (b3 <= b4 && xb7Var5.d >= b4 && xb7Var5.a < xb7Var4.a) {
                                    i42 += xb7Var5.e;
                                }
                            }
                            i41 = i10 + 1;
                            e = xb7VarArr2;
                        }
                        xb7VarArr = e;
                        round = Math.round((i42 * max) / 1000.0f);
                    }
                    arrayList2.add(new RectF(round, i38 + paddingTop, Math.max(0, (xb7Var4.l & 2) != 0 ? max - round : Math.round((xb7Var4.e * max) / 1000.0f) - i40) + round, Math.max(0, (xb7Var4.l & 8) == 0 ? i9 - i40 : i9) + r15));
                    i37++;
                    M2 = i40;
                    iArr = iArr;
                    e = xb7VarArr;
                }
                this.R = iArr[i28];
                this.S = max;
                float f5 = 0.0f;
                for (int i43 = 0; i43 < size3; i43++) {
                    hu9 hu9Var2 = (hu9) arrayList3.get(i43);
                    a87 a87Var5 = hu9Var2.e;
                    if (a87Var5 == null) {
                        i7 = 0;
                    } else {
                        boolean d3 = hu9Var2.d();
                        a87 a87Var6 = hu9Var2.e;
                        i7 = d3 ? a87Var6.k : a87Var6.j;
                        a87Var5 = a87Var6;
                    }
                    if (a87Var5 == null) {
                        i8 = 0;
                    } else {
                        boolean d4 = hu9Var2.d();
                        a87 a87Var7 = hu9Var2.e;
                        i8 = d4 ? a87Var7.j : a87Var7.k;
                    }
                    f5 = ((i7 <= 0 || i8 <= 0) ? 1.0f : i7 / i8) + f5;
                }
                int max3 = (int) (this.S / Math.max(0.5f, f5 / size3));
                Point point2 = bm.q;
                int max4 = (int) (Math.max(point2.x, point2.y) * 0.55f);
                i6 = max3 > max4 ? max4 : max3;
                this.T = i6;
                this.Q = Math.round(bm.Y1(f2, this.R, i6));
                ArrayList arrayList4 = this.H;
                arrayList4.clear();
                size = arrayList3.size();
                if (size != 0) {
                    int paddingTop2 = getPaddingTop();
                    if (size == i3) {
                        arrayList4.add(new RectF((RectF) arrayList2.get(0)));
                    } else {
                        float f6 = (-this.b0) * this.S;
                        int i44 = 0;
                        while (i44 < size && i44 < arrayList2.size()) {
                            RectF rectF = (RectF) arrayList2.get(i44);
                            float f7 = ((i44 - this.a0) * this.S) + f6;
                            arrayList4.add(new RectF(bm.V1(rectF.left, f7, f2), bm.V1(rectF.top, paddingTop2, f2), bm.V1(rectF.right, f7 + this.S, f2), bm.V1(rectF.bottom, this.T + paddingTop2, f2)));
                            i44++;
                            size = size;
                        }
                    }
                }
                int M3 = lcf.b(this.a) <= 0 ? bm.M(16.0f) : 0;
                setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.Q + this.w.h(i4 - M3, i5 - M3, size2));
                this.x.measure(View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                this.y.measure(View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                i19 = 0;
                while (true) {
                    arrayList = this.F;
                    if (i19 < arrayList.size()) {
                        break;
                    }
                    ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
                    i19++;
                }
                if (gnVar.i) {
                    return;
                }
                requestLayout();
                return;
            }
            hu9 hu9Var3 = (hu9) arrayList3.get(0);
            a87 a87Var8 = hu9Var3.e;
            if (a87Var8 == null) {
                a87Var2 = a87Var8;
                i15 = 0;
            } else {
                boolean d5 = hu9Var3.d();
                a87Var2 = hu9Var3.e;
                i15 = d5 ? a87Var2.k : a87Var2.j;
            }
            if (a87Var2 == null) {
                i16 = 0;
            } else {
                boolean d6 = hu9Var3.d();
                a87 a87Var9 = hu9Var3.e;
                i16 = d6 ? a87Var9.j : a87Var9.k;
            }
            if (i15 <= 0 || i16 <= 0) {
                M = (bm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
                i17 = max;
            } else {
                i18 = (int) ((max / Math.max(1, i15)) * i16);
                Point point3 = bm.q;
                M = (int) (Math.max(point3.x, point3.y) * 0.55f);
                if (i18 > M) {
                    i17 = (int) ((M / Math.max(1, i16)) * i15);
                } else {
                    i17 = max;
                    arrayList2.add(new RectF((max - i17) / 2, paddingTop, r4 + i17, paddingTop + i18));
                    this.R = i18;
                    this.S = i17;
                    this.T = i18;
                    i4 = paddingLeft;
                    i5 = paddingRight;
                    i6 = i18;
                }
            }
            i18 = M;
            arrayList2.add(new RectF((max - i17) / 2, paddingTop, r4 + i17, paddingTop + i18));
            this.R = i18;
            this.S = i17;
            this.T = i18;
            i4 = paddingLeft;
            i5 = paddingRight;
            i6 = i18;
        }
        i3 = 1;
        this.Q = Math.round(bm.Y1(f2, this.R, i6));
        ArrayList arrayList42 = this.H;
        arrayList42.clear();
        size = arrayList3.size();
        if (size != 0) {
        }
        if (lcf.b(this.a) <= 0) {
        }
        setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.Q + this.w.h(i4 - M3, i5 - M3, size2));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
        this.y.measure(View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
        i19 = 0;
        while (true) {
            arrayList = this.F;
            if (i19 < arrayList.size()) {
            }
            ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
            i19++;
        }
        if (gnVar.i) {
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
        boolean z = y >= ((float) getPaddingTop()) && y < ((float) (getPaddingTop() + this.Q));
        int i2 = -1;
        if (n() && !this.V.i) {
            ArrayList arrayList = this.E;
            if (arrayList.size() >= 2) {
                if (actionMasked == 0) {
                    if (!z) {
                        return super.onTouchEvent(motionEvent);
                    }
                    if (this.f0 == 0) {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                        this.f0 = viewConfiguration.getScaledTouchSlop();
                        this.g0 = viewConfiguration.getScaledMinimumFlingVelocity();
                        this.h0 = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                    this.d0 = x;
                    this.e0 = y;
                    this.c0 = false;
                    VelocityTracker velocityTracker = this.i0;
                    if (velocityTracker == null) {
                        this.i0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    this.i0.addMovement(motionEvent);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ValueAnimator valueAnimator = this.j0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.j0 = null;
                    }
                    this.U = this.a0;
                    return true;
                }
                float f = 0.0f;
                if (actionMasked != 2) {
                    if (actionMasked == 1) {
                        VelocityTracker velocityTracker2 = this.i0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            this.i0.computeCurrentVelocity(1000, this.h0);
                            float xVelocity = this.i0.getXVelocity();
                            float yVelocity = this.i0.getYVelocity();
                            if (Math.abs(xVelocity) >= this.g0 && Math.abs(xVelocity) > Math.abs(yVelocity)) {
                                f = xVelocity;
                            }
                        }
                    }
                    VelocityTracker velocityTracker3 = this.i0;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.i0 = null;
                    }
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (this.c0) {
                        this.c0 = false;
                        settle(f);
                    } else if (actionMasked == 1) {
                        int i3 = this.U;
                        int i4 = this.a0;
                        if (i3 == i4) {
                            l(i4);
                        }
                    }
                    this.U = -1;
                    return true;
                }
                VelocityTracker velocityTracker4 = this.i0;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                float f2 = x - this.d0;
                float f3 = y - this.e0;
                if (!this.c0 && Math.abs(f2) > this.f0 && Math.abs(f2) > Math.abs(f3)) {
                    this.c0 = true;
                    this.U = -1;
                }
                if (this.c0) {
                    float f4 = (-f2) / this.S;
                    int i5 = this.a0;
                    if (i5 == 0 && f4 < 0.0f) {
                        f4 *= 0.3f;
                    }
                    if (i5 == arrayList.size() - 1 && f4 > 0.0f) {
                        f4 *= 0.3f;
                    }
                    this.b0 = f4;
                    requestLayout();
                    invalidate();
                    return true;
                }
            }
        }
        ArrayList arrayList2 = this.H;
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
            this.U = i2;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.U = -1;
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
            int i7 = this.U;
            if (i6 == i7) {
                l(i7);
            }
        }
        boolean z2 = this.U != -1 || z;
        this.U = -1;
        return z2 || super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List o = o();
        while (true) {
            arrayList = this.E;
            if (arrayList.size() >= o.size()) {
                break;
            }
            hu9 hu9Var = new hu9(this, this.n);
            if (this.P) {
                hu9Var.a.H();
                hu9Var.b.H();
                hu9Var.a();
            }
            arrayList.add(hu9Var);
        }
        while (arrayList.size() > o.size()) {
            hu9 hu9Var2 = (hu9) ho4.l(1, arrayList);
            hu9Var2.a.J();
            hu9Var2.b.J();
            hu9Var2.c = null;
        }
        Object[] objArr = 0;
        for (int i = 0; i < o.size(); i++) {
            hu9 hu9Var3 = (hu9) arrayList.get(i);
            hu9Var3.e = (a87) o.get(i);
            hu9Var3.a();
        }
        while (true) {
            arrayList2 = this.F;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(R.drawable.iv_media_dots);
            g.setOnClickListener(new bu9(this, objArr == true ? 1 : 0));
            addView(g, n6f.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            ImageView imageView = (ImageView) ho4.l(1, arrayList2);
            removeView(imageView);
            this.L.remove(imageView);
            this.M.remove(imageView);
        }
        if (this.N != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                a87 a87Var = ((hu9) arrayList.get(i2)).e;
                if (a87Var != null && a87Var.n) {
                    return;
                }
            }
            this.N.b(this);
            this.N = null;
        }
    }

    public final void q(boolean z) {
        boolean z2 = this.E.size() >= 2;
        int i = z2 ? 0 : 8;
        ImageView imageView = this.y;
        imageView.setVisibility(i);
        if (z2) {
            int i2 = n() ? R.drawable.iv_media_slideshow : R.drawable.iv_media_collage;
            if (i2 == this.W) {
                return;
            }
            this.W = i2;
            if (z) {
                bm.P3(imageView, i2);
            } else {
                imageView.setImageResource(i2);
            }
        }
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.re;
        k0c k0cVar = this.n;
        this.r.setColor(p0c.u0(i, k0cVar));
        this.s.setColor(p0c.u0(p0c.fg, k0cVar));
        bq9 bq9Var = this.w;
        if (bq9Var != null) {
            bq9Var.a();
        }
    }
}
