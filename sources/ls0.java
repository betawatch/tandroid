// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ls0 extends ao4 {
    public final Paint V;
    public final /* synthetic */ ps0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls0(ps0 ps0Var, Context context) {
        super(context, null);
        this.W = ps0Var;
        this.V = new Paint();
    }

    @Override // ao4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // ao4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // ao4, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = jwb.w0(jwb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(w0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
