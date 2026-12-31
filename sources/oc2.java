// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oc2 extends View implements tue {
    public final ghf a;
    public final qca b;
    public int c;
    public int d;
    public ac2 e;
    public float f;
    public int h;

    public oc2(Context context, wue wueVar) {
        super(context);
        this.b = new qca(wueVar);
        ghf ghfVar = new ghf();
        this.a = ghfVar;
        ghfVar.setCallback(this);
        ghfVar.n = rf6.M0(2131743240, null);
        ghfVar.o = rf6.M0(2131743241, null);
        ghfVar.p = rf6.M0(2131743239, null);
        ghfVar.j = new p92(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        qca qcaVar = this.b;
        qcaVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = pm.P;
        rectF.set(pm.M(18.0f), pm.M(6.0f), pm.M(18.0f) + this.c, pm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), qcaVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = pm.M(18.0f);
        int M2 = pm.M(6.0f);
        int M3 = pm.M(18.0f) + this.c;
        int M4 = pm.M(6.0f) + this.d;
        ghf ghfVar = this.a;
        ghfVar.setBounds(M, M2, M3, M4);
        ghfVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - pm.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, pm.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(ac2 ac2Var) {
        this.e = ac2Var;
    }

    @Override // tue
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
