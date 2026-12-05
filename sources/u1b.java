// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u1b extends FrameLayout {
    public final uya a;
    public final t1b b;
    public final t1b c;
    public final t1b d;
    public boolean e;
    public final oo3 f;
    public final RectF h;

    public u1b(Context context, hvb hvbVar, uya uyaVar) {
        super(context);
        this.f = new oo3((byte) 8);
        this.h = new RectF();
        this.a = uyaVar;
        t1b t1bVar = new t1b(context, hvbVar);
        this.b = t1bVar;
        t1b t1bVar2 = new t1b(context, hvbVar);
        this.c = t1bVar2;
        t1b t1bVar3 = new t1b(context, hvbVar);
        this.d = t1bVar3;
        addView(t1bVar, j0f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(t1bVar2, j0f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(t1bVar3, j0f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(k1b k1bVar, float f, boolean z, k1b k1bVar2, float f2, boolean z2, k1b k1bVar3, float f3, boolean z3) {
        uya uyaVar = this.a;
        t1b t1bVar = this.b;
        if (k1bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            t1bVar.setVisibility(0);
            t1bVar.e(k1bVar.a, k1bVar.b, uyaVar);
            t1bVar.setTranslationY(pl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            t1bVar.setVisibility(4);
        }
        t1b t1bVar2 = this.c;
        if (k1bVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            t1bVar2.setVisibility(0);
            t1bVar2.e(k1bVar2.a, k1bVar2.b, uyaVar);
            t1bVar2.setTranslationY(pl.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wk(t1bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            t1bVar2.setVisibility(4);
        }
        t1b t1bVar3 = this.d;
        if (k1bVar3 == null) {
            t1bVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        t1bVar3.setVisibility(0);
        t1bVar3.e(k1bVar3.a, k1bVar3.b, uyaVar);
        t1bVar3.setTranslationY(pl.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), rt7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = pl.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        oo3 oo3Var = this.f;
        oo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - pl.M(8.0f), getWidth(), getHeight());
        oo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(37.66f), TLObject.FLAG_30));
    }
}
