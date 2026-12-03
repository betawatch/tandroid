// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g0b extends FrameLayout {
    public final fxa a;
    public final f0b b;
    public final f0b c;
    public final f0b d;
    public boolean e;
    public final no3 f;
    public final RectF h;

    public g0b(Context context, rtb rtbVar, fxa fxaVar) {
        super(context);
        this.f = new no3((byte) 8);
        this.h = new RectF();
        this.a = fxaVar;
        f0b f0bVar = new f0b(context, rtbVar);
        this.b = f0bVar;
        f0b f0bVar2 = new f0b(context, rtbVar);
        this.c = f0bVar2;
        f0b f0bVar3 = new f0b(context, rtbVar);
        this.d = f0bVar3;
        addView(f0bVar, sye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(f0bVar2, sye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(f0bVar3, sye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(wza wzaVar, float f, boolean z, wza wzaVar2, float f2, boolean z2, wza wzaVar3, float f3, boolean z3) {
        fxa fxaVar = this.a;
        f0b f0bVar = this.b;
        if (wzaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            f0bVar.setVisibility(0);
            f0bVar.e(wzaVar.a, wzaVar.b, fxaVar);
            f0bVar.setTranslationY(ol.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            f0bVar.setVisibility(4);
        }
        f0b f0bVar2 = this.c;
        if (wzaVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            f0bVar2.setVisibility(0);
            f0bVar2.e(wzaVar2.a, wzaVar2.b, fxaVar);
            f0bVar2.setTranslationY(ol.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new vk(f0bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            f0bVar2.setVisibility(4);
        }
        f0b f0bVar3 = this.d;
        if (wzaVar3 == null) {
            f0bVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        f0bVar3.setVisibility(0);
        f0bVar3.e(wzaVar3.a, wzaVar3.b, fxaVar);
        f0bVar3.setTranslationY(ol.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ds7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = ol.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        no3 no3Var = this.f;
        no3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - ol.M(8.0f), getWidth(), getHeight());
        no3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(37.66f), TLObject.FLAG_30));
    }
}
