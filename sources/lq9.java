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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class lq9 extends bm9 implements kvb, stb, lm9 {
    public static Paint n0;
    public final ArrayList E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public final boolean I;
    public final q35 J;
    public final ll2 K;
    public final ArrayList L;
    public final HashMap M;
    public zwa N;
    public hp9 O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final zm V;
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
    public final nvb n;
    public final Paint r;
    public final Paint s;
    public final km9 w;
    public final ImageView x;
    public final ImageView y;

    public lq9(Context context, nvb nvbVar) {
        super(context);
        byte b = 1;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        boolean z = i >= 31 && fma.f();
        this.I = z;
        this.L = new ArrayList();
        this.M = new HashMap();
        this.U = -1;
        this.V = new zm(this, 0L, 320L, n63.h);
        this.k0 = new ArrayList();
        this.l0 = qwb.b;
        this.m0 = new Path();
        this.n = nvbVar;
        setWillNotDraw(false);
        f(0, ul.M(6.0f), 0, ul.M(4.0f));
        km9 km9Var = new km9(context, nvbVar, new n59(this, (byte) 7));
        this.w = km9Var;
        addView(km9Var.a, n0f.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            q35 q35Var = new q35(new n35());
            this.J = q35Var;
            q35Var.k(ul.M(24.0f));
            this.K = new ll2((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(R.drawable.iv_media_add);
        addView(g, n0f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new iq9(this, b));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, n0f.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new iq9(this, (byte) 2));
        updateColors();
    }

    private zwa getSpoilerEffect() {
        zwa zwaVar = null;
        if (this.P) {
            zwa zwaVar2 = this.N;
            if (zwaVar2 == null || !zwaVar2.i) {
                zwaVar = zwaVar2;
            } else {
                this.N = null;
            }
            if (zwaVar == null) {
                zwa e = zwa.e(this);
                this.N = e;
                return e;
            }
        }
        return zwaVar;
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
            this.j0.setInterpolator(n63.h);
            this.j0.addUpdateListener(new n49(this, (byte) 10));
            this.j0.addListener(new vn(this, i2, (byte) 9));
            this.j0.start();
        }
        i = 1;
        int i22 = i + this.a0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.b0, i22 - r7);
        this.j0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.j0.setInterpolator(n63.h);
        this.j0.addUpdateListener(new n49(this, (byte) 10));
        this.j0.addListener(new vn(this, i22, (byte) 9));
        this.j0.start();
    }

    @Override // lm9
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.xe));
        hashSet.add(Integer.valueOf(svb.lg));
    }

    @Override // lm9
    public final void b() {
        this.w.i();
    }

    @Override // bm9
    public final int d() {
        return ul.M(16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.k0;
        nvb nvbVar = this.n;
        int i = this.l0;
        int i2 = qwb.b;
        if (i != i2) {
            this.l0 = i2;
            try {
                int w0 = svb.w0(svb.d6, nvbVar);
                if (getBackground() instanceof vn9) {
                    ((vn9) getBackground()).a(w0);
                }
                int v = svb.v(w0, svb.w0(svb.i6, nvbVar));
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    Drawable drawable = (Drawable) arrayList.get(i3);
                    if (drawable instanceof RippleDrawable) {
                        RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                        if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                            ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                            if (shapeDrawable.getPaint().getColor() != w0) {
                                shapeDrawable.getPaint().setColor(w0);
                                rippleDrawable.setColor(ColorStateList.valueOf(v));
                                rippleDrawable.invalidateSelf();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.F.contains(view)) {
            ql0 ql0Var = this.a;
            if ((ql0Var == null ? 0 : ql0Var.k.size()) > 0) {
                canvas.save();
                this.m0.rewind();
                this.m0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.Q, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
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
            int i = svb.G6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            nvb nvbVar = this.n;
            qwb.s(imageView, i, nvbVar, mode);
            int i2 = svb.d6;
            kg0 Z = svb.Z(svb.w0(i2, nvbVar), svb.v(svb.w0(i2, nvbVar), svb.w0(svb.i6, nvbVar)), 20, 20);
            this.k0.add(Z);
            imageView.setBackground(new xn9(Z));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            q35 q35Var = this.J;
            lm0 lm0Var = new lm0(q35Var, q35Var, q35Var);
            lm0Var.q(this.K);
            lm0Var.s(ul.M(16.0f));
            this.M.put(imageView, lm0Var);
        }
        b7f.a(imageView);
        this.L.add(imageView);
        return imageView;
    }

    @Override // lm9
    public en9 getCaptionEditText() {
        return this.w.a;
    }

    @Override // lm9
    public ql0 getRow() {
        return this.a;
    }

    public final void i(Canvas canvas, ImageView imageView) {
        lm0 lm0Var;
        if (imageView.getVisibility() != 0 || (lm0Var = (lm0) this.M.get(imageView)) == null) {
            return;
        }
        lm0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        lm0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        jm0 jm0Var = lm0Var.j0;
        if (jm0Var != null) {
            jm0Var.h = true;
        }
        lm0Var.draw(canvas);
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    public final void k(Canvas canvas) {
        char c;
        int i;
        ArrayList arrayList;
        ur5 ur5Var;
        int i2;
        lq9 lq9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = lq9Var.getPaddingTop();
        int paddingLeft = lq9Var.getPaddingLeft();
        int i3 = 0;
        int max = Math.max(0, (lq9Var.getWidth() - paddingLeft) - lq9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        ql0 ql0Var = lq9Var.a;
        if ((ql0Var == null ? 0 : ql0Var.k.size()) > 0) {
            lq9Var.m0.rewind();
            lq9Var.m0.addRoundRect(0.0f, paddingTop, max, lq9Var.Q + paddingTop, ul.M(8.0f), ul.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(lq9Var.m0);
        } else {
            canvas2.clipRect(0, paddingTop, max, lq9Var.Q + paddingTop);
        }
        boolean n = lq9Var.n();
        char c2 = 2;
        int i4 = 1;
        ArrayList arrayList2 = lq9Var.E;
        boolean z = n && arrayList2.size() >= 2;
        ql0 ql0Var2 = lq9Var.a;
        int M = (ql0Var2 == null ? 0 : ql0Var2.k.size()) > 0 ? ul.M(8.0f) : 0;
        Paint paint = lq9Var.r;
        if (z && (((i2 = lq9Var.a0) == 0 && lq9Var.b0 < 0.0f) || (i2 == arrayList2.size() - 1 && lq9Var.b0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, lq9Var.Q + paddingTop, paint);
        }
        int size = arrayList2.size();
        ur5 ur5Var2 = null;
        ArrayList arrayList3 = lq9Var.H;
        if (size == 1 && arrayList3.size() == 1) {
            RectF rectF = (RectF) arrayList3.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = ul.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + lq9Var.Q);
                oq9 oq9Var = (oq9) arrayList2.get(0);
                ImageReceiver imageReceiver = oq9Var.b;
                if (oq9Var.b()) {
                    imageReceiver.k0(rectF2);
                    imageReceiver.setAlpha(oq9Var.a.i1);
                    imageReceiver.h(canvas2, null);
                }
            }
        }
        int i5 = 0;
        while (i5 < arrayList2.size() && i5 < arrayList3.size()) {
            oq9 oq9Var2 = (oq9) arrayList2.get(i5);
            RectF rectF3 = (RectF) arrayList3.get(i5);
            if (z) {
                int i6 = i5 == 0 ? M : i3;
                int i7 = i5 == arrayList2.size() - i4 ? M : i3;
                int i8 = i5 == arrayList2.size() - i4 ? M : i3;
                c = c2;
                int i9 = i5 == 0 ? M : i3;
                oq9Var2.a.r0(i6, i7, i8, i9);
                oq9Var2.b.r0(i6, i7, i8, i9);
            } else {
                c = c2;
                oq9Var2.a.r0(i3, i3, i3, i3);
                oq9Var2.b.r0(i3, i3, i3, i3);
            }
            boolean c3 = oq9Var2.c();
            ImageReceiver imageReceiver2 = oq9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.i0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (oq9Var2.c()) {
                imageReceiver2.h(canvas2, ur5Var2);
            }
            RadialProgress2 radialProgress2 = oq9Var2.d;
            e57 e57Var = oq9Var2.e;
            if (e57Var == null || !e57Var.a()) {
                i = 1;
            } else {
                int M2 = ul.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i10 = M2 / 2;
                radialProgress2.p(round - i10, round2 - i10, round + i10, round2 + i10);
                i = 1;
                radialProgress2.o(true, oq9Var2.e.f);
                radialProgress2.draw(canvas2);
            }
            e57 e57Var2 = oq9Var2.e;
            if (e57Var2 != null && e57Var2.n && oq9Var2.c()) {
                zwa spoilerEffect = lq9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = oq9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (oq9Var2.b()) {
                    imageReceiver3.k0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.i1);
                    ur5Var = null;
                    imageReceiver3.h(canvas2, null);
                } else {
                    ur5Var = null;
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    arrayList = arrayList3;
                    spoilerEffect.c(canvas2, lq9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.i1, false);
                } else {
                    arrayList = arrayList3;
                }
                canvas.restore();
            } else {
                arrayList = arrayList3;
                ur5Var = null;
            }
            i5++;
            lq9Var = this;
            canvas2 = canvas;
            arrayList3 = arrayList;
            i4 = i;
            ur5Var2 = ur5Var;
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
        if (o.isEmpty() || (o.size() == 1 && ((e57) o.get(0)).a == 0)) {
            hp9 hp9Var = this.O;
            ql0 ql0Var = this.a;
            op9 op9Var = hp9Var.a;
            op9Var.k4 = ql0Var;
            op9Var.q3.c(0);
            return;
        }
        if (i < 0 || i >= o.size() || !((e57) o.get(i)).a()) {
            return;
        }
        hp9 hp9Var2 = this.O;
        hp9Var2.a.u2(this.a, (e57) o.get(i));
    }

    public final boolean n() {
        ql0 ql0Var = this.a;
        return ql0Var != null && (ql0Var.b instanceof TL_iv.pageBlockSlideshow);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List o() {
        boolean z;
        ql0 ql0Var = this.a;
        if (ql0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow)) {
                z = true;
                if (z) {
                    e57 e57Var = ql0Var.g;
                    return e57Var != null ? Collections.singletonList(e57Var) : Collections.EMPTY_LIST;
                }
                ArrayList arrayList = ql0Var.h;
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
            oq9 oq9Var = (oq9) arrayList.get(i);
            oq9Var.a.I();
            oq9Var.b.I();
            oq9Var.a();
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
            oq9 oq9Var = (oq9) arrayList.get(i);
            oq9Var.a.K();
            oq9Var.b.K();
            oq9Var.c = null;
            i++;
        }
        zwa zwaVar = this.N;
        if (zwaVar != null) {
            zwaVar.b(this);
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
        q35 q35Var;
        ImageView imageView;
        ImageView imageView2;
        ttb textSelectionHelper;
        float f;
        float f2;
        float i;
        int paddingTop = getPaddingTop();
        k(canvas);
        zm zmVar = this.V;
        float f3 = zmVar.c;
        ArrayList arrayList = this.E;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (n0 == null) {
                Paint paint = new Paint(1);
                n0 = paint;
                paint.setColor(-1);
                n0.setShadowLayer(ul.O(3.0f), 0.0f, ul.O(1.0f), TLObject.FLAG_31);
            }
            int size = arrayList.size();
            float M = ul.M(5.0f) + ((getPaddingTop() + this.Q) - ul.M(23.0f));
            int M2 = ul.M(4.0f) + to9.y(6.0f, size - 1, ul.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.a0 + this.b0;
            if (M2 < max) {
                i = ((max - M2) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                float M3 = ul.M(4.0f) + paddingLeft;
                int M4 = ul.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                i = M3 - (Utilities.i(f4 - (((max - ul.M(8.0f)) / 2) / M4), Math.max(0, (size - (r12 << 1)) - 1), 0.0f) * M4);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.Q) - ul.M(f), max + paddingLeft, getPaddingTop() + this.Q);
            for (int i2 = 0; i2 < size; i2++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i2 - f4));
                n0.setAlpha((int) pvb.z(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(ul.M(f2) + i + (ul.M(13.0f) * i2), M, (ul.M(1.0f) * max2) + ul.M(2.0f), n0);
            }
            canvas.restore();
        }
        hp9 hp9Var = this.O;
        if (hp9Var != null && (textSelectionHelper = hp9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S > textSelectionHelper.p0 && S <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.Q, this.s);
            }
        }
        if (this.I && (q35Var = this.J) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !q35Var.r) {
                    try {
                        k(q35Var.h(width, height));
                    } finally {
                        q35Var.i();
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
        if (zmVar.i) {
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
        int M = l6f.b(this.a) > 0 ? ul.M(16.0f) : 0;
        this.w.g(paddingLeft - M, paddingRight - M, i5, getPaddingTop() + this.Q);
        int M2 = ul.M(6.0f);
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
            if (i9 < o.size() && ((e57) o.get(i9)).a != 0) {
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
                            int left = (imageView2.getVisibility() == 0 ? imageView2.getLeft() : imageView.getLeft()) - ul.M(4.0f);
                            if (imageView3.getMeasuredWidth() + i10 > left) {
                                f = iq1.w(r9 - left, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        c97[] c97VarArr;
        int round;
        int i10;
        c97[] c97VarArr2;
        int i11;
        float[] fArr;
        int i12;
        e57 e57Var;
        int i13;
        int i14;
        e57 e57Var2;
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
        zm zmVar = this.V;
        float e = zmVar.e(false, f);
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        int paddingTop = getPaddingTop();
        ArrayList arrayList3 = this.E;
        int size3 = arrayList3.size();
        int i20 = 1;
        if (size3 == 0) {
            i6 = (ul.M(200.0f) - getPaddingTop()) - getPaddingBottom();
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
                    oq9 oq9Var = (oq9) arrayList3.get(i21);
                    e57 e57Var3 = oq9Var.e;
                    if (e57Var3 == null) {
                        i12 = i20;
                        e57Var = e57Var3;
                        i13 = 0;
                    } else {
                        boolean d = oq9Var.d();
                        i12 = i20;
                        e57Var = oq9Var.e;
                        i13 = d ? e57Var.k : e57Var.j;
                    }
                    if (e57Var == null) {
                        i14 = 0;
                    } else {
                        boolean d2 = oq9Var.d();
                        e57 e57Var4 = oq9Var.e;
                        i14 = d2 ? e57Var4.j : e57Var4.k;
                    }
                    fArr2[i21] = (i13 <= 0 || i14 <= 0) ? 1.0f : i13 / i14;
                    i21++;
                    i20 = i12;
                }
                i3 = i20;
                c97[] e2 = gs9.e(fArr2);
                int i22 = 0;
                for (c97 c97Var : e2) {
                    i22 = Math.max(i22, (int) c97Var.d);
                }
                int i23 = i22 + 1;
                float[] fArr3 = new float[i23];
                int length = e2.length;
                i4 = paddingLeft;
                int i24 = 0;
                while (i24 < length) {
                    int i25 = i24;
                    c97 c97Var2 = e2[i25];
                    int i26 = paddingRight;
                    byte b = c97Var2.c;
                    int i27 = i23;
                    if (b == c97Var2.d) {
                        fArr3[b] = Math.max(fArr3[b], c97Var2.f);
                    }
                    i24 = i25 + 1;
                    paddingRight = i26;
                    i23 = i27;
                }
                i5 = paddingRight;
                int i28 = i23;
                int length2 = e2.length;
                int i29 = 0;
                while (i29 < length2) {
                    c97 c97Var3 = e2[i29];
                    int i30 = c97Var3.c;
                    int i31 = length2;
                    byte b2 = c97Var3.d;
                    if (i30 != b2) {
                        int i32 = (b2 - i30) + 1;
                        i11 = i29;
                        float[] fArr4 = c97Var3.m;
                        if (fArr4 == null || fArr4.length != i32) {
                            fArr = fArr3;
                            float f2 = c97Var3.f / i32;
                            while (i30 <= c97Var3.d) {
                                fArr[i30] = Math.max(fArr[i30], f2);
                                i30++;
                            }
                            i29 = i11 + 1;
                            length2 = i31;
                            fArr3 = fArr;
                        } else {
                            int i33 = 0;
                            while (i33 < i32) {
                                int i34 = c97Var3.c + i33;
                                int i35 = i33;
                                float[] fArr5 = fArr3;
                                fArr5[i34] = Math.max(fArr3[i34], c97Var3.m[i35]);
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
                Point point = ul.q;
                float max2 = Math.max(point.x, point.y) * 0.5f;
                int[] iArr = new int[i22 + 2];
                float f3 = 0.0f;
                for (int i36 = 0; i36 <= i22; i36++) {
                    iArr[i36] = Math.round(f3 * max2);
                    f3 += fArr6[i36];
                }
                iArr[i28] = Math.round(f3 * max2);
                int M2 = ul.M(2.0f);
                int i37 = 0;
                while (i37 < e2.length) {
                    c97 c97Var4 = e2[i37];
                    int i38 = iArr[c97Var4.c];
                    int i39 = iArr[c97Var4.d + 1] - i38;
                    int i40 = M2;
                    if (c97Var4.j > 0) {
                        round = Math.round((r2 * max) / 1000.0f);
                        i9 = i39;
                        c97VarArr = e2;
                    } else {
                        i9 = i39;
                        int i41 = 0;
                        int i42 = 0;
                        while (i41 < e2.length) {
                            if (i41 == i37) {
                                i10 = i41;
                                c97VarArr2 = e2;
                            } else {
                                c97 c97Var5 = e2[i41];
                                i10 = i41;
                                byte b3 = c97Var5.c;
                                c97VarArr2 = e2;
                                byte b4 = c97Var4.c;
                                if (b3 <= b4 && c97Var5.d >= b4 && c97Var5.a < c97Var4.a) {
                                    i42 += c97Var5.e;
                                }
                            }
                            i41 = i10 + 1;
                            e2 = c97VarArr2;
                        }
                        c97VarArr = e2;
                        round = Math.round((i42 * max) / 1000.0f);
                    }
                    arrayList2.add(new RectF(round, i38 + paddingTop, Math.max(0, (c97Var4.l & 2) != 0 ? max - round : Math.round((c97Var4.e * max) / 1000.0f) - i40) + round, Math.max(0, (c97Var4.l & 8) == 0 ? i9 - i40 : i9) + r15));
                    i37++;
                    M2 = i40;
                    iArr = iArr;
                    e2 = c97VarArr;
                }
                this.R = iArr[i28];
                this.S = max;
                float f4 = 0.0f;
                for (int i43 = 0; i43 < size3; i43++) {
                    oq9 oq9Var2 = (oq9) arrayList3.get(i43);
                    e57 e57Var5 = oq9Var2.e;
                    if (e57Var5 == null) {
                        i7 = 0;
                    } else {
                        boolean d3 = oq9Var2.d();
                        e57 e57Var6 = oq9Var2.e;
                        i7 = d3 ? e57Var6.k : e57Var6.j;
                        e57Var5 = e57Var6;
                    }
                    if (e57Var5 == null) {
                        i8 = 0;
                    } else {
                        boolean d4 = oq9Var2.d();
                        e57 e57Var7 = oq9Var2.e;
                        i8 = d4 ? e57Var7.j : e57Var7.k;
                    }
                    f4 = ((i7 <= 0 || i8 <= 0) ? 1.0f : i7 / i8) + f4;
                }
                int max3 = (int) (this.S / Math.max(0.5f, f4 / size3));
                Point point2 = ul.q;
                int max4 = (int) (Math.max(point2.x, point2.y) * 0.55f);
                i6 = max3 > max4 ? max4 : max3;
                this.T = i6;
                this.Q = Math.round(ul.W1(e, this.R, i6));
                ArrayList arrayList4 = this.H;
                arrayList4.clear();
                size = arrayList3.size();
                if (size != 0) {
                    int paddingTop2 = getPaddingTop();
                    if (size == i3) {
                        arrayList4.add(new RectF((RectF) arrayList2.get(0)));
                    } else {
                        float f5 = (-this.b0) * this.S;
                        int i44 = 0;
                        while (i44 < size && i44 < arrayList2.size()) {
                            RectF rectF = (RectF) arrayList2.get(i44);
                            float f6 = ((i44 - this.a0) * this.S) + f5;
                            arrayList4.add(new RectF(ul.T1(rectF.left, f6, e), ul.T1(rectF.top, paddingTop2, e), ul.T1(rectF.right, f6 + this.S, e), ul.T1(rectF.bottom, this.T + paddingTop2, e)));
                            i44++;
                            size = size;
                        }
                    }
                }
                int M3 = l6f.b(this.a) <= 0 ? ul.M(16.0f) : 0;
                setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.Q + this.w.h(i4 - M3, i5 - M3, size2));
                this.x.measure(View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
                this.y.measure(View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
                i19 = 0;
                while (true) {
                    arrayList = this.F;
                    if (i19 < arrayList.size()) {
                        break;
                    }
                    ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
                    i19++;
                }
                if (zmVar.i) {
                    return;
                }
                requestLayout();
                return;
            }
            oq9 oq9Var3 = (oq9) arrayList3.get(0);
            e57 e57Var8 = oq9Var3.e;
            if (e57Var8 == null) {
                e57Var2 = e57Var8;
                i15 = 0;
            } else {
                boolean d5 = oq9Var3.d();
                e57Var2 = oq9Var3.e;
                i15 = d5 ? e57Var2.k : e57Var2.j;
            }
            if (e57Var2 == null) {
                i16 = 0;
            } else {
                boolean d6 = oq9Var3.d();
                e57 e57Var9 = oq9Var3.e;
                i16 = d6 ? e57Var9.j : e57Var9.k;
            }
            if (i15 <= 0 || i16 <= 0) {
                M = (ul.M(200.0f) - getPaddingTop()) - getPaddingBottom();
                i17 = max;
            } else {
                i18 = (int) ((max / Math.max(1, i15)) * i16);
                Point point3 = ul.q;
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
        this.Q = Math.round(ul.W1(e, this.R, i6));
        ArrayList arrayList42 = this.H;
        arrayList42.clear();
        size = arrayList3.size();
        if (size != 0) {
        }
        if (l6f.b(this.a) <= 0) {
        }
        setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.Q + this.w.h(i4 - M3, i5 - M3, size2));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
        this.y.measure(View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
        i19 = 0;
        while (true) {
            arrayList = this.F;
            if (i19 < arrayList.size()) {
            }
            ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
            i19++;
        }
        if (zmVar.i) {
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
            oq9 oq9Var = new oq9(this, this.n);
            if (this.P) {
                oq9Var.a.I();
                oq9Var.b.I();
                oq9Var.a();
            }
            arrayList.add(oq9Var);
        }
        while (arrayList.size() > o.size()) {
            oq9 oq9Var2 = (oq9) xg4.l(1, arrayList);
            oq9Var2.a.K();
            oq9Var2.b.K();
            oq9Var2.c = null;
        }
        Object[] objArr = 0;
        for (int i = 0; i < o.size(); i++) {
            oq9 oq9Var3 = (oq9) arrayList.get(i);
            oq9Var3.e = (e57) o.get(i);
            oq9Var3.a();
        }
        while (true) {
            arrayList2 = this.F;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(R.drawable.iv_media_dots);
            g.setOnClickListener(new iq9(this, objArr == true ? 1 : 0));
            addView(g, n0f.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            ImageView imageView = (ImageView) xg4.l(1, arrayList2);
            removeView(imageView);
            this.L.remove(imageView);
            this.M.remove(imageView);
        }
        if (this.N != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                e57 e57Var = ((oq9) arrayList.get(i2)).e;
                if (e57Var != null && e57Var.n) {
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
                ul.N3(imageView, i2);
            } else {
                imageView.setImageResource(i2);
            }
        }
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.xe;
        nvb nvbVar = this.n;
        this.r.setColor(svb.w0(i, nvbVar));
        this.s.setColor(svb.w0(svb.lg, nvbVar));
        km9 km9Var = this.w;
        if (km9Var != null) {
            km9Var.a();
        }
    }
}
