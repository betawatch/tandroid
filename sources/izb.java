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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class izb extends FrameLayout implements f38, e8c {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public vub L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public io V;
    public io W;
    public final int a;
    public io a0;
    public final h8c b;
    public io b0;
    public gzb c;
    public r24 c0;
    public gsb d;
    public float d0;
    public fzb e;
    public Integer e0;
    public ta2 f;
    public Integer f0;
    public float g0;
    public int h;
    public io h0;
    public io i0;
    public io j0;
    public int n;
    public ezb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public izb(Context context, int i, lu1 lu1Var, h8c h8cVar) {
        super(context);
        this.h = 0;
        this.n = cn.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = lu1Var;
        this.b = h8cVar;
        postDelayed(new bz0(i, (byte) 15), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n13 getPreviewDelegate() {
        ezb ezbVar = this.r;
        if (ezbVar != null) {
            return ezbVar;
        }
        ezb ezbVar2 = new ezb(this);
        this.r = ezbVar2;
        return ezbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            gsb gsbVar = new gsb((byte) 2, getContext(), this);
            this.d = gsbVar;
            m93 m93Var = m93.h;
            this.V = new io(gsbVar, 120L, 350L, m93Var);
            this.W = new io(this.d, 150L, 600L, m93Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new io(300L, this.d, m93Var);
            this.b0 = new io(300L, this.d, m93Var);
            this.h0 = new io(200L, this.d, m93Var);
            this.i0 = new io(350L, this.d, m93Var);
            this.j0 = new io(350L, this.d, m93Var);
            fzb fzbVar = new fzb(this, getContext());
            this.e = fzbVar;
            ta2 ta2Var = new ta2(this, this, (byte) 15);
            this.f = ta2Var;
            fzbVar.setAdapter(ta2Var);
            getContext();
            di6 di6Var = new di6();
            di6Var.i1(0);
            this.e.setLayoutManager(di6Var);
            th3 th3Var = new th3();
            th3Var.n(45L);
            th3Var.o = m93Var;
            this.e.setItemAnimator(th3Var);
            n9c.J(this.e, l8c.c6, this.b);
            fzb fzbVar2 = this.e;
            ng9 ng9Var = new ng9(this, (byte) 20);
            fzbVar2.setOnItemClickListener(ng9Var);
            this.e.setOnTouchListener(new h8(this, ng9Var, (byte) 8));
            this.d.addView(this.e, mgf.c(52.0f, -1));
            addView(this.d, mgf.a(-1.0f, 66.66f, 80));
            gzb gzbVar = this.c;
            if (gzbVar != null) {
                gzbVar.c(new os6(this, (byte) 19));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        gzb gzbVar = this.c;
        if (gzbVar != null && gzbVar.getEditField() != null) {
            r24 r24Var = this.c0;
            if (r24Var != null && r24Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                r24 r24Var2 = this.c0;
                this.g0 = x + r24Var2.n;
                this.d0 = r24Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + cn.M(12.0f);
            }
        }
        boolean z = (!this.s || this.w || (arrayList = this.x) == null || arrayList.isEmpty() || this.y) ? false : true;
        float f2 = this.V.f(false, z ? 1.0f : 0.0f);
        float f3 = this.W.f(false, z ? 1.0f : 0.0f);
        float f4 = this.h0.f(false, this.g0);
        if (f2 <= 0.0f && f3 <= 0.0f && !z) {
            this.d.setVisibility(8);
        }
        this.S.rewind();
        float left = this.e.getLeft();
        int left2 = this.e.getLeft();
        ArrayList arrayList2 = this.x;
        float y = dg9.y(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        io ioVar = this.j0;
        float f5 = ioVar.c;
        boolean z2 = f5 <= 0.0f;
        float f6 = y - left;
        if (f6 > 0.0f) {
            f5 = ioVar.f(z2, f6);
        }
        float f7 = this.i0.f(z2, (left + y) / 2.0f);
        gzb gzbVar2 = this.c;
        if (gzbVar2 != null && gzbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + cn.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + cn.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f8 = f5 / 4.0f;
        float f9 = f5 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f8, Math.min(f9, cn.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((f4 - Math.max(f8, Math.min(f9, cn.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f7 - f9) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : cn.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + f7 + f9 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? cn.M(6.66f) : 0);
        float min2 = Math.min(cn.M(9.0f), f9) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = cn.P;
            f = 6.66f;
            float f10 = translationY2 - min2;
            float f11 = translationX + min2;
            rectF.set(translationX, f10, f11, translationY2);
            this.S.arcTo(rectF, 90.0f, 90.0f);
            float f12 = translationY + min2;
            rectF.set(translationX, translationY, f11, f12);
            this.S.arcTo(rectF, -180.0f, 90.0f);
            float f13 = min - min2;
            rectF.set(f13, translationY, min, f12);
            this.S.arcTo(rectF, -90.0f, 90.0f);
            rectF.set(f13, f10, min, translationY2);
            this.S.arcTo(rectF, 0.0f, 90.0f);
            this.S.lineTo(cn.M(8.66f) + f4, translationY2);
            this.S.lineTo(f4, cn.M(6.66f) + translationY2);
            this.S.lineTo(f4 - cn.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = cn.P;
                float f14 = min - min2;
                float f15 = translationY + min2;
                rectF2.set(f14, translationY, min, f15);
                this.S.arcTo(rectF2, -90.0f, 90.0f);
                float f16 = translationY2 - min2;
                rectF2.set(f14, f16, min, translationY2);
                this.S.arcTo(rectF2, 0.0f, 90.0f);
                float f17 = min2 + translationX;
                rectF2.set(translationX, f16, f17, translationY2);
                this.S.arcTo(rectF2, 90.0f, 90.0f);
                rectF2.set(translationX, translationY, f17, f15);
                this.S.arcTo(rectF2, -180.0f, 90.0f);
                this.S.lineTo(f4 - cn.M(8.66f), translationY);
                this.S.lineTo(f4, translationY - cn.M(6.66f));
                this.S.lineTo(cn.M(8.66f) + f4, translationY);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(cn.M(2.0f)));
            this.U.setShadowLayer(cn.M(4.33f), 0.0f, cn.M(0.33333334f), 855638016);
            this.U.setColor(l8c.u0(l8c.nf, this.b));
        }
        if (f2 < 1.0f) {
            this.T.rewind();
            float M = this.h == 0 ? cn.M(f) + translationY2 : translationY - cn.M(f);
            double d = f4 - translationX;
            double d2 = M - translationY;
            double d3 = f4 - min;
            double max2 = Math.max(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d), Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d));
            double d4 = M - translationY2;
            this.T.addCircle(f4, M, ((float) Math.sqrt(Math.max(max2, Math.max(Math.pow(d4, 2.0d) + Math.pow(d, 2.0d), Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d))))) * f2, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.T);
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (255.0f * f2), 31);
        }
        canvas.drawPath(this.S, this.U);
        canvas.save();
        canvas.clipPath(this.S);
    }

    public int d() {
        return 2;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.M2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != j38.r4 || this.e == null) {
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
        float f = this.j0.c;
        float f2 = this.i0.c;
        RectF rectF = cn.P;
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
        vub vubVar = this.L;
        if (vubVar != null) {
            cn.r(vubVar);
        }
        vub vubVar2 = new vub(this, (byte) 5);
        this.L = vubVar2;
        cn.h3(vubVar2, 16L);
    }

    public final void f() {
        vub vubVar = this.L;
        if (vubVar != null) {
            cn.r(vubVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        gsb gsbVar = this.d;
        if (gsbVar != null) {
            gsbVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(ng9 ng9Var, MotionEvent motionEvent) {
        return p13.e().i(motionEvent, this.e, ng9Var, getPreviewDelegate(), this.b);
    }

    public gzb getDelegate() {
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
        j38.e().b(this, j38.r4);
        j38.f(this.a).b(this, j38.M2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
        j38.f(this.a).n(this, j38.M2);
    }

    public void setDelegate(gzb gzbVar) {
        this.c = gzbVar;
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

    @Override // e8c
    public final void updateColors() {
        Paint paint = this.U;
        h8c h8cVar = this.b;
        if (paint != null) {
            paint.setColor(l8c.u0(l8c.nf, h8cVar));
        }
        int u0 = l8c.u0(l8c.nf, h8cVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = l8c.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                l8c.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = l8c.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                l8c.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        gsb gsbVar = this.d;
        if (gsbVar != null) {
            gsbVar.invalidate();
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
