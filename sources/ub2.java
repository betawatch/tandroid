// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ub2 extends View implements xue {
    public final fhf a;
    public final d8a b;
    public int c;
    public int d;
    public gb2 e;
    public float f;
    public int h;

    public ub2(Context context, ave aveVar) {
        super(context);
        this.b = new d8a(aveVar);
        fhf fhfVar = new fhf();
        this.a = fhfVar;
        fhfVar.setCallback(this);
        fhfVar.n = md6.M0(2131743178, null);
        fhfVar.o = md6.M0(2131743179, null);
        fhfVar.p = md6.M0(2131743177, null);
        fhfVar.j = new w82(this, (byte) 1);
    }

    public final void a(Canvas canvas) {
        float measuredWidth = getMeasuredWidth();
        float f = this.h;
        float f2 = this.f;
        d8a d8aVar = this.b;
        d8aVar.c(measuredWidth, f, 0.0f, f2);
        RectF rectF = pm.P;
        rectF.set(pm.M(18.0f), pm.M(6.0f), pm.M(18.0f) + this.c, pm.M(6.0f) + this.d);
        canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), d8aVar.b(1.0f, 1));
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
        fhf fhfVar = this.a;
        fhfVar.setBounds(M, M2, M3, M4);
        fhfVar.draw(canvas);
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

    public void setDelegate(gb2 gb2Var) {
        this.e = gb2Var;
    }

    @Override // xue
    public final void updateColors() {
        this.a.b();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
