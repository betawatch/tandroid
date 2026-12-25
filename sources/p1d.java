// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p1d extends iz {
    private final Path h;
    public final /* synthetic */ r1d n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1d(r1d r1dVar, Context context) {
        super(context);
        this.n = r1dVar;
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
        r1d r1dVar = this.n;
        r1d.a(path, rectF, r1dVar.U, 0.6f, r1dVar.n);
    }
}
