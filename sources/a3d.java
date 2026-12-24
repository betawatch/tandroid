// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a3d extends iz {
    private final Path h;
    public final /* synthetic */ c3d n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3d(c3d c3dVar, Context context) {
        super(context);
        this.n = c3dVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // iz, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        c3d c3dVar = this.n;
        c3d.a(path, rectF, c3dVar.U, 0.6f, c3dVar.n);
    }
}
