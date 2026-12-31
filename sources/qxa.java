// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qxa extends FrameLayout {
    public final ava a;
    public final pxa b;
    public final pxa c;
    public final pxa d;
    public boolean e;
    public final oh2 f;
    public final RectF h;

    public qxa(Context context, wue wueVar, ava avaVar) {
        super(context);
        this.f = new oh2((byte) 20);
        this.h = new RectF();
        this.a = avaVar;
        pxa pxaVar = new pxa(context, wueVar);
        this.b = pxaVar;
        pxa pxaVar2 = new pxa(context, wueVar);
        this.c = pxaVar2;
        pxa pxaVar3 = new pxa(context, wueVar);
        this.d = pxaVar3;
        addView(pxaVar, g2i.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(pxaVar2, g2i.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(pxaVar3, g2i.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(gxa gxaVar, float f, boolean z, gxa gxaVar2, float f2, boolean z2, gxa gxaVar3, float f3, boolean z3) {
        ava avaVar = this.a;
        pxa pxaVar = this.b;
        if (gxaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            pxaVar.setVisibility(0);
            pxaVar.f(gxaVar.a, gxaVar.b, avaVar);
            pxaVar.setTranslationY(pm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            pxaVar.setVisibility(4);
        }
        pxa pxaVar2 = this.c;
        if (gxaVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            pxaVar2.setVisibility(0);
            pxaVar2.f(gxaVar2.a, gxaVar2.b, avaVar);
            pxaVar2.setTranslationY(pm.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wl(pxaVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            pxaVar2.setVisibility(4);
        }
        pxa pxaVar3 = this.d;
        if (gxaVar3 == null) {
            pxaVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        pxaVar3.setVisibility(0);
        pxaVar3.f(gxaVar3.a, gxaVar3.b, avaVar);
        pxaVar3.setTranslationY(pm.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ws7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = pm.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        oh2 oh2Var = this.f;
        oh2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - pm.M(8.0f), getWidth(), getHeight());
        oh2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(37.66f), TLObject.FLAG_30));
    }
}
