// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ogf extends ry {
    private final Path h;
    public final /* synthetic */ qgf n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogf(qgf qgfVar, Context context) {
        super(context);
        this.n = qgfVar;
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
        qgf qgfVar = this.n;
        qgf.a(path, rectF, qgfVar.U, 0.6f, qgfVar.n);
    }
}
