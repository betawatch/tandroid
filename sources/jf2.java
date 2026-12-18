// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jf2 extends View implements c6c {
    public final htc a;
    public final xpa b;
    public int c;
    public int d;
    public ve2 e;
    public float f;
    public int h;

    public jf2(Context context, f6c f6cVar) {
        super(context);
        this.b = new xpa(f6cVar);
        htc htcVar = new htc();
        this.a = htcVar;
        htcVar.setCallback(this);
        htcVar.n = on6.M0(2131743349, null);
        htcVar.o = on6.M0(2131743350, null);
        htcVar.p = on6.M0(2131743348, null);
        htcVar.j = new fq1(this, (byte) 28);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        xpa xpaVar = this.b;
        xpaVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = cm.P;
        rectF.set(cm.M(18.0f), cm.M(6.0f), cm.M(18.0f) + this.c, cm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), xpaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = cm.M(18.0f);
        int M2 = cm.M(6.0f);
        int M3 = cm.M(18.0f) + this.c;
        int M4 = cm.M(6.0f) + this.d;
        htc htcVar = this.a;
        htcVar.setBounds(M, M2, M3, M4);
        htcVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - cm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, cm.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(ve2 ve2Var) {
        this.e = ve2Var;
    }

    @Override // c6c
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
