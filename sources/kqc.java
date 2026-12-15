// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kqc extends gy {
    private final Path h;
    public final /* synthetic */ mqc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqc(mqc mqcVar, Context context) {
        super(context);
        this.n = mqcVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // gy, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        mqc mqcVar = this.n;
        if (mqcVar.d) {
            rectF = bm.P;
            rectF.set(0.0f, -mqcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + mqcVar.N));
        }
        float M = mqcVar.N - bm.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
