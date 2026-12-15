// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class qjb extends LinearLayout {
    public float a;
    public float b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final Paint e;
    public final gn f;
    public final /* synthetic */ sjb h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qjb(sjb sjbVar, Context context) {
        super(context);
        this.h = sjbVar;
        this.e = new Paint(1);
        this.f = new gn(this);
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            setVisibility(z ? 8 : 0);
            float measuredHeight = z ? getMeasuredHeight() : 0.0f;
            this.b = measuredHeight;
            super.setTranslationY(measuredHeight + this.a);
            return;
        }
        setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, z ? getMeasuredHeight() : 0.0f);
        this.c = ofFloat;
        ofFloat.addUpdateListener(new pjb(this, (byte) 0));
        this.c.addListener(new haa((byte) 4, this, z));
        this.c.setDuration(320L);
        this.c.setInterpolator(f73.h);
        this.c.start();
    }

    public final /* synthetic */ void b(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.b = floatValue;
        super.setTranslationY(floatValue + this.a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int i = cyb.U6;
        sjb sjbVar = this.h;
        yjb yjbVar = sjbVar.a0;
        int i2 = yjb.T1;
        int u0 = cyb.u0(i, yjbVar.H0);
        Paint paint = this.e;
        paint.setColor(u0);
        paint.setAlpha((int) (this.f.e(false, sjbVar.f.canScrollVertically(1) ? 1.0f : 0.0f) * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        float f2 = this.b;
        this.a = f;
        super.setTranslationY(f2 + f);
    }
}
