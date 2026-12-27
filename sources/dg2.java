// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dg2 extends View implements ypd {
    public final ide a;
    public final hqa b;
    public int c;
    public int d;
    public of2 e;
    public float f;
    public int h;

    public dg2(Context context, bqd bqdVar) {
        super(context);
        this.b = new hqa(bqdVar);
        ide ideVar = new ide();
        this.a = ideVar;
        ideVar.setCallback(this);
        ideVar.n = oo6.M0(2131743276, null);
        ideVar.o = oo6.M0(2131743277, null);
        ideVar.p = oo6.M0(2131743275, null);
        ideVar.j = new wc2(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        hqa hqaVar = this.b;
        hqaVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = an.P;
        rectF.set(an.M(18.0f), an.M(6.0f), an.M(18.0f) + this.c, an.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), hqaVar.b(1.0f, 1));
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
        ide ideVar = this.a;
        ideVar.setBounds(M, M2, M3, M4);
        ideVar.draw(canvas);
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

    public void setDelegate(of2 of2Var) {
        this.e = of2Var;
    }

    @Override // ypd
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
