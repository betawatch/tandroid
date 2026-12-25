// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class edb extends FrameLayout {
    public final aab a;
    public final ddb b;
    public final ddb c;
    public final ddb d;
    public boolean e;
    public final z63 f;
    public final RectF h;

    public edb(Context context, z6c z6cVar, aab aabVar) {
        super(context);
        this.f = new z63((byte) 13);
        this.h = new RectF();
        this.a = aabVar;
        ddb ddbVar = new ddb(context, z6cVar);
        this.b = ddbVar;
        ddb ddbVar2 = new ddb(context, z6cVar);
        this.c = ddbVar2;
        ddb ddbVar3 = new ddb(context, z6cVar);
        this.d = ddbVar3;
        addView(ddbVar, eff.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ddbVar2, eff.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(ddbVar3, eff.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(ucb ucbVar, float f, boolean z, ucb ucbVar2, float f2, boolean z2, ucb ucbVar3, float f3, boolean z3) {
        aab aabVar = this.a;
        ddb ddbVar = this.b;
        if (ucbVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            ddbVar.setVisibility(0);
            ddbVar.e(ucbVar.a, ucbVar.b, aabVar);
            ddbVar.setTranslationY(cn.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            ddbVar.setVisibility(4);
        }
        ddb ddbVar2 = this.c;
        if (ucbVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            ddbVar2.setVisibility(0);
            ddbVar2.e(ucbVar2.a, ucbVar2.b, aabVar);
            ddbVar2.setTranslationY(cn.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new jm(ddbVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            ddbVar2.setVisibility(4);
        }
        ddb ddbVar3 = this.d;
        if (ucbVar3 == null) {
            ddbVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        ddbVar3.setVisibility(0);
        ddbVar3.e(ucbVar3.a, ucbVar3.b, aabVar);
        ddbVar3.setTranslationY(cn.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v28.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = cn.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        z63 z63Var = this.f;
        z63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - cn.M(8.0f), getWidth(), getHeight());
        z63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(37.66f), TLObject.FLAG_30));
    }
}
