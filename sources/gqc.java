// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gqc extends gy {
    private final Path h;
    public final /* synthetic */ iqc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gqc(iqc iqcVar, Context context) {
        super(context);
        this.n = iqcVar;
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
        iqc iqcVar = this.n;
        if (iqcVar.d) {
            rectF = bm.P;
            rectF.set(0.0f, -iqcVar.N, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + iqcVar.N));
        }
        float M = iqcVar.N - bm.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
