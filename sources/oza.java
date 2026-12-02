// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class oza extends FrameLayout {
    public final nwa a;
    public final nza b;
    public final nza c;
    public final nza d;
    public boolean e;
    public final un3 f;
    public final RectF h;

    public oza(Context context, atb atbVar, nwa nwaVar) {
        super(context);
        this.f = new un3((byte) 8);
        this.h = new RectF();
        this.a = nwaVar;
        nza nzaVar = new nza(context, atbVar);
        this.b = nzaVar;
        nza nzaVar2 = new nza(context, atbVar);
        this.c = nzaVar2;
        nza nzaVar3 = new nza(context, atbVar);
        this.d = nzaVar3;
        addView(nzaVar, vxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(nzaVar2, vxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(nzaVar3, vxe.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(eza ezaVar, float f, boolean z, eza ezaVar2, float f2, boolean z2, eza ezaVar3, float f3, boolean z3) {
        nwa nwaVar = this.a;
        nza nzaVar = this.b;
        if (ezaVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            nzaVar.setVisibility(0);
            nzaVar.e(ezaVar.a, ezaVar.b, nwaVar);
            nzaVar.setTranslationY(gl.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            nzaVar.setVisibility(4);
        }
        nza nzaVar2 = this.c;
        if (ezaVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            nzaVar2.setVisibility(0);
            nzaVar2.e(ezaVar2.a, ezaVar2.b, nwaVar);
            nzaVar2.setTranslationY(gl.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new nk(nzaVar2, (byte) 1));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            nzaVar2.setVisibility(4);
        }
        nza nzaVar3 = this.d;
        if (ezaVar3 == null) {
            nzaVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        nzaVar3.setVisibility(0);
        nzaVar3.e(ezaVar3.a, ezaVar3.b, nwaVar);
        nzaVar3.setTranslationY(gl.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), or7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = gl.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        un3 un3Var = this.f;
        un3Var.s(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - gl.M(8.0f), getWidth(), getHeight());
        un3Var.s(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(37.66f), TLObject.FLAG_30));
    }
}
