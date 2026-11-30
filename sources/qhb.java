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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class qhb extends FrameLayout implements ap7, hqb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public ibb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public lm S;
    public lm T;
    public lm U;
    public lm V;
    public vv3 W;
    public final int a;
    public float a0;
    public final kqb b;
    public Integer b0;
    public ohb c;
    public Integer c0;
    public wab d;
    public float d0;
    public nhb e;
    public lm e0;
    public s20 f;
    public lm f0;
    public lm g0;
    public int h;
    public int n;
    public mhb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public qhb(Context context, int i, pr1 pr1Var, kqb kqbVar) {
        super(context);
        this.h = 0;
        this.n = gl.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = pr1Var;
        this.b = kqbVar;
        postDelayed(new gw0(i, (byte) 17), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yw2 getPreviewDelegate() {
        mhb mhbVar = this.r;
        if (mhbVar != null) {
            return mhbVar;
        }
        mhb mhbVar2 = new mhb(this);
        this.r = mhbVar2;
        return mhbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            wab wabVar = new wab((byte) 2, getContext(), this);
            this.d = wabVar;
            t43 t43Var = t43.h;
            this.S = new lm(wabVar, 120L, 350L, t43Var);
            this.T = new lm(this.d, 150L, 600L, t43Var);
            new OvershootInterpolator(0.4f);
            this.U = new lm(300L, this.d, t43Var);
            this.V = new lm(300L, this.d, t43Var);
            this.e0 = new lm(200L, this.d, t43Var);
            this.f0 = new lm(350L, this.d, t43Var);
            this.g0 = new lm(350L, this.d, t43Var);
            nhb nhbVar = new nhb(this, getContext());
            this.e = nhbVar;
            byte b = 16;
            s20 s20Var = new s20(this, this, b);
            this.f = s20Var;
            nhbVar.setAdapter(s20Var);
            getContext();
            a66 a66Var = new a66();
            a66Var.i1(0);
            this.e.setLayoutManager(a66Var);
            ic3 ic3Var = new ic3();
            ic3Var.n(45L);
            ic3Var.o = t43Var;
            this.e.setItemAnimator(ic3Var);
            nrb.J(this.e, pqb.i6, this.b);
            nhb nhbVar2 = this.e;
            b69 b69Var = new b69(this, (byte) 18);
            nhbVar2.setOnItemClickListener(b69Var);
            this.e.setOnTouchListener(new f8(this, b69Var, (byte) 8));
            this.d.addView(this.e, que.c(52.0f, -1));
            addView(this.d, que.a(-1.0f, 66.66f, 80));
            ohb ohbVar = this.c;
            if (ohbVar != null) {
                ohbVar.d(new si6(this, b));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        ohb ohbVar = this.c;
        if (ohbVar != null && ohbVar.getEditField() != null) {
            vv3 vv3Var = this.W;
            if (vv3Var != null && vv3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                vv3 vv3Var2 = this.W;
                this.d0 = x + vv3Var2.n;
                this.a0 = vv3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + gl.M(12.0f);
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
        float y = ck9.y(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        lm lmVar = this.g0;
        float f2 = lmVar.c;
        boolean z2 = f2 <= 0.0f;
        float f3 = y - left;
        if (f3 > 0.0f) {
            f2 = lmVar.e(z2, f3);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        ohb ohbVar2 = this.c;
        if (ohbVar2 != null && ohbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + gl.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + gl.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f4 = f2 / 4.0f;
        float f5 = f2 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f4, Math.min(f5, gl.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f4, Math.min(f5, gl.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f5) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : gl.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + e4 + f5 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? gl.M(6.66f) : 0);
        float min2 = Math.min(gl.M(9.0f), f5) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = gl.P;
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
            this.P.lineTo(gl.M(8.66f) + e3, translationY2);
            this.P.lineTo(e3, gl.M(6.66f) + translationY2);
            this.P.lineTo(e3 - gl.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = gl.P;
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
                this.P.lineTo(e3 - gl.M(8.66f), translationY);
                this.P.lineTo(e3, translationY - gl.M(6.66f));
                this.P.lineTo(gl.M(8.66f) + e3, translationY);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(gl.M(2.0f)));
            this.R.setShadowLayer(gl.M(4.33f), 0.0f, gl.M(0.33333334f), 855638016);
            this.R.setColor(pqb.v0(pqb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            float M = this.h == 0 ? gl.M(f) + translationY2 : translationY - gl.M(f);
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

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.L2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != ep7.l4 || this.e == null) {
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
        RectF rectF = gl.P;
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
        ibb ibbVar = this.I;
        if (ibbVar != null) {
            gl.r(ibbVar);
        }
        ibb ibbVar2 = new ibb(this, (byte) 10);
        this.I = ibbVar2;
        gl.e3(ibbVar2, 16L);
    }

    public final void f() {
        ibb ibbVar = this.I;
        if (ibbVar != null) {
            gl.r(ibbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        wab wabVar = this.d;
        if (wabVar != null) {
            wabVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(b69 b69Var, MotionEvent motionEvent) {
        return ax2.e().i(motionEvent, this.e, b69Var, getPreviewDelegate(), this.b);
    }

    public ohb getDelegate() {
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
        ep7.e().b(this, ep7.l4);
        ep7.f(this.a).b(this, ep7.L2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
        ep7.f(this.a).n(this, ep7.L2);
    }

    public void setDelegate(ohb ohbVar) {
        this.c = ohbVar;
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

    @Override // hqb
    public final void updateColors() {
        Paint paint = this.R;
        kqb kqbVar = this.b;
        if (paint != null) {
            paint.setColor(pqb.v0(pqb.tf, kqbVar));
        }
        int v0 = pqb.v0(pqb.tf, kqbVar);
        if (this.G == null || this.H != v0) {
            this.H = v0;
            this.G = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = pqb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                pqb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = pqb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                pqb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        wab wabVar = this.d;
        if (wabVar != null) {
            wabVar.invalidate();
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
