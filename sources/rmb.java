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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class rmb extends FrameLayout implements ut7, kvb {
    public boolean E;
    public boolean F;
    public PorterDuffColorFilter G;
    public int H;
    public rcb I;
    public byte J;
    public String K;
    public int L;
    public String[] M;
    public Runnable N;
    public long O;
    private Path P;
    private Path Q;
    public Paint R;
    public zm S;
    public zm T;
    public zm U;
    public zm V;
    public vx3 W;
    public final int a;
    public float a0;
    public final nvb b;
    public Integer b0;
    public pmb c;
    public Integer c0;
    public zfb d;
    public float d0;
    public omb e;
    public zm e0;
    public v30 f;
    public zm f0;
    public zm g0;
    public int h;
    public int n;
    public nmb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public rmb(Context context, int i, ts1 ts1Var, nvb nvbVar) {
        super(context);
        this.h = 0;
        this.n = ul.M(10.0f);
        this.O = 0L;
        this.a = i;
        this.c = ts1Var;
        this.b = nvbVar;
        postDelayed(new jx0(i, (byte) 15), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ry2 getPreviewDelegate() {
        nmb nmbVar = this.r;
        if (nmbVar != null) {
            return nmbVar;
        }
        nmb nmbVar2 = new nmb(this);
        this.r = nmbVar2;
        return nmbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.P = new Path();
            this.Q = new Path();
            zfb zfbVar = new zfb((byte) 2, getContext(), this);
            this.d = zfbVar;
            n63 n63Var = n63.h;
            this.S = new zm(zfbVar, 120L, 350L, n63Var);
            this.T = new zm(this.d, 150L, 600L, n63Var);
            new OvershootInterpolator(0.4f);
            this.U = new zm(300L, this.d, n63Var);
            this.V = new zm(300L, this.d, n63Var);
            this.e0 = new zm(200L, this.d, n63Var);
            this.f0 = new zm(350L, this.d, n63Var);
            this.g0 = new zm(350L, this.d, n63Var);
            omb ombVar = new omb(this, getContext());
            this.e = ombVar;
            byte b = 16;
            v30 v30Var = new v30(this, this, b);
            this.f = v30Var;
            ombVar.setAdapter(v30Var);
            getContext();
            l96 l96Var = new l96();
            l96Var.i1(0);
            this.e.setLayoutManager(l96Var);
            ee3 ee3Var = new ee3();
            ee3Var.n(45L);
            ee3Var.o = n63Var;
            this.e.setItemAnimator(ee3Var);
            qwb.J(this.e, svb.i6, this.b);
            omb ombVar2 = this.e;
            ua9 ua9Var = new ua9(this, (byte) 18);
            ombVar2.setOnItemClickListener(ua9Var);
            this.e.setOnTouchListener(new h8(this, ua9Var, (byte) 8));
            this.d.addView(this.e, n0f.c(52.0f, -1));
            addView(this.d, n0f.a(-1.0f, 66.66f, 80));
            pmb pmbVar = this.c;
            if (pmbVar != null) {
                pmbVar.d(new fm6(this, b));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        pmb pmbVar = this.c;
        if (pmbVar != null && pmbVar.getEditField() != null) {
            vx3 vx3Var = this.W;
            if (vx3Var != null && vx3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                vx3 vx3Var2 = this.W;
                this.d0 = x + vx3Var2.n;
                this.a0 = vx3Var2.r;
            } else if (this.b0 != null && this.c0 != null) {
                this.d0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + ul.M(12.0f);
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
        float y = to9.y(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        zm zmVar = this.g0;
        float f2 = zmVar.c;
        boolean z2 = f2 <= 0.0f;
        float f3 = y - left;
        if (f3 > 0.0f) {
            f2 = zmVar.e(z2, f3);
        }
        float e4 = this.f0.e(z2, (left + y) / 2.0f);
        pmb pmbVar2 = this.c;
        if (pmbVar2 != null && pmbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.a0) + ul.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.a0) + ul.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f4 = f2 / 4.0f;
        float f5 = f2 / 2.0f;
        int max = (int) Math.max((this.d0 - Math.max(f4, Math.min(f5, ul.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((e3 - Math.max(f4, Math.min(f5, ul.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (e4 - f5) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : ul.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + e4 + f5 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? ul.M(6.66f) : 0);
        float min2 = Math.min(ul.M(9.0f), f5) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = ul.P;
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
            this.P.lineTo(ul.M(8.66f) + e3, translationY2);
            this.P.lineTo(e3, ul.M(6.66f) + translationY2);
            this.P.lineTo(e3 - ul.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = ul.P;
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
                this.P.lineTo(e3 - ul.M(8.66f), translationY);
                this.P.lineTo(e3, translationY - ul.M(6.66f));
                this.P.lineTo(ul.M(8.66f) + e3, translationY);
            }
        }
        this.P.close();
        if (this.R == null) {
            Paint paint = new Paint(1);
            this.R = paint;
            paint.setPathEffect(new CornerPathEffect(ul.M(2.0f)));
            this.R.setShadowLayer(ul.M(4.33f), 0.0f, ul.M(0.33333334f), 855638016);
            this.R.setColor(svb.w0(svb.tf, this.b));
        }
        if (e < 1.0f) {
            this.Q.rewind();
            float M = this.h == 0 ? ul.M(f) + translationY2 : translationY - ul.M(f);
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != yt7.n4 || this.e == null) {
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
        RectF rectF = ul.P;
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
        rcb rcbVar = this.I;
        if (rcbVar != null) {
            ul.r(rcbVar);
        }
        rcb rcbVar2 = new rcb(this, (byte) 19);
        this.I = rcbVar2;
        ul.f3(rcbVar2, 16L);
    }

    public final void f() {
        rcb rcbVar = this.I;
        if (rcbVar != null) {
            ul.r(rcbVar);
            this.I = null;
        }
        this.s = false;
        this.w = true;
        zfb zfbVar = this.d;
        if (zfbVar != null) {
            zfbVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(ua9 ua9Var, MotionEvent motionEvent) {
        return ty2.e().i(motionEvent, this.e, ua9Var, getPreviewDelegate(), this.b);
    }

    public pmb getDelegate() {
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
        yt7.e().b(this, yt7.n4);
        yt7.f(this.a).b(this, yt7.M2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
        yt7.f(this.a).n(this, yt7.M2);
    }

    public void setDelegate(pmb pmbVar) {
        this.c = pmbVar;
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

    @Override // kvb
    public final void updateColors() {
        Paint paint = this.R;
        nvb nvbVar = this.b;
        if (paint != null) {
            paint.setColor(svb.w0(svb.tf, nvbVar));
        }
        int w0 = svb.w0(svb.tf, nvbVar);
        if (this.G == null || this.H != w0) {
            this.H = w0;
            this.G = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = svb.E4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.G;
            if (colorFilter != porterDuffColorFilter) {
                svb.E4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = svb.F4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.G;
            if (colorFilter2 != porterDuffColorFilter2) {
                svb.F4.setColorFilter(porterDuffColorFilter2);
            }
        }
        zfb zfbVar = this.d;
        if (zfbVar != null) {
            zfbVar.invalidate();
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
