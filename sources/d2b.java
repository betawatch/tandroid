// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d2b extends FrameLayout {
    public final dza a;
    public final c2b b;
    public final c2b c;
    public final c2b d;
    public boolean e;
    public final uo3 f;
    public final RectF h;

    public d2b(Context context, nvb nvbVar, dza dzaVar) {
        super(context);
        this.f = new uo3((byte) 8);
        this.h = new RectF();
        this.a = dzaVar;
        c2b c2bVar = new c2b(context, nvbVar);
        this.b = c2bVar;
        c2b c2bVar2 = new c2b(context, nvbVar);
        this.c = c2bVar2;
        c2b c2bVar3 = new c2b(context, nvbVar);
        this.d = c2bVar3;
        addView(c2bVar, n0f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(c2bVar2, n0f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(c2bVar3, n0f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(t1b t1bVar, float f, boolean z, t1b t1bVar2, float f2, boolean z2, t1b t1bVar3, float f3, boolean z3) {
        dza dzaVar = this.a;
        c2b c2bVar = this.b;
        if (t1bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            c2bVar.setVisibility(0);
            c2bVar.e(t1bVar.a, t1bVar.b, dzaVar);
            c2bVar.setTranslationY(ul.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            c2bVar.setVisibility(4);
        }
        c2b c2bVar2 = this.c;
        if (t1bVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            c2bVar2.setVisibility(0);
            c2bVar2.e(t1bVar2.a, t1bVar2.b, dzaVar);
            c2bVar2.setTranslationY(ul.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new bl(c2bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            c2bVar2.setVisibility(4);
        }
        c2b c2bVar3 = this.d;
        if (t1bVar3 == null) {
            c2bVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        c2bVar3.setVisibility(0);
        c2bVar3.e(t1bVar3.a, t1bVar3.b, dzaVar);
        c2bVar3.setTranslationY(ul.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = ul.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        uo3 uo3Var = this.f;
        uo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - ul.M(8.0f), getWidth(), getHeight());
        uo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(37.66f), TLObject.FLAG_30));
    }
}
