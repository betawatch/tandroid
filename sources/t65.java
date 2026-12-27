// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t65 extends FrameLayout {
    public static final d93 l0 = new d93(0.33d, 1.0d, 0.68d, 1.0d);
    public final RectF H;
    public final RectF I;
    private final Path J;
    public final boolean K;
    public final int L;
    public final int M;
    public final int N;
    public int O;
    public int P;
    public float Q;
    public boolean R;
    public Object S;
    public Drawable T;
    public Runnable U;
    public eo0 V;
    public int W;
    public final View a;
    public int a0;
    public final krd b;
    public dr1 b0;
    public final s65 c;
    public a31 c0;
    public LinearLayout d;
    public boolean d0;
    public LinearLayout e;
    public boolean e0;
    public final FrameLayout f;
    public boolean f0;
    public ValueAnimator g0;
    public final ScrollView h;
    public final RectF h0;
    public final RectF i0;
    public int j0;
    public z8b k0;
    public int n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final RectF y;

    public t65(Context context, View view, krd krdVar, s65 s65Var) {
        super(context);
        this.n = ConnectionsManager.DEFAULT_DATACENTER_ID;
        Paint paint = new Paint(1);
        this.r = paint;
        Paint paint2 = new Paint(1);
        this.s = paint2;
        this.w = new Paint(1);
        this.x = new Paint(1);
        this.y = new RectF();
        this.H = new RectF();
        this.I = new RectF();
        this.J = new Path();
        this.P = an.M(220.0f);
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.a = view;
        this.b = krdVar;
        this.c = s65Var;
        setWillNotDraw(false);
        setClipChildren(false);
        int u0 = ord.u0(ord.X5, krdVar);
        int u02 = ord.u0(ord.A6, krdVar);
        this.N = u02;
        boolean z = an.B(u0) < 0.5f;
        this.K = z;
        paint.setColor(ord.q1(Build.VERSION.SDK_INT >= 31 ? z ? 0.78f : 0.74f : 0.97f, u0));
        this.L = paint.getAlpha();
        this.O = ord.q1(0.06f, u02);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.M(0.66f));
        int i = z ? 620756991 : 385875968;
        this.M = i;
        paint2.setColor(i);
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        ScrollView scrollView = new ScrollView(context);
        this.h = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setOverScrollMode(2);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.addView(this.d, new FrameLayout.LayoutParams(-1, -2));
        scrollView.addView(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        addView(scrollView, new FrameLayout.LayoutParams(-2, -2));
        setOnClickListener(new r65(this, (byte) 0));
    }

    public final void a(FrameLayout frameLayout, int i, Runnable runnable) {
        frameLayout.setBackground(ord.d0(ord.q1(0.08f, this.N), 2, -1));
        if (runnable != null) {
            frameLayout.setOnClickListener(new p65(this, runnable, (byte) 0));
        }
        this.d.addView(frameLayout, tzg.o(-1, i));
    }

    public final void b(float f) {
        this.Q = f;
        RectF rectF = this.H;
        if (!rectF.isEmpty()) {
            float width = rectF.width();
            RectF rectF2 = this.y;
            float max = Math.max(0.0f, Math.min(width, rectF2.centerX() - rectF.left));
            ScrollView scrollView = this.h;
            scrollView.setPivotX(max);
            scrollView.setPivotY(Math.max(0.0f, Math.min(rectF.height(), rectF2.centerY() - rectF.top)));
            float max2 = (Math.max(0.0f, f) * 0.1f) + 0.9f;
            scrollView.setScaleX(max2);
            scrollView.setScaleY(max2);
        }
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            float max3 = 1.0f - Math.max(0.0f, Math.min(1.0f, ((f - 0.3f) - (Math.min(i, 6) * 0.045f)) / 0.42f));
            float f2 = 1.0f - (max3 * max3);
            childAt.setAlpha(f2);
            childAt.setTranslationY((1.0f - f2) * (-an.M(6.0f)));
            float f3 = (f2 * 0.04f) + 0.96f;
            childAt.setScaleX(f3);
            childAt.setScaleY(f3);
        }
        this.a.setAlpha(1.0f - Math.max(0.0f, Math.min(1.0f, (f - 0.1f) / 0.45f)));
        Drawable drawable = this.T;
        if (drawable != null && !this.e0) {
            drawable.setAlpha(Math.round((1.0f - Math.max(0.0f, Math.min(1.0f, f))) * 255.0f));
        }
        invalidate();
    }

    public final void c(Runnable runnable) {
        if (this.R) {
            return;
        }
        this.R = true;
        if (runnable != null) {
            runnable.run();
        }
        bp4 bp4Var = new bp4(this, (byte) 24);
        z8b z8bVar = this.k0;
        if (z8bVar != null) {
            z8bVar.d();
        }
        z8b z8bVar2 = new z8b(new mt4(this.Q * 1000.0f));
        z8bVar2.m = xr1.k(0.0f, 650.0f, 1.0f);
        this.k0 = z8bVar2;
        z8bVar2.f(1.0f);
        this.k0.b(new q65(this, (byte) 1));
        this.k0.a(new s41(this, bp4Var, (byte) 3));
        this.k0.h();
    }

    public final boolean d() {
        LinearLayout linearLayout = this.e;
        if (linearLayout == null || this.R) {
            return false;
        }
        this.e = null;
        i(linearLayout, false);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        s65 s65Var;
        RectF rectF = this.y;
        if (rectF.isEmpty() && getWidth() > 0) {
            f();
        }
        if (this.R) {
            e();
        }
        float f = this.Q;
        float f2 = rectF.left;
        RectF rectF2 = this.H;
        float V1 = an.V1(f2, rectF2.left, f);
        float V12 = an.V1(rectF.top, rectF2.top, f);
        float V13 = an.V1(rectF.right, rectF2.right, f);
        float V14 = an.V1(rectF.bottom, rectF2.bottom, f);
        RectF rectF3 = this.I;
        rectF3.set(V1, V12, V13, V14);
        if (rectF3.width() <= 1.0f || rectF3.height() <= 1.0f) {
            return;
        }
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float min = (!this.d0 || this.R) ? max : Math.min(1.0f, 2.5f * max);
        float V15 = an.V1(rectF.height() / 2.0f, an.M(16.0f), max);
        this.J.rewind();
        this.J.addRoundRect(rectF3, V15, V15, Path.Direction.CW);
        if (min > 0.0f) {
            canvas.save();
            int i = Build.VERSION.SDK_INT;
            Path path = this.J;
            if (i >= 26) {
                canvas.clipOutPath(path);
            } else {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            int q1 = ord.q1(0.01f, ord.u0(ord.X5, this.b));
            Paint paint = this.w;
            paint.setColor(q1);
            float M = an.M(6.0f);
            float M2 = an.M(1.5f);
            boolean z = this.K;
            paint.setShadowLayer(M, 0.0f, M2, ord.q1((z ? 0.3f : 0.1f) * min, -16777216));
            canvas.drawRoundRect(rectF3, V15, V15, paint);
            paint.setShadowLayer(an.M(1.0f), 0.0f, an.M(0.5f), ord.q1((z ? 0.25f : 0.07f) * min, -16777216));
            canvas.drawRoundRect(rectF3, V15, V15, paint);
            canvas.restore();
        }
        eo0 eo0Var = this.V;
        if (eo0Var != null && min < 1.0f) {
            eo0Var.s(V15);
            this.V.setBounds((int) rectF3.left, (int) rectF3.top, (int) Math.ceil(rectF3.right), (int) Math.ceil(rectF3.bottom));
            this.V.setAlpha((int) ((1.0f - min) * 255.0f));
            this.V.draw(canvas);
        }
        if (this.c0 != null) {
            View view = this.a;
            if (view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.clipPath(this.J);
                a31 a31Var = this.c0;
                float alpha = view.getAlpha();
                t65 t65Var = (t65) a31Var.b;
                bue bueVar = (bue) a31Var.c;
                t65Var.getLocationInWindow(new int[2]);
                bueVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r13[0] - r14[0], r13[1] - r14[1]);
                RectF rectF4 = bueVar.T1;
                if (!rectF4.isEmpty() && alpha > 0.0f) {
                    bueVar.h(canvas, rectF4, alpha);
                }
                canvas.restore();
                canvas.restore();
            }
        }
        canvas.save();
        canvas.clipPath(this.J);
        if (min > 0.0f) {
            int saveLayerAlpha = canvas.saveLayerAlpha(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom, (int) (255.0f * min));
            int ceil = (int) Math.ceil(rectF3.width());
            int ceil2 = (int) Math.ceil(rectF3.height());
            if (Build.VERSION.SDK_INT >= 31 && canvas.isHardwareAccelerated() && (s65Var = this.c) != null && ceil > 0 && ceil2 > 0) {
                RenderNode h = lo0.h(this.S);
                if (h == null) {
                    h = new RenderNode("marketMorphBlur");
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.35f);
                    h.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix)), RenderEffect.createBlurEffect(an.M(22.0f), an.M(22.0f), Shader.TileMode.CLAMP)));
                    this.S = h;
                }
                int M3 = an.M(24.0f);
                int i2 = M3 << 1;
                int i3 = ceil + i2;
                int i4 = ceil2 + i2;
                h.setPosition(0, 0, i3, i4);
                RecordingCanvas beginRecording = h.beginRecording(i3, i4);
                float f3 = M3;
                try {
                    beginRecording.translate(f3 - rectF3.left, f3 - rectF3.top);
                    s65Var.b(beginRecording);
                    h.endRecording();
                    canvas.save();
                    canvas.translate(rectF3.left - f3, rectF3.top - f3);
                    canvas.drawRenderNode(h);
                    canvas.restore();
                } catch (Throwable th) {
                    h.endRecording();
                    throw th;
                }
            }
            canvas.restoreToCount(saveLayerAlpha);
        }
        Paint paint2 = this.r;
        paint2.setAlpha((int) (this.L * min));
        canvas.drawRect(rectF3, paint2);
        if (this.T == null && Color.alpha(this.O) > 0) {
            int i5 = this.O;
            Paint paint3 = this.x;
            paint3.setColor(i5);
            paint3.setAlpha(Math.round((1.0f - min) * Color.alpha(this.O)));
            canvas.drawRect(rectF3, paint3);
        }
        canvas.restore();
        canvas.save();
        canvas.clipPath(this.J);
        super.dispatchDraw(canvas);
        canvas.restore();
        Paint paint4 = this.s;
        paint4.setAlpha((int) (Color.alpha(this.M) * min));
        RectF rectF5 = an.P;
        rectF5.set(rectF3.left + an.M(0.33f), rectF3.top + an.M(0.33f), rectF3.right - an.M(0.33f), rectF3.bottom - an.M(0.33f));
        canvas.drawRoundRect(rectF5, V15, V15, paint4);
    }

    public final void e() {
        dr1 dr1Var = this.b0;
        if (dr1Var != null && this.R) {
            dr1Var.run();
        }
        View view = this.a;
        view.getLocationInWindow(new int[2]);
        getLocationInWindow(new int[2]);
        float scaleX = ((r1[0] - r0[0]) - ((1.0f - view.getScaleX()) * view.getPivotX())) - view.getTranslationX();
        float scaleY = ((r1[1] - r0[1]) - ((1.0f - view.getScaleY()) * view.getPivotY())) - view.getTranslationY();
        RectF rectF = this.y;
        rectF.set(scaleX, scaleY, view.getWidth() + scaleX, view.getHeight() + scaleY);
        rectF.inset(0.0f, 0.0f);
    }

    public final void f() {
        e();
        this.d.measure(0, 0);
        int i = this.n;
        boolean z = this.f0;
        RectF rectF = this.y;
        if (z) {
            int i2 = this.a0;
            if (i2 > 0) {
                i = Math.min(i, i2 - this.W);
            } else {
                float f = rectF.top;
                if (f > 0.0f) {
                    i = w50.z(16.0f, (int) f, i);
                }
            }
        }
        if (!this.f0 && getHeight() > 0) {
            i = w50.z(16.0f, getHeight(), i);
        }
        int max = Math.max(this.P, this.d.getMeasuredWidth());
        int min = Math.min(this.d.getMeasuredHeight(), Math.max(an.M(48.0f), i));
        float f2 = rectF.centerX() > ((float) getWidth()) / 2.0f ? rectF.right - max : rectF.left;
        float f3 = max;
        if (f2 + f3 > getWidth() - an.M(8.0f)) {
            f2 = qz6.z(8.0f, getWidth(), max);
        }
        float max2 = Math.max(an.M(8.0f), f2);
        boolean z2 = this.f0;
        RectF rectF2 = this.H;
        if (!z2) {
            float f4 = rectF.top;
            if (getHeight() > 0 && min + f4 > getHeight() - an.M(8.0f)) {
                f4 = Math.max(an.M(8.0f), (getHeight() - an.M(8.0f)) - min);
            }
            rectF2.set(max2, f4, f3 + max2, min + f4);
            return;
        }
        if (!this.d0) {
            float f5 = min;
            float max3 = Math.max(an.M(8.0f), (rectF.top - an.M(8.0f)) - f5);
            rectF2.set(max2, max3, f3 + max2, f5 + max3);
            return;
        }
        float f6 = rectF.left;
        if (f6 + f3 > getWidth() - an.M(8.0f)) {
            f6 = rectF.centerX() - (f3 / 2.0f);
        }
        float max4 = Math.max(an.M(8.0f), Math.min(qz6.z(8.0f, getWidth(), max), f6));
        int i3 = this.a0;
        if (i3 > 0) {
            float f7 = rectF.bottom;
            float f8 = min;
            float f9 = f7 - f8;
            float f10 = this.W;
            if (f9 < f10) {
                rectF2.set(max4, f10, f3 + max4, Math.min(f8 + f10, Math.max(f7, i3)));
                return;
            }
        }
        rectF2.set(max4, Math.max(an.M(8.0f), rectF.bottom - min), f3 + max4, rectF.bottom);
    }

    public final void g() {
        this.T = this.a.getBackground();
        b(this.Q);
        z8b z8bVar = new z8b(new mt4(this.Q * 1000.0f));
        z8bVar.m = xr1.k(1000.0f, 560.0f, 0.86f);
        this.k0 = z8bVar;
        z8bVar.b(new q65(this, (byte) 0));
        this.k0.h();
    }

    public final void h(ArrayList arrayList, ArrayList arrayList2) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        c8 c8Var = new c8(0, this.b, getContext(), false, false);
        c8Var.k(qo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        int u0 = ord.u0(ord.z8, this.b);
        int i = this.N;
        c8Var.d(i, u0);
        c8Var.setBackground(ord.d0(ord.q1(0.08f, i), 2, -1));
        c8Var.setOnClickListener(new r65(this, (byte) 1));
        linearLayout.addView(c8Var, tzg.o(-1, 44));
        View view = new View(getContext());
        view.setBackgroundColor(ord.q1(0.06f, i));
        linearLayout.addView(view, tzg.o(-1, 8));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            View view2 = (View) arrayList.get(i2);
            Runnable runnable = (Runnable) arrayList2.get(i2);
            view2.setBackground(ord.d0(ord.q1(0.08f, i), 2, -1));
            if (runnable != null) {
                view2.setOnClickListener(new p65(this, runnable, (byte) 1));
            }
            linearLayout.addView(view2, tzg.o(-1, 44));
        }
        this.e = this.d;
        i(linearLayout, true);
    }

    public final void i(final LinearLayout linearLayout, boolean z) {
        int i;
        ValueAnimator valueAnimator = this.g0;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        final LinearLayout linearLayout2 = this.d;
        final int scrollY = this.h.getScrollY();
        int i2 = 0;
        if (z) {
            this.j0 = scrollY;
            i = 0;
        } else {
            i = this.j0;
        }
        RectF rectF = this.h0;
        RectF rectF2 = this.H;
        rectF.set(rectF2);
        this.d = linearLayout;
        if (linearLayout.getParent() == null) {
            this.f.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        }
        while (true) {
            if (i2 >= linearLayout.getChildCount()) {
                break;
            }
            View childAt = linearLayout.getChildAt(i2);
            childAt.setAlpha(1.0f);
            childAt.setTranslationY(0.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            i2++;
        }
        f();
        this.i0.set(rectF2);
        rectF2.set(rectF);
        final float f = z ? 1.0f : -1.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g0 = ofFloat;
        final int i3 = i;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o65
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                t65 t65Var = t65.this;
                RectF rectF3 = t65Var.H;
                RectF rectF4 = t65Var.h0;
                float f2 = rectF4.left;
                RectF rectF5 = t65Var.i0;
                rectF3.set(an.V1(f2, rectF5.left, floatValue), an.V1(rectF4.top, rectF5.top, floatValue), an.V1(rectF4.right, rectF5.right, floatValue), an.V1(rectF4.bottom, rectF5.bottom, floatValue));
                float max = Math.max(rectF4.width(), rectF5.width());
                float f3 = f;
                LinearLayout linearLayout3 = linearLayout2;
                linearLayout3.setTranslationX((-f3) * max * floatValue);
                float f4 = 1.0f - floatValue;
                linearLayout3.setAlpha(f4);
                float f5 = f3 * max * f4;
                LinearLayout linearLayout4 = linearLayout;
                linearLayout4.setTranslationX(f5);
                linearLayout4.setTranslationY(scrollY - i3);
                linearLayout4.setAlpha(floatValue);
                t65Var.requestLayout();
                t65Var.invalidate();
            }
        });
        this.g0.addListener(new ys1(this, linearLayout2, linearLayout, i3, (byte) 2));
        this.g0.setDuration(260L);
        this.g0.setInterpolator(l0);
        this.g0.start();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.g0 == null) {
            f();
        }
        RectF rectF = this.H;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) rectF.width(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((int) rectF.height(), TLObject.FLAG_30);
        ScrollView scrollView = this.h;
        scrollView.measure(makeMeasureSpec, makeMeasureSpec2);
        scrollView.layout((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
