// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rtc extends gy {
    private final Path h;
    public final /* synthetic */ ttc n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtc(ttc ttcVar, Context context) {
        super(context);
        this.n = ttcVar;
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
        super.onMeasure(i, i2);
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.h;
        ttc ttcVar = this.n;
        ttc.a(path, rectF, ttcVar.R, 0.6f, ttcVar.n);
    }
}
