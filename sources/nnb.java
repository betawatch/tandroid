// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class nnb extends FrameLayout implements zu7, fwb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public n7b I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public gn S;
    public gn T;
    public gn U;
    public gn V;
    public ay3 W;
    public final int a;
    public float a0;
    public final iwb b;
    public Integer b0;
    public lnb c;
    public Integer c0;
    public rcb d;
    public float d0;
    public knb e;
    public gn e0;
    public a40 f;
    public gn f0;
    public gn g0;
    public int h;
    public int n;
    public jnb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public nnb(Context context, int i, ys1 ys1Var, iwb iwbVar) {
        super(context);
        this.h = 0;
        this.n = bm.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ys1Var;
        this.b = iwbVar;
        postDelayed(new ox0(i, (byte) 15), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public wy2 getPreviewDelegate() {
        jnb jnbVar = this.r;
        if (jnbVar != null) {
            return jnbVar;
        }
        jnb jnbVar2 = new jnb(this);
        this.r = jnbVar2;
        return jnbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            rcb rcbVar = new rcb((byte) 3, getContext(), this);
            this.d = rcbVar;
            t63 t63Var = t63.h;
            this.S = new gn(rcbVar, 120L, 350L, t63Var);
            this.T = new gn(this.d, 150L, 600L, t63Var);
            new OvershootInterpolator(0.4f);
            this.U = new gn(300L, this.d, t63Var);
            this.V = new gn(300L, this.d, t63Var);
            this.e0 = new gn(200L, this.d, t63Var);
            this.f0 = new gn(350L, this.d, t63Var);
            this.g0 = new gn(350L, this.d, t63Var);
            knb knbVar = new knb(this, getContext());
            this.e = knbVar;
            a40 a40Var = new a40(this, this, (byte) 16);
            this.f = a40Var;
            knbVar.setAdapter(a40Var);
            getContext();
            ra6 ra6Var = new ra6();
            ra6Var.i1(0);
            this.e.setLayoutManager(ra6Var);
            je3 je3Var = new je3();
            je3Var.n(45L);
            je3Var.o = t63Var;
            this.e.setItemAnimator(je3Var);
            lxb.J(this.e, nwb.i6, this.b);
            knb knbVar2 = this.e;
            lb9 lb9Var = new lb9(this, (byte) 19);
            knbVar2.setOnItemClickListener(lb9Var);
            this.e.setOnTouchListener(new h8(this, lb9Var, (byte) 8));
            this.d.addView(this.e, k1f.c(52.0f, -1));
            addView(this.d, k1f.a(-1.0f, 66.66f, 80));
            lnb lnbVar = this.c;
            if (lnbVar != null) {
                lnbVar.d(new sl6(this, (byte) 18));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        lnb lnbVar = this.c;
        if (lnbVar != null && lnbVar.getEditField() != null) {
            ay3 ay3Var = this.W;
            if (ay3Var != null && ay3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                ay3 ay3Var2 = this.W;
                this.d0 = x + ay3Var2.n;
                this.a0 = ay3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + bm.M(12.0f);
            }
        }
        boolean z = (!this.s || this.w || (arrayList = this.x) == null || arrayList.isEmpty() || this.y) ? false : true;
        float e = this.S.e(false, z ? 1.0f : 0.0f);
        float e2 = this.T.e(false, z ? 1.0f : 0.0f);
        float e3 = this.e0.e(false, this.d0);
        if (e <= 0.0f && e2 <= 0.0f && !z) {
            this.d.setVisibility(8);
        }
        this.P.rewind();
        float left = this.e.getLeft();
        int left2 = this.e.getLeft();
        ArrayList arrayList2 = this.x;
        float y = op9.y(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        gn gnVar = this.g0;
        float f2 = gnVar.c;
        boolean z2 = f2 <= 0.0f;
        float f3 = y - left;
        if (f3 > 0.0f) {
            f2 = gnVar.e(z2, f3);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        lnb lnbVar2 = this.c;
        if (lnbVar2 != null && lnbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + bm.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + bm.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f4 = f2 / 4.0f;
        float f5 = f2 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f4, Math.min(f5, bm.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f4, Math.min(f5, bm.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f5) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : bm.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + e4 + f5 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? bm.M(6.66f) : 0);
        float min2 = Math.min(bm.M(9.0f), f5) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = bm.P;
            f = 6.66f;
            float f6 = translationY2 - min2;
            float f7 = translationX + min2;
            rectF.set(translationX, f6, f7, translationY2);
            this.P.arcTo(rectF, 90.0f, 90.0f);
            float f8 = translationY + min2;
            rectF.set(translationX, translationY, f7, f8);
            this.P.arcTo(rectF, -180.0f, 90.0f);
            float f9 = min - min2;
            rectF.set(f9, translationY, min, f8);
            this.P.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f9, f6, min, translationY2);
            this.P.arcTo(rectF, 0.0f, 90.0f);
            this.P.lineTo(bm.M(8.66f) + e3, translationY2);
            this.P.lineTo(e3, bm.M(6.66f) + translationY2);
            this.P.lineTo(e3 - bm.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = bm.P;
                float f10 = min - min2;
                float f11 = translationY + min2;
                rectF2.set(f10, translationY, min, f11);
                this.P.arcTo(rectF2, -90.0f, 90.0f);
                float f12 = translationY2 - min2;
                rectF2.set(f10, f12, min, translationY2);
                this.P.arcTo(rectF2, 0.0f, 90.0f);
                float f13 = min2 + translationX;
                rectF2.set(translationX, f12, f13, translationY2);
                this.P.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, translationY, f13, f11);
                this.P.arcTo(rectF2, -180.0f, 90.0f);
                this.P.lineTo(e3 - bm.M(8.66f), translationY);
                this.P.lineTo(e3, translationY - bm.M(6.66f));
                this.P.lineTo(bm.M(8.66f) + e3, translationY);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(bm.M(2.0f)));
            this.R.setShadowLayer(bm.M(4.33f), 0.0f, bm.M(0.33333334f), 855638016);
            this.R.setColor(nwb.w0(nwb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            float M = this.h == 0 ? bm.M(f) + translationY2 : translationY - bm.M(f);
            double d = e3 - translationX;
            double d2 = M - translationY;
            double d3 = e3 - min;
            double max2 = Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d));
            double d4 = M - translationY2;
            this.Q.addCircle(e3, M, ((float) Math.sqrt(Math.max(max2, Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * e, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.Q);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * e), 31);
        }
        canvas.drawPath(this.P, this.R);
        canvas.save();
        canvas.clipPath(this.P);
    }

    public int d() {
        return 2;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != dv7.n4 || this.e == null) {
            return;
        }
        for (int i3 = 0; i3 < this.e.getChildCount(); i3++) {
            this.e.getChildAt(i3).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.e == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        float f = this.g0.c;
        float f2 = this.f0.c;
        RectF rectF = bm.P;
        float f3 = f / 2.0f;
        rectF.set(this.e.getTranslationX() + (f2 - f3) + r0.getPaddingLeft(), this.e.getPaddingTop() + this.e.getTop(), Math.min(this.e.getTranslationX() + f2 + f3 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight()), this.e.getBottom());
        rectF.offset(this.d.getX(), this.d.getY());
        if (this.s && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            motionEvent.setAction(3);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        n7b n7bVar = this.I;
        if (n7bVar != null) {
            bm.r(n7bVar);
        }
        n7b n7bVar2 = new n7b((Object) this, (byte) 25);
        this.I = n7bVar2;
        bm.g3(n7bVar2, 16L);
    }

    public final void f() {
        n7b n7bVar = this.I;
        if (n7bVar != null) {
            bm.r(n7bVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        rcb rcbVar = this.d;
        if (rcbVar != null) {
            rcbVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(lb9 lb9Var, MotionEvent motionEvent) {
        return yy2.e().i(motionEvent, this.e, lb9Var, getPreviewDelegate(), this.b);
    }

    public lnb getDelegate() {
        return this.c;
    }

    public int getDirection() {
        return this.h;
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
        dv7.f(this.a).b(this, dv7.M2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
        dv7.f(this.a).n(this, dv7.M2);
    }

    public void setDelegate(lnb lnbVar) {
        this.c = lnbVar;
    }

    public void setDirection(int i) {
        if (this.h != i) {
            this.h = i;
            requestLayout();
        }
    }

    public void setHorizontalPadding(int i) {
        this.n = i;
    }

    @Override // fwb
    public final void updateColors() {
        Paint paint = this.R;
        iwb iwbVar = this.b;
        if (paint != null) {
            paint.setColor(nwb.w0(nwb.tf, iwbVar));
        }
        int w0 = nwb.w0(nwb.tf, iwbVar);
        if (this.G == null || this.H != w0) {
            this.H = w0;
            this.G = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = nwb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                nwb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = nwb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                nwb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        rcb rcbVar = this.d;
        if (rcbVar != null) {
            rcbVar.invalidate();
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
