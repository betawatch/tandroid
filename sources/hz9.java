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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class hz9 extends uu9 implements c6c, j4c, ev9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final ca5 M;
    public final c5g N;
    public final ArrayList O;
    public final HashMap P;
    public a7b Q;
    public dy9 R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public final hn b0;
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
    public final f6c n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final dv9 w;
    public final ImageView x;
    public final ImageView y;

    public hz9(Context context, f6c f6cVar) {
        super(context);
        byte b = 1;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        boolean z = i >= 31 && hwa.f();
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new hn(this, 0L, 320L, i83.h);
        this.n0 = new ArrayList();
        this.o0 = m7c.b;
        this.p0 = new Path();
        this.n = f6cVar;
        setWillNotDraw(false);
        f(0, cm.M(6.0f), 0, cm.M(4.0f));
        dv9 dv9Var = new dv9(context, f6cVar, new kf8(this, (byte) 17));
        this.w = dv9Var;
        addView(dv9Var.a, zdf.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            ca5 ca5Var = new ca5(new y95());
            this.M = ca5Var;
            ca5Var.k(cm.M(24.0f));
            this.N = new c5g((byte) 25);
        }
        ImageView g = g();
        this.x = g;
        g.setImageResource(R.drawable.iv_media_add);
        addView(g, zdf.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        g.setOnClickListener(new ez9(this, b));
        ImageView g2 = g();
        this.y = g2;
        g2.setVisibility(8);
        addView(g2, zdf.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        g2.setOnClickListener(new ez9(this, (byte) 2));
        updateColors();
    }

    private a7b getSpoilerEffect() {
        a7b a7bVar = null;
        if (this.S) {
            a7b a7bVar2 = this.Q;
            if (a7bVar2 == null || !a7bVar2.i) {
                a7bVar = a7bVar2;
            } else {
                this.Q = null;
            }
            if (a7bVar == null) {
                a7b e = a7b.e(this);
                this.Q = e;
                return e;
            }
        }
        return a7bVar;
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
            this.m0.setInterpolator(i83.h);
            this.m0.addUpdateListener(new v79(this, (byte) 14));
            this.m0.addListener(new fo(this, i2, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i22 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i22 - r7);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(i83.h);
        this.m0.addUpdateListener(new v79(this, (byte) 14));
        this.m0.addListener(new fo(this, i22, (byte) 9));
        this.m0.start();
    }

    @Override // ev9
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.re));
        hashSet.add(Integer.valueOf(j6c.fg));
    }

    @Override // ev9
    public final void b() {
        this.w.i();
    }

    @Override // uu9
    public final int d() {
        return cm.M(16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.n0;
        f6c f6cVar = this.n;
        int i = this.o0;
        int i2 = m7c.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = j6c.u0(j6c.X5, f6cVar);
                if (getBackground() instanceof qw9) {
                    ((qw9) getBackground()).a(u0);
                }
                int s = j6c.s(u0, j6c.u0(j6c.c6, f6cVar));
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
                pj4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.I.contains(view)) {
            mm0 mm0Var = this.a;
            if ((mm0Var == null ? 0 : mm0Var.k.size()) > 0) {
                canvas.save();
                this.p0.rewind();
                this.p0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.T, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
                canvas.clipPath(this.p0);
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
        if (!this.L || Build.VERSION.SDK_INT < 31) {
            int i = j6c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            f6c f6cVar = this.n;
            m7c.s(imageView, i, f6cVar, mode);
            int i2 = j6c.X5;
            w2a W = j6c.W(j6c.u0(i2, f6cVar), j6c.s(j6c.u0(i2, f6cVar), j6c.u0(j6c.c6, f6cVar)), 20, 20);
            this.n0.add(W);
            imageView.setBackground(new sw9(W));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            ca5 ca5Var = this.M;
            hn0 hn0Var = new hn0(ca5Var, ca5Var, ca5Var);
            hn0Var.q(this.N);
            hn0Var.s(cm.M(16.0f));
            this.P.put(imageView, hn0Var);
        }
        nkf.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    @Override // ev9
    public yv9 getCaptionEditText() {
        return this.w.a;
    }

    @Override // ev9
    public mm0 getRow() {
        return this.a;
    }

    public final void h(Canvas canvas, ImageView imageView) {
        hn0 hn0Var;
        if (imageView.getVisibility() != 0 || (hn0Var = (hn0) this.P.get(imageView)) == null) {
            return;
        }
        hn0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        hn0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        fn0 fn0Var = hn0Var.m0;
        if (fn0Var != null) {
            fn0Var.h = true;
        }
        hn0Var.draw(canvas);
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    public final void k(Canvas canvas) {
        char c;
        int i;
        int i2;
        hz9 hz9Var = this;
        Canvas canvas2 = canvas;
        int paddingTop = hz9Var.getPaddingTop();
        int paddingLeft = hz9Var.getPaddingLeft();
        int i3 = 0;
        int max = Math.max(0, (hz9Var.getWidth() - paddingLeft) - hz9Var.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        mm0 mm0Var = hz9Var.a;
        if ((mm0Var == null ? 0 : mm0Var.k.size()) > 0) {
            hz9Var.p0.rewind();
            hz9Var.p0.addRoundRect(0.0f, paddingTop, max, hz9Var.T + paddingTop, cm.M(8.0f), cm.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(hz9Var.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, hz9Var.T + paddingTop);
        }
        boolean m = hz9Var.m();
        char c2 = 2;
        int i4 = 1;
        ArrayList arrayList = hz9Var.H;
        boolean z = m && arrayList.size() >= 2;
        mm0 mm0Var2 = hz9Var.a;
        int M = (mm0Var2 == null ? 0 : mm0Var2.k.size()) > 0 ? cm.M(8.0f) : 0;
        Paint paint = hz9Var.r;
        if (z && (((i2 = hz9Var.d0) == 0 && hz9Var.e0 < 0.0f) || (i2 == arrayList.size() - 1 && hz9Var.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, hz9Var.T + paddingTop, paint);
        }
        int size = arrayList.size();
        ArrayList arrayList2 = hz9Var.K;
        if (size == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = cm.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + hz9Var.T);
                kz9 kz9Var = (kz9) arrayList.get(0);
                ImageReceiver imageReceiver = kz9Var.b;
                if (kz9Var.b()) {
                    imageReceiver.j0(rectF2);
                    imageReceiver.setAlpha(kz9Var.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i5 = 0;
        while (i5 < arrayList.size() && i5 < arrayList2.size()) {
            kz9 kz9Var2 = (kz9) arrayList.get(i5);
            RectF rectF3 = (RectF) arrayList2.get(i5);
            if (z) {
                int i6 = i5 == 0 ? M : i3;
                int i7 = i5 == arrayList.size() - i4 ? M : i3;
                int i8 = i5 == arrayList.size() - i4 ? M : i3;
                int i9 = i5 == 0 ? M : i3;
                c = c2;
                kz9Var2.a.q0(i6, i7, i8, i9);
                kz9Var2.b.q0(i6, i7, i8, i9);
            } else {
                c = c2;
                kz9Var2.a.q0(i3, i3, i3, i3);
                kz9Var2.b.q0(i3, i3, i3, i3);
            }
            boolean c3 = kz9Var2.c();
            ImageReceiver imageReceiver2 = kz9Var2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.h0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (kz9Var2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = kz9Var2.d;
            nc7 nc7Var = kz9Var2.e;
            if (nc7Var == null || !nc7Var.a()) {
                i = i4;
            } else {
                int M2 = cm.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i10 = M2 / 2;
                radialProgress2.o(round - i10, round2 - i10, round + i10, round2 + i10);
                i = 1;
                radialProgress2.n(true, kz9Var2.e.f);
                radialProgress2.draw(canvas2);
            }
            nc7 nc7Var2 = kz9Var2.e;
            if (nc7Var2 != null && nc7Var2.n && kz9Var2.c()) {
                a7b spoilerEffect = hz9Var.getSpoilerEffect();
                ImageReceiver imageReceiver3 = kz9Var2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (kz9Var2.b()) {
                    imageReceiver3.j0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, hz9Var, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i5++;
            hz9Var = this;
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
        if (o.isEmpty() || (o.size() == 1 && ((nc7) o.get(0)).a == 0)) {
            dy9 dy9Var = this.R;
            mm0 mm0Var = this.a;
            ky9 ky9Var = dy9Var.a;
            ky9Var.n4 = mm0Var;
            ky9Var.t3.m(0);
            return;
        }
        if (i < 0 || i >= o.size() || !((nc7) o.get(i)).a()) {
            return;
        }
        dy9 dy9Var2 = this.R;
        dy9Var2.a.u2(this.a, (nc7) o.get(i));
    }

    public final boolean m() {
        mm0 mm0Var = this.a;
        return mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockSlideshow);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List o() {
        boolean z;
        mm0 mm0Var = this.a;
        if (mm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow)) {
                z = true;
                if (z) {
                    nc7 nc7Var = mm0Var.g;
                    return nc7Var != null ? Collections.singletonList(nc7Var) : Collections.EMPTY_LIST;
                }
                ArrayList arrayList = mm0Var.h;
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
            kz9 kz9Var = (kz9) arrayList.get(i);
            kz9Var.a.H();
            kz9Var.b.H();
            kz9Var.a();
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
            kz9 kz9Var = (kz9) arrayList.get(i);
            kz9Var.a.J();
            kz9Var.b.J();
            kz9Var.c = null;
            i++;
        }
        a7b a7bVar = this.Q;
        if (a7bVar != null) {
            a7bVar.b(this);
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
        ca5 ca5Var;
        ImageView imageView;
        ImageView imageView2;
        k4c textSelectionHelper;
        float f;
        float f2;
        float i;
        int paddingTop = getPaddingTop();
        k(canvas);
        hn hnVar = this.b0;
        float f3 = hnVar.c;
        ArrayList arrayList = this.H;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (q0 == null) {
                Paint paint = new Paint(1);
                q0 = paint;
                paint.setColor(-1);
                q0.setShadowLayer(cm.O(3.0f), 0.0f, cm.O(1.0f), TLObject.FLAG_31);
            }
            int size = arrayList.size();
            float M = cm.M(5.0f) + ((getPaddingTop() + this.T) - cm.M(23.0f));
            int M2 = cm.M(4.0f) + le9.y(6.0f, size - 1, cm.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.d0 + this.e0;
            if (M2 < max) {
                i = ((max - M2) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                float M3 = cm.M(4.0f) + paddingLeft;
                int M4 = cm.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                i = M3 - (Utilities.i(f4 - (((max - cm.M(8.0f)) / 2) / M4), Math.max(0, (size - (r12 << 1)) - 1), 0.0f) * M4);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.T) - cm.M(f), max + paddingLeft, getPaddingTop() + this.T);
            for (int i2 = 0; i2 < size; i2++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i2 - f4));
                q0.setAlpha((int) cyb.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(cm.M(f2) + i + (cm.M(13.0f) * i2), M, (cm.M(1.0f) * max2) + cm.M(2.0f), q0);
            }
            canvas.restore();
        }
        dy9 dy9Var = this.R;
        if (dy9Var != null && (textSelectionHelper = dy9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (ca5Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !ca5Var.r) {
                    try {
                        k(ca5Var.h(width, height));
                    } finally {
                        ca5Var.i();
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
                        h(canvas, imageView3);
                    }
                    i3++;
                }
                h(canvas, imageView);
                h(canvas, imageView2);
            }
        }
        if (hnVar.i) {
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
        int M = xjf.b(this.a) > 0 ? cm.M(16.0f) : 0;
        this.w.g(paddingLeft - M, paddingRight - M, i5, getPaddingTop() + this.T);
        int M2 = cm.M(6.0f);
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
            if (i9 < o.size() && ((nc7) o.get(i9)).a != 0) {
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
                            int left = (imageView2.getVisibility() == 0 ? imageView2.getLeft() : imageView.getLeft()) - cm.M(4.0f);
                            if (imageView3.getMeasuredWidth() + i10 > left) {
                                f = fr1.v(r9 - left, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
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
        mg7[] mg7VarArr;
        int round;
        int i10;
        mg7[] mg7VarArr2;
        int i11;
        float[] fArr;
        int i12;
        nc7 nc7Var;
        int i13;
        int i14;
        nc7 nc7Var2;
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
        hn hnVar = this.b0;
        float e = hnVar.e(false, f);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        int paddingTop = getPaddingTop();
        ArrayList arrayList3 = this.H;
        int size3 = arrayList3.size();
        int i20 = 1;
        if (size3 == 0) {
            i6 = (cm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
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
                    kz9 kz9Var = (kz9) arrayList3.get(i21);
                    nc7 nc7Var3 = kz9Var.e;
                    if (nc7Var3 == null) {
                        i12 = i20;
                        nc7Var = nc7Var3;
                        i13 = 0;
                    } else {
                        boolean d = kz9Var.d();
                        i12 = i20;
                        nc7Var = kz9Var.e;
                        i13 = d ? nc7Var.k : nc7Var.j;
                    }
                    if (nc7Var == null) {
                        i14 = 0;
                    } else {
                        boolean d2 = kz9Var.d();
                        nc7 nc7Var4 = kz9Var.e;
                        i14 = d2 ? nc7Var4.j : nc7Var4.k;
                    }
                    fArr2[i21] = (i13 <= 0 || i14 <= 0) ? 1.0f : i13 / i14;
                    i21++;
                    i20 = i12;
                }
                i3 = i20;
                mg7[] e2 = d1a.e(fArr2);
                int i22 = 0;
                for (mg7 mg7Var : e2) {
                    i22 = Math.max(i22, (int) mg7Var.d);
                }
                int i23 = i22 + 1;
                float[] fArr3 = new float[i23];
                int length = e2.length;
                i4 = paddingLeft;
                int i24 = 0;
                while (i24 < length) {
                    int i25 = i24;
                    mg7 mg7Var2 = e2[i25];
                    int i26 = paddingRight;
                    byte b = mg7Var2.c;
                    int i27 = i23;
                    if (b == mg7Var2.d) {
                        fArr3[b] = Math.max(fArr3[b], mg7Var2.f);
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
                    mg7 mg7Var3 = e2[i29];
                    int i30 = mg7Var3.c;
                    int i31 = length2;
                    byte b2 = mg7Var3.d;
                    if (i30 != b2) {
                        int i32 = (b2 - i30) + 1;
                        i11 = i29;
                        float[] fArr4 = mg7Var3.m;
                        if (fArr4 == null || fArr4.length != i32) {
                            fArr = fArr3;
                            float f2 = mg7Var3.f / i32;
                            while (i30 <= mg7Var3.d) {
                                fArr[i30] = Math.max(fArr[i30], f2);
                                i30++;
                            }
                            i29 = i11 + 1;
                            length2 = i31;
                            fArr3 = fArr;
                        } else {
                            int i33 = 0;
                            while (i33 < i32) {
                                int i34 = mg7Var3.c + i33;
                                int i35 = i33;
                                float[] fArr5 = fArr3;
                                fArr5[i34] = Math.max(fArr3[i34], mg7Var3.m[i35]);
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
                Point point = cm.q;
                float max2 = Math.max(point.x, point.y) * 0.5f;
                int[] iArr = new int[i22 + 2];
                float f3 = 0.0f;
                for (int i36 = 0; i36 <= i22; i36++) {
                    iArr[i36] = Math.round(f3 * max2);
                    f3 += fArr6[i36];
                }
                iArr[i28] = Math.round(f3 * max2);
                int M2 = cm.M(2.0f);
                int i37 = 0;
                while (i37 < e2.length) {
                    mg7 mg7Var4 = e2[i37];
                    int i38 = iArr[mg7Var4.c];
                    int i39 = iArr[mg7Var4.d + 1] - i38;
                    int i40 = M2;
                    if (mg7Var4.j > 0) {
                        round = Math.round((r2 * max) / 1000.0f);
                        i9 = i39;
                        mg7VarArr = e2;
                    } else {
                        i9 = i39;
                        int i41 = 0;
                        int i42 = 0;
                        while (i41 < e2.length) {
                            if (i41 == i37) {
                                i10 = i41;
                                mg7VarArr2 = e2;
                            } else {
                                mg7 mg7Var5 = e2[i41];
                                i10 = i41;
                                byte b3 = mg7Var5.c;
                                mg7VarArr2 = e2;
                                byte b4 = mg7Var4.c;
                                if (b3 <= b4 && mg7Var5.d >= b4 && mg7Var5.a < mg7Var4.a) {
                                    i42 += mg7Var5.e;
                                }
                            }
                            i41 = i10 + 1;
                            e2 = mg7VarArr2;
                        }
                        mg7VarArr = e2;
                        round = Math.round((i42 * max) / 1000.0f);
                    }
                    arrayList2.add(new RectF(round, i38 + paddingTop, Math.max(0, (mg7Var4.l & 2) != 0 ? max - round : Math.round((mg7Var4.e * max) / 1000.0f) - i40) + round, Math.max(0, (mg7Var4.l & 8) == 0 ? i9 - i40 : i9) + r15));
                    i37++;
                    M2 = i40;
                    iArr = iArr;
                    e2 = mg7VarArr;
                }
                this.U = iArr[i28];
                this.V = max;
                float f4 = 0.0f;
                for (int i43 = 0; i43 < size3; i43++) {
                    kz9 kz9Var2 = (kz9) arrayList3.get(i43);
                    nc7 nc7Var5 = kz9Var2.e;
                    if (nc7Var5 == null) {
                        i7 = 0;
                    } else {
                        boolean d3 = kz9Var2.d();
                        nc7 nc7Var6 = kz9Var2.e;
                        i7 = d3 ? nc7Var6.k : nc7Var6.j;
                        nc7Var5 = nc7Var6;
                    }
                    if (nc7Var5 == null) {
                        i8 = 0;
                    } else {
                        boolean d4 = kz9Var2.d();
                        nc7 nc7Var7 = kz9Var2.e;
                        i8 = d4 ? nc7Var7.j : nc7Var7.k;
                    }
                    f4 = ((i7 <= 0 || i8 <= 0) ? 1.0f : i7 / i8) + f4;
                }
                int max3 = (int) (this.V / Math.max(0.5f, f4 / size3));
                Point point2 = cm.q;
                int max4 = (int) (Math.max(point2.x, point2.y) * 0.55f);
                i6 = max3 > max4 ? max4 : max3;
                this.W = i6;
                this.T = Math.round(cm.X1(e, this.U, i6));
                ArrayList arrayList4 = this.K;
                arrayList4.clear();
                size = arrayList3.size();
                if (size != 0) {
                    int paddingTop2 = getPaddingTop();
                    if (size == i3) {
                        arrayList4.add(new RectF((RectF) arrayList2.get(0)));
                    } else {
                        float f5 = (-this.e0) * this.V;
                        int i44 = 0;
                        while (i44 < size && i44 < arrayList2.size()) {
                            RectF rectF = (RectF) arrayList2.get(i44);
                            float f6 = ((i44 - this.d0) * this.V) + f5;
                            arrayList4.add(new RectF(cm.U1(rectF.left, f6, e), cm.U1(rectF.top, paddingTop2, e), cm.U1(rectF.right, f6 + this.V, e), cm.U1(rectF.bottom, this.W + paddingTop2, e)));
                            i44++;
                            size = size;
                        }
                    }
                }
                int M3 = xjf.b(this.a) <= 0 ? cm.M(16.0f) : 0;
                setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.h(i4 - M3, i5 - M3, size2));
                this.x.measure(View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
                this.y.measure(View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
                i19 = 0;
                while (true) {
                    arrayList = this.I;
                    if (i19 < arrayList.size()) {
                        break;
                    }
                    ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
                    i19++;
                }
                if (hnVar.i) {
                    return;
                }
                requestLayout();
                return;
            }
            kz9 kz9Var3 = (kz9) arrayList3.get(0);
            nc7 nc7Var8 = kz9Var3.e;
            if (nc7Var8 == null) {
                nc7Var2 = nc7Var8;
                i15 = 0;
            } else {
                boolean d5 = kz9Var3.d();
                nc7Var2 = kz9Var3.e;
                i15 = d5 ? nc7Var2.k : nc7Var2.j;
            }
            if (nc7Var2 == null) {
                i16 = 0;
            } else {
                boolean d6 = kz9Var3.d();
                nc7 nc7Var9 = kz9Var3.e;
                i16 = d6 ? nc7Var9.j : nc7Var9.k;
            }
            if (i15 <= 0 || i16 <= 0) {
                M = (cm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
                i17 = max;
            } else {
                i18 = (int) ((max / Math.max(1, i15)) * i16);
                Point point3 = cm.q;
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
        this.T = Math.round(cm.X1(e, this.U, i6));
        ArrayList arrayList42 = this.K;
        arrayList42.clear();
        size = arrayList3.size();
        if (size != 0) {
        }
        if (xjf.b(this.a) <= 0) {
        }
        setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.h(i4 - M3, i5 - M3, size2));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
        this.y.measure(View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
        i19 = 0;
        while (true) {
            arrayList = this.I;
            if (i19 < arrayList.size()) {
            }
            ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
            i19++;
        }
        if (hnVar.i) {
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
        List o = o();
        while (true) {
            arrayList = this.H;
            if (arrayList.size() >= o.size()) {
                break;
            }
            kz9 kz9Var = new kz9(this, this.n);
            if (this.S) {
                kz9Var.a.H();
                kz9Var.b.H();
                kz9Var.a();
            }
            arrayList.add(kz9Var);
        }
        while (arrayList.size() > o.size()) {
            kz9 kz9Var2 = (kz9) nk4.n(1, arrayList);
            kz9Var2.a.J();
            kz9Var2.b.J();
            kz9Var2.c = null;
        }
        Object[] objArr = 0;
        for (int i = 0; i < o.size(); i++) {
            kz9 kz9Var3 = (kz9) arrayList.get(i);
            kz9Var3.e = (nc7) o.get(i);
            kz9Var3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView g = g();
            g.setImageResource(R.drawable.iv_media_dots);
            g.setOnClickListener(new ez9(this, objArr == true ? 1 : 0));
            addView(g, zdf.e(32, 32, 51));
            arrayList2.add(g);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            ImageView imageView = (ImageView) nk4.n(1, arrayList2);
            removeView(imageView);
            this.O.remove(imageView);
            this.P.remove(imageView);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                nc7 nc7Var = ((kz9) arrayList.get(i2)).e;
                if (nc7Var != null && nc7Var.n) {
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
                cm.O3(imageView, i2);
            } else {
                imageView.setImageResource(i2);
            }
        }
    }

    @Override // c6c
    public final void updateColors() {
        int i = j6c.re;
        f6c f6cVar = this.n;
        this.r.setColor(j6c.u0(i, f6cVar));
        this.s.setColor(j6c.u0(j6c.fg, f6cVar));
        dv9 dv9Var = this.w;
        if (dv9Var != null) {
            dv9Var.a();
        }
    }
}
