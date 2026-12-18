// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gcb extends FrameLayout {
    public final b9b a;
    public final fcb b;
    public final fcb c;
    public final fcb d;
    public boolean e;
    public final re3 f;
    public final RectF h;

    public gcb(Context context, f6c f6cVar, b9b b9bVar) {
        super(context);
        this.f = new re3((byte) 12);
        this.h = new RectF();
        this.a = b9bVar;
        fcb fcbVar = new fcb(context, f6cVar);
        this.b = fcbVar;
        fcb fcbVar2 = new fcb(context, f6cVar);
        this.c = fcbVar2;
        fcb fcbVar3 = new fcb(context, f6cVar);
        this.d = fcbVar3;
        addView(fcbVar, zdf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(fcbVar2, zdf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(fcbVar3, zdf.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(wbb wbbVar, float f, boolean z, wbb wbbVar2, float f2, boolean z2, wbb wbbVar3, float f3, boolean z3) {
        b9b b9bVar = this.a;
        fcb fcbVar = this.b;
        if (wbbVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            fcbVar.setVisibility(0);
            fcbVar.e(wbbVar.a, wbbVar.b, b9bVar);
            fcbVar.setTranslationY(cm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            fcbVar.setVisibility(4);
        }
        fcb fcbVar2 = this.c;
        if (wbbVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            fcbVar2.setVisibility(0);
            fcbVar2.e(wbbVar2.a, wbbVar2.b, b9bVar);
            fcbVar2.setTranslationY(cm.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jl(fcbVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            fcbVar2.setVisibility(4);
        }
        fcb fcbVar3 = this.d;
        if (wbbVar3 == null) {
            fcbVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        fcbVar3.setVisibility(0);
        fcbVar3.e(wbbVar3.a, wbbVar3.b, b9bVar);
        fcbVar3.setTranslationY(cm.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = cm.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        re3 re3Var = this.f;
        re3Var.n(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - cm.M(8.0f), getWidth(), getHeight());
        re3Var.n(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(37.66f), TLObject.FLAG_30));
    }
}
