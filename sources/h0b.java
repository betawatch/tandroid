// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class h0b extends FrameLayout {
    public final gxa a;
    public final g0b b;
    public final g0b c;
    public final g0b d;
    public boolean e;
    public final no3 f;
    public final RectF h;

    public h0b(Context context, stb stbVar, gxa gxaVar) {
        super(context);
        this.f = new no3((byte) 8);
        this.h = new RectF();
        this.a = gxaVar;
        g0b g0bVar = new g0b(context, stbVar);
        this.b = g0bVar;
        g0b g0bVar2 = new g0b(context, stbVar);
        this.c = g0bVar2;
        g0b g0bVar3 = new g0b(context, stbVar);
        this.d = g0bVar3;
        addView(g0bVar, tye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(g0bVar2, tye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(g0bVar3, tye.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(xza xzaVar, float f, boolean z, xza xzaVar2, float f2, boolean z2, xza xzaVar3, float f3, boolean z3) {
        gxa gxaVar = this.a;
        g0b g0bVar = this.b;
        if (xzaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            g0bVar.setVisibility(0);
            g0bVar.e(xzaVar.a, xzaVar.b, gxaVar);
            g0bVar.setTranslationY(ol.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            g0bVar.setVisibility(4);
        }
        g0b g0bVar2 = this.c;
        if (xzaVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            g0bVar2.setVisibility(0);
            g0bVar2.e(xzaVar2.a, xzaVar2.b, gxaVar);
            g0bVar2.setTranslationY(ol.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new vk(g0bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            g0bVar2.setVisibility(4);
        }
        g0b g0bVar3 = this.d;
        if (xzaVar3 == null) {
            g0bVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        g0bVar3.setVisibility(0);
        g0bVar3.e(xzaVar3.a, xzaVar3.b, gxaVar);
        g0bVar3.setTranslationY(ol.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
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
