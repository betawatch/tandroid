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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class tcb extends FrameLayout implements fq7, xue {
    public boolean H;
    public boolean I;
    public PorterDuffColorFilter J;
    public int K;
    public x7b L;
    public byte M;
    public String N;
    public int O;
    public String[] P;
    public Runnable Q;
    public long R;
    private Path S;
    private Path T;
    public Paint U;
    public un V;
    public un W;
    public final int a;
    public un a0;
    public final ave b;
    public un b0;
    public rcb c;
    public iw3 c0;
    public nia d;
    public float d0;
    public a04 e;
    public Integer e0;
    public aaa f;
    public Integer f0;
    public float g0;
    public int h;
    public un h0;
    public un i0;
    public un j0;
    public int n;
    public pcb r;
    public boolean s;
    public boolean w;
    public ArrayList x;
    public boolean y;

    public tcb(Context context, int i, pr1 pr1Var, ave aveVar) {
        super(context);
        this.h = 0;
        this.n = pm.M(10.0f);
        this.R = 0L;
        this.a = i;
        this.c = pr1Var;
        this.b = aveVar;
        postDelayed(new hx0(i, (byte) 15), 260L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yv2 getPreviewDelegate() {
        pcb pcbVar = this.r;
        if (pcbVar != null) {
            return pcbVar;
        }
        pcb pcbVar2 = new pcb(this, (byte) 0);
        this.r = pcbVar2;
        return pcbVar2;
    }

    public final void b() {
        if (this.e == null) {
            this.S = new Path();
            this.T = new Path();
            byte b = 8;
            nia niaVar = new nia(b, getContext(), this);
            this.d = niaVar;
            q33 q33Var = q33.h;
            this.V = new un(niaVar, 120L, 350L, q33Var);
            this.W = new un(this.d, 150L, 600L, q33Var);
            new OvershootInterpolator(0.4f);
            this.a0 = new un(300L, this.d, q33Var);
            this.b0 = new un(300L, this.d, q33Var);
            this.h0 = new un(200L, this.d, q33Var);
            this.i0 = new un(350L, this.d, q33Var);
            this.j0 = new un(350L, this.d, q33Var);
            a04 a04Var = new a04(this, getContext(), (byte) 2);
            this.e = a04Var;
            aaa aaaVar = new aaa(this, this, (byte) 4);
            this.f = aaaVar;
            a04Var.setAdapter(aaaVar);
            getContext();
            h66 h66Var = new h66();
            byte b2 = 0;
            h66Var.i1(0);
            this.e.setLayoutManager(h66Var);
            wb3 wb3Var = new wb3();
            wb3Var.n(45L);
            wb3Var.o = q33Var;
            this.e.setItemAnimator(wb3Var);
            fwe.J(this.e, eve.c6, this.b);
            a04 a04Var2 = this.e;
            k09 k09Var = new k09(this, (byte) 20);
            a04Var2.setOnItemClickListener(k09Var);
            this.e.setOnTouchListener(new h8(this, k09Var, b));
            this.d.addView(this.e, f2i.c(52.0f, -1));
            addView(this.d, f2i.a(-1.0f, 66.66f, 80));
            rcb rcbVar = this.c;
            if (rcbVar != null) {
                rcbVar.c(new qcb(this, b2));
            }
        }
    }

    public final void c(Canvas canvas) {
        float f;
        ArrayList arrayList;
        rcb rcbVar = this.c;
        if (rcbVar != null && rcbVar.getEditField() != null) {
            iw3 iw3Var = this.c0;
            if (iw3Var != null && iw3Var.h) {
                float x = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft();
                iw3 iw3Var2 = this.c0;
                this.g0 = x + iw3Var2.n;
                this.d0 = iw3Var2.r;
            } else if (this.e0 != null && this.f0 != null) {
                this.g0 = this.c.getEditField().getX() + this.c.getEditField().getPaddingLeft() + pm.M(12.0f);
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
        float w = s98.w(44.0f, arrayList2 == null ? 0 : arrayList2.size(), left2);
        un unVar = this.j0;
        float f5 = unVar.c;
        boolean z2 = f5 <= 0.0f;
        float f6 = w - left;
        if (f6 > 0.0f) {
            f5 = unVar.f(z2, f6);
        }
        float f7 = this.i0.f(z2, (left + w) / 2.0f);
        rcb rcbVar2 = this.c;
        if (rcbVar2 != null && rcbVar2.getEditField() != null) {
            int i = this.h;
            if (i == 0) {
                this.d.setTranslationY(((((-this.c.getEditField().getHeight()) - this.c.getEditField().getScrollY()) + this.d0) + pm.M(5.0f)) - this.c.getEditFieldBottomOffset());
            } else if (i == 1) {
                this.d.setTranslationY((((((-getMeasuredHeight()) - this.c.getEditField().getScrollY()) + this.d0) + pm.M(20.0f)) + this.d.getHeight()) - this.c.getEditFieldBottomOffset());
            }
        }
        float f8 = f5 / 4.0f;
        float f9 = f5 / 2.0f;
        int max = (int) Math.max((this.g0 - Math.max(f8, Math.min(f9, pm.M(66.0f)))) - this.e.getLeft(), 0.0f);
        if (this.e.getPaddingLeft() != max) {
            int paddingLeft = this.e.getPaddingLeft() - max;
            this.e.setPadding(max, 0, 0, 0);
            this.e.scrollBy(paddingLeft, 0);
        }
        this.e.setTranslationX(((int) Math.max((f4 - Math.max(f8, Math.min(f9, pm.M(66.0f)))) - this.e.getLeft(), 0.0f)) - max);
        float translationX = this.e.getTranslationX() + (f7 - f9) + this.e.getPaddingLeft();
        float translationY = this.e.getTranslationY() + this.e.getTop() + this.e.getPaddingTop() + (this.h == 0 ? 0 : pm.M(6.66f));
        float min = Math.min(this.e.getTranslationX() + f7 + f9 + this.e.getPaddingLeft(), getWidth() - this.d.getPaddingRight());
        float translationY2 = (this.e.getTranslationY() + this.e.getBottom()) - (this.h == 0 ? pm.M(6.66f) : 0);
        float min2 = Math.min(pm.M(9.0f), f9) * 2.0f;
        int i2 = this.h;
        if (i2 == 0) {
            RectF rectF = pm.P;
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
            this.S.lineTo(pm.M(8.66f) + f4, translationY2);
            this.S.lineTo(f4, pm.M(6.66f) + translationY2);
            this.S.lineTo(f4 - pm.M(8.66f), translationY2);
        } else {
            f = 6.66f;
            if (i2 == 1) {
                RectF rectF2 = pm.P;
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
                this.S.lineTo(f4 - pm.M(8.66f), translationY);
                this.S.lineTo(f4, translationY - pm.M(6.66f));
                this.S.lineTo(pm.M(8.66f) + f4, translationY);
            }
        }
        this.S.close();
        if (this.U == null) {
            Paint paint = new Paint(1);
            this.U = paint;
            paint.setPathEffect(new CornerPathEffect(pm.M(2.0f)));
            this.U.setShadowLayer(pm.M(4.33f), 0.0f, pm.M(0.33333334f), 855638016);
            this.U.setColor(eve.u0(eve.nf, this.b));
        }
        if (f2 < 1.0f) {
            this.T.rewind();
            float M = this.h == 0 ? pm.M(f) + translationY2 : translationY - pm.M(f);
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

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.M2) {
            ArrayList arrayList = this.x;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            e();
            return;
        }
        if (i != jq7.r4 || this.e == null) {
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
        RectF rectF = pm.P;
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
        x7b x7bVar = this.L;
        if (x7bVar != null) {
            pm.r(x7bVar);
        }
        x7b x7bVar2 = new x7b(this, (byte) 6);
        this.L = x7bVar2;
        pm.i3(x7bVar2, 16L);
    }

    public final void f() {
        x7b x7bVar = this.L;
        if (x7bVar != null) {
            pm.r(x7bVar);
            this.L = null;
        }
        this.s = false;
        this.w = true;
        nia niaVar = this.d;
        if (niaVar != null) {
            niaVar.invalidate();
        }
    }

    public final /* synthetic */ boolean g(k09 k09Var, MotionEvent motionEvent) {
        return aw2.e().i(motionEvent, this.e, k09Var, getPreviewDelegate(), this.b);
    }

    public rcb getDelegate() {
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
        jq7.e().b(this, jq7.r4);
        jq7.f(this.a).b(this, jq7.M2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
        jq7.f(this.a).n(this, jq7.M2);
    }

    public void setDelegate(rcb rcbVar) {
        this.c = rcbVar;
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

    @Override // xue
    public final void updateColors() {
        Paint paint = this.U;
        ave aveVar = this.b;
        if (paint != null) {
            paint.setColor(eve.u0(eve.nf, aveVar));
        }
        int u0 = eve.u0(eve.nf, aveVar);
        if (this.J == null || this.K != u0) {
            this.K = u0;
            this.J = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
        }
        Drawable drawable = eve.y4;
        if (drawable != null) {
            ColorFilter colorFilter = drawable.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = this.J;
            if (colorFilter != porterDuffColorFilter) {
                eve.y4.setColorFilter(porterDuffColorFilter);
            }
        }
        Drawable drawable2 = eve.z4;
        if (drawable2 != null) {
            ColorFilter colorFilter2 = drawable2.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter2 = this.J;
            if (colorFilter2 != porterDuffColorFilter2) {
                eve.z4.setColorFilter(porterDuffColorFilter2);
            }
        }
        nia niaVar = this.d;
        if (niaVar != null) {
            niaVar.invalidate();
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
