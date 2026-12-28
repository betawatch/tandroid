// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class scf extends ry {
    private final Path h;
    public final /* synthetic */ ucf n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public scf(ucf ucfVar, Context context) {
        super(context);
        this.n = ucfVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // ry, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        ucf ucfVar = this.n;
        ucf.a(path, rectF, ucfVar.U, 0.6f, ucfVar.n);
    }
}
