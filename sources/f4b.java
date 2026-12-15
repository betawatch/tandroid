// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f4b extends FrameLayout {
    public final d1b a;
    public final e4b b;
    public final e4b c;
    public final e4b d;
    public boolean e;
    public final jp3 f;
    public final RectF h;

    public f4b(Context context, rxb rxbVar, d1b d1bVar) {
        super(context);
        this.f = new jp3((byte) 8);
        this.h = new RectF();
        this.a = d1bVar;
        e4b e4bVar = new e4b(context, rxbVar);
        this.b = e4bVar;
        e4b e4bVar2 = new e4b(context, rxbVar);
        this.c = e4bVar2;
        e4b e4bVar3 = new e4b(context, rxbVar);
        this.d = e4bVar3;
        addView(e4bVar, x2f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(e4bVar2, x2f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(e4bVar3, x2f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(v3b v3bVar, float f, boolean z, v3b v3bVar2, float f2, boolean z2, v3b v3bVar3, float f3, boolean z3) {
        d1b d1bVar = this.a;
        e4b e4bVar = this.b;
        if (v3bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            e4bVar.setVisibility(0);
            e4bVar.e(v3bVar.a, v3bVar.b, d1bVar);
            e4bVar.setTranslationY(bm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            e4bVar.setVisibility(4);
        }
        e4b e4bVar2 = this.c;
        if (v3bVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            e4bVar2.setVisibility(0);
            e4bVar2.e(v3bVar2.a, v3bVar2.b, d1bVar);
            e4bVar2.setTranslationY(bm.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new il(e4bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            e4bVar2.setVisibility(4);
        }
        e4b e4bVar3 = this.d;
        if (v3bVar3 == null) {
            e4bVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        e4bVar3.setVisibility(0);
        e4bVar3.e(v3bVar3.a, v3bVar3.b, d1bVar);
        e4bVar3.setTranslationY(bm.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = bm.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        jp3 jp3Var = this.f;
        jp3Var.q(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - bm.M(8.0f), getWidth(), getHeight());
        jp3Var.q(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(37.66f), TLObject.FLAG_30));
    }
}
