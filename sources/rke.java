// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rke extends gz {
    private final Path h;
    public final /* synthetic */ tke n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rke(tke tkeVar, Context context) {
        super(context);
        this.n = tkeVar;
        this.h = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.h);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // gz, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        tke tkeVar = this.n;
        tke.a(path, rectF, tkeVar.U, 0.6f, tkeVar.n);
    }
}
