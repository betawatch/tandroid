// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t2b extends FrameLayout {
    public final sza a;
    public final s2b b;
    public final s2b c;
    public final s2b d;
    public boolean e;
    public final wo3 f;
    public final RectF h;

    public t2b(Context context, ewb ewbVar, sza szaVar) {
        super(context);
        this.f = new wo3((byte) 8);
        this.h = new RectF();
        this.a = szaVar;
        s2b s2bVar = new s2b(context, ewbVar);
        this.b = s2bVar;
        s2b s2bVar2 = new s2b(context, ewbVar);
        this.c = s2bVar2;
        s2b s2bVar3 = new s2b(context, ewbVar);
        this.d = s2bVar3;
        addView(s2bVar, b1f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(s2bVar2, b1f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(s2bVar3, b1f.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(j2b j2bVar, float f, boolean z, j2b j2bVar2, float f2, boolean z2, j2b j2bVar3, float f3, boolean z3) {
        sza szaVar = this.a;
        s2b s2bVar = this.b;
        if (j2bVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            s2bVar.setVisibility(0);
            s2bVar.e(j2bVar.a, j2bVar.b, szaVar);
            s2bVar.setTranslationY(am.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            s2bVar.setVisibility(4);
        }
        s2b s2bVar2 = this.c;
        if (j2bVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            s2bVar2.setVisibility(0);
            s2bVar2.e(j2bVar2.a, j2bVar2.b, szaVar);
            s2bVar2.setTranslationY(am.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hl(s2bVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            s2bVar2.setVisibility(4);
        }
        s2b s2bVar3 = this.d;
        if (j2bVar3 == null) {
            s2bVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        s2bVar3.setVisibility(0);
        s2bVar3.e(j2bVar3.a, j2bVar3.b, szaVar);
        s2bVar3.setTranslationY(am.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ru7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = am.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        wo3 wo3Var = this.f;
        wo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - am.M(8.0f), getWidth(), getHeight());
        wo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(37.66f), TLObject.FLAG_30));
    }
}
