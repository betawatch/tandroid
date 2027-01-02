// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tsa extends FrameLayout {
    public final eqa a;
    public final ssa b;
    public final ssa c;
    public final ssa d;
    public boolean e;
    public final qg2 f;
    public final RectF h;

    public tsa(Context context, ave aveVar, eqa eqaVar) {
        super(context);
        this.f = new qg2((byte) 21);
        this.h = new RectF();
        this.a = eqaVar;
        ssa ssaVar = new ssa(context, aveVar);
        this.b = ssaVar;
        ssa ssaVar2 = new ssa(context, aveVar);
        this.c = ssaVar2;
        ssa ssaVar3 = new ssa(context, aveVar);
        this.d = ssaVar3;
        addView(ssaVar, f2i.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ssaVar2, f2i.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ssaVar3, f2i.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(jsa jsaVar, float f, boolean z, jsa jsaVar2, float f2, boolean z2, jsa jsaVar3, float f3, boolean z3) {
        eqa eqaVar = this.a;
        ssa ssaVar = this.b;
        if (jsaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            ssaVar.setVisibility(0);
            ssaVar.f(jsaVar.a, jsaVar.b, eqaVar);
            ssaVar.setTranslationY(pm.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            ssaVar.setVisibility(4);
        }
        ssa ssaVar2 = this.c;
        if (jsaVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            ssaVar2.setVisibility(0);
            ssaVar2.f(jsaVar2.a, jsaVar2.b, eqaVar);
            ssaVar2.setTranslationY(pm.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new wl(ssaVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            ssaVar2.setVisibility(4);
        }
        ssa ssaVar3 = this.d;
        if (jsaVar3 == null) {
            ssaVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        ssaVar3.setVisibility(0);
        ssaVar3.f(jsaVar3.a, jsaVar3.b, eqaVar);
        ssaVar3.setTranslationY(pm.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = pm.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        qg2 qg2Var = this.f;
        qg2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - pm.M(8.0f), getWidth(), getHeight());
        qg2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(37.66f), TLObject.FLAG_30));
    }
}
