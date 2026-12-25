// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lg2 extends View implements w6c {
    public final guc a;
    public final oqa b;
    public int c;
    public int d;
    public wf2 e;
    public float f;
    public int h;

    public lg2(Context context, z6c z6cVar) {
        super(context);
        this.b = new oqa(z6cVar);
        guc gucVar = new guc();
        this.a = gucVar;
        gucVar.setCallback(this);
        gucVar.n = uo6.M0(2131743276, null);
        gucVar.o = uo6.M0(2131743277, null);
        gucVar.p = uo6.M0(2131743275, null);
        gucVar.j = new dd2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        oqa oqaVar = this.b;
        oqaVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = cn.P;
        rectF.set(cn.M(18.0f), cn.M(6.0f), cn.M(18.0f) + this.c, cn.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), oqaVar.b(1.0f, 1));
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
        guc gucVar = this.a;
        gucVar.setBounds(M, M2, M3, M4);
        gucVar.draw(canvas);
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

    public void setDelegate(wf2 wf2Var) {
        this.e = wf2Var;
    }

    @Override // w6c
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
