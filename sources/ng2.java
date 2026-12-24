// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ng2 extends View implements e8c {
    public final pvc a;
    public final ora b;
    public int c;
    public int d;
    public xf2 e;
    public float f;
    public int h;

    public ng2(Context context, h8c h8cVar) {
        super(context);
        this.b = new ora(h8cVar);
        pvc pvcVar = new pvc();
        this.a = pvcVar;
        pvcVar.setCallback(this);
        pvcVar.n = xo6.M0(2131743273, null);
        pvcVar.o = xo6.M0(2131743274, null);
        pvcVar.p = xo6.M0(2131743272, null);
        pvcVar.j = new mg2(this, (byte) 0);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        ora oraVar = this.b;
        oraVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = cn.P;
        rectF.set(cn.M(18.0f), cn.M(6.0f), cn.M(18.0f) + this.c, cn.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), oraVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = cn.M(18.0f);
        int M2 = cn.M(6.0f);
        int M3 = cn.M(18.0f) + this.c;
        int M4 = cn.M(6.0f) + this.d;
        pvc pvcVar = this.a;
        pvcVar.setBounds(M, M2, M3, M4);
        pvcVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - cn.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, cn.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(xf2 xf2Var) {
        this.e = xf2Var;
    }

    @Override // e8c
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
