// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q0d extends iy {
    private final Path h;
    public final /* synthetic */ s0d n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0d(s0d s0dVar, Context context) {
        super(context);
        this.n = s0dVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // iy, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        super.onMeasure(i, i2);
        this.h.reset();
        s0d s0dVar = this.n;
        if (s0dVar.d) {
            rectF = cm.P;
            rectF.set(0.0f, -s0dVar.Q, getMeasuredWidth(), getMeasuredHeight());
        } else {
            rectF = cm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), (int) (getMeasuredHeight() + s0dVar.Q));
        }
        float M = s0dVar.Q - cm.M(3.0f);
        this.h.addRoundRect(rectF, M, M, Path.Direction.CW);
    }
}
