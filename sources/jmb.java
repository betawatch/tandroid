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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class jmb extends FrameLayout implements nt7, evb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public icb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public um S;
    public um T;
    public um U;
    public um V;
    public rx3 W;
    public final int a;
    public float a0;
    public final hvb b;
    public Integer b0;
    public hmb c;
    public Integer c0;
    public qfb d;
    public float d0;
    public gmb e;
    public um e0;
    public q30 f;
    public um f0;
    public um g0;
    public int h;
    public int n;
    public fmb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public jmb(Context context, int i, ns1 ns1Var, hvb hvbVar) {
        super(context);
        this.h = 0;
        this.n = pl.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ns1Var;
        this.b = hvbVar;
        postDelayed(new ex0(i, (byte) 15), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public my2 getPreviewDelegate() {
        fmb fmbVar = this.r;
        if (fmbVar != null) {
            return fmbVar;
        }
        fmb fmbVar2 = new fmb(this);
        this.r = fmbVar2;
        return fmbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            qfb qfbVar = new qfb((byte) 2, getContext(), this);
            this.d = qfbVar;
            j63 j63Var = j63.h;
            this.S = new um(qfbVar, 120L, 350L, j63Var);
            this.T = new um(this.d, 150L, 600L, j63Var);
            new OvershootInterpolator(0.4f);
            this.U = new um(300L, this.d, j63Var);
            this.V = new um(300L, this.d, j63Var);
            this.e0 = new um(200L, this.d, j63Var);
            this.f0 = new um(350L, this.d, j63Var);
            this.g0 = new um(350L, this.d, j63Var);
            gmb gmbVar = new gmb(this, getContext());
            this.e = gmbVar;
            byte b = 16;
            q30 q30Var = new q30(this, this, b);
            this.f = q30Var;
            gmbVar.setAdapter(q30Var);
            getContext();
            g96 g96Var = new g96();
            g96Var.i1(0);
            this.e.setLayoutManager(g96Var);
            yd3 yd3Var = new yd3();
            yd3Var.n(45L);
            yd3Var.o = j63Var;
            this.e.setItemAnimator(yd3Var);
            jwb.J(this.e, lvb.i6, this.b);
            gmb gmbVar2 = this.e;
            la9 la9Var = new la9(this, (byte) 18);
            gmbVar2.setOnItemClickListener(la9Var);
            this.e.setOnTouchListener(new g8(this, la9Var, (byte) 8));
            this.d.addView(this.e, j0f.c(52.0f, -1));
            addView(this.d, j0f.a(-1.0f, 66.66f, 80));
            hmb hmbVar = this.c;
            if (hmbVar != null) {
                hmbVar.d(new am6(this, b));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        hmb hmbVar = this.c;
        if (hmbVar != null && hmbVar.getEditField() != null) {
            rx3 rx3Var = this.W;
            if (rx3Var != null && rx3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                rx3 rx3Var2 = this.W;
                this.d0 = x + rx3Var2.n;
                this.a0 = rx3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + pl.M(12.0f);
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
        float y = io9.y(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        um umVar = this.g0;
        float f2 = umVar.c;
        boolean z2 = f2 <= 0.0f;
        float f3 = y - left;
        if (f3 > 0.0f) {
            f2 = umVar.e(z2, f3);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        hmb hmbVar2 = this.c;
        if (hmbVar2 != null && hmbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + pl.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + pl.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f4 = f2 / 4.0f;
        float f5 = f2 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f4, Math.min(f5, pl.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f4, Math.min(f5, pl.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f5) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : pl.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + e4 + f5 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? pl.M(6.66f) : 0);
        float min2 = Math.min(pl.M(9.0f), f5) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = pl.P;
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
            this.P.lineTo(pl.M(8.66f) + e3, translationY2);
            this.P.lineTo(e3, pl.M(6.66f) + translationY2);
            this.P.lineTo(e3 - pl.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = pl.P;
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
                this.P.lineTo(e3 - pl.M(8.66f), translationY);
                this.P.lineTo(e3, translationY - pl.M(6.66f));
                this.P.lineTo(pl.M(8.66f) + e3, translationY);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(pl.M(2.0f)));
            this.R.setShadowLayer(pl.M(4.33f), 0.0f, pl.M(0.33333334f), 855638016);
            this.R.setColor(lvb.v0(lvb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            float M = this.h == 0 ? pl.M(f) + translationY2 : translationY - pl.M(f);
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

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != rt7.n4 || this.e == null) {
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
        RectF rectF = pl.P;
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
        icb icbVar = this.I;
        if (icbVar != null) {
            pl.r(icbVar);
        }
        icb icbVar2 = new icb(this, (byte) 19);
        this.I = icbVar2;
        pl.f3(icbVar2, 16L);
    }

    public final void f() {
        icb icbVar = this.I;
        if (icbVar != null) {
            pl.r(icbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        qfb qfbVar = this.d;
        if (qfbVar != null) {
            qfbVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(la9 la9Var, MotionEvent motionEvent) {
        return oy2.e().i(motionEvent, this.e, la9Var, getPreviewDelegate(), this.b);
    }

    public hmb getDelegate() {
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
        rt7.e().b(this, rt7.n4);
        rt7.f(this.a).b(this, rt7.M2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
        rt7.f(this.a).n(this, rt7.M2);
    }

    public void setDelegate(hmb hmbVar) {
        this.c = hmbVar;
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

    @Override // evb
    public final void updateColors() {
        Paint paint = this.R;
        hvb hvbVar = this.b;
        if (paint != null) {
            paint.setColor(lvb.v0(lvb.tf, hvbVar));
        }
        int v0 = lvb.v0(lvb.tf, hvbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = lvb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                lvb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = lvb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                lvb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        qfb qfbVar = this.d;
        if (qfbVar != null) {
            qfbVar.invalidate();
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
