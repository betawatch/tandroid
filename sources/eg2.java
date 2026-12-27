// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eg2 extends View implements hrd {
    public final uee a;
    public final gra b;
    public int c;
    public int d;
    public pf2 e;
    public float f;
    public int h;

    public eg2(Context context, krd krdVar) {
        super(context);
        this.b = new gra(krdVar);
        uee ueeVar = new uee();
        this.a = ueeVar;
        ueeVar.setCallback(this);
        ueeVar.n = qo6.M0(2131743276, null);
        ueeVar.o = qo6.M0(2131743277, null);
        ueeVar.p = qo6.M0(2131743275, null);
        ueeVar.j = new xc2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        gra graVar = this.b;
        graVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = an.P;
        rectF.set(an.M(18.0f), an.M(6.0f), an.M(18.0f) + this.c, an.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), graVar.b(1.0f, 1));
    }

    public final void b(float f, int i) {
        this.f = f;
        this.h = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int M = an.M(18.0f);
        int M2 = an.M(6.0f);
        int M3 = an.M(18.0f) + this.c;
        int M4 = an.M(6.0f) + this.d;
        uee ueeVar = this.a;
        ueeVar.setBounds(M, M2, M3, M4);
        ueeVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = size - an.M(36.0f);
        this.c = M;
        int a = this.a.a(M);
        this.d = a;
        setMeasuredDimension(size, an.M(12.0f) + a);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.i.a(this, motionEvent);
    }

    public void setDelegate(pf2 pf2Var) {
        this.e = pf2Var;
    }

    @Override // hrd
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
