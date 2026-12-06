// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hhb extends LinearLayout {
    public float a;
    public float b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final Paint e;
    public final zm f;
    public final /* synthetic */ jhb h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhb(jhb jhbVar, Context context) {
        super(context);
        this.h = jhbVar;
        this.e = new Paint(1);
        this.f = new zm(this);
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
        ofFloat.addUpdateListener(new ghb(this, (byte) 0));
        this.c.addListener(new m8a((byte) 4, this, z));
        this.c.setDuration(320L);
        this.c.setInterpolator(n63.h);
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
        int i = svb.a7;
        jhb jhbVar = this.h;
        ohb ohbVar = jhbVar.a0;
        int i2 = ohb.T1;
        int w0 = svb.w0(i, ohbVar.H0);
        Paint paint = this.e;
        paint.setColor(w0);
        paint.setAlpha((int) (this.f.e(false, jhbVar.f.canScrollVertically(1) ? 1.0f : 0.0f) * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        float f2 = this.b;
        this.a = f;
        super.setTranslationY(f2 + f);
    }
}
